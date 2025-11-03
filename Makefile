##
## EPITECH PROJECT, 2023
## Makefile
## File description:
## makefile
##

SRC =	src/divers.c	\
	src/error.c	\
	src/check_victory.c	\
	src/game_setting.c	\
	src/main.c	\
	src/prompt_loop.c \

OBJ = $(SRC:.c=.o)

NAME = tictactoe

CC = gcc

all: $(NAME)

$(NAME): $(OBJ)
	$(CC) -o $(NAME) $(OBJ) -g3

clean:
	rm -f src/*.o
	rm -f src/*~
	rm -f a.out
	rm -f src/vgcore*
	rm -f coding-style-reports.log

fclean: clean
	rm -f $(NAME)

re: fclean all

.PHONY : all clean fclean re
