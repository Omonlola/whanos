/*
** EPITECH PROJECT, 2024
** stumper
** File description:
** stumper
*/

#include "../include/my.h"

char **split_comma(char *str)
{
    int i = 0;
    int a = 0;
    char **tab = malloc(sizeof(char *) * (strlen(str)));
    char *token = strtok(str, " ,\t");

    while (token != NULL) {
        tab[i] = token;
        i++;
        token = strtok(NULL, " ,\t");
    }
    tab[i] = NULL;
    return tab;
}

char *start_end(char *str, int s)
{
    str[0] = '+';
    str[s - 1] = '+';
    for (int i = 1; i < s - 1; i++)
        str[i] = '-';
    str[s] = '\0';
    return str;
}

char *end_start(char *str, int s)
{
    str[0] = '|';
    str[s - 1] = '|';
    for (int i = 1; i < s - 1; i++)
        str[i] = ' ';
    str[s] = '\0';
    return str;
}
