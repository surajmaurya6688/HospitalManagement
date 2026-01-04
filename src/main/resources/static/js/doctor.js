function addTreatment() {
  apiRequest("/treatments", "POST", {
    patientId: patientId.value,
    description: desc.value
  }).then(() => alert("Treatment Saved"));
}
