import fetch from 'node-fetch'
const API_URL = "https://api.github.com/";

async function getData(){
const data =  await fetch(API_URL);
const result = await data.json();
console.log(result)
}
getData();