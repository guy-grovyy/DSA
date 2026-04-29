class Animal
{
    String animal = "Joki";

    public void name()
    {
        System.out.println(animal + " is Cat");
    }

    public void name(String name)
    {
        System.out.println(name +" is Animal");
    }
}
class Demo
{
    public static void main(String args[])
    {
        Animal a = new Animal();
        a.name();
        a.name("Popi");
    }
}