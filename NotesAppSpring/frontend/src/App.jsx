import { useEffect, useState } from "react";

function App() {
  const [notes, setNotes] = useState([]);
  const [title, setTitle] = useState("");
  const [content, setContent] = useState("");
  const [search, setSearch] = useState("");

  const fetchNotes = async () => {
    const res = await fetch("http://localhost:8080/notes");
    const data = await res.json();
    setNotes(data);
  };

  const createNote = async () => {
    await fetch("http://localhost:8080/notes", {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify({ title, content }),
    });
    fetchNotes();
  };

  const searchNotes = async () => {
    const res = await fetch(
      `http://localhost:8080/notes/search?title=${search}`
    );
    const data = await res.json();
    setNotes(data);
  };

  useEffect(() => {
    fetchNotes();
  }, []);

  return (
    <div style={{ padding: "20px" }}>
      <h1>Notes App</h1>

      <h3>Create Note</h3>
      <input
        placeholder="title"
        onChange={(e) => setTitle(e.target.value)}
      />
      <input
        placeholder="content"
        onChange={(e) => setContent(e.target.value)}
      />
      <button onClick={createNote}>Add</button>

      <h3>Search</h3>
      <input
        placeholder="search title"
        onChange={(e) => setSearch(e.target.value)}
      />
      <button onClick={searchNotes}>Search</button>

      <h3>All Notes</h3>
      <ul>
        {notes.map((n) => (
          <li key={n.id}>
            <b>{n.title}</b>: {n.content}
          </li>
        ))}
      </ul>
    </div>
  );
}

export default App;