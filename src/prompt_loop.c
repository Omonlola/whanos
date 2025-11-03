/*
** EPITECH PROJECT, 2024
** prompt_loop
** File description:
** prompt_loop
*/

#include "../include/my.h"

int help(tic_t t)
{
    if (check_victory(t.gametab, t.n, t.c)) {
        printf("Player %d won!\n", t.current_player);
        free(t.tab);
        return 1;
    }
    return 0;
}

void character(tic_t t)
{
    place_mark(t.gametab, t.tab, t.c);
    print_gametab(t.gametab);
}

void help_2(tic_t t, char q, char w)
{
    while (1) {
        printf("Player %d> ", t.current_player);
        if (fgets(t.str, sizeof(t.str), stdin) == NULL)
            break;
        t.str[strcspn(t.str, "\n")] = '\0';
        if (check_point_and_empty(t.str) == 1)
            continue;
        t.tab = split_comma(t.str);
        if (error_checker(t.tab, t.gametab, t.n) == 1)
            continue;
        if (t.current_player == 1)
            t.c = q;
        else
            t.c = w;
        character(t);
        if (help(t) == 1)
            break;
        t.current_player = 3 - t.current_player;
        free(t.tab);
    }
}

void prototype(tic_t t, char q, char w)
{
    t.current_player = 1;
    t.gametab = game_tab(t.n);
    print_gametab(t.gametab);
    help_2(t, q, w);
    free_gametab(t.gametab);
}
