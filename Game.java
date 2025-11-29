import java.util.Scanner;

public class Game
{
    //variable = Player?//
    private Player player1;
    private Player player2;
    private int hiddenNumber;
    private int upperGuessBoundary;
    private int lowerGuessBoundary;

    // private int hiddenNumber;
    // private int guessboundary(one for upper guess, one for lower guess) (if hidden number 70, we guess 50, 50 > 1 and 50 <70, set lower guess to 50 do similar max)
    //make upper and lower guess boundaries fields, write set and get method for both the upper and lower guess boundary field

    public Game()
    {
        player1 = new Player();
        player2 = new Player();
        hiddenNumber = 50;
        upperGuessBoundary = 100;
        lowerGuessBoundary = 1;
    }

    public Player getPlayer1()
    {
        return player1;
    }

    public Player getPlayer2()
    {
        return player2;
    }

    public int getHiddenNumber()
    {
        return hiddenNumber;
    }

    public void setPlayer1(Player player1)
    {
        this.player1 = player1;
    }

    public void getPlayer2(Player player2)
    {
        this.player2 = player2;
    }

    public void getHiddenNumber(int hiddenNumber)
    {
        this.hiddenNumber = hiddenNumber;
    }

    //
    //@param what is the param for and what is its type (int)
    //@param
    //@param
    //@return true if string is between minLength and maxLength
    public boolean checkNameLength(String name, int minLength, int maxLength)
    {
        if(name.length() >= minLength && name.length() <= maxLength)
        {
            return true;
        }
        return false;
    }


    
    public void inputPlayerGuess()
    {
        Scanner scanner = new Scanner(System.in);
        boolean validInput = false;

        do
        {
            System.out.println("Enter number");

            if(scanner.hasNextInt())
            {
                int guess = scanner.nextInt();

                if (checkPlayerGuessValid(guess))
                {
                    player1.setGuessNumber(guess);

                    validInput = true;
                }
            }
            else
            {
                System.out.println("Your input is not integer, try again");
                scanner.nextLine();
            }

        } while(!validInput);

    }

    //check exit determines whether a player wants to exit/abandon the round
    //@param player accepts current players turn as an int
    //@returs boolean true if player wants to exit

    public boolean checkExit(int playerTurn)
    {
        if(playerTurn == 1)//////////////////////////////////////////////////////////////////////
        {
            if (player1.getGuessNumber() == 999)
            {
                System.out.println("You chose to abandon the round");
                return true;
            }
        }
            
        else ////////////////////////////////////////////////////////////////////////////////////
        {
            NumberGenerator randmomExit = new NumberGenerator(1,20);
            if(randmomExit.getRandomNumber() == 10)
            {
                System.out.println("Computer chose to abandon the round");
                return true;
            }
        }
            
        return false;
    }

////////////////////////////////////////////////////////////////////////////////////
    public void closerGuessNumber()
    {
        int player1Difference = Math.abs(hiddenNumber - player1.getGuessNumber());
        int player2Difference = Math.abs(hiddenNumber - player2.getGuessNumber());

        if (player1Difference < player2Difference)
        {
            System.out.println("Player1 had a closer guess");
            player1.addScore(1);
        }

        else if(player2Difference < player1Difference)
        {
            System.out.println("Player2 had a closer guess");
            player2.addScore(1);
        }

        else
        {
            System.out.println("Noone got any points");
        }
    }


    // players name promtps user for their name until they eneter a valid name
    public void inputPlayersName()
    {
        Scanner scanner = new Scanner(System.in);
        boolean validName = false;

        do
        {
            System.out.println("Enter name");
            String nameInput = scanner.nextLine();
            

            String playerName = nameInput.trim();

            if (checkNameLength(playerName, 1, 8))
            {
                player1.setName(playerName);
                validName = true;
            }
            else
            {
                System.out.println("Try again");
            }
        } while(!validName);
    }

    //function 
    public boolean checkPlayerGuessValid(int tempGuess)
    {

        if(tempGuess != 999 && tempGuess > 100 || tempGuess <= 0)
        {
            System.out.println("number out of bounds");
            return false;
        }
        else if(tempGuess != 999 && tempGuess > upperGuessBoundary || tempGuess < lowerGuessBoundary)
        {
            System.out.println("warning guess should be between upper boundary: " + upperGuessBoundary + " and the lower boundary: " + lowerGuessBoundary + ", but guess accepted");
            return true;
        }
        else
        {
            return true;
        }

    }

