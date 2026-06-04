import API from "./api";

// Register User
export const registerUser = async (userData) => {
  try {
    const response = await API.post("/api/auth/register", userData);
    return response.data;
  } catch (error) {
    console.log("Register Error:", error);
    throw error;
  }
};

// Login User
export const loginUser = async (loginData) => {
  try {
    const response = await API.post("/auth/login", loginData);

    // Save token
    localStorage.setItem("token", response.data.token);

    return response.data;
  } catch (error) {
    console.log("Login Error:", error);
    throw error;
  }
};

// Logout User
export const logoutUser = () => {
  localStorage.removeItem("token");
};