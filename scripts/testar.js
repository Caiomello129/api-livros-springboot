const assert = require('node:assert/strict');
const fs = require('node:fs');
const path = require('node:path');
const base = process.argv[2] || 'http://localhost:8080';
const registros = [];
const novo = { titulo: 'A Sociedade do Anel', autor: 'J. R. R. Tolkien', ano: 1954, genero: 'Fantasia' };
const alterado = { titulo: 'O Hobbit — Edição revisada', autor: 'J. R. R. Tolkien', ano: 1937, genero: 'Fantasia' };

async function testar(numero, metodo, rota, corpo, status, verificar) {
    const resposta = await fetch(base + rota, {
        method: metodo,
        headers: corpo ? { 'Content-Type': 'application/json' } : {},
        body: corpo ? JSON.stringify(corpo) : undefined,
        signal: AbortSignal.timeout(10000)
    });
    const texto = await resposta.text();
    let dados = texto;
    try { dados = JSON.parse(texto); } catch {}
    const registro = { numero, metodo, rota, corpo, status: resposta.status, dados, ok: false };
    registros.push(registro);
    assert.equal(resposta.status, status);
    if (verificar) verificar(dados);
    registro.ok = true;
    console.log(`${numero}. ${metodo} ${rota}: ${resposta.status} OK`);
    return dados;
}

async function executar() {
    const inicial = await testar(1, 'GET', '/livros', null, 200, d => {
        assert.equal(d.quantidade, 3);
        assert.equal(d.livros.length, 3);
        assert.deepEqual(d.livros.map(({titulo, autor, ano, genero}) => [titulo, autor, ano, genero]), [
            ['Harry Potter e a Pedra Filosofal', 'J. K. Rowling', 1997, 'Fantasia'],
            ['O Hobbit', 'J. R. R. Tolkien', 1937, 'Fantasia'],
            ['Dom Casmurro', 'Machado de Assis', 1899, 'Romance']
        ]);
    });
    const hobbit = inicial.livros[1].id;
    const dom = inicial.livros[2].id;
    const criado = await testar(2, 'POST', '/livros', novo, 201, d => {
        assert.ok(d.id);
        assert.equal(d.titulo, novo.titulo);
    });
    await testar(3, 'GET', '/livros', null, 200, d => {
        assert.equal(d.quantidade, 4);
        assert.ok(d.livros.some(l => l.id === criado.id && l.titulo === novo.titulo));
    });
    await testar(4, 'PUT', `/livros/${hobbit}`, alterado, 200, d => {
        assert.equal(d.id, hobbit);
        assert.equal(d.titulo, alterado.titulo);
    });
    await testar(5, 'GET', '/livros', null, 200, d => {
        assert.ok(d.livros.some(l => l.id === hobbit && l.titulo === alterado.titulo));
    });
    await testar(6, 'DELETE', `/livros/${dom}`, null, 204);
    await testar(7, 'GET', '/livros', null, 200, d => {
        assert.equal(d.quantidade, 3);
        assert.ok(!d.livros.some(l => l.id === dom));
    });
    await testar(8, 'PUT', '/livros/9999', novo, 404, d => assert.ok(d.mensagem));
    await testar(9, 'DELETE', '/livros/9999', null, 404, d => assert.ok(d.mensagem));
    await testar(10, 'POST', '/livros', { autor: novo.autor, ano: novo.ano, genero: novo.genero }, 400, d => assert.ok(d.mensagem));
}

function salvar() {
    const linhas = ['# Evidências dos testes', '', `Execução: ${new Date().toISOString()}`, `API: ${base}`, '', `Resultado: ${registros.filter(r => r.ok).length}/10 testes aprovados.`, ''];
    for (const r of registros) {
        linhas.push(`## ${r.numero}. ${r.metodo} ${r.rota}`, '', `Status HTTP: ${r.status} — ${r.ok ? 'Aprovado' : 'Falhou'}`, '');
        if (r.corpo) linhas.push('Requisição:', '```json', JSON.stringify(r.corpo, null, 2), '```', '');
        linhas.push('Resposta:', '```json', r.dados === '' ? '(sem conteúdo)' : JSON.stringify(r.dados, null, 2), '```', '');
    }
    const pasta = path.join(__dirname, '../docs');
    fs.mkdirSync(pasta, { recursive: true });
    fs.writeFileSync(path.join(pasta, 'testes.md'), linhas.join('\n'), 'utf8');
    console.log('Evidências salvas em docs/testes.md');
}

executar().catch(erro => {
    console.error('Teste interrompido:', erro.message);
    process.exitCode = 1;
}).finally(salvar);
