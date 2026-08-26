import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import { api } from "../api/client";

export default function NovaPrijava() {
  const [opremaLista, setOpremaLista] = useState([]);
  const [opremaId, setOpremaId] = useState("");
  const [opis, setOpis] = useState("");
  const [prioritet, setPrioritet] = useState("SREDNJI");
  const [greska, setGreska] = useState(null);
  const navigate = useNavigate();

  useEffect(() => {
    api.sveOpreme().then((lista) => {
      setOpremaLista(lista);
      if (lista.length > 0) setOpremaId(String(lista[0].id));
    }).catch((e) => setGreska(e.message));
  }, []);

  async function handleSubmit(e) {
    e.preventDefault();
    setGreska(null);
    try {
      const nova = await api.kreirajPrijavu({ opremaId: Number(opremaId), opis, prioritet });
      navigate(`/prijave/${nova.id}`);
    } catch (err) {
      setGreska(err.message);
    }
  }

  return (
    <div className="container" style={{ maxWidth: 520 }}>
      <h1>Nova prijava kvara</h1>
      {greska && <div className="greska">{greska}</div>}
      <div className="kartica">
        <form onSubmit={handleSubmit}>
          <div className="forma-red">
            <label>Oprema</label>
            <select value={opremaId} onChange={(e) => setOpremaId(e.target.value)} required>
              {opremaLista.map((o) => (
                <option key={o.id} value={o.id}>{o.naziv} — {o.lokacija}</option>
              ))}
            </select>
          </div>
          <div className="forma-red">
            <label>Opis kvara</label>
            <textarea rows={4} value={opis} onChange={(e) => setOpis(e.target.value)} required />
          </div>
          <div className="forma-red">
            <label>Prioritet</label>
            <select value={prioritet} onChange={(e) => setPrioritet(e.target.value)}>
              <option value="NIZAK">Nizak</option>
              <option value="SREDNJI">Srednji</option>
              <option value="VISOK">Visok</option>
              <option value="KRITICAN">Kritičan</option>
            </select>
          </div>
          <button className="dugme" type="submit">Prijavi kvar</button>
        </form>
      </div>
    </div>
  );
}
