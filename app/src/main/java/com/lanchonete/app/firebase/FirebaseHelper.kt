package com.lanchonete.app.firebase

import com.google.firebase.database.FirebaseDatabase
import com.lanchonete.app.models.Produto
import android.util.Log

object FirebaseHelper {
    fun cadastrarProduto(produto: Produto) {
        val db = FirebaseDatabase.getInstance().getReference("produtos")
        val id = db.push().key ?: return

        val novoProduto = produto.copy(id = id)
        db.child(id).setValue(novoProduto)
            .addOnSuccessListener { Log.d("Cadastro", "Produto cadastrado com sucesso!") }
            .addOnFailureListener { Log.e("Erro", "Erro ao cadastrar produto") }
    }
}
