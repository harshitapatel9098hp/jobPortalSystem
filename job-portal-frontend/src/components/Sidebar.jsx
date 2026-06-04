import React from "react";
import "./Sidebar.css";

const Sidebar = () => {
  return (
    <div className="sidebar">
      <h3>Dashboard</h3>

      <ul>
        <li>Home</li>
        <li>Jobs</li>
        <li>Applications</li>
        <li>Profile</li>
      </ul>
    </div>
  );
};

export default Sidebar;