import "./Navbar.css";
import { Link } from "react-router-dom";

const Navbar = () => {
  return (
    <nav className="navbar">

      {/* Logo */}
      <div className="logo">
        <span>Job</span>Portal
      </div>

      {/* Navigation Links */}
      <ul className="nav-links">

        <li>
          <Link to="/" className="active">
            Home
          </Link>
        </li>

        <li>
          <Link to="/jobs">
            Jobs
          </Link>
        </li>

        <li>
          <Link to="/companies">
            Companies
          </Link>
        </li>

        <li>
          <Link to="/about">
            About
          </Link>
        </li>

        <li>
          <Link to="/contact">
            Contact
          </Link>
        </li>

      </ul>

      {/* Buttons */}
<div className="nav-buttons">

  <Link to="/login">
    <button className="login-btn">
      Login
    </button>
  </Link>

  <Link to="/register">
    <button className="register-btn">
      Register
    </button>
  </Link>

</div>

    </nav>
  );
};

export default Navbar;