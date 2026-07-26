#include <stdlib.h> /* you probably need this */
#include <stdio.h>  /* you definitely need this */
#include "queue.h"
#include "tpb.h"
#include <string.h>
#include <ctype.h>

/* add other headers from the CSTDLIB needed */

/* define my boolean type */

#define true 1
#define false 0
typedef int bool;

#define FRAME_NUMBER 10 /* you may need this */

/* Accepted Tokens */
typedef enum 
{
  TOKEN_LITERAL,      /* Number 0-9 */
  TOKEN_SPARE,        /* / symbol */
  TOKEN_STRIKE,       /* X/x symbol */
  TOKEN_GUTTER,       /* - symbol */
  TOKEN_FAULT        /* F/f symbol */
} Token;

/* Struct for the lexical tokenization */
typedef struct
{
  Token token;
  char character;
  int lookahead;
  int pos;
} Lex;

int validate_frame(LinkedList *frame, int *errPos);
int validate_last_frame(LinkedList *frame, int *errPos);

/* I implement a few functions to help you */

void free_scoreboard(LinkedList * scoreboard)
{
  Node * next;
  
  next = scoreboard->head;
  while (next != NULL)
  {
    free(next->data);
    next = next->next;
  }

  free_linked_list(scoreboard);
}

/* This function is not in the tpb.h, because it doesn't need to be externalised
Given a token of a roll, it return its value. prev_roll is the token of the
previous roll necessary to computer the spare
 */
int get_token_value(Lex* token, Lex * prev_roll)
{
  if (token != NULL)
  {
    switch (token->token)
    {
      case TOKEN_STRIKE:
        return 10;
      case TOKEN_SPARE:
        if (prev_roll != NULL)  
        {
            return 10 - get_token_value(prev_roll, NULL); 
        }
        else 
        {
            break;
        }
      case TOKEN_LITERAL:
        return token->character - '0';
      default: /* GUTTER / FAULT*/
        return 0;
    }
  }

  return -1; /* in case on an error */
}

/*
This function performs the tokenization
Also this one is not in the tpb.h as it's not needed to be seen outside

The purpose of this function is that, given a character, it makes the 
corresponding token. The struct Lex l is where the values are stored
because the function returns true in case of success, false otherwise.

*/

bool tokenization(char c, Lex *l)
{
    switch (c)
    {
      case 'x':
      case 'X':
        l->token = TOKEN_STRIKE;
        l->character = c;
        l->lookahead = 2;
        break;
      case 'f':
      case 'F':
        l->token = TOKEN_FAULT;
        l->character = c;
        l->lookahead = 0;
        break;
      case '-':
        l->token = TOKEN_GUTTER;
        l->character = c;
        l->lookahead = 0;
        break;
      case '/':
        l->token = TOKEN_SPARE;
        l->character = c;
        l->lookahead = 1; 
        break;
      default:
        if (isdigit(c) && (c != '0'))
        {
          l->token = TOKEN_LITERAL;
          l->character = c;
          l->lookahead = 0;
        }
        else 
        {
            return false;
        }
    }

    return true;
}

/* Helper function prototypes */

