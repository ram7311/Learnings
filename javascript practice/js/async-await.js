/*
Asyc and await are used to manage the promises
await must be used inside async function
*/
// Asych function will be always returns promise object if you didn't then it will wrap the returned content with promise

async function fun1(){
    return "Good morning";
}


const p1 = new Promise((resolve,reject)=>{
    setTimeout(()=>{
        resolve("P1 promise success");
    },3000);
});
const p2 = new Promise((resolve,reject)=>{
    setTimeout(()=>{
        resolve("P2 promise success");
    },7000);
});
// await must be used inside async function
async function handlePromise(){
    const p1_result = await p1;
    console.log(p1_result);

    const p2_result = await p2;
    console.log(p2_result);
}

handlePromise();


