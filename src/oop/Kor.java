package oop;

public class Kor {
    private int sugar;

    

    
    public void setR(int sugar) {
        this.sugar = sugar;
    }
    public double getKerulet() {
        return 2 * Math.PI * sugar;
    }

    public double getTerulet() {
        return Math.PI * (sugar * sugar);
    }
}
