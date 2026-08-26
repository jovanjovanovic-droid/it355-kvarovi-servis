import { useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import { useAuth } from "../context/AuthContext";

export default function Registracija() {
  const [podaci, setPodaci] = useState({
    username: "", lozinka: "", email: "", imePrezime: "", uloga: "KORISNIK",
  });
  const [greska, setGreska] = useState(null);
  const { registrujSe } = useAuth();
  const navigate = useNavigate();

  function izmeni(polje, vrednost) {
    setPodaci((p) => ({ ...p, [polje]: vrednost }));
  }

  async function handleSubmit(e) {
    e.preventDefault();
    setGreska(null);
    try {
      await registrujSe(podaci);
      navigate("/prijave");
    } catch (err) {
      setGreska(err.message);
    }
  }

  return (
    <div className="container" style={{ maxWidth: 460 }}>
      <h1>Registracija</h1>
      {greska && <div className="greska">{greska}</div>}
      <div className="kartica">
        <form onSubmit={handleSubmit}>
          <div className="forma-red">
            <label>Ime i prezime</label>
            <input value={podaci.imePrezime} onChange={(e) => izmeni("imePrezime", e.target.value)} required />
          </div>
          <div className="forma-red">
            <label>Korisničko ime</label>
            <input value={podaci.username} onChange={(e) => izmeni("username", e.target.value)} required />
          </div>
          <div className="forma-red">
            <label>Email</label>
            <input type="email" value={podaci.email} onChange={(e) => izmeni("email", e.target.value)} required />
          </div>
          <div className="forma-red">
            <label>Lozinka (min. 6 karaktera)</label>
            <input type="password" value={podaci.lozinka} onChange={(e) => izmeni("lozinka", e.target.value)} required />
          </div>
          <div className="forma-red">
            <label>Uloga</label>
            <select value={podaci.uloga} onChange={(e) => izmeni("uloga", e.target.value)}>
              <option value="KORISNIK">Korisnik (prijavljuje kvarove)</option>
              <option value="TEHNICAR">Tehničar (rešava kvarove)</option>
            </select>
            <span className="sitno">Napomena: u pravoj produkciji ulogu bi dodeljivao administrator, ovde je otvoreno radi lakšeg testiranja.</span>
          </div>
          <button className="dugme" type="submit">Registruj se</button>
        </form>
      </div>
      <p className="sitno">Već imaš nalog? <Link to="/login">Prijavi se</Link></p>
    </div>
  );
}
