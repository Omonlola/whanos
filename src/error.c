/*
** EPITECH PROJECT, 2024
** stumper
** File description:
** stumper
*/

#include "../include/my.h"

int check_table(char *tab)
{
    int c = 0;

    for (int i = 0; tab[i] != '\0'; i++) {
        if (tab[i] == ',')
            c++;
    }
    return c;
}

int check_point_and_empty(char *str)
{
    for (int i = 0; str[i] != '\0'; i++) {
        if (str[i] == '.')
            return 1;
        if (str[i] == ',' && str[i + 1] == '\0')
            return 1;
        if (i == 0 && str[i] == ',')
            return 1;
    }
    if (check_table(str) != 1)
        return 1;
    if (strlen(str) == 0 || strlen(str) == 1) {
        return 1;
    }
    return 0;
}

int string_error(char *str)
{
    int a = 0;

    if (strcmp(str, ",\n") == 0)
    return 1;
    for (int i = 0; str[i] != '\0'; i++) {
    if (str[i] == ',')
    a++;
    }
    if (a != 1)
    return 1;
    if (strlen(str) == 1)
    return 1;
    return 0;
}

int is_integer(char *str)
{
    int i = 0;

    while (str[i] != '\0') {
    if (str[i] == '-')
    return 1;
    if ((str[i] < '0' || str[i] > '9') && str[i] != ',')
    return 1;
    if (strlen(str) == 0)
    return 1;
    i++;
    }
    return 0;
}

int error_checker(char **tab, char **gametab, int size)
{
    int x = 0;
    int y = 0;

    if (is_integer(tab[0]) == 1 || is_integer(tab[1]) == 1) {
        return 1;
    }
    x = atoi(tab[0]);
    y = atoi(tab[1]);
    if (x < 0 || x >= size || y < 0 || y >= size) {
        return 1;
    }
    if (gametab[y + 1][x + 1] != ' ') {
        return 1;
    }
    return 0;
}
