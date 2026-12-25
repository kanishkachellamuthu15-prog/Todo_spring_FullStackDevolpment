import { useState } from "react";

export default function App() {
  const [title, setTitle] = useState("");
  const [description, setDescription] = useState("");
  const [completed, setCompleted] = useState(false);
  const [todos, setTodos] = useState([]);
  const [error, setError] = useState("");

  async function addTodo(e) {
    e.preventDefault();
    setError("");
    if (!title.trim()) {
      setError("Please enter a title");
      return;
    }

    try {
      const res = await fetch("/api/todo/posttodo", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ title, description, completed }),
      });
      if (!res.ok) throw new Error(`Request failed with status ${res.status}`);

      const saved = await res.json();
      setTodos((list) => [...list, saved]);
      setTitle("");
      setDescription("");
      setCompleted(false);
    } catch (err) {
      setError(err.message);
    }
  }

  return (
    <main style={{ maxWidth: 480, margin: "40px auto", padding: 16 }}>
      <h1>Add a todo</h1>

      <form onSubmit={addTodo} style={{ display: "grid", gap: 8 }}>
        <input
          value={title}
          onChange={(e) => setTitle(e.target.value)}
          placeholder="Title"
          aria-label="Title"
        />
        <textarea
          value={description}
          onChange={(e) => setDescription(e.target.value)}
          placeholder="Description"
          aria-label="Description"
        />
        <label>
          <input
            type="checkbox"
            checked={completed}
            onChange={(e) => setCompleted(e.target.checked)}
          />{" "}
          Completed
        </label>
        <button type="submit">Add todo</button>
      </form>

      {error && <p role="alert">{error}</p>}

      <ul>
        {todos.map((todo) => (
          <li key={todo.id}>
            <strong>{todo.title}</strong> {todo.description}{" "}
            ({todo.completed ? "Completed" : "Pending"})
          </li>
        ))}
      </ul>
    </main>
  );
}