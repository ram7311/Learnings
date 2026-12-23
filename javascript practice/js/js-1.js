let a = 5; // reassignable// You can set any value here
a=100;
let b = 10;
let sum = a + b;
console.log("The sum of a and b is:", sum);

const a2 = 1000;
//a2=10; not reassignable
console.log("a2 value : "+a2);

var a3 = 201; //can be redeclared
a3 = 301
console.log("a3 value : "+a3);

var a3 =400;
console.log("---redeclared a3->"+a3);

//Data Types: JavaScript is dynamically typed with primitive types like Number, String, Boolean, Null, Undefined, and Symbol.
let num = 9000;
let name = "Hello dear kavya";
let boo = true;
let n = null;
let u;
console.log(num);
console.log(name);
console.log(boo);
console.log(n);
console.log(u);

/*
Operators: Similar to Java, including arithmetic (+, -, *, /, %), comparison (==, ===, !=, !==), and logical (&&, ||, !).
*/

let is_equal = (a==b);
console.log(is_equal);


console.log(add(10,20)); // we can call the function before declaration 

//function

function add(a,b){
return a+b;
}

const myName = (n)=>"Hi hello "+n;
console.log(myName("Ram"));

let multiply = (a,b,c) => {
    let result = a*b*c;
    return result;
}

console.log(multiply(1,2,3));

/*
Higher-Order Functions
Functions that take other functions as arguments or return them. like streams
*/

const words = ["India","Australia","America","NewYork"];
const lengths = words.map(n=>n.length);
console.log("words length : "+lengths);

//print even numbers
const arry = [1,2,3,4,5,6,7,8,9,10];
const evenArray = arry.filter(f=>f%2==0);
console.log(evenArray);

/*
reduce: Reduces an array to a single value by applying a function to each element and accumulating the result.
array.reduce((accumulator, currentValue) => {  logic  }, initialValue);

*/

const simpleArray = [1,2,3,4];
const summy = simpleArray.reduce((acc,num)=> acc+num,1);
console.log(summy)

//Arrays

const fruits = ["Apple","Banana","Grape"];
console.log(fruits[1]);
fruits[1]="Orange";
console.log(fruits[1]);
const arr2 = new Array(1,2,3);
console.log(arr2);

const emptyArray = new Array(4);
console.log(emptyArray);

console.log("fruits length : %s",fruits.length);

console.log(fruits.indexOf("Orange"));

fruits.push("Kiwi");
console.log(fruits);

fruits.unshift("Zebra");

console.log(fruits);
console.log(fruits.pop());//removes the last inserted element
console.log("------------------------------");
fruits.forEach(i=>console.log(i.toLowerCase()))

const newArray = ["Rock","BlackRock","PurpleRock"];

console.log(fruits.concat(newArray));

console.log(fruits.join(" ^ "));

const numbers = [3, 1, 4, 1, 5];
console.log(numbers.sort());
console.log(numbers.reverse());

// Array Destructuring

const nums = [1,2,3,4,5,6,7,8,9,10];
const[b1,b2,b3]=nums;
console.log(b3);
const[c1,c2,,,c5]=nums; // skipping elements
console.log(c5);

const numsy = [100];
const[d1,d2=10,d3=20] = numsy; //default values
console.log(d2+"--"+d1);

// The rest operator (...) can be used to collect remaining elements into an array.
const nums2 = [10, 20, 30, 40, 50];
const[e1,e2, ...restElements] = nums2;
console.log(e1+"----"+restElements);

// If you have nested arrays, you can use destructuring to extract values at different depths.

const numbers3 = [10, [20, 30], 40];
const [f1, [f10, f11], f2] = numbers3;

console.log(f1); // Output: 10
console.log(f2); // Output: 20
console.log(f10); // Output: 30
console.log(f11); // Output: 40

//Object destructuring

const user = {namy:"ram",email:"ramkumar7311@gmail.com"};
console.log(user);

const{namy,email} = user;
console.log(namy+" ----- "+email);

const{namy:na} = user;
console.log(na);

const person = {firstName:"Ram",address:{ city:"Hyderabad",zipcode:500019}};
const {firstName, address:{city,zipcode}} = person;
console.log(zipcode);


const people = [{lastName:"Sundhar",empId:1909},{lastName:"nani",empId:1911}];
console.log(people)

const[{lastName:lname1,empId:eId1},{lastName:lname2,empId:eId2}] = people;
console.log(lname2)


// practical example of API data destruction
const response = {
    data: {
      user: {
        id: 1,
        name4: "Alice",
        email4: "alice@example.com"
      }
    }
  };

  const{
    data:{
        user:{
            id,name4,email4
        }
    }
  } = response;
  console.log(id+"---"+name4+"---"+email4);

// Spread Operator (...)
// Expands elements of an array or object.

const arr = [1,2,3,4,5];
const newArr = [...arr,6,7];
console.log(newArr);

const obj = {id:101,loc:"Hyd"};
const newObje = {...obj, sal:10000};
console.log(newObje);

console.log(10 && 20); // Output: 20 (both are truthy, returns last value)
console.log(0 && 20);  // Output: 0 (returns first falsy value)

console.log(null || "Default"); // Output: "Default" (returns first truthy value)
console.log(0 || false || null); // Output: null (all falsy, returns last value)

let age = 31
const status = age > 18 ? "Adult" : "Minor";
console.log(status)

//Optional Chaining (?.)
// The ?. operator allows you to safely access properties of an object without checking if each level of the object exists. If any property in the chain is null or undefined, JavaScript will short-circuit and return undefined without throwing an error.

const userDetails = {
    user: {
      profile: {
        details: {
          name: "Harishchandraprasad"
        }
      }
    }
  };

  console.log(userDetails.user?.profile?.details?.name);
  