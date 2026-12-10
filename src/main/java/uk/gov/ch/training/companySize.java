package uk.gov.ch.training;
import java.time.LocalDate;
public class companySize {
    public static void main(String[] args) {
        System.out.println(companyType("2025-04-05",15,550000,800000));
    }

    public static String companyType(String AP, int NE, double BST, double AT){
        LocalDate AccountPeriod = LocalDate.parse(AP);
        String size = "large";
        if(AccountPeriod.isAfter(LocalDate.parse("2025-04-05"))){
            if((AT <= 1000000 && NE <= 10) ||(AT <= 1000000 && BST <=500000) || (BST <= 500000 && NE <=10)){
                size = "micro";
            }
            if((AT <= 15000000 && NE <= 50) ||(AT <= 15000000 && BST <=7500000) || (BST <= 7500000 && NE <=50)){
                size = "small";
            }
            if((AT <= 54000000 && NE <= 250) ||(AT <= 54000000 && BST <=2700000) || (BST <= 54000000 && NE <=250)){
                size = "medium";
            }

        } else if (AccountPeriod.isAfter(LocalDate.parse("2015-12-31"))) {
            if ((AT <= 632000 && NE <= 10) || (AT <= 632000 && BST <= 316000) || (BST <= 316000 && NE <= 10)) {
                size = "micro";
            }
            if ((AT <= 10200000 && NE <= 50) || (AT <= 10200000 && BST <= 5100000) || (BST <= 5100000 && NE <= 50)) {
                size = "small";
            }
            if ((AT <= 36000000 && NE <= 250) || (AT <= 36000000 && BST <= 1800000) || (BST <= 54000000 && NE <= 250)) {
                size = "medium";
            }

        }
        return size;

    }

}
