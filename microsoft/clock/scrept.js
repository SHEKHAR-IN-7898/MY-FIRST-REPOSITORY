let hr = document.getElementById('hour');
let min = document.getElementById('min');
let sec = document.getElementById('sec');

function displayTime() {
    let date = new Date();
    // Get the current hours, minutes, and seconds
    let hh = date.getHours();
    let mm = date.getMinutes();
    let ss = date.getSeconds();
    
    let hRotation = 30 * hh + mm / 2; // 360 degrees / 12 hours = 30 degrees per hour
    let mRotation = 6 * mm; // 360 degrees / 60 minutes = 6 degrees per minute
    let sRotation = 6 * ss; // 360 degrees / 60 seconds = 6 degrees per second
    // Apply the rotations to the clock hands

    hr.style.transform = `RotateZ(${hRotation}deg)`;
    min.style.transform = `RotateZ(${mRotation}deg)`;
    sec.style.transform = `RotateZ(${sRotation}deg)`;
    // Update the time every second
}
setInterval(displayTime, 1000);

