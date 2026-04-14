package ch9_ObjectsClasses;

public class TestTv {
    public static void main(String[] args) {
        TV tv1 = new TV();
        tv1.turnON();
        tv1.setChannel(12);
        tv1.setVolume(3);


        TV tv2 = new TV();
        tv2.turnON();
        tv2.setChannel(40);
        tv2.setVolume(5);
        tv2.volumeUp();

        System.out.println("  The channel right now is: "
                + tv1.channel + " \n  The volume level is: "
        + tv1.volumeLevel );

        System.out.println("  The channel right now is: "
                + tv2.channel + " \n  The volume level is: "
                + tv2.volumeLevel );
    }
}
