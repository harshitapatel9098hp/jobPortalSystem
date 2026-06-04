import API from "./api";

// Get User Profile
export const getUserProfile = async () => {
  try {
    const response = await API.get("/users/profile");
    return response.data;
  } catch (error) {
    console.log("Profile Error:", error);
    throw error;
  }
};

// Update Profile
export const updateProfile = async (userData) => {
  try {
    const response = await API.put("/users/update", userData);
    return response.data;
  } catch (error) {
    console.log("Update Error:", error);
    throw error;
  }
};

// Get All Users
export const getAllUsers = async () => {
  try {
    const response = await API.get("/users");
    return response.data;
  } catch (error) {
    console.log("Fetch Users Error:", error);
    throw error;
  }
};