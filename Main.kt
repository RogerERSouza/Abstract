open class Post(val autor: String, val timestamp: Long, var vizualicacoes: Int = 0) {

    val id: Int

    companion object {
        private var contadorId = 0
    }

    init {
        contadorId++
        id = contadorId
    }

    open fun formatarParaFeed(): String {
        return "Post genérico do $autor"
    }

    open fun exibirConteudo() {
        println("@$autor em $timestamp")
    }

    var curtidas: Int = 0
        private set

    fun curtir() {
        curtidas++
    }

    open fun calcularRelevancia(): Int {
        return vizualicacoes
    }
}

// ------------------------

class PostTexto(
    autor: String,
    var conteudo: String
) : Post(autor, System.currentTimeMillis()) {

    override fun exibirConteudo() {
        println("$conteudo de @$autor em $timestamp")
    }

    override fun formatarParaFeed(): String {
        return "Texto: $conteudo - por $autor"
    }
}

// ------------------------

class PostVideo(
    autor: String,
    val urlVideo: String,
    val duracaoSegundos: Int
) : Post(autor, System.currentTimeMillis()) {

    override fun exibirConteudo() {
        println("Vídeo de @$autor: $urlVideo (${duracaoSegundos}s)")
    }

    override fun formatarParaFeed(): String {
        return "Vídeo de $autor (${duracaoSegundos}s)"
    }
}

// ------------------------

class PostFoto(autor: String, val filtro: String) : Post(autor, System.currentTimeMillis()) {

    override fun exibirConteudo() {
        println("Foto com filtro $filtro de @$autor em $timestamp")
    }

    override fun formatarParaFeed(): String {
        return "Foto com filtro $filtro - por $autor"
    }
}

class PostPatrocinado(autor:String, vizualicacoes: Int, val investimento: Int): Post(autor, System.currentTimeMillis(), vizualicacoes) {
    override fun calcularRelevancia(): Int {
        return vizualicacoes + (investimento * 2)
    }
}

data class PostInfo(val id: Int, val titulo: String, val conteudo: String) {
}

interface Clicavel {
    fun aoClicar()
}

class BotaoCurtir : Clicavel {
    override fun aoClicar() {
        println("Animação de coração")
    }
}

class PostCard(val usuario: String) : Clicavel {
    override fun aoClicar() {
        println("Abrindo perfil de $usuario")
    }
}

fun gerenciarClique(elemento: Clicavel) {
    elemento.aoClicar()
}





// ------------------------

fun main() {

    val feed: List<Post> = listOf(
        PostTexto("Ana", "Aprendendo Kotlin"),
        PostFoto("Samuel", "nenhum",),
        PostTexto("Bruno", "API em Python"),
        PostVideo("Dev_Mobile", "https://video.mp4", 60)
    )

    println("--- Feed (formatação) ---")
    for (p in feed) {
        println(p.formatarParaFeed())
    }

    println("\n--- Simulando feed Mobile ---")
    feed.forEach { post ->
        post.exibirConteudo()
        println("ID: ${post.id}")
        println("----------------------")
    }

    val meuPost = Post("Professor_kotlin", System.currentTimeMillis())
    meuPost.curtir()
    println("\nPost de ${meuPost.autor} tem ${meuPost.curtidas} curtidas.")

    val listaFeed: List<Post> = listOf(
        PostTexto("João", "Olá mundo!"),
        PostFoto("Maria", "Sépia")
    )

    for (p in listaFeed) {
        println(p.formatarParaFeed())
    }

    val p1 = Post("User1", System.currentTimeMillis(), 100)
    val p2 = PostPatrocinado("EmpresaX", 100, 50)

    println("Relevância P1: ${p1.calcularRelevancia()}")
    println("Relevância P2: ${p2.calcularRelevancia()}")

    val postA = PostInfo(1, "Novo App", "Lançamos hoje!")
    val postB = PostInfo(1, "Novo App", "Lançamos hoje!")
    if (postA == postB) {
        println("Sucesso: Os posts são idênticos em conteúdo.")
    } else {
        println("Erro: Os posts são considerados diferentes (falta transformar em data class).")
    }

    val postC = postA.copy(titulo = "Versão 2.0")
    println(postC)

    val curtida = BotaoCurtir()
    val post = PostCard("AndroidDev")

    gerenciarClique(curtida)
    gerenciarClique(post)


}