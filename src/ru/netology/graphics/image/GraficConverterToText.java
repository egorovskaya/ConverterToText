package ru.netology.graphics.image;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.io.IOException;
import java.net.URL;

public class GraficConverterToText implements TextGraphicsConverter {

    protected int maxWidth = -1;
    protected int maxHeight = -1;
    protected double maxRatio = -1;
    TextColorSchema schema = new ColorToText();

    @Override
    public String convert(String url) throws IOException, BadImageSizeException {
        BufferedImage img = ImageIO.read(new URL(url));  //Получаем картинку по URL

        if (maxRatio != -1 && (img.getWidth() / img.getHeight()) > maxRatio) {
            throw new BadImageSizeException((img.getWidth() / img.getHeight()), maxRatio);
        }

        int newWidth = img.getWidth();
        int newHeight = img.getHeight();

        if (maxWidth != -1 && maxHeight != -1) {  //Если методы были вызваны
            if (img.getWidth() >= maxWidth || img.getHeight() >= maxHeight) {  //Если размеры картинки больше максимально допустимых
                if (img.getWidth() > img.getHeight()) {  //Если ширина больше высоты
                    double difference = img.getWidth() / maxWidth;  //Разница во сколько нужно уменьшить
                    newWidth = (int) (img.getWidth() / difference);  //Рассчитываем новую ширину
                    newHeight = (int) (img.getHeight() / difference);  //Рассчитываем новую высоту
                } else {  //Если высота больше ширины
                    double difference = img.getHeight() / maxHeight;
                    newHeight = (int) (img.getHeight() / difference);
                    newWidth = (int) (img.getWidth() / difference);
                }
            }
        }

        Image scaledImage = img.getScaledInstance(newWidth, newHeight, BufferedImage.SCALE_SMOOTH);  //Уменьшаем размер картинки, соблюдая пропорции
        BufferedImage bwImg = new BufferedImage(newWidth, newHeight, BufferedImage.TYPE_BYTE_GRAY);  //Дедаем картинку черно-белой
        Graphics2D graphics = bwImg.createGraphics();
        graphics.drawImage(scaledImage, 0, 0, null);
        WritableRaster bwRaster = bwImg.getRaster();


        char[][] textPicture = new char[newHeight][newWidth];
        char c;
        int[] colorPixel = new int[3];
        for (int h = 0; h < newHeight; h++) {
            for (int w = 0; w < newWidth; w++) {
                int color = bwRaster.getPixel(w, h, colorPixel)[0];
                c = schema.convert(color);
                textPicture[h][w] = c;
            }
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < newHeight; i++) {
            for (int j = 0; j < newWidth; j++) {
                sb.append(textPicture[i][j]);
                sb.append(textPicture[i][j]);
            }
            sb.append("\n");
        }
        String resultString = sb.toString();
        return resultString;
    }

    @Override
    public void setMaxWidth(int width) {
        this.maxWidth = width;
    }

    @Override
    public void setMaxHeight(int height) {
        this.maxHeight = height;
    }

    @Override
    public void setMaxRatio(double maxRatio) {
        this.maxRatio = maxRatio;

    }

    @Override
    public void setTextColorSchema(TextColorSchema schema) {
        this.schema = schema;
    }
}
