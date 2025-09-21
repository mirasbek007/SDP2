package Assigment2;

public class MainFactory {
    public static void main(String[] args) {
        SportFactory footballFactory = new FootballFactory();
        footballFactory.startGame();

        SportFactory basketballFactory = new BasketballFactory();
        basketballFactory.startGame();

        SportFactory tennisFactory = new TennisFactory();
        tennisFactory.startGame();
    }
}