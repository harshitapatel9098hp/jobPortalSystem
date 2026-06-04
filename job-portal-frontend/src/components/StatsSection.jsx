import "./StatsSection.css";

const stats = [
  {
    number: "12K+",
    title: "Active Jobs",
  },
  {
    number: "8K+",
    title: "Companies",
  },
  {
    number: "15K+",
    title: "Candidates",
  },
  {
    number: "5K+",
    title: "Recruiters",
  },
];

const StatsSection = () => {
  return (
    <section className="stats-section">

      {stats.map((item, index) => (
        <div className="stat-card" key={index}>

          <h2>{item.number}</h2>

          <p>{item.title}</p>

        </div>
      ))}

    </section>
  );
};

export default StatsSection;