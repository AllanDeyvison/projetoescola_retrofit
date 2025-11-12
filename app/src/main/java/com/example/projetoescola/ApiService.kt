package com.example.projetoescola
import retrofit2.http.*

interface ApiService {
    @GET("funcionarios")
    suspend fun listar(): List<Funcionario>
    @GET("funcionarios/{id}")
    suspend fun obter(@Path("id") id: Int): Funcionario
    @POST("funcionarios")
    suspend fun criar(@Body f: Funcionario): Map<String, String> // message
    @PUT("funcionarios/{id}")
    suspend fun atualizar(@Path("id") id: Int, @Body f: Funcionario): Map<String, String>
    @DELETE("funcionarios/{id}")
    suspend fun excluir(@Path("id") id: Int): Map<String, String>

    @GET("alunos")
    suspend fun listarAlunos(): List<Aluno>
    @GET("alunos/{id}")
    suspend fun obterAlunos(@Path("id") id: Int): Aluno
    @POST("alunos")
    suspend fun criarAlunos(@Body a: Aluno): Map<String, String> // message
    @PUT("alunos/{id}")
    suspend fun atualizarAlunos(@Path("id") id: Int, @Body a: Aluno): Map<String, String>
    @DELETE("alunos/{id}")
    suspend fun excluirAlunos(@Path("id") id: Int): Map<String, String>
}