import { Link, useNavigate } from "react-router-dom";
import { useAuth } from "../context/AuthContext";

export default function Navbar() {
  const { korisnik, odjaviSe } = useAuth();
  const navigate = useNavigate();

  function handleOdjava() {
    odjaviSe();
    navigate("/login");
  }

  return (
    <div className="navbar">
      <div>
        <Link to="/">🛠️ Kvarovi</Link>
        {korisnik && (
          <>
            <Link to="/prijave">Prijave</Link>
            <Link to="/prijave/nova">Nova prijava</Link>
            {(korisnik.uloga === "TEHNICAR" || korisnik.uloga === "ADMIN") && (
              <Link to="/statistika">Statistika</Link>
            )}
            {korisnik.uloga === "ADMIN" && <Link to="/oprema">Oprema</Link>}
          </>
        )}
      </div>
      <div>
        {korisnik ? (
          <>
            <span className="sitno" style={{ color: "white", marginRight: 12 }}>
              {korisnik.username} ({korisnik.uloga})
            </span>
            <button className="dugme sekundarno" onClick={handleOdjava}>Odjavi se</button>
          </>
        ) : (
          <Link to="/login">Prijava</Link>
        )}
      </div>
    </div>
  );
}
