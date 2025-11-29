public class Player
{
    //three fields neccesary

    private String name;
    private int guessNumber;
    private int score;

    //Name – the name of the player. 
    //Name = "unknown"
   // Guess – the last number guessed for the current round
    //Score – the cumulative game score  
    //add methods
    //get score, set score, set Guess, getGuess etc     


    public Player()
    {
        name = "unknown";
        guessNumber = 0;
        score = 0;
    }

    public Player(String name)
    {
        this.name = name;
        guessNumber = 0;
        score = 0;

    }

    public void addScore(int awardPoint)
    {
        score = score + awardPoint;
    }

    public String getName()
    {
        return name;
    }

    public int getGuessNumber()
    {
        return guessNumber;
    }

    public int getScore()
    {
        return score;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public void setGuessNumber(int guessNumber)
    {
        this.guessNumber = guessNumber;
    }

    public void setScore(int score)
    {
        this.score = score;
    }


}
