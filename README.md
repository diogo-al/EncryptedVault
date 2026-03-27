# 🛡️ SentinelVault - Java Password Manager

SentinelVault is a security-focused command-line tool designed to store and manage credentials locally using industry-standard encryption. This project was developed to explore the implementation of **Cryptography** and **Binary Data Persistence** in Java.

## 🛠️ Security Features

- **Encryption Algorithm**: AES (Advanced Encryption Standard) with a 256-bit key.
- **Cipher Mode**: CBC (Cipher Block Chaining) for enhanced security against pattern analysis.
- **Key Derivation**: Uses **SHA-256** hashing to transform user master keys into a fixed 256-bit format.
- **Initialization Vector (IV)**: A unique `SecureRandom` IV is generated for every encryption entry, ensuring that the same password never results in the same ciphertext twice.
- **Persistence**: Data is stored in a binary format using Java Object Serialization, preventing easy tampering or plain-text viewing.

## 🚀 How it Works

1. **Master Key**: The user provides a master key that is hashed via SHA-256.
2. **Encryption**: Passwords are encrypted using the derived key and a random 16-byte IV.
3. **Storage**: The IV and Ciphertext are Base64-encoded, paired with a platform name, and stored in a `HashMap`.
4. **Binary Save**: The entire Map is serialized into `EncryptedVault/passwords.dat`.



## 📂 Project Structure

- `GUI.java`: The command-line interface and user interaction logic.
- `Encrypt.java`: The core security engine (Encryption/Decryption logic).
- `SaveBin.java`: Handles binary file I/O and object persistence.

## 📈 Future Roadmap

- [ ] Implement **PBKDF2** for slower, more brute-force resistant key derivation.
- [ ] Add a **Strong Password Generator** utility.
- [ ] Create a Graphical User Interface (GUI) using JavaFX.
- [ ] Add a "Self-Destruct" feature after multiple failed master key attempts.
