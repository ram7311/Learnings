/*
Promise : An object that manage asynchronous operations.
wrap promise object around {asynchronous code}
"I promise to return a value"
PENDING -> RESOLVED OR REJECTED
new promise((resolve,reject) => {asynchronous code})
*/

//walk the dog
//clean the kitchen
//take out trash

function walkDog(){
    return new Promise((resolve,reject)=>{
        setTimeout(()=>{
            const walkDong = true;
            if(walkDog){
            resolve("walk the dog completed....");
            }else{
                reject("No You DIDn't walk the dog");
            }
        },2000);
    });
}
function cleanKitchen(){
    return new Promise((resolve,reject)=>{
        setTimeout(()=>{
            const cleanKitchen = true;
            if(cleanKitchen){
            resolve("cleaned the kichen completed....");
            } else {
                reject("No You DIDn't clean the kichen");
            }
        },2000);
    });
}
function takeOutTrash(){
    return new Promise((resolve,reject)=>{
        setTimeout(()=>{
            const takeOutTrash = false;
            if(takeOutTrash){
            resolve("take out trash completed....");
        } else {
            reject("No You DIDn't take out trash");
        }
        },2000);
    });
}

walkDog().then(v=>{console.log(v); return cleanKitchen()})
         .then(v2=>{console.log(v2); return takeOutTrash()})
         .then(v3=>{console.log(v3); console.log("completed all tasks....")})
         .catch(error=>console.error("error occured "+error));
