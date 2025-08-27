package lab1;

public class lab5 {
	
	private String name;
    private String companyName;

    public lab5 (String name, String companyName) {
        this.name = name;
        this.companyName = companyName;
    }

    public String getCompanyName() {
        return companyName;
    }
}

public class Main {
    public static void main(String[] args) {
        lab5[] icecreams = new lab5[5];

        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < icecreams.length; i++) {
            System.out.print("Enter icecream name: ");
            String icecreamName = scanner.nextLine();
            System.out.print("Enter company name: ");
            String companyName = scanner.nextLine();
            icecreams[i] = new lab5(icecreamName, companyName);
        }

        System.out.print("Enter company name to search: ");
        String searchCompanyName = scanner.nextLine();
        searchByCompany(icecreams, searchCompanyName);
    }

    public static void searchByCompany(lab5[] icecreams, String companyName) {
        System.out.println("Icecreams manufactured by " + companyName + ":");

        for (lab5 icecream : icecreams) {
            if (icecream.getCompanyName().equalsIgnoreCase(companyName)) {
                System.out.println("Icecream Name: " + icecream.getName());
            }
        }
    }
}
