import dataStorage.Data;

class Main {
    public static void main(String[] args) {
        Data data = new Data("Hello");
        System.out.println(data.getText() + " World!");
    }
}