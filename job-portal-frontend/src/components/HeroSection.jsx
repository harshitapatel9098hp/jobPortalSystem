import "./HeroSection.css";

const HeroSection = () => {
  return (
    <section className="hero">

      {/* LEFT CONTENT */}
      <div className="hero-left">

        <div className="badge">
          #1 Job Finding Platform
        </div>

        <h1>
          Welcome to your <br />

          <span>professional</span> <br />

          community
        </h1>

        <p>
          Find jobs, connect with top recruiters
          and grow your career with endless opportunities.
        </p>

        {/* BUTTONS */}
        <div className="hero-buttons">
          <button className="start-btn">
            Get Started
          </button>

          <button className="explore-btn">
            Explore Jobs
          </button>
        </div>

      </div>


      {/* RIGHT IMAGE */}
      <div className="hero-right">

        {/* GLOW CIRCLE */}
        <div className="circle"></div>

        {/* IMAGE */}
        <img
          src="https://cdn-icons-png.flaticon.com/512/3135/3135715.png"
          alt="hero"
        />

      </div>

    </section>
  );
};

export default HeroSection;