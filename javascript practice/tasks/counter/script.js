let counter = 0;


const increasebtn = document.getElementById('inc');
const descreasebtn = document.getElementById('dec');
const reset = document.getElementById('reset');

const label=document.getElementById('counterL');

increasebtn.onclick = function(){
    counter++;
    label.innerText = counter;
}

descreasebtn.addEventListener('click',()=>{
    counter--;
    label.innerText = counter;
});

reset.onclick = function(){
    counter=0;
    label.innerText = counter;
}