import { Navigate } from "react-router-dom";
import { useAuth } from "../context/AuthContext";

export default function RequireAuth({ children, dozvoljeneUloge }) {
  const { korisnik } = useAuth();

  if (!korisnik) {
    return <Navigate to="/login" replace />;
  }

  if (dozvoljeneUloge && !dozvoljeneUloge.includes(korisnik.uloga)) {
    return <div className="container"><div className="greska">Nemaš dozvolu za pristup ovoj stranici.</div></div>;
  }

  return children;
}
