function addMedicine() {
  const medicine = {
    name: name.value,
    quantity: qty.value
  };

  apiRequest("/medicines", "POST", medicine)
    .then(() => alert("Medicine Added"));
}
