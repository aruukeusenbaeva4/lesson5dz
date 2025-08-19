public class lesson5 {
    public static void main(String[] args) {
        Boss notBoss = new Boss();
        notBoss.setHealth(700);
        notBoss.setDamage(50);
        notBoss.setDefence("Physical");
        System.out.println("<-BOSS STATS->\n" +
                "Health: " + notBoss.getHealth() +
                "\nDamage: " + notBoss.getDamage() +
                "\nDefence: " + notBoss.getDefence());

        Hero[] heroes = createHeroes();
        System.out.println("\n<-HEROES STATS->");
        for (Hero h : heroes) {
            System.out.println( "Health: " + h.getHealth() +
                    ", Damage: " + h.getDamage() +
                    ", Attack Type: " + h.getPower());
        }
    }

    public static Hero[] createHeroes() {
        Hero warrior = new Hero(230, 20, "Physical");
        Hero archer = new Hero(250, 15);
        Hero wizard = new Hero(260, 10, "Magical");

        return new Hero[]{warrior, archer, wizard};
    }
}
