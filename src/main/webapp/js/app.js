const form = document.getElementById("orderForm");
const drink = document.getElementById("drink");
const quantity = document.getElementById("quantity");
const total = document.getElementById("total");
const message = document.getElementById("message");

const prices = {
    Latte: 450,
    Cappuccino: 475,
    Espresso: 300,
    Mocha: 525
};

function updateTotal() {
    const price = prices[drink.value];
    const qty = Number(quantity.value);

    total.textContent = ((price * qty) / 100).toFixed(2);
}

drink.addEventListener("change", updateTotal);
quantity.addEventListener("input", updateTotal);

form.addEventListener("submit", async function(event) {
    event.preventDefault();

    const formData = new URLSearchParams();
    formData.append("drink", drink.value);
    formData.append("quantity", quantity.value);

    try {
        const response = await fetch("order", {
            method: "POST",
            headers: {
                "Content-Type": "application/x-www-form-urlencoded"
            },
            body: formData
        });

        const result = await response.json();

        if (!response.ok) {
            throw new Error(result.error);
        }

        message.textContent = result.message +
            " | Total: $" + (result.totalCents / 100).toFixed(2);

    } catch (error) {
        message.textContent = "Order failed: " + error.message;
    }
});

updateTotal();
