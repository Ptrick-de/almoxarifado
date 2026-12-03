import { partesDoNome } from '../utils/marca.js'

// Mostra o nome da empresa com as cores cadastradas (ou sem cor, se não houver).
export default function NomeEmpresa({ nome, cores }) {
  return (
    <>
      {partesDoNome(nome, cores).map((p, i) => (
        <span key={i} style={p.cor ? { color: p.cor } : undefined}>{p.texto}</span>
      ))}
    </>
  )
}
