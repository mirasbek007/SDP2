package Assigment2;

interface Sport {
    void play();
}

class Football implements Sport {
    @Override
    public void play() {
        System.out.println("Playing Football ");
    }
}

class Basketball implements Sport {
    @Override
    public void play() {
        System.out.println("Playing Basketball ");
    }
}

class Tennis implements Sport {
    @Override
    public void play() {
        System.out.println("Playing Tennis ");
    }
}

abstract class SportFactory {
    public abstract Sport createSport();

    public void startGame() {
        Sport sport = createSport();
        sport.play();
    }
}

class FootballFactory extends SportFactory {
    @Override
    public Sport createSport() {
        return new Football();
    }
}

class BasketballFactory extends SportFactory {
    @Override
    public Sport createSport() {
        return new Basketball();
    }
}

class TennisFactory extends SportFactory {
    @Override
    public Sport createSport() {
        return new Tennis();
    }
}

