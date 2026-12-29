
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
    public boolean getCurrentState(){
        return isOn;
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

class TnUndoCommand implements ICommand{
    private TV tv;
    public TnUndoCommand(TV tv){
        this.tv = tv;
    }
    public void execute(){
        if(tv.getCurrentState()){
            tv.turnOff();
        }
        else{
            tv.turnOn();
        }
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

        remote.setCommand(new TnUndoCommand(tv));
        remote.pressButton();
        remote.pressButton();
    }

}
