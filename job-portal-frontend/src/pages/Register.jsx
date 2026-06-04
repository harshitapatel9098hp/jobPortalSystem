import "./Auth.css";
import { useState } from "react";
import axios from "axios";
import {
  Link,
  useNavigate
} from "react-router-dom";

function Register() {

  const navigate = useNavigate();

  const [user, setUser] = useState({
    name: "",
    email: "",
    password: "",
    role: "USER"
  });

  const registerUser = async () => {

    try {

      const response = await axios.post(
        "http://localhost:8080/api/auth/register",
        user
      );

      console.log(response.data);

      alert("Registration Successful");

      // navigate to login page
      navigate("/login");

    } catch (error) {

      console.log(error);

      alert("Registration Failed");
    }
  };

  return (

    <div className="auth-container">

      <div className="auth-box">

        <h1>Create Account</h1>

        <input
          type="text"
          placeholder="Enter Name"
          onChange={(e) =>
            setUser({
              ...user,
              name: e.target.value
            })
          }
        />

        <input
          type="email"
          placeholder="Enter Email"
          onChange={(e) =>
            setUser({
              ...user,
              email: e.target.value
            })
          }
        />

        <input
          type="password"
          placeholder="Enter Password"
          onChange={(e) =>
            setUser({
              ...user,
              password: e.target.value
            })
          }
        />

        <button onClick={registerUser}>
          Register
        </button>

        <p>
          Already have an account?
          <Link to="/login">
            Sign In
          </Link>
        </p>

      </div>

    </div>
  );
}

export default Register;