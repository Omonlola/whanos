/*
** EPITECH PROJECT, 2024
** stumper
** File description:
** stmper
*/

#include "../include/my.h"

int check1(char **gametab, int size, char p, int count)
{
    static int i = 0;

    if (i == size) {
    i = 0;
    return 0;
    }
    count = 0;
    for (int j = 0; j < size; j++) {
    if (gametab[i + 1][j + 1] == p)
    count++;
    if (count == size) {
    i = 0;
    return 1;
    }
    }
    i++;
    return check1(gametab, size, p, count);
}

int check2(char **gametab, int size, char p, int count)
{
    static int i = 0;

    if (i == size) {
    i = 0;
    return 0;
    }
    count = 0;
    for (int j = 0; j < size; j++) {
    if (gametab[j + 1][i + 1] == p)
    count++;
    if (count == size) {
    i = 0;
    return 1;
    }
    }
    i++;
    return check2(gametab, size, p, count);
}

int check3(char **gametab, int size, char p, int count)
{
    for (int i = 0; i < size; i++) {
        if (gametab[i + 1][i + 1] == p)
            count++;
        if (count == size)
            return 1;
    }
    return 0;
}

int check4(char **gametab, int size, char p, int count)
{
    for (int i = 0; i < size; i++) {
        if (gametab[i + 1][size - i] == p)
            count++;
        if (count == size)
            return 1;
    }
    return 0;
}

int check_victory(char **gametab, int size, char p)
{
    int count;

    if (check1(gametab, size, p, count) == 1)
        return 1;
    if (check2(gametab, size, p, count) == 1)
        return 1;
    count = 0;
    if (check3(gametab, size, p, count) == 1)
        return 1;
    count = 0;
    if (check4(gametab, size, p, count) == 1)
        return 1;
    return 0;
}
