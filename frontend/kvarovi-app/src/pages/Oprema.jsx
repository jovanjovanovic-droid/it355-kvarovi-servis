import { useEffect, useState } from "react";
import { api } from "../api/client";

export default function Oprema() {
  const [lista, setLista] = useState([]);
  const [naziv, setNaziv] = useState("");
  const [tip, setTip] = useState("");
  const [lokacija, setLokacija] = useState("");
  const [inventarniBroj, setInventarniBroj] = useState("");
  const [greska, setGreska] = useState(null);

  function ucitaj() {
    api.sveOpreme().then(setLista).catch((e) => setGreska(e.message));
  }

  useEffect(() => { ucitaj(); }, []);

  async function dodaj(e) {
    e.preventDefault();
    setGreska(null);
    try {
      await api.dodajOpremu({ naziv, tip, lokacija, inventarniBroj });
      setNaziv(""); setTip(""); setLokacija(""); setInventarniBroj("");
      ucitaj();
    } catch (err) { setGreska(err.message); }
  }

  async function obrisi(id) {
    try {
      await api.obrisiOpremu(id);
      ucitaj();
    } catch (err) { setGreska(err.message); }
  }

  return (
    <div className="container">
      <h1>Administracija opreme</h1>
      {greska && <div className="greska">{greska}</div>}

      <div className="kartica">
        <h2 style={{ marginTop: 0 }}>Dodaj opremu</h2>
        <form onSubmit={dodaj} style={{ display: "grid", gridTemplateColumns: "1fr 1fr", gap: 12 }}>
          <div className="forma-red">
            <label>Naziv</label>
            <input value={naziv} onChange={(e) => setNaziv(e.target.value)} required />
          </div>
          <div className="forma-red">
            <label>Tip</label>
            <input value={tip} onChange={(e) => setTip(e.target.value)} required />
          </div>
          <div className="forma-red">
            <label>Lokacija</label>
            <input value={lokacija} onChange={(e) => setLokacija(e.target.value)} required />
          </div>
          <div className="forma-red">
            <label>Inventarni broj</label>
            <input value={inventarniBroj} onChange={(e) => setInventarniBroj(e.target.value)} required />
          </div>
          <button className="dugme" type="submit" style={{ gridColumn: "1 / -1", justifySelf: "start" }}>
            Dodaj
          </button>
        </form>
      </div>

      <h2>Katalog opreme</h2>
      <table>
        <thead>
          <tr><th>Naziv</th><th>Tip</th><th>Lokacija</th><th>Inv. broj</th><th></th></tr>
        </thead>
        <tbody>
          {lista.map((o) => (
            <tr key={o.id}>
              <td>{o.naziv}</td>
              <td>{o.tip}</td>
              <td>{o.lokacija}</td>
              <td>{o.inventarniBroj}</td>
              <td><button className="dugme opasnost" onClick={() => obrisi(o.id)}>Obriši</button></td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
