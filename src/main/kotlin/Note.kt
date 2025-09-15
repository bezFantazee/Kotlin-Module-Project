data class Note(
    private val name: String,
    private var text: String
) {
    val nameValue
        get() = name
    val textValue
        get()=text
}