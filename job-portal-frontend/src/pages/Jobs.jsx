import { useEffect, useState } from "react";
import axios from "axios";
import "./Jobs.css";

function Jobs() {

  const [jobs, setJobs] = useState([]);

  useEffect(() => {

    fetchJobs();

  }, []);

  const fetchJobs = async () => {

    try {

      const response = await axios.get(
        "http://localhost:8080/api/jobs"
      );

      console.log(response.data);

      setJobs(response.data);

    } catch (error) {

      console.log(error);
    }
  };

  return (

    <div className="jobs-container">

      <h1>All Jobs Page</h1>

      <div className="jobs-grid">

        {
          jobs.length === 0 ? (

            <p>No Jobs Available</p>

          ) : (

            jobs.map((job) => (

              <div
                key={job.id}
                className="job-card"
              >

                <img
                  src={
                    job.companyLogo ||
                    "https://cdn-icons-png.flaticon.com/512/3135/3135715.png"
                  }
                  alt="logo"
                  width="60"
                />

                <h2>{job.title}</h2>

                <h3>{job.company}</h3>

                <p>📍 {job.location}</p>

                <p>💰 ₹ {job.salary}</p>

                <p>{job.description}</p>

                <button>
                  Apply Now
                </button>

              </div>

            ))
          )
        }

      </div>

    </div>
  );
}

export default Jobs;