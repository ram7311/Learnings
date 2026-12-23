
//array.forEach(callback)
//element, index, array will be sent to the callback method
let fruits = ["apple","banana","orange","coconut"];

fruits.forEach(display);

function display(ele){
console.log(ele);
}

let nums = [1,2,3,4,5,6];

function multiplyWith2(element,index,array){
    array[index] = element * 2;
}

nums.forEach(multiplyWith2);

nums.forEach(display);
