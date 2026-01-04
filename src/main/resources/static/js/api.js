const BASE_URL = "http://localhost:2121/api";

function apiRequest(url, method, data) {
  return fetch(BASE_URL + url, {
    method: method,
    headers: {
      "Content-Type": "application/json",
      "Authorization": "Bearer " + localStorage.getItem("token")
    },
    body: data ? JSON.stringify(data) : null
  })
  .then(res => res.json());
}

function logout() {
  localStorage.clear();
  window.location.href = "index.html";
}
