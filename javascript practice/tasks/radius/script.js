const PI = 3.143;
let radius;
let cir;
const submitbutton = document.getElementById('submitbtn');
const output = document.getElementById('output');

submitbutton.addEventListener('click', () => {
    radius = document.getElementById('textbox').value;
    radius = Number(radius);
    cir = 2 * PI * radius;
    output.innerText = cir;
});