LinkedList * bowling_score_parser(const char *game_characters, int *err_position)
{
    Queue *lexAnalysisQueue;
    LinkedList *frame_list[FRAME_NUMBER];
    LinkedList *scoreboard;
    Lex l; 
    Lex *first;
    Lex *second;
    Lex *third;
    Lex *la;
    Lex *prev;
    Node *curr;
    Node *n;
    Node *temp;
    Node *countNode;
    Frame *f;
    int i;
    int j;
    int k;
    int frameNumber; 
    int framesParsed;
    int cumulative_score;
    int valid;
    int frame_score;
    int r;
    int actual_rolls_count;
    int count;
    int limit;
    int lex_error_pos;

    lexAnalysisQueue = initialise_queue();
    scoreboard = initialise_linked_list();
    frameNumber = 0; 
    framesParsed = 0;
    cumulative_score = 0;
    lex_error_pos = -1;
    
    for (i = 0; i < FRAME_NUMBER; i++) 
    {
        frame_list[i] = initialise_linked_list();
    }
    
    /* Lexer */
    for (i = 0; i < strlen(game_characters); i++) 
    {
      if (tokenization(game_characters[i], &l) == 0)
      {
        lex_error_pos = i;
        break;
      }
      else
      {
        l.pos = i;
        push_queue(lexAnalysisQueue, &l, sizeof(Lex));
      }
    }
    
    /* parser */
    while (peek_queue(lexAnalysisQueue) != NULL && frameNumber < FRAME_NUMBER)
    {
        first = (Lex*)pop_queue(lexAnalysisQueue);
        append_linked_list(frame_list[frameNumber], first);

        if (frameNumber < 9) 
        {
            if (first->token == TOKEN_STRIKE) 
            {
                curr = lexAnalysisQueue->head;
                for (k = 0; k < 2 && curr != NULL; k++) 
                {
                     la = malloc(sizeof(Lex));
                     if (la) 
                     {
                         memcpy(la, curr->data, sizeof(Lex));
                         append_linked_list(frame_list[frameNumber], la);
                     }
                     curr = curr->next;
                }
                framesParsed++;
                frameNumber++;
            } 
            else 
            {
                if (peek_queue(lexAnalysisQueue) != NULL) 
                {
                    second = (Lex*)pop_queue(lexAnalysisQueue);
                    append_linked_list(frame_list[frameNumber], second);
                    
                    if (second->token == TOKEN_SPARE) 
                    {
                        if (lexAnalysisQueue->head) 
                        {
                             la = malloc(sizeof(Lex));
                             if (la) 
                             {
                                 memcpy(la, lexAnalysisQueue->head->data, sizeof(Lex));
                                 append_linked_list(frame_list[frameNumber], la);
                             }
                        }
                    }
                } 
                
        
                framesParsed++;
                frameNumber++;
            }
        } 
        else 
        {
            if (peek_queue(lexAnalysisQueue) != NULL) 
            {
                second = (Lex*)pop_queue(lexAnalysisQueue);
                append_linked_list(frame_list[frameNumber], second);
                
                if (first->token == TOKEN_STRIKE || second->token == TOKEN_SPARE) 
                {
                    if (peek_queue(lexAnalysisQueue) != NULL) 
                    {
                        third = (Lex*)pop_queue(lexAnalysisQueue);
                        append_linked_list(frame_list[frameNumber], third);
                    }
                }
            }
            
            framesParsed++;
            frameNumber++;
        }
    } 

    /* reducer */
    for (i = 0; i < framesParsed; i++)
    {
        prev = NULL;
        frame_score = 0;
        count = 0;
        
        if (i == 9) 
        {
            valid = validate_last_frame(frame_list[i], err_position);
        }
        else 
        {
            valid = validate_frame(frame_list[i], err_position);
        }
        
        if (!valid) 
        {
            free_queue(lexAnalysisQueue);
            for (j = 0; j < FRAME_NUMBER; j++) 
            {
                n = frame_list[j]->head;
                while (n) 
                { 
                    free(n->data); 
                    n = n->next; 
                } 
                free_linked_list(frame_list[j]);
            }
            free_scoreboard(scoreboard);
            return NULL;
        }

        f = malloc(sizeof(Frame));
        if (!f) 
        {
            exit(EXIT_FAILURE);
        }

        curr = frame_list[i]->head;
        temp = frame_list[i]->head;
        
        if (i < 9) 
        {
            l = *(Lex*)temp->data;
            if (l.token == TOKEN_STRIKE) 
            {
                actual_rolls_count = 1;
            }
            else 
            {
                if (frame_list[i]->head->next == NULL)
                {
                    actual_rolls_count = 1;
                }
                else
                {
                    actual_rolls_count = 2;
                }
            }
        } 
        else 
        {
            actual_rolls_count = 0;
            countNode = frame_list[i]->head;
            while (countNode) 
            { 
                actual_rolls_count++; 
                countNode = countNode->next; 
            }
        }
        
        f->n_rolls = actual_rolls_count;
        temp = frame_list[i]->head;
        for (r = 0; r < 3; r++) 
        {
            f->rolls[r] = ' '; 
        }
        
        for (r = 0; r < actual_rolls_count && temp != NULL; r++) 
        {
            f->rolls[r] = ((Lex*)temp->data)->character;
            temp = temp->next;
        }

        limit = 3; 
        
        while (curr != NULL && count < limit) 
        {
             frame_score += get_token_value((Lex*)curr->data, prev);
             
             prev = (Lex*)curr->data;
             curr = curr->next;
             count++;
        }
        
        cumulative_score += frame_score;
        f->score = cumulative_score;
        append_linked_list(scoreboard, f);
    }
    
    if (lex_error_pos != -1) 
    {
        *err_position = lex_error_pos;
        
        free_queue(lexAnalysisQueue);
        for (i = 0; i < FRAME_NUMBER; i++) 
        {
            n = frame_list[i]->head;
            while (n) 
            { 
                free(n->data); 
                n = n->next; 
            }
            free_linked_list(frame_list[i]);
        }
        free_scoreboard(scoreboard);
        return NULL;
    }

    /* Garbage collection */
    free_queue(lexAnalysisQueue);
    for (i = 0; i < FRAME_NUMBER; i++)
    {
       n = frame_list[i]->head;
       while (n) 
       {
           free(n->data);
           n = n->next;
       }
       free_linked_list(frame_list[i]);
    }

    return scoreboard;
}


