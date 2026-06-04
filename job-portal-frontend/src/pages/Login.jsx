import "./Auth.css";
import axios from "axios";
import { Link, useNavigate } from "react-router-dom";
import { useState } from "react";

function Login() {

  const navigate = useNavigate();

  const [loginData, setLoginData] = useState({
    email: "",
    password: ""
  });

  const loginUser = async () => {

    try {

      const response = await axios.post(
        "http://localhost:8080/api/auth/login",
        loginData
      );

      console.log(response.data);

      // save jwt token
      localStorage.setItem(
        "token",
        response.data.token
      );

      alert("Login Successful");

      navigate("/");

    } catch (error) {

      console.log(error);

      alert("Invalid Email or Password");
    }
  };

  return (

    <div className="auth-container">

      <div className="auth-box">

        <h1>Login</h1>

        <input
          type="email"
          placeholder="Enter Email"
          onChange={(e) =>
            setLoginData({
              ...loginData,
              email: e.target.value
            })
          }
        />

        <input
          type="password"
          placeholder="Enter Password"
          onChange={(e) =>
            setLoginData({
              ...loginData,
              password: e.target.value
            })
          }
        />

        <button onClick={loginUser}>
          Login
        </button>

        <p>
          Don't have an account?
          <Link to="/register">
            Join Now
          </Link>
        </p>

      </div>

    </div>
  );
}

export default Login;