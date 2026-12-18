
// Store expenses temporarily
let expenses = [];
let editIndex = -1;

// Add Expense
document.getElementById("expenseForm").addEventListener("submit", function(event) {

    event.preventDefault();

    let name = document.getElementById("expenseName").value.trim();
    let amount = Number(document.getElementById("amount").value);
    let category = document.getElementById("category").value;
    let date = document.getElementById("date").value;
    let payment = document.getElementById("payment").value;

    let message = document.getElementById("message");

    // Validation
    if (name === "" || amount <= 0 || !category || !date || !payment) {
        message.innerText = "Please enter all valid details!";
        return;
    }

    let expense = {
        name: name,
        amount: amount,
        category: category,
        date: date,
        payment: payment
    };

    if (editIndex === -1) {
        expenses.push(expense);
        message.innerText = "Expense added successfully!";
    } else {
        expenses[editIndex] = expense;
        editIndex = -1;
        document.getElementById("submitBtn").innerText = "Add Expense";
        message.innerText = "Expense updated successfully!";
    }

    displayExpenses();
    document.getElementById("expenseForm").reset();
});

// Display Expenses
function displayExpenses() {

    let list = document.getElementById("expenseList");
    let total = 0;

    list.innerHTML = "";

    expenses.forEach(function(expense, index) {

        total += expense.amount;

        let row = document.createElement("tr");

        let values = [
            expense.name,
            "₹" + expense.amount.toFixed(2),
            expense.category,
            expense.date,
            expense.payment
        ];

        values.forEach(function(value) {
            let cell = document.createElement("td");
            cell.textContent = value;
            row.appendChild(cell);
        });

        let actionCell = document.createElement("td");

        let editButton = document.createElement("button");
        editButton.innerText = "Edit";

        editButton.onclick = function() {
            editExpense(index);
        };

        let deleteButton = document.createElement("button");
        deleteButton.innerText = "Delete";

        deleteButton.onclick = function() {
            deleteExpense(index);
        };

        actionCell.appendChild(editButton);
        actionCell.appendChild(deleteButton);

        row.appendChild(actionCell);
        list.appendChild(row);
    });

    document.getElementById("total").innerText =
        "₹" + total.toFixed(2);
}

// Edit Expense
function editExpense(index) {

    let expense = expenses[index];

    document.getElementById("expenseName").value = expense.name;
    document.getElementById("amount").value = expense.amount;
    document.getElementById("category").value = expense.category;
    document.getElementById("date").value = expense.date;
    document.getElementById("payment").value = expense.payment;

    editIndex = index;

    document.getElementById("submitBtn").innerText = "Update Expense";
}

// Delete Expense
function deleteExpense(index) {

    expenses.splice(index, 1);

    displayExpenses();

    document.getElementById("message").innerText =
        "Expense deleted successfully!";
}