int validate_frame(LinkedList *frame, int *errPos)
{
    Lex *first;
    Lex *second;

    if (!frame || !frame->head) 
    {
        return 1; 
    }
    
    first = (Lex *)frame->head->data;
    
    if (first->token == TOKEN_SPARE || first->token == TOKEN_FAULT) 
    {
        if (first->token == TOKEN_SPARE) 
        {
            *errPos = first->pos;
            return 0;
        }
    }
    
    if (first->token == TOKEN_STRIKE) 
    {
        return 1; 
    }
    
    if (!frame->head->next) 
    {
        return 1; 
    }
    
    {
        second = (Lex *)frame->head->next->data;
        if (second->token == TOKEN_STRIKE) 
        {
            *errPos = second->pos;
            return 0;
        }
    }
    
    return 1;
}

int validate_last_frame(LinkedList *frame, int *errPos)
{
    Lex *first;
    Lex *second;
    Lex *third;

    if (!frame || !frame->head) 
    {
        return 1;
    }

    first = (Lex *)frame->head->data;
    
    if (first->token == TOKEN_SPARE) 
    {
        *errPos = first->pos;
        return 0;
    }
    
    if (!frame->head->next) 
    {
        return 1;
    }
    
    second = (Lex *)frame->head->next->data;
    
    if (first->token != TOKEN_STRIKE) 
    {
        if (second->token == TOKEN_STRIKE) 
        {
                *errPos = second->pos;
                return 0;
        }

        if (second->token == TOKEN_SPARE) 
        {
                return 1;
        }

        if (second->token != TOKEN_SPARE) 
        {
                if (frame->head->next->next) 
                {
                    third = (Lex*)frame->head->next->next->data;
                    *errPos = third->pos;
                    return 0;
                }
        }
    } 
    else 
    {
        if (second->token == TOKEN_SPARE) 
        {
                *errPos = second->pos;
                return 0;
        }
        if (second->token == TOKEN_STRIKE)
        {
            if (frame->head->next->next)
            {
                 third = (Lex*)frame->head->next->next->data;
                 if (third->token == TOKEN_SPARE)
                 {
                     *errPos = third->pos;
                     return 0;
                 }
            }
        }
    }
    
    return 1;
}

void print_scoreboard(LinkedList *scoreboard)
{
#ifndef SCOREBOARD
    Node *curr;
    Frame *f;
    int i;
    
    curr = scoreboard->head;
    while (curr) 
    {
        f = (Frame*)curr->data;
        for (i = 0; i < f-> n_rolls; i++) 
        {
            printf("%c", f->rolls[i]);
        }
        curr = curr->next;
    }
    printf(": ");
    
    curr = scoreboard->head;
    while (curr) 
    {
        f = (Frame*)curr->data;
        printf("%d", f->score);
        if (curr->next) 
        {
            printf(" ");
        }
        curr = curr->next;
    }
    printf("\n");

#else
    int i;
    Node *curr;
    int frameIdx;
    Frame *f;

    frameIdx = 0;

    printf("+");
    for (i = 0; i < 41; i++) 
    {
        printf("-");
    }
    printf("+\n"); 
    
    printf("|");
    curr = scoreboard->head;
    frameIdx = 0;
    while (curr) 
    {
        f = (Frame*)curr->data;
        if (frameIdx < 9) 
        {
            if (f->n_rolls == 1) 
            {
                printf("%c  |", f->rolls[0]);
            } 
            else 
            {
                printf("%c %c|", f->rolls[0], f->rolls[1]);
            }
        } 
        else 
        {
            printf("%c", f->rolls[0]);
            if (f->n_rolls > 1) 
            {
                printf(" %c", f->rolls[1]);
            }
            else 
            {
                printf("  ");
            }
            if (f->n_rolls > 2) 
            {
                printf(" %c|", f->rolls[2]);
            }
            else 
            {
                printf("  |");
            }
        }
        curr = curr->next;
        frameIdx++;
    }
    for (; frameIdx < 10; frameIdx++) 
    {
         if (frameIdx < 9) 
         {
             printf("   |");
         }
         else 
         {
             printf("     |");
         }
    }
    printf("\n");

    printf("|");
    curr = scoreboard->head;
    frameIdx = 0;
    while (curr) 
    {
        f = (Frame*)curr->data;
        if (frameIdx < 9) 
        {
            printf("%3d|", f->score);
        }
        else 
        {
            printf("%5d|", f->score);
        }
        
        curr = curr->next;
        frameIdx++;
    }

    for (; frameIdx < 10; frameIdx++) 
    {
         if (frameIdx < 9) 
         {
             printf("   |");
         }
         else 
         {
             printf("     |");
         }
    }
    printf("\n");

    printf("+"); 
    for (i = 0; i < 41; i++) 
    {
        printf("-");
    }
    printf("+\n"); 

#endif
}