    public boolean checkCorrectGuessNumber(int temptGuess)
    {
        if (temptGuess == hiddenNumber)
        {
            System.out.println("This guess number is correct");
            return true;
        }

        else if (temptGuess > hiddenNumber)
        {
            System.out.println("This guess number is higher than hidden number.");
            return false;
        }

        else
        {
            System.out.println("This guess number is lower than hidden number.");
            return false;
        }


    }


    public int correctGuessScore(int attempsNumber)
    {
        int tempScore = 0;

        switch(attempsNumber)
        {
            case 1:
                tempScore = 18;
                break;

            case 2:
                tempScore = 12;
                break;

            case 3:
                tempScore = 8;
                break;
            
            case 4:
                tempScore = 5;
                break;

            case 5:
                tempScore = 3;
                break;

            case 6:
                tempScore = 2;
                break;
            
            default:
                break;
        }

        return tempScore;
    }

    public int getUpperGuessBoundary()
    {
        return upperGuessBoundary;
    }

    public int getLowerGuessBoundary()
    {
        return lowerGuessBoundary;
    }

    public void setUpperGuessBoundary(int upperGuessBoundary)
    {
        this.upperGuessBoundary = upperGuessBoundary;
    }

    public void setLowerGuessBoundary(int lowerGuessBoundary)
    {
        this.lowerGuessBoundary = lowerGuessBoundary;
    }


    public void playRound()
    {

        lowerGuessBoundary = 1;
        upperGuessBoundary = 100;
        boolean guessCorrectly = false;
        boolean roundExit = false;

        NumberGenerator ramdomNewPlyaer = new NumberGenerator(1,2); // making another new numberGenerator (1,2)
        NumberGenerator randomNewGenerator = new NumberGenerator(1,100); //making new numberGenerator(1,100)

        hiddenNumber = randomNewGenerator.getRandomNumber(); //call getRandomNumber from the inside the class from NumbeGenerator, and returns number(1,100)
        System.out.println(hiddenNumber);

        int playerTurn = ramdomNewPlyaer.getRandomNumber(); // call function for player to get randomNumber(1,2), who will start at first

        for (int attempsNumber = 1; attempsNumber < 7; attempsNumber++)
        {

            if(playerTurn == 1)
            {
                inputPlayerGuess(); //save input as player guess

                if(!checkExit(playerTurn))
                {
                    if(checkCorrectGuessNumber(player1.getGuessNumber()))
                    {
                        int tempScore = correctGuessScore(attempsNumber);
                        player1.addScore(tempScore);
                        guessCorrectly = true;
                        
                        break;
                    }
                    else
                    {
                        updateGuessBoundary(player1.getGuessNumber());
                        playerTurn = 2;
                        continue;
                    }
                }
                else
                {
                    int tempScore = correctGuessScore(attempsNumber);
                    player2.addScore(tempScore);
                    roundExit = true;

                    break;
                }
            }
            else
            {
                NumberGenerator computerGuess = new NumberGenerator(lowerGuessBoundary, upperGuessBoundary);

                int tempComputerGuess = computerGuess.getRandomNumber();
                player2.setGuessNumber(tempComputerGuess);
                
                if(!checkExit(playerTurn))
                {
                    System.out.println("computer guess is:" + player2.getGuessNumber());

                    if(checkCorrectGuessNumber(player2.getGuessNumber()))
                    {
                        int tempScore = correctGuessScore(attempsNumber);
                        player2.addScore(tempScore);
                        guessCorrectly = true;

                        break;
                    }
                    else
                    {
                        updateGuessBoundary(player2.getGuessNumber());
                        playerTurn = 1;
                        continue;
                    }
                }
                else
                {
                    int tempScore = correctGuessScore(attempsNumber);
                    player1.addScore(tempScore);
                    roundExit = true;

                    break;
                }
                
            }
        }

        if (!guessCorrectly && !roundExit)
        {
            closerGuessNumber(); //no ones guessed right
        }

       
        
    }


