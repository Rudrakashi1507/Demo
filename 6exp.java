// For Loop
function runForLoop() {
  let result = "";
  for (let i = 1; i <= 20; i++) {
    result += i + " ";
  }
  document.getElementById("forOutput").innerText = result;
}

// While Loop
function runWhileLoop() {
  let i = 2, result = "";
  while (i <= 24) {
    result += i + " ";
    i += 4;
  }
  document.getElementById("whileOutput").innerText = result;
}

// Do While Loop
function runDoWhileLoop() {
  let i = 5, result = "";
  do {
    result += i + " ";
    i--;
  } while (i >= 1);
  document.getElementById("doWhileOutput").innerText = result;
}

// Radio Button Selection
function getSelectedLanguage() {
  let radios = document.getElementsByName("language");
  let selected = "";
  for (let i = 0; i < radios.length; i++) {
    if (radios[i].checked) {
      selected = radios[i].value;
      break;
    }
  }
  document.getElementById("radioOutput").innerText = 
    selected ? "You selected: " + selected : "Please select one!";
}

// Checkbox Selection
function getSelectedHobbies() {
  let checkboxes = document.getElementsByName("hobby");
  let selected = [];
  for (let i = 0; i < checkboxes.length; i++) {
    if (checkboxes[i].checked) {
      selected.push(checkboxes[i].value);
    }
  }
  document.getElementById("checkOutput").innerText =
    selected.length > 0 ? "Your hobbies: " + selected.join(", ") : "Please select at least one!";
}