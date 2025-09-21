package Assigment2;

interface Jersey {
    void wear();
}

interface Shoes {
    void wear();
}

interface Ball {
    void kick();
}

class ProJersey implements Jersey {
    @Override
    public void wear() {
        System.out.println("Wearing professional team jersey ");
    }
}

class ProShoes implements Shoes {
    @Override
    public void wear() {
        System.out.println("Wearing professional football boots ");
    }
}

class ProBall implements Ball {
    @Override
    public void kick() {
        System.out.println("Kicking official match ball ");
    }
}

class CasualJersey implements Jersey {
    @Override
    public void wear() {
        System.out.println("Wearing casual training jersey ");
    }
}

class CasualShoes implements Shoes {
    @Override
    public void wear() {
        System.out.println("Wearing casual sneakers ");
    }
}

class CasualBall implements Ball {
    @Override
    public void kick() {
        System.out.println("Kicking street football ");
    }
}

interface FootballEquipmentFactory {
    Jersey createJersey();
    Shoes createShoes();
    Ball createBall();
}
class ProfessionalFactory implements FootballEquipmentFactory {
    @Override
    public Jersey createJersey() {
        return new ProJersey();
    }

    @Override
    public Shoes createShoes() {
        return new ProShoes();
    }

    @Override
    public Ball createBall() {
        return new ProBall();
    }
}

class CasualFactory implements FootballEquipmentFactory {
    @Override
    public Jersey createJersey() {
        return new CasualJersey();
    }

    @Override
    public Shoes createShoes() {
        return new CasualShoes();
    }

    @Override
    public Ball createBall() {
        return new CasualBall();
    }
}

