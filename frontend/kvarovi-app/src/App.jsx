import { Routes, Route, Navigate } from "react-router-dom";
import Navbar from "./components/Navbar";
import RequireAuth from "./components/RequireAuth";
import Login from "./pages/Login";
import Registracija from "./pages/Registracija";
import PrijaveLista from "./pages/PrijaveLista";
import NovaPrijava from "./pages/NovaPrijava";
import DetaljPrijave from "./pages/DetaljPrijave";
import Statistika from "./pages/Statistika";
import Oprema from "./pages/Oprema";

export default function App() {
  return (
    <>
      <Navbar />
      <Routes>
        <Route path="/" element={<Navigate to="/prijave" replace />} />
        <Route path="/login" element={<Login />} />
        <Route path="/registracija" element={<Registracija />} />

        <Route path="/prijave" element={<RequireAuth><PrijaveLista /></RequireAuth>} />
        <Route path="/prijave/nova" element={<RequireAuth><NovaPrijava /></RequireAuth>} />
        <Route path="/prijave/:id" element={<RequireAuth><DetaljPrijave /></RequireAuth>} />

        <Route
          path="/statistika"
          element={
            <RequireAuth dozvoljeneUloge={["TEHNICAR", "ADMIN"]}>
              <Statistika />
            </RequireAuth>
          }
        />
        <Route
          path="/oprema"
          element={
            <RequireAuth dozvoljeneUloge={["ADMIN"]}>
              <Oprema />
            </RequireAuth>
          }
        />

        <Route path="*" element={<div className="container">Stranica ne postoji.</div>} />
      </Routes>
    </>
  );
}
