// Nome da empresa colorido. "cores" vem do cadastro da empresa:
//   "#1D5FBF"            -> o nome todo nessa cor
//   "#D0222B,#111111"    -> a primeira palavra na primeira cor e o resto na segunda
// Sem cores (ou cor inválida), o nome aparece sem cor, como antes.

const HEX = /^#[0-9a-fA-F]{6}$/

export function lerCores(texto) {
  return String(texto || '').split(',').map((c) => c.trim()).filter((c) => HEX.test(c))
}

export function partesDoNome(nome, coresTexto) {
  if (!nome) return []
  const cores = lerCores(coresTexto)
  if (cores.length === 0) return [{ texto: nome, cor: null }]
  const espaco = nome.indexOf(' ')
  if (cores.length === 1 || espaco < 0) return [{ texto: nome, cor: cores[0] }]
  return [
    { texto: nome.slice(0, espaco), cor: cores[0] },
    { texto: nome.slice(espaco), cor: cores[1] },
  ]
}
