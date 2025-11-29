public class NumberGenerator
{
     private int lowerBound;
     private int upperBound;
    //  private int randomNumber; // is it needed?

    //all this class does is return a random number
    public NumberGenerator()
    {
        lowerBound = 1;
        upperBound = 100;
        // randomNumber = (int)(Math.random() * (upperBound - lowerBound) + lowerBound);
        //why is it needed here?
    }

    public NumberGenerator(int lowerBound, int upperBound)
    {
        this.lowerBound = lowerBound;
        this.upperBound = upperBound;
        // randomNumber = (int)(Math.random() * (upperBound + 1 - lowerBound) + lowerBound);
    }

    public int getRandomNumber()// make newrandomnumber by using L and H bound
    {
        int number = 0;
        number = (int)(Math.random() * (upperBound + 1 - lowerBound) + lowerBound);
        return number;
    }

    // public int getRandomNumber()
    // {
    //     //you need to use Math.random;
    //     return randomNumber;
    // }

    public int getLowerBound()
    {
        return lowerBound;
    }

    public int getUpperBound()
    {
        return upperBound;
    }


    // public void setRandomNumber(int randomNumber)
    // {
    //     //why is not math.radom set in SET method?
    //     this.randomNumber = randomNumber;
        
    // }

    public void setLowerBound(int lowerBound)
    {
        this.lowerBound = lowerBound;
    }

    public void setUpperBound(int upperBound)
    {
        this.upperBound = upperBound;
    }

}
