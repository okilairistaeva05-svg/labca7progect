import java.util.ArrayList;
import java.util.List;

interface ICommand {
    void execute();
    void undo();
}

class Light {
    public void on() { System.out.println("Свет включен."); }
    public void off() { System.out.println("Свет выключен."); }
}

class LightOnCommand implements ICommand {
    private Light light;
    public LightOnCommand(Light light) { this.light = light; }
    public void execute() { light.on(); }
    public void undo() { light.off(); }
}

class LightOffCommand implements ICommand {
    private Light light;
    public LightOffCommand(Light light) { this.light = light; }
    public void execute() { light.off(); }
    public void undo() { light.on(); }
}

class Television {
    public void on() { System.out.println("Телевизор включен."); }
    public void off() { System.out.println("Телевизор выключен."); }
}

class TelevisionOnCommand implements ICommand {
    private Television tv;
    public TelevisionOnCommand(Television tv) { this.tv = tv; }
    public void execute() { tv.on(); }
    public void undo() { tv.off(); }
}

class TelevisionOffCommand implements ICommand {
    private Television tv;
    public TelevisionOffCommand(Television tv) { this.tv = tv; }
    public void execute() { tv.off(); }
    public void undo() { tv.on(); }
}

class RemoteControl {
    private ICommand onCommand;
    private ICommand offCommand;
    public void setCommands(ICommand onCommand, ICommand offCommand) {
        this.onCommand = onCommand;
        this.offCommand = offCommand;
    }
    public void pressOnButton() {
        if(onCommand != null) onCommand.execute();
        else System.out.println("Команда включения не назначена.");
    }
    public void pressOffButton() {
        if(offCommand != null) offCommand.execute();
        else System.out.println("Команда выключения не назначена.");
    }
    public void pressUndoButton() {
        if(onCommand != null) onCommand.undo();
        else System.out.println("Команда отмены не назначена.");
    }
}

abstract class Beverage {
    public final void prepareRecipe() {
        boilWater();
        brew();
        pourInCup();
        addCondiments();
    }
    private void boilWater() { System.out.println("Кипячение воды..."); }
    private void pourInCup() { System.out.println("Наливание в чашку..."); }
    protected abstract void brew();
    protected abstract void addCondiments();
}

class Tea extends Beverage {
    protected void brew() { System.out.println("Заваривание чая..."); }
    protected void addCondiments() { System.out.println("Добавление лимона..."); }
}

class Coffee extends Beverage {
    protected void brew() { System.out.println("Заваривание кофе..."); }
    protected void addCondiments() { System.out.println("Добавление сахара и молока..."); }
}

interface IMediator {
    void sendMessage(String message, Colleague colleague);
    void registerColleague(Colleague colleague);
}

abstract class Colleague {
    protected IMediator mediator;
    public Colleague(IMediator mediator) { this.mediator = mediator; }
    public abstract void receiveMessage(String message);
}

class ChatMediator implements IMediator {
    private List<Colleague> colleagues = new ArrayList<>();
    public void registerColleague(Colleague colleague) { colleagues.add(colleague); }
    public void sendMessage(String message, Colleague sender) {
        for (Colleague colleague : colleagues) {
            if (colleague != sender) {
                colleague.receiveMessage(message);
            }
        }
    }
}

class User extends Colleague {
    private String name;
    public User(IMediator mediator, String name) {
        super(mediator);
        this.name = name;
    }
    public void send(String message) {
        System.out.println(name + " отправляет сообщение: " + message);
        mediator.sendMessage(message, this);
    }
    public void receiveMessage(String message) {
        System.out.println(name + " получил сообщение: " + message);
    }
}

public class Main {
    public static void main(String[] args) {
        Light livingRoomLight = new Light();
        Television tv = new Television();

        ICommand lightOn = new LightOnCommand(livingRoomLight);
        ICommand lightOff = new LightOffCommand(livingRoomLight);

        ICommand tvOn = new TelevisionOnCommand(tv);
        ICommand tvOff = new TelevisionOffCommand(tv);

        RemoteControl remote = new RemoteControl();

        System.out.println("Управление светом:");
        remote.setCommands(lightOn, lightOff);
        remote.pressOnButton();
        remote.pressOffButton();
        remote.pressUndoButton();

        System.out.println("\nУправление телевизором:");
        remote.setCommands(tvOn, tvOff);
        remote.pressOnButton();
        remote.pressOffButton();

        System.out.println("\nПриготовление чая:");
        Beverage tea = new Tea();
        tea.prepareRecipe();

        System.out.println("\nПриготовление кофе:");
        Beverage coffee = new Coffee();
        coffee.prepareRecipe();

        System.out.println("\nЧат с посредником:");
        ChatMediator chatMediator = new ChatMediator();
        User alice = new User(chatMediator, "Алиса");
        User bob = new User(chatMediator, "Боб");
        User charlie = new User(chatMediator, "Чарли");
        chatMediator.registerColleague(alice);
        chatMediator.registerColleague(bob);
        chatMediator.registerColleague(charlie);

        alice.send("Привет всем!");
        bob.send("Привет, Алиса!");
        charlie.send("Всем привет!");
    }
}
