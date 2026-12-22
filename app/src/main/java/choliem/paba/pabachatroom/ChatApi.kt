package choliem.paba.pabachatroom

data class ChatMessage(
    val id: String? = null,
    val sender: String,
    val message: String,
    val color: String = "#DBEAFE"
)

data class ActiveUser(
    val id: String? = null,
    val username: String
)
