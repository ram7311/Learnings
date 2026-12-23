// callback : A function passed as argument to another function

function hello(callback){
    console.log("Hello");
    callback();
}

function howAreYou(){
    console.log("How are you!");
}

hello(howAreYou);

function sum(callback,a, b){
    let summ = a+b;
    callback(summ);

}

function displaySum(result){
    console.log("Sum is :"+result);
}

sum(displaySum,10,2);


function step1(callback) {
    setTimeout(() => {
        console.log("Step 1 completed");
        callback();
    }, 1000);
}

function step2(callback) {
    setTimeout(() => {
        console.log("Step 2 completed");
        callback();
    }, 1000);
}

step1(() => {
    step2(() => {
        console.log("All steps done");
    });
});




