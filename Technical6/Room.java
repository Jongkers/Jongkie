package Technical6;

class Room {
    private int roomNo;
    private String roomType;
    private double roomArea;
    private boolean acMachine;

    public void setData(int roomNo, String roomType, double roomArea, boolean acMachine) {
        this.roomNo = roomNo;
        this.roomType = roomType;
        this.roomArea = roomArea;
        this.acMachine = acMachine;
    }

    public void displayData() {
        System.out.println("Room Number: " + roomNo);
        System.out.println("Room Type: " + roomType);
        System.out.println("Room Area: " + roomArea + " sq. meter");
        System.out.println("AC Machine: " + (acMachine ? "Yes" : "No"));
    }

}