import java.awt.Desktop;
import java.io.File;

public class AeroPMS {
    public static void main(String[] args) {
        System.out.println("=====================================================");
        System.out.println("     AeroPMS - Airline Project Management System     ");
        System.out.println("=====================================================");
        System.out.println("[INFO] Initializing Core System Components...");
        System.out.println("[INFO] Loading Modules: Dashboard, Projects, Flights...");
        
        try {
            // Simulated loading time for effect
            Thread.sleep(1500);
            
            System.out.println("[SUCCESS] System Initialized.");
            System.out.println("[INFO] Launching AeroPMS Web Interface...");
            
            // Look for index.html in the current directory or the subfolder
            File htmlFile = new File("index.html");
            if (!htmlFile.exists()) {
                htmlFile = new File("AeroPMS_Final_Project/index.html");
            }
            if (!htmlFile.exists()) {
                // If run from inside bin or other folders
                htmlFile = new File("../AeroPMS_Final_Project/index.html");
            }
            
            if (htmlFile.exists() && Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(htmlFile.toURI());
                System.out.println("[SUCCESS] Dashboard launched in default browser!");
            } else {
                System.out.println("[ERROR] index.html not found or Desktop API not supported.");
                System.out.println("Please manually open 'index.html' in your browser.");
            }
            
        } catch (Exception e) {
            System.out.println("[ERROR] Failed to launch browser: " + e.getMessage());
            e.printStackTrace();
        }
        
        System.out.println("=====================================================");
        System.out.println(" The AeroPMS Interface is now running. Keep this ");
        System.out.println(" terminal open while using the application. ");
        System.out.println("=====================================================");
    }
}
