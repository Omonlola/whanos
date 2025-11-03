/*
** EPITECH PROJECT, 2024
** stumper
** File description:
** stumper
*/

#include "../include/my.h"

int check_arguments(char **av)
{
    for (int i = 0; av[i] != NULL; i++) {
        if (strcmp(av[i], "-s") == 0 && is_integer(av[i + 1]) == 1)
            return 1;
        if (strcmp(av[i], "-p1") == 0 && strlen(av[i + 1]) != 1)
            return 1;
        if (strcmp(av[i], "-p2") == 0 && strlen(av[i + 1]) != 1)
            return 1;
    }
    return 0;
}

int one(char **av, int ac)
{
    tic_t t;
    char q = 'X';
    char w = 'O';

    t.n = 3;
    if (ac != 1 && ac != 3 && ac != 5 && ac != 7)
        return 84;
    if (check_arguments(av) == 1)
        return 84;
    for (int i = 0; av[i] != NULL; i++) {
        if (strcmp(av[i], "-p1") == 0)
            q = av[i + 1][0];
        if (strcmp(av[i], "-p2") == 0)
            w = av[i + 1][0];
        if (strcmp(av[i], "-s") == 0)
            t.n = atoi(av[i + 1]);
    }
    if (q == w)
        return 84;
    prototype(t, q, w);
}

int main(int ac, char **av)
{
    if (one(av, ac) == 84)
        return 84;
    return 0;
}
