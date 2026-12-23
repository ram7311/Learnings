const person ={
    id:1001,
    name:"Ram",
    Profession:"Engineer",
    coding : ()=>{
        console.log("He can do coding....");
    },
    walk: function (){
        console.log("walking....");
    }
}

console.log(person.name);
person.coding()
person.walk()

