import { useState } from "react";

function App() {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [token, setToken] = useState(localStorage.getItem("token") || "");
  const [message, setMessage] = useState("");

  const signup = async () => {
    await fetch("http://localhost:8080/auth/signup", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ username, password }),
    });
    alert("Signup done");
  };

  const login = async () => {
    const res = await fetch("http://localhost:8080/auth/login", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ username, password }),
    });

    const data = await res.json();
    localStorage.setItem("token", data.token);
    setToken(data.token);
    alert("Logged in");
  };

  const getHello = async () => {
    const res = await fetch("http://localhost:8080/hello", {
      headers: {
        Authorization: "Bearer " + token,
      },
    });

    const text = await res.text();
    setMessage(text);
  };

  return (
    <div style={{ padding: 20 }}>
      <h1>Auth Demo</h1>

      <input
        placeholder="username"
        onChange={(e) => setUsername(e.target.value)}
      />
      <br />
      <input
        placeholder="password"
        type="password"
        onChange={(e) => setPassword(e.target.value)}
      />
      <br /><br />

      <button onClick={signup}>Signup</button>
      <button onClick={login}>Login</button>
      <button onClick={getHello}>Call /hello</button>

      <h3>{message}</h3>
    </div>
  );
}

export default App;