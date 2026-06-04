import "./Profile.css";

function Profile() {
  return (
    <div className="profile-container">

      <div className="profile-card">
        <img
          src="https://via.placeholder.com/120"
          alt="profile"
        />

        <h2>Harshita Patidar</h2>
        <p>Full Stack Java Developer</p>

        <button>Edit Profile</button>
      </div>

    </div>
  );
}

export default Profile;