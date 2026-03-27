import java.io.IOException;
import java.util.HashMap;
import java.util.Scanner;

public class GUI {
    public static void showVault(Encrypt tool, SaveBin saver) throws Exception {
        saver.readBin();
        HashMap<String,String> map = (HashMap<String, String>) saver.map;
        for(String platform :map.keySet()){
            System.out.printf("%-10s => ", platform);
            System.out.printf("%-20s", tool.decrypt(map.get(platform)));
            System.out.println();
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        while(true){
            System.out.println("Welcome to your password vault!");
            System.out.println("Enter your master key: ");
            String input = scanner.nextLine();
            Encrypt tool = new Encrypt(input);
            System.out.println("(v)ult | (n)ew | (q)uit");
            String choice = scanner.nextLine();
            SaveBin saver = new SaveBin();
            switch (choice){
                case "v" : {
                    showVault(tool,saver);
                    break;
                }
                case "n": {
                    System.out.println("Enter the platform: ");
                    String platform = scanner.nextLine();
                    System.out.println("Enter your password: ");
                    String password = scanner.nextLine();
                    String encrypted = tool.encrypt(password);

                    saver.saveInVault(platform,encrypted);
                    System.out.println("Password from " + platform + " saved with success!");
                }
                default:
                    return;
            }

        }
    }
}
