const p1 = new Promise((resolve,reject) => {
    setTimeout(()=>{
        //resolve("P1 Success");
        reject("P1 Failed");
    },2000);
});
const p2 = new Promise((resolve,reject) => {
    setTimeout(()=>{
        //resolve("P2 Success");
        reject("P2 Failed");
    },5000);
});
const p3 = new Promise((resolve,reject) => {
    setTimeout(()=>{
        //resolve("P3 Success");
        reject("P3 Failed");
    },1000);
});

// This will wait for all promises to get success if anything failed return the failed one only
//Promise.all([p1,p2,p3]).then(value1=>console.log(value1)).catch(error=>console.error(error));


// This will wait for all promises to get settled then return array of results
//Promise.allSettled([p1,p2,p3]).then(value2=>console.log(value2));

//This returns first settled(success or failure) promise
Promise.race([p1,p2,p3]).then(value3=>console.log(value3)).catch(error=>console.error(error));

/*This returns first success promise, if all failed then return an aggregateError array of each error messages like below

[AggregateError: All promises were rejected] {
    [errors]: [ 'P1 Failed', 'P2 Failed', 'P3 Failed' ]
  }
*/
Promise.any([p1,p2,p3]).then(value4=>console.log(value4)).catch(error=>console.log(error));
