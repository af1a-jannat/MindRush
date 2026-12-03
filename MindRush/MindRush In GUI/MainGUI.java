public class MainGUI {
    public static void main(String[] args) {
        FileHandler fileHandler = new FileHandler("players.txt");
        PlayerManager playerManager = new PlayerManager(fileHandler);

        MainWindow window = new MainWindow(playerManager);
        window.setVisible(true);
    }
}