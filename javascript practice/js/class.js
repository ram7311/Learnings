class Product{
    constructor(name,price){
        this.name = name;
        this.price = price;
    }

    displayProduct() {
        console.log(`Product name: ${this.name}`);
        console.log(`Product price: ${this.price}`);
    }

    static a =1000;
    static m1(){
        console.log("I am static method");
    }

}

const prod1 = new Product("Dabba",10);
prod1.displayProduct();
console.log(Product.a)
Product.m1();