import React, { useEffect, useState } from "react";
import axios from "axios";

const Companies = () => {
  const [companies, setCompanies] = useState([]);

  useEffect(() => {
  axios.get("http://localhost:8080/api/companies")
    .then((res) => {
      console.log(res.data); // 👈 IMPORTANT
      setCompanies(res.data);
    })
    .catch((err) => console.log(err));
}, []);

  return (
    <div>
      <h2>Companies</h2>

      {companies.map((c) => (
        <div key={c.id}>
          <h3>{c.name}</h3>
          <p>{c.email}</p>
          <p>{c.location}</p>
          <p>{c.description}</p>
        </div>
      ))}
    </div>
  );
};

export default Companies;