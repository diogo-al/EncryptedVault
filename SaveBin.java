import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class SaveBin {
    Map<String,String> map = new HashMap<>();

    public void readBin() throws IOException, ClassNotFoundException {
        File file = new File("src/EncryptedVault/passwords.dat");
        if (!file.exists()) {
            map = new HashMap<>();
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("src/EncryptedVault/passwords.dat"))) {
            map = (Map<String, String>) ois.readObject();
        }
    }

    public void saveInVault(String platform, String encryptedDataWithIV) throws IOException, ClassNotFoundException {
        readBin();

        map.put(platform,encryptedDataWithIV);
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("src/EncryptedVault/passwords.dat"))) {
            oos.writeObject(map);
        }
    }
}
