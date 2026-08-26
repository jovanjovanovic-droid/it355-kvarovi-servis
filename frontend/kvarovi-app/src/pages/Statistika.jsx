import { useEffect, useState } from "react";
import { api } from "../api/client";

export default function Statistika() {
  const [podaci, setPodaci] = useState(null);
  const [greska, setGreska] = useState(null);

  useEffect(() => {
    api.statistika().then(setPodaci).catch((e) => setGreska(e.message));
  }, []);

  if (greska) return <div className="container"><div className="greska">{greska}</div></div>;
  if (!podaci) return <div className="container"><p className="sitno">Učitavanje...</p></div>;

  return (
    <div className="container">
      <h1>Statistika</h1>

      <div className="kartica">
        <h2 style={{ marginTop: 0 }}>Trenutno nerešeno</h2>
        <p style={{ fontSize: "2rem", margin: 0 }}>{podaci.ukupnoNeresenih}</p>
      </div>

      <h2>Po tipu opreme</h2>
      <table>
        <thead>
          <tr><th>Tip opreme</th><th>Broj prijava</th><th>Prosečno vreme rešavanja (h)</th></tr>
        </thead>
        <tbody>
          {podaci.poTipuOpreme.map((s) => (
            <tr key={s.tipOpreme}>
              <td>{s.tipOpreme}</td>
              <td>{s.brojPrijava}</td>
              <td>{s.prosecnoVremeResavanjaSati || "—"}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
