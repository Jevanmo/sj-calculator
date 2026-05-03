// Add percentage function
function percentage() {
    let value = parseFloat(currentInput);
    if (!isNaN(value)) {
        currentInput = (value / 100).toString();
        updateDisplay();
    }
}

// Add sign change (+/-)
function toggleSign() {
    let value = parseFloat(currentInput);
    if (!isNaN(value)) {
        currentInput = (value * -1).toString();
        updateDisplay();
    }
}