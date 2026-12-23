/*
(...) spread parameter is used to unpack elements
*/

let vehicles = ["car","Bike","bycycle","HeavyLoad carrier"];
console.log(vehicles); //[ 'car', 'Bike', 'bycycle', 'HeavyLoad carrier' ]

console.log(...vehicles); //car Bike bycycle HeavyLoad carrier

// it can be used to concat the array

let houses = ["Hut","Apartment","Indipendent","standalone","Villa"];
let newArray = [...vehicles,...houses,"Taking Tom"]
console.log(newArray);

// ...spread = expands an array into seperate elements
// ...rest   = buldes the seperate elements to an array

function repairVehicles(...vehicless){

    console.log(vehicless);
}

let car = "car";
let bike = "bike";
let sumo = "sumo";
let jcb = "jcb";

repairVehicles(car,bike,sumo,jcb);