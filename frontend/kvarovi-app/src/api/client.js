const BASE_URL = "http://localhost:8081/api";

function getToken() {
  return localStorage.getItem("token");
}

async function zahtev(putanja, opcije = {}) {
  const token = getToken();
  const headers = {
    "Content-Type": "application/json",
    ...(token ? { Authorization: `Bearer ${token}` } : {}),
    ...opcije.headers,
  };

  const odgovor = await fetch(`${BASE_URL}${putanja}`, { ...opcije, headers });

  if (!odgovor.ok) {
    let poruka = `Greška ${odgovor.status}`;
    try {
      const telo = await odgovor.json();
      poruka = telo.poruka || poruka;
    } catch (_) {
      // odgovor nije JSON, koristi podrazumevanu poruku
    }
    throw new Error(poruka);
  }

  if (odgovor.status === 204) return null;
  return odgovor.json();
}

export const api = {
  login: (username, lozinka) =>
    zahtev("/auth/login", { method: "POST", body: JSON.stringify({ username, lozinka }) }),

  registracija: (podaci) =>
    zahtev("/auth/registracija", { method: "POST", body: JSON.stringify(podaci) }),

  sveOpreme: () => zahtev("/oprema"),

  dodajOpremu: (oprema) => zahtev("/oprema", { method: "POST", body: JSON.stringify(oprema) }),

  obrisiOpremu: (id) => zahtev(`/oprema/${id}`, { method: "DELETE" }),

  svePrijave: () => zahtev("/prijave"),

  jednaPrijava: (id) => zahtev(`/prijave/${id}`),

  kreirajPrijavu: (podaci) => zahtev("/prijave", { method: "POST", body: JSON.stringify(podaci) }),

  preuzmiPrijavu: (id) => zahtev(`/prijave/${id}/preuzmi`, { method: "POST" }),

  promeniStatus: (id, noviStatus) =>
    zahtev(`/prijave/${id}/status`, { method: "PUT", body: JSON.stringify({ noviStatus }) }),

  dodajKomentar: (id, tekst) =>
    zahtev(`/prijave/${id}/komentari`, { method: "POST", body: JSON.stringify({ tekst }) }),

  komentari: (id) => zahtev(`/prijave/${id}/komentari`),

  istorija: (id) => zahtev(`/prijave/${id}/istorija`),

  statistika: () => zahtev("/statistika/pregled"),
};
