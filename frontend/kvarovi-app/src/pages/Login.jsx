import { useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import { useAuth } from "../context/AuthContext";

export default function Login() {
  const [username, setUsername] = useState("");
  const [lozinka, setLozinka] = useState("");
  const [greska, setGreska] = useState(null);
  const { prijaviSe } = useAuth();
  const navigate = useNavigate();

  async function handleSubmit(e) {
    e.preventDefault();
    setGreska(null);
    try {
      await prijaviSe(username, lozinka);
      navigate("/prijave");
    } catch (err) {
      setGreska(err.message);
    }
  }

  return (
    <div className="container" style={{ maxWidth: 420 }}>
      <h1>Prijava</h1>
      {greska && <div className="greska">{greska}</div>}
      <div className="kartica">
        <form onSubmit={handleSubmit}>
          <div className="forma-red">
            <label>Korisničko ime</label>
            <input value={username} onChange={(e) => setUsername(e.target.value)} required />
          </div>
          <div className="forma-red">
            <label>Lozinka</label>
            <input type="password" value={lozinka} onChange={(e) => setLozinka(e.target.value)} required />
          </div>
          <button className="dugme" type="submit">Prijavi se</button>
        </form>
      </div>
      <p className="sitno">
        Demo nalozi: <code>admin/admin123</code>, <code>tehnicar1/tehnicar123</code>, <code>student1/student123</code>
      </p>
      <p className="sitno">Nemaš nalog? <Link to="/registracija">Registruj se</Link></p>
    </div>
  );
}
