import "./JobCard.css";

const JobCard = ({ title, company, location, salary }) => {
  return (
    <div className="job-card">
      <div className="job-top">
        <div className="company-logo">
          {company.charAt(0)}
        </div>

        <span className="job-type">Full Time</span>
      </div>

      <h2>{title}</h2>

      <p>{company}</p>

      <div className="job-bottom">
        <span>{location}</span>
        <span>{salary}</span>
      </div>

      <button>Apply Now</button>
    </div>
  );
};

export default JobCard;