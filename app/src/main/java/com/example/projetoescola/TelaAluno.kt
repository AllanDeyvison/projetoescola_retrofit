package com.example.projetoescola

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class TelaAluno : AppCompatActivity() {
    private val ui = CoroutineScope(Dispatchers.Main)
    private var itens = mutableListOf<String>()
    private lateinit var adaptador: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tela_aluno)

        // Mapeamento direto
        val edtId2: EditText = findViewById(R.id.edtId2)
        val edtNome2: EditText = findViewById(R.id.edtNome2)
        val edtEmail2: EditText = findViewById(R.id.edtEmail2)
        val edtTurma: EditText = findViewById(R.id.edtTurma)
        val btnSalvar: Button = findViewById(R.id.btnSalvar2)
        val btnAtualizar: Button = findViewById(R.id.btnAtualizar2)
        val btnExcluir: Button = findViewById(R.id.btnExcluir2)
        val btnListar: Button = findViewById(R.id.btnListar2)
        val lista: ListView = findViewById(R.id.lista2)


        adaptador = ArrayAdapter(this, android.R.layout.simple_list_item_1, itens)
        lista.adapter = adaptador

        // Botões
        btnSalvar.setOnClickListener {
            val a = Aluno(
                nome = edtNome2.text.toString(),
                email = edtEmail2.text.toString(),
                turma = edtTurma.text.toString(),
            )
            ui.launch {
                try {
                    withContext(Dispatchers.IO) { RetrofitClient.api.criarAlunos(a) }
                    toast("Cadastrado com sucesso")
                    limpar(edtId2, edtNome2, edtEmail2, edtTurma)
                    listar()
                } catch (e: Exception) {
                    toast("Erro ao salvar: ${e.message}")
                }
            }
        }

        btnAtualizar.setOnClickListener {
            val id = edtId2.text.toString().toIntOrNull()
            if (id == null) {
                toast("Informe um ID para atualizar")
                return@setOnClickListener
            }
            val a = Aluno(
                nome = edtNome2.text.toString(),
                email = edtEmail2.text.toString(),
                turma = edtTurma.text.toString()
            )
            ui.launch {
                try {
                    withContext(Dispatchers.IO) { RetrofitClient.api.atualizarAlunos(id, a) }
                    toast("Atualizado com sucesso")
                    limpar(edtId2, edtNome2, edtEmail2, edtTurma)
                    listar()
                } catch (e: Exception) {
                    toast("Erro ao atualizar: ${e.message}")
                }
            }
        }

        btnExcluir.setOnClickListener {
            val id = edtId2.text.toString().toIntOrNull()
            if (id == null) {
                toast("Informe um ID para excluir")
                return@setOnClickListener
            }
            ui.launch {
                try {
                    withContext(Dispatchers.IO) { RetrofitClient.api.excluirAlunos(id) }
                    toast("Excluído com sucesso")
                    limpar(edtId2, edtNome2, edtEmail2, edtTurma)
                    listar()
                } catch (e: Exception) {
                    toast("Erro ao excluir: ${e.message}")
                }
            }
        }

        btnListar.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            listar()
        }

        // já lista ao abrir
        listar()
    }

    private fun listar() {
        ui.launch {
            try {
                val dados = withContext(Dispatchers.IO) { RetrofitClient.api.listarAlunos() }
                itens.clear()
                dados.forEach { a ->
                    itens.add("#${a.id_aluno} - ${a.nome} | ${a.email} | ${a.turma}")
                }
                adaptador.notifyDataSetChanged()
            } catch (e: Exception) {
                toast("Erro ao listar: ${e.message}")
            }
        }
    }
    private fun limpar(vararg campos: EditText) {
        campos.forEach { it.setText("") }
    }
    private fun toast(msg: String) =
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
}