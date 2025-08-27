package lab1;

public class Icecream {
	String icecreamType;
    String icecreamCompany;
    double icecreamPrice;

    Icecream() {
    }

    Icecream(String type, String company, double price) {
        icecreamType = type;
        icecreamCompany = company;
        icecreamPrice = price;
    }

    void setIcecreamInfo(String type, String company, double price) {
        icecreamType = type;
        icecreamCompany = company;
        icecreamPrice = price;
    }

   public String toString() {
        return "Type: " + icecreamType + "\nCompany: " + icecreamCompany + "\nPrice: " + icecreamPrice;
    }

    boolean equals(Icecream otherIcecream) {
        return this.icecreamPrice == otherIcecream.icecreamPrice;
    }

    int compareTo(Icecream otherIcecream) {
        if (this.icecreamPrice > otherIcecream.icecreamPrice) {
            return 1;
        } else if (this.icecreamPrice == otherIcecream.icecreamPrice) {
            return 0;
        } else {
            return -1;
        }
    
    }
    public static void main(String[] args) {
        Icecream icecream1 = new Icecream("Vanilla", "XYZ Creamery", 3.99);
        
        System.out.println("Ice Cream 1:\n" + icecream1.toString());

        Icecream icecream2 = new Icecream("Chocolate", "ABC Ice Cream", 2.99);

        System.out.println("\nIce Cream 2:\n" + icecream2.toString());

        System.out.println("Comparison result: " + icecream1.compareTo(icecream2));
    }
}


