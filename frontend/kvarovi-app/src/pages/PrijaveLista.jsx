import { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import { api } from "../api/client";

const OZNAKE = {
  PRIJAVLJENO: "prijavljeno",
  U_OBRADI: "u_obradi",
  RESENO: "reseno",
  ODBIJENO: "odbijeno",
};

export default function PrijaveLista() {
  const [prijave, setPrijave] = useState([]);
  const [greska, setGreska] = useState(null);
  const [ucitavanje, setUcitavanje] = useState(true);

  useEffect(() => {
    api.svePrijave()
      .then(setPrijave)
      .catch((e) => setGreska(e.message))
      .finally(() => setUcitavanje(false));
  }, []);

  return (
    <div className="container">
      <h1>Prijave kvarova</h1>
      {greska && <div className="greska">{greska}</div>}
      {ucitavanje && <p className="sitno">Učitavanje...</p>}

      {!ucitavanje && prijave.length === 0 && <p className="sitno">Nema prijava.</p>}

      {prijave.length > 0 && (
        <table>
          <thead>
            <tr>
              <th>#</th>
              <th>Oprema</th>
              <th>Opis</th>
              <th>Prioritet</th>
              <th>Status</th>
              <th>Prijavio</th>
              <th></th>
            </tr>
          </thead>
          <tbody>
            {prijave.map((p) => (
              <tr key={p.id}>
                <td>{p.id}</td>
                <td>{p.oprema?.naziv}</td>
                <td>{p.opis?.slice(0, 40)}{p.opis?.length > 40 ? "..." : ""}</td>
                <td>{p.prioritet}</td>
                <td><span className={`oznaka ${OZNAKE[p.status]}`}>{p.status}</span></td>
                <td>{p.prijavio?.imePrezime}</td>
                <td><Link className="dugme sekundarno" to={`/prijave/${p.id}`}>Detalji</Link></td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
}
