import { NavLink } from "react-router-dom";

function Dashboard() {
  return (
    <nav className="nav-links">
      <NavLink to="/local-users" className={({ isActive }) => (isActive ? "active" : "")}>Local Users</NavLink>
      <NavLink to="/users-api" className={({ isActive }) => (isActive ? "active" : "")}>Users API</NavLink>
      <NavLink to="/fake-posts" className={({ isActive }) => (isActive ? "active" : "")}>Fake API Posts</NavLink>
    </nav>
  );
}

export default Dashboard;
