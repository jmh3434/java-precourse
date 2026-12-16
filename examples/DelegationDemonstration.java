// Lesson 10: an Employee hands its work to a developer and a designer.
class DelegationDemonstration {
    public static void main(String[] args){

        SwiftDeveloper swiftDev = new SwiftDeveloper();
        UXDesigner designer = new UXDesigner();

        Employee james = new Employee(swiftDev,designer);

        james.writeCode();
        james.design();

        // Your assignment: add a KotlinDeveloper and hire david
    }
}

interface WhoCanCode {
    void writeCode();
}

interface WhoCanDesign {
    void design();
}

class Employee implements WhoCanCode, WhoCanDesign {
    WhoCanCode developer;
    WhoCanDesign designer;

    public Employee(WhoCanCode developer, WhoCanDesign designer){
        this.developer = developer;
        this.designer = designer;
    }

    @Override
    public void writeCode() {
        developer.writeCode();
    }
    @Override
    public void design() {
        designer.design();
    }
}

class SwiftDeveloper implements WhoCanCode {
    @Override
    public void writeCode() {
        System.out.println("I'm writing Swift Code");
    }
}

class UXDesigner implements  WhoCanDesign {
    @Override
    public void design() {
        System.out.println("I'm designing UX");
    }
}