    public void updateGuessBoundary(int playerGuess)
    {
        if(playerGuess > hiddenNumber && playerGuess < upperGuessBoundary)
        {
            upperGuessBoundary = playerGuess -1;
        }

        else if (playerGuess < hiddenNumber && playerGuess > lowerGuessBoundary)
        {
            lowerGuessBoundary = playerGuess +1;
        }
    }


///////////////////////////////////////////////////////////////
    public void StartGame() //returns nothimg, accepts nothin
    {
        inputPlayersName();

        for(int i = 0; i < 4; i++)
        {
            playRound();
        }

        showWinner();
    }



    public void showWinner()
    {
        //player with highest score wins, print this.
        if(player1.getScore() > player2.getScore())
        {
            System.out.println("player1 won");
            
        }
        else
        {
            System.out.println("player2 won");
        }
    }








    // public int getRandomNumber()
    // {
    //     make NumberGenerator
    //     return NumberGenerator.getRandomNumber()
    // }

    // public void setRandomNumber()
    // {
    //     make NumberGenerator
    //     NumberGenerator.getRandomNumber()
    // }


    public static void main(String[] args)
    {
        Game objGame = new Game();
        objGame.StartGame();
        
        // System.out.println(objGame.getPlayer1().getScore());
        // System.out.println(objGame.getPlayer2().getScore());
        // objGame.playRound();
        // System.out.println(objGame.getPlayer1().getScore());
        // System.out.println(objGame.getPlayer2().getScore());

    }







    // 1) Display welcome message
    // 2) request name of player1 (scanner)
    // 3) check name has no more than 8 characters (1-8) do{Get name, check name, if name is ok, set validName true} while(!validName)
    // 4) generate a random number to guess i.e. numberGenerator getRandomNumber() between 1-100 (hiddenNumber)
    // 5) generate random players turn numberGenerator getRandomNumber() between 1 and 2 (if players turn = 1)
    // 6) depending on if computers turn (=2) or players turn (=1), get their guess
    // 6.2) If players to turn to guess, get their input (scanner)
    //      check to make sure number entered is numeric (not words) 
    //      check if guess is between 1-100, if its not, they get to enter another one (do while)
    //      if number between 1-100 BUT isnt between the lowest or highest, give warning but accept input (a field or variable to keep track of that highest and lowest guesses)
    //      if they enter 999, give up round
    //      tempGuess = scanner.nextInt
    //      if number meets all conditions (player1.setGuess(tempGuess))

    //      If its computers turn
    //      generate a random number for computer to give up between between 1 and 20, if number = 20, computer gives
    //      if they dont give up, we generate a random guess for computer between the lowest guess and highest.

    // 7) check if either player has given up if they have, give points to the other player
    // 8) check if players guess is correct, if it is, award points the the player who guessed correct (change the field score in players class)
    // 9) if each player has had 3 guesses, and no one guessed correct, give 1 point/score to the player who guessed the closest
    // 10) we want to play four rounds, at the end of four rounds, find out who won the game and display to screen (highest score).

    // Methods we might need
    // 1) input player name method 
    // 2) check string length method (is it between 1-8 chars true or false)
    // 3) generate a random number method (Number generator class) (random generator can be used to generate hidden number, which players turn it is, computers give up round, computers guess)
    // 4) input human players guess method
    // 5) check human guess a number method (true or false)
    // 6) check number is in range method (can use to check if its between 1 - 100, between lower guess and highest guess)
    // 7) get random computer exit method (if NumberGenerator.getRandomNumber(1,20) == 20 return true)
    // 8) we need a method to get computers guess method
    // 9) check guess is correct method (can be done with same method as 6, dont need new one)
    // 12) give score to player based on how many guesses have occured
    // 10) determine which player had the closest guess and give 1 point.
    // 11) determine which player has the highest score at end of round.
    // 13) reset game method i.e after each round reset lowest guess and highest and some other fields










    // public static void main{String[] args};
    // {
    //     System.out.println("Welcome");
    //     System.out.println("Enter your name");
    //     System.out.println("Enter your guessing number");
    //     System.out.println("Welcome");
    // }





}
