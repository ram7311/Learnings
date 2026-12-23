const checkbox = document.getElementById('myCheckBox');
const cycle = document.getElementById('cycle');
const bike = document.getElementById('bike');
const car = document.getElementById('car');

const mysubmit = document.getElementById('mysubmit');
const line1 = document.getElementById('line1');
const line2 = document.getElementById('line2');

mysubmit.onclick = function(){
    if(checkbox.checked){
        line1.innerText = "User wants to BUY Vehicle";
        if(cycle.checked){
            line2.textContent = "interested to buy Cycle"
        }
        if(bike.checked){
            line2.textContent = "interested to buy Bike"
        }
        if(car.checked){
            line2.textContent = "interested to buy Car"
        }

    } else{
        line1.innerText = "User Don't want to BUY Vehicle";
    }
}

