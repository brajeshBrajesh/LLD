
class Remote {
    
    public void pressButton(String device, String action) {
        
        if (device.equals("TV")) {
            if (action.equals("ON")) {
                System.out.println("TV is ON");
            } else if (action.equals("OFF")) {
                System.out.println("TV is OFF");
            }
        }
        
        else if (device.equals("AC")) {
            if (action.equals("ON")) {
                System.out.println("AC is ON");
            } else if (action.equals("OFF")) {
                System.out.println("AC is OFF");
            }
        }
        
        else if (device.equals("MusicSystem")) {
            if (action.equals("ON")) {
                System.out.println("Music System is ON");
            } else if (action.equals("OFF")) {
                System.out.println("Music System is OFF");
            }
        }
    }
}

public class WrongCommand {
    public static void main(String[] args) {
        
        Remote remote = new Remote();
        
        remote.pressButton("TV", "ON");
        remote.pressButton("AC", "OFF");
        remote.pressButton("MusicSystem", "ON");
    }
}
