public class Main {
    public static void main(String[] args) {

        Cow[] cows = {new Cow(303, 4, "male", "muu" ),

                new Cow(300, 3, "female", "rose"),
                new Cow(301, 2, "female", "mary"),
                new Cow(306, 5, "male", "buul"),
                new Cow(320, 8, "female", "amy")


        };
        System.out.println();

        Horse[] horses = {new Horse(200, 4, "male", "spirit", "yellow" ),

                new Horse(180, 3, "male", "jyl", "yellow")};
        System.out.println();


        Sheep[] sheeps = {new Sheep(170, 4, "female", "liza"),
                new Sheep(160, 5, "male", "sho"),
                new Sheep(180, 6, "male", "bred")};

        System.out.println();
        Farm farm1 = new Farm("2 kocho", cows, horses, sheeps, "Samat");
        System.out.println(farm1);


        Cow[] cows2 = {new Cow(200, 10, "male", "borya")};
        Horse[] horses2 = {new Horse(100, 4, "male", "aygyr", "orange")};
        Sheep[] sheep2 = {new Sheep(105, 3, "male", "shon")};
        System.out.println();
        Farm farm2 = new Farm("4 ulica", cows2, horses2, sheep2, "Erkin");
        System.out.println(farm2);
    }
}
