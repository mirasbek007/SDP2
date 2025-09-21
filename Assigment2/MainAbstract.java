package Assigment2;

public class MainAbstract {
    private final Jersey jersey;
    private final Shoes shoes;
    private final Ball ball;

    public MainAbstract(FootballEquipmentFactory factory) {
        this.jersey = factory.createJersey();
        this.shoes = factory.createShoes();
        this.ball = factory.createBall();
    }

    public void prepareForGame() {
        jersey.wear();
        shoes.wear();
        ball.kick();
    }

    public static void main(String[] args) {
        FootballEquipmentFactory proFactory = new ProfessionalFactory();
        MainAbstract proGame = new MainAbstract(proFactory);
        proGame.prepareForGame();

        FootballEquipmentFactory casualFactory = new CasualFactory();
        MainAbstract casualGame = new MainAbstract(casualFactory);
        casualGame.prepareForGame();
    }
}

