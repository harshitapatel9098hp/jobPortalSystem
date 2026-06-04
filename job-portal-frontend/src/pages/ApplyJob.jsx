import "./ApplyJob.css";

function ApplyJob() {
  return (
    <div className="apply-container">
      <div className="apply-card">

        <h2>Apply For Job</h2>

        <input placeholder="Full Name" />
        <input placeholder="Email" />

        <textarea placeholder="Why should we hire you?"></textarea>

        <button>Submit Application</button>

      </div>
    </div>
  );
}

export default ApplyJob;