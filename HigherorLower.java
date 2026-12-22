/*
AUTHOR Angus Taylor
Date 14/12/2026
A program that allows a user to play a higher or lower card game.
*/

import java.util.Scanner;
import java.util.Random;

class Card
{
    int value;
    int drawn;
}

class HigherorLower
{
    public static void main(String[] a)
    {
        final int NUMBER_OF_CARD_TYPES = 10;
        int target = getTarget("Target score?");
        Card[] deck = createDeck(NUMBER_OF_CARD_TYPES);
        int draw = drawCard(deck, NUMBER_OF_CARD_TYPES, 0);
        int previous;
        int score = 0;
        String choice;
        boolean keep_going = true;
        

        while (score < target && keep_going)
        {
            System.out.println("I drew a " + draw);
            choice = getChoice("Round " + score + ": Higher or lower? (h/l)");
            
            previous = draw;
            draw = drawCard(deck, NUMBER_OF_CARD_TYPES, previous);

            keep_going = checkChoice(choice, draw, previous);
            
            if (keep_going)
            {
                score += 1;
            }
            else
            {
                System.out.println("I drew a " + draw);
            }
        }

        if (score == target)
        {
            System.out.println("You win!");
        }
        else
        {
            System.out.println("Nice try, you scored " + score + ".");
        }
        return;
    }

    
    // input a non empty string
    // 
    public static String inputString(String message)
    {
        Scanner s = new Scanner(System.in);
        System.out.println(message);
        return s.nextLine();
    } // END inputString


    // get user choice of higher(h) or lower(l)
    // 
    public static String getChoice(String message)
    {
        String choice = inputString(message);

        while (!(choice.equals("h") || choice.equals("l")))
        {
            System.out.println("Enter h for higher or l for lower.");
            choice = inputString(message);
        }

        return choice;
    } // END getChoice


    // input an integer > 0 & < <=40
    // 
    public static int getTarget(String message)
    {
        int num = Integer.parseInt(inputString(message));

        while (num <= 0 || num > 40)
        {
            System.out.println("Target must be between 1 and 40.");
            num = Integer.parseInt(inputString(message));
        }
        return num;
    } // END inputInt


    // create a deck of cards
    // 
    public static Card[] createDeck(int NUMBER_OF_CARD_TYPES)
    {
        Card[] deck = new Card[NUMBER_OF_CARD_TYPES];

        for (int i = 0; i < NUMBER_OF_CARD_TYPES; i++)
        {
            deck[i] = createCard(i);
        }

        return deck;
    } // END createDeck


    // return a random int between 1 and bound
    // 
    public static int randomInt(int bound)
    {
        Random r = new Random();
        return r.nextInt(bound) + 1;
    } // END randomInt


    // check user's choice, return true if correct, false if not
    // 
    public static boolean checkChoice(String choice, int draw, int previous)
    {
        if (((draw > previous) && choice.equals("h")) || ((draw < previous) && choice.equals("l")))
        {
            return true;
        }
        else if (draw == previous)
        {
            return true;
        }
        else
        {
            return false;
        }
    } // END checkChoice

    // ---------------------------------------------------
    // Card ADT
    // * createCard
    // * drawCard
    //  --------------------------------------------------


    // create a specific card and initialize it's times drawn.
    // 
    public static Card createCard(int value)
    {
        Card card = new Card();
        card.value = value;
        card.drawn = 0;
        return card;
    } // END create Card


    // draw a card still left in pile
    // 
    public static int drawCard(Card[] deck, int NUMBER_OF_CARD_TYPES, int previous)
    {
        int num = randomInt(NUMBER_OF_CARD_TYPES);
        boolean valid = false;

        while (!valid)
        {
            if (deck[num - 1].drawn < 4 && num != previous)
            {
                deck[num - 1].drawn += 1;
                valid = true;
            }
            else
            {
                num = randomInt(NUMBER_OF_CARD_TYPES);
            }
        }

        return num;
    } // END drawCard

} // END class HigherorLower