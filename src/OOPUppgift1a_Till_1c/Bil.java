package OOPUppgift1a_Till_1c;

public class Bil {

    private String regNumber;
    private String model;
    private String brand;
    private Bilägare bilägare;
    private String newCar;
    private boolean isSold;



        public Bil(String regNumber,  String brand) {
        this.regNumber = regNumber;
        this.brand = brand;
        // this.model = model;
        //this.bilägare = bilägare;
        //this.isSold = isSold;
    }

    public Bilägare getBilägare() {

        return bilägare;
    }


    public void ownedBy(Bilägare newOwner){

     bilägare = newOwner;
    }



    public String getRegNumber() {
        return regNumber;
    }

    public String setRegNumber() {

        return regNumber;
    }

    public String getModel() {

        return model;
    }

    public String setModel(String model) {
        this.model = model;
        return  model;
    }

    public String getBrand() {
        return brand;
    }

    public String setBrand(String brand) {
        this.brand = brand;
        return brand;
    }


    public  void sellCar(){
        System.out.println(getBilägare()+ " Har sålt sin bil ");
        bilägare = null;


    }

    public Bilägare buyCar(Bilägare nyBilägare){
        if (getBilägare() == null){
            System.out.println(nyBilägare + " köper bilen av Bilfirman");
        }else {
            System.out.println(nyBilägare + " köper bilen av " + getBilägare());
            this.bilägare = nyBilägare;

            } return nyBilägare;

    }
    public void printCar(Bil bil){
        if (bil.getBilägare()== null){
            System.out.println(bil.getRegNumber() + " Does not have a owner and exists in a carlot");
        }else {
            System.out.println(bil.getRegNumber() + " is owned by " + bil.getBilägare());

        }


}
}
