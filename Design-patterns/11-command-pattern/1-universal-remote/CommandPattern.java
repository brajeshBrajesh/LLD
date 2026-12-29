
class Remote {
    ICommand command;

    public void setCommand(ICommand command) {
        this.command = command;
    }

    public void pressButton() {
        if (command != null) {
            command.execute();
        }
    }
}

interface ICommand {
    void execute();
}

// Receiver
class TV {
    private boolean isOn = false;

    public void turnOn() {
        isOn = true;
        System.out.println("TV switched ON");
    }

    public void turnOff() {
        isOn = false;
        System.out.println("TV switched OFF");
    }
}

// Concrete Command
class TvOnCommand implements ICommand {
    private TV tv;

    public TvOnCommand(TV tv) {
        this.tv = tv;
    }

    public void execute() {
        tv.turnOn();
    }
}

class TvOffCommand implements ICommand {
    private TV tv;

    public TvOffCommand(TV tv) {
        this.tv = tv;
    }

    public void execute() {
        tv.turnOff();
    }
}

public class CommandPattern {
    public static void main(String[] args) {

        TV tv = new TV();
        Remote remote = new Remote();

        remote.setCommand(new TvOnCommand(tv));
        remote.pressButton();

        remote.setCommand(new TvOffCommand(tv));
        remote.pressButton();
    }
}
