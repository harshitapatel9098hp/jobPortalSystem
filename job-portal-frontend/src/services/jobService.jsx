import API from "./api";

// Get All Jobs
export const getAllJobs = async () => {
  try {
    const response = await API.get("/jobs");
    return response.data;
  } catch (error) {
    console.log("Fetch Jobs Error:", error);
    throw error;
  }
};

// Add Job
export const addJob = async (jobData) => {
  try {
    const response = await API.post("/jobs/add", jobData);
    return response.data;
  } catch (error) {
    console.log("Add Job Error:", error);
    throw error;
  }
};

// Apply for Job
export const applyJob = async (jobId) => {
  try {
    const response = await API.post(`/jobs/apply/${jobId}`);
    return response.data;
  } catch (error) {
    console.log("Apply Job Error:", error);
    throw error;
  }
};

// Delete Job
export const deleteJob = async (jobId) => {
  try {
    const response = await API.delete(`/jobs/${jobId}`);
    return response.data;
  } catch (error) {
    console.log("Delete Job Error:", error);
    throw error;
  }
};