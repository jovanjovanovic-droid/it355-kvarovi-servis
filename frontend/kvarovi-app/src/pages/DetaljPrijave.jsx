import { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import { api } from "../api/client";
import { useAuth } from "../context/AuthContext";

const SLEDECI_STATUSI = {
  PRIJAVLJENO: ["U_OBRADI", "ODBIJENO"],
  U_OBRADI: ["RESENO", "ODBIJENO"],
  RESENO: [],
  ODBIJENO: [],
};

export default function DetaljPrijave() {
  const { id } = useParams();
  const { korisnik } = useAuth();
  const [prijava, setPrijava] = useState(null);
  const [komentari, setKomentari] = useState([]);
  const [istorija, setIstorija] = useState([]);
  const [noviKomentar, setNoviKomentar] = useState("");
  const [greska, setGreska] = useState(null);

  const jeTehnicarIliAdmin = korisnik?.uloga === "TEHNICAR" || korisnik?.uloga === "ADMIN";

  function ucitajSve() {
    Promise.all([api.jednaPrijava(id), api.komentari(id), api.istorija(id)])
      .then(([p, k, i]) => {
        setPrijava(p);
        setKomentari(k);
        setIstorija(i);
      })
      .catch((e) => setGreska(e.message));
  }

  useEffect(() => { ucitajSve(); }, [id]);

  async function preuzmi() {
    try {
      await api.preuzmiPrijavu(id);
      ucitajSve();
    } catch (e) { setGreska(e.message); }
  }

  async function promeniStatus(noviStatus) {
    try {
      await api.promeniStatus(id, noviStatus);
      ucitajSve();
    } catch (e) { setGreska(e.message); }
  }

  async function posaljiKomentar(e) {
    e.preventDefault();
    if (!noviKomentar.trim()) return;
    try {
      await api.dodajKomentar(id, noviKomentar);
      setNoviKomentar("");
      ucitajSve();
    } catch (e) { setGreska(e.message); }
  }

  if (!prijava) return <div className="container">{greska ? <div className="greska">{greska}</div> : "Učitavanje..."}</div>;

  return (
    <div className="container">
      <h1>Prijava #{prijava.id}</h1>
      {greska && <div className="greska">{greska}</div>}

      <div className="kartica">
        <p><strong>Oprema:</strong> {prijava.oprema?.naziv} ({prijava.oprema?.lokacija})</p>
        <p><strong>Opis:</strong> {prijava.opis}</p>
        <p><strong>Prioritet:</strong> {prijava.prioritet}</p>
        <p><strong>Status:</strong> <span className={`oznaka ${prijava.status?.toLowerCase()}`}>{prijava.status}</span></p>
        <p><strong>Prijavio:</strong> {prijava.prijavio?.imePrezime}</p>
        <p><strong>Tehničar:</strong> {prijava.tehnicar?.imePrezime || "— nije dodeljen —"}</p>

        {jeTehnicarIliAdmin && (
          <div style={{ marginTop: 14, display: "flex", gap: 8, flexWrap: "wrap" }}>
            {!prijava.tehnicar && <button className="dugme" onClick={preuzmi}>Preuzmi prijavu</button>}
            {(SLEDECI_STATUSI[prijava.status] || []).map((s) => (
              <button key={s} className="dugme sekundarno" onClick={() => promeniStatus(s)}>
                Postavi status: {s}
              </button>
            ))}
          </div>
        )}
      </div>

      <h2>Istorija statusa</h2>
      <div className="kartica">
        {istorija.length === 0 && <p className="sitno">Još uvek nema promena statusa.</p>}
        {istorija.map((h) => (
          <p key={h.id} className="sitno">
            {h.stariStatus} → {h.noviStatus} · {h.promenio?.imePrezime} · {new Date(h.datumPromene).toLocaleString("sr-RS")}
          </p>
        ))}
      </div>

      <h2>Komentari</h2>
      <div className="kartica">
        {komentari.length === 0 && <p className="sitno">Nema komentara.</p>}
        {komentari.map((k) => (
          <p key={k.id}><strong>{k.autor?.imePrezime}:</strong> {k.tekst}
            <span className="sitno"> — {new Date(k.datum).toLocaleString("sr-RS")}</span>
          </p>
        ))}
        <form onSubmit={posaljiKomentar} style={{ marginTop: 12, display: "flex", gap: 8 }}>
          <input
            style={{ flex: 1 }}
            placeholder="Napiši komentar..."
            value={noviKomentar}
            onChange={(e) => setNoviKomentar(e.target.value)}
          />
          <button className="dugme" type="submit">Pošalji</button>
        </form>
      </div>
    </div>
  );
}
