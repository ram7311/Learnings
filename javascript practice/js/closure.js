/* Closure: Function defined inside another function, inner function has access to the variables and scope
of the outer function

*/

function outer(){
    let msg = "I'm Outer function"
    console.log(msg);
    function inner(){
        console.log("I'm inner function --> "+msg);
    }
    inner()//1 way to access inner function
}

outer();
console.log("=================================\n");

function outer2(){
    let msg = "I'm Outer2 function"
    console.log(msg);

    function inner2(){
        console.log("I'm inner2 function --> "+msg);
    }
    return {inner2}//2 way to access inner function
}

outer2().inner2();

console.log("=================================\n");

function outer3(){
    let msg = "I'm Outer3 function"
    console.log(msg);

    function inner3(){
        console.log("I'm inner3 function --> "+msg);
    }
    function getMSG(){
        return msg;
    }
    return {inner3,getMSG}//2 way to access inner function
}

const o3 = outer3();
o3.inner3();
console.log(`msg value : ${o3.getMSG()}`);

