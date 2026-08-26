import { createContext, useContext, useState } from "react";
import { api } from "../api/client";

const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const [korisnik, setKorisnik] = useState(() => {
    const username = localStorage.getItem("username");
    const uloga = localStorage.getItem("uloga");
    return username ? { username, uloga } : null;
  });

  async function prijaviSe(username, lozinka) {
    const odgovor = await api.login(username, lozinka);
    localStorage.setItem("token", odgovor.token);
    localStorage.setItem("username", odgovor.username);
    localStorage.setItem("uloga", odgovor.uloga);
    setKorisnik({ username: odgovor.username, uloga: odgovor.uloga });
  }

  async function registrujSe(podaci) {
    const odgovor = await api.registracija(podaci);
    localStorage.setItem("token", odgovor.token);
    localStorage.setItem("username", odgovor.username);
    localStorage.setItem("uloga", odgovor.uloga);
    setKorisnik({ username: odgovor.username, uloga: odgovor.uloga });
  }

  function odjaviSe() {
    localStorage.removeItem("token");
    localStorage.removeItem("username");
    localStorage.removeItem("uloga");
    setKorisnik(null);
  }

  return (
    <AuthContext.Provider value={{ korisnik, prijaviSe, registrujSe, odjaviSe }}>
      {children}
    </AuthContext.Provider>
  );
}

export function useAuth() {
  return useContext(AuthContext);
}
