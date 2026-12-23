
const button = document.getElementById('btn');
const inputfield = document.getElementById('if');
const displayText = document.getElementById('displayText');
//onclick
button.addEventListener('click', () =>{

    displayText.innerText = "Button was clicked"

});

inputfield.addEventListener('blur',()=>{

    displayText.innerText="Input Lost focus"

});

inputfield.addEventListener('change',(event)=>{
    displayText.innerText=`Input changed to: ${event.target.value}`; //type something in text box then press enter to see the change
})

inputfield.addEventListener('focus',()=>{
    displayText.innerText = "Input is in focus"
});

setTimeout(()=>{
    displayText.innerText = "This text apears after 3 seconds"
},3000);

let counter = 0 ;
const intervalId = setInterval(()=>{
counter++;
displayText.innerText = `Interval count:${counter}`;
if(counter==5) clearInterval(intervalId);
},1000);

