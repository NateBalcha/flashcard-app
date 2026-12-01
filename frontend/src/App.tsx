import "./App.css";
import { BrowserRouter, Routes, Route } from "react-router";
import CardList from "./components/CardList";

function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<CardList />} />
      </Routes>
    </BrowserRouter>
  );
}

export default App;
