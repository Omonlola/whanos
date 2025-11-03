/*
** EPITECH PROJECT, 2024
** stumper
** File description:
** stumper
*/

#include "../include/my.h"

char **game_tab(int s)
{
    char **tab = malloc(sizeof(char *) * (s + 3));

    for (int i = 0; i < (s + 2); i++)
        tab[i] = malloc(sizeof(char) * (s + 3));
    tab[0] = start_end(tab[0], (s + 2));
    tab[s + 1] = start_end(tab[s + 1], (s + 2));
    for (int i = 1; i < (s + 1); i++)
        tab[i] = end_start(tab[i], (s + 2));
    tab[s + 2] = NULL;
    return tab;
}

void print_gametab(char **gtab)
{
    for (int i = 0; gtab[i] != NULL; i++) {
        printf("%s\n", gtab[i]);
    }
}

void free_gametab(char **gtab)
{
    for (int i = 0; gtab[i] != NULL; i++)
        free(gtab[i]);
    free(gtab);
}

char **place_mark(char **gametab, char **pos, char p)
{
    gametab[atoi(pos[1]) + 1][atoi(pos[0]) + 1] = p;
    return gametab;
}

void free_struct(tic_t t)
{
    free_gametab(t.gametab);
    free_gametab(t.tab);
}
