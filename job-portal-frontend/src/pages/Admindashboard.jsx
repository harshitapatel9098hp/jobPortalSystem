import "./AdminDashboard.css";

const AdminDashboard = () => {
  return (
    <div className="admin-dashboard">
      <aside className="sidebar">
        <h2>JobPortal</h2>

        <ul>
          <li>Dashboard</li>
          <li>Users</li>
          <li>Jobs</li>
          <li>Companies</li>
          <li>Analytics</li>
        </ul>
      </aside>

      <main className="dashboard-content">
        <h1>Admin Analytics Dashboard</h1>

        <div className="stats-grid">
          <div className="stat-card">
            <h2>12K+</h2>
            <p>Total Jobs</p>
          </div>

          <div className="stat-card">
            <h2>8K+</h2>
            <p>Companies</p>
          </div>

          <div className="stat-card">
            <h2>25K+</h2>
            <p>Applications</p>
          </div>

          <div className="stat-card">
            <h2>15K+</h2>
            <p>Users</p>
          </div>
        </div>
      </main>
    </div>
  );
};

export default AdminDashboard;