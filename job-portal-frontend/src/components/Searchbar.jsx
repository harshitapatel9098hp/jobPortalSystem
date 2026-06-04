import React from "react";
import "./SearchBar.css";

const SearchBar = () => {
  return (
    <div className="search-container">
      <input type="text" placeholder="Search jobs..." />
      <button>Search</button>
    </div>
  );
};

export default SearchBar;