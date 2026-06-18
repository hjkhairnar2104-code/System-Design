package BehaviouralDesignPattern;
//Command interface
interface Command{
    void execute();
    void undo();
}
//Receiver
class Ac{
    public void turnOn(){
        System.out.println("AC On");
    }
    public void turnOff(){
        System.out.println("AC Off");
    }
}

class AcOnCommand implements Command{
    private Ac ac;

    public AcOnCommand(Ac ac) {
        this.ac = ac;
    }

    @Override
    public void execute() {
        ac.turnOn();
    }

    @Override
    public void undo() {
        ac.turnOff();
    }
}

class AcOffCommand implements Command{
    private Ac ac;

    public AcOffCommand(Ac ac) {
        this.ac = ac;
    }

    @Override
    public void execute() {
        ac.turnOff();
    }

    @Override
    public void undo() {
        ac.turnOn();
    }
}
//Invoker
class RemoteControl{
    private Command command;
    private Command lastCommand;
    public void setCommand(Command command){
        this.command=command;
    }
    public void pressButton(){
        command.execute();
        lastCommand=command;
    }
    public void pressUndo(){
        if (lastCommand!=null){
            lastCommand.undo();
        }
    }
}




public class CommandPattern {
    public static void main(String[] args){
        Ac ac=new Ac();
        Command onCommand=new AcOnCommand(ac);
        Command offComand=new AcOffCommand(ac);
        RemoteControl remoteControl=new RemoteControl();
        remoteControl.setCommand(onCommand);
        remoteControl.pressButton();
    }
}
