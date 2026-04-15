package ru.netology.graphics.image;

public class ColorToText implements TextColorSchema {
    @Override
    public char convert(int color) {
        if (color >= 0 && color <= 31) {
            return '#';
        } else if (color >= 32 && color <= 63) {
            return '$';
        } else if (color >= 64 && color <= 95) {
            return '@';
        } else if (color >= 96 && color <= 127) {
            return '%';
        } else if (color >= 128 && color <= 159) {
            return '*';
        } else if (color >= 160 && color <= 191) {
            return '+';
        } else if (color >= 191 && color <= 224) {
            return '-';
        } else {
            return '∙';
        }
    }
}
