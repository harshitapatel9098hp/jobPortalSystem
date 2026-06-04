import React from "react";
import "./ProfileCard.css";

const ProfileCard = () => {
  return (
    <div className="profile-card">
      <img
        src="https://via.placeholder.com/100"
        alt="profile"
      />

      <h2>Harshita Patidar</h2>
      <p>Full Stack Java Developer</p>
    </div>
  );
};

export default ProfileCard;