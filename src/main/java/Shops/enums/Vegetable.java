package Shops.enums;

public enum Vegetable {


        CUCUMBER("מלפפון"),
        TOMATO("עגבניה"),
        PEPPER("פלפל");

        public String productName;

        Vegetable(String name){
            this.productName = name;
        }

        @Override
        public String toString(){
            return this.productName;
        }

}
