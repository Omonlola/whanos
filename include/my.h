/*
** EPITECH PROJECT, 2023
** my.h
** File description:
** stmpr
*/
#ifndef MY_H
    #define MY_H
    #include <stdio.h>
    #include <stdlib.h>
    #include <string.h>
    #include <unistd.h>
typedef struct tic {
    char str[100];
    char **tab;
    char **gametab;
    char c;
    int current_player;
    int n;
} tic_t;

void prompt_loop(char **av, tic_t t);
char **split_comma(char *str);
char *start_end(char *str, int s);
char *end_start(char *str, int s);
char **game_tab(int s);
void print_gametab(char **gtab);
void free_gametab(char **gtab);
char **place_mark(char **gametab, char **pos, char p);
int check_victory(char **gametab, int size, char p);
int string_error(char *str);
int is_integer(char *str);
void prototype(tic_t t, char q, char w);
int one(char **av, int ac);
int error_checker(char **tab, char **gametab, int size);
int check_point_and_empty(char *str);
void free_struct(tic_t t);
#endif /*MY_H*/
