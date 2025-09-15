data class Archive(
    private val name: String,
    private val notes: MutableSet<Note> = mutableSetOf()
) {
    val notesValue: MutableSet<Note>
        get() = notes
}