import { BrowserRouter, Navigate, Route, Routes } from "react-router-dom";
import Dashboard from "./components/Dashboard";
import LocalUserList from "./components/LocalUserList";
import UserList from "./components/UserList";
import FakePostList from "./components/FakePostList";

function App() {
  return (
    <BrowserRouter>
      <div className="page-wrap">
        <h1>News Portal React Fetch Demo</h1>
        <p className="subtitle">Learn useState, useEffect, fetch(), axios, and local JSON</p>
        <Dashboard />

        <div className="card">
          <Routes>
            <Route path="/" element={<Navigate to="/local-users" replace />} />
            <Route path="/local-users" element={<LocalUserList />} />
            <Route path="/users-api" element={<UserList />} />
            <Route path="/fake-posts" element={<FakePostList />} />
          </Routes>
        </div>
      </div>
    </BrowserRouter>
  );
}

export default App;
