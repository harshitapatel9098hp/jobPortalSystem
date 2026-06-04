import Navbar from "../components/Navbar";
import HeroSection from "../components/HeroSection";
import StatsSection from "../components/StatsSection";

const Home = () => {
  return (
    <div style={{ background: "#020617", color: "#fff", minHeight: "100vh" }}>
      <Navbar />
      <HeroSection />
    </div>
  );
};

export default Home;