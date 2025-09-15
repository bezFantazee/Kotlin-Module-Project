class NoteManager(
    private val screenNavigator: ScreenNavigator,
    private val notes: MutableSet<Note> = mutableSetOf() //список заметок архива
) {
    fun show(){
        screenNavigator.addMenuItem("${screenNavigator.n}. Создать заметку"){createNote()}
        // внесение уже существующих заметок
        for(note in notes){
            screenNavigator.addMenuItem("${screenNavigator.n}. ${note.nameValue}") {openNote(note)}
        }

        while(true){
            screenNavigator.printSeparator()
            screenNavigator.displayMenu("Список заметок")
            val selection = screenNavigator.getIntUserInput()
            screenNavigator.printSeparator()
            if(selection==0) return
            screenNavigator.executeSelection(selection)
        }
    }

    //чтобы закончить ввод необходимо ввсети \end
    private fun createNote(){
        print("Введите название заметки: ")
        val noteName = screenNavigator.getStringUserInput()
        println("Введите текст заметки(для окончания введите \\end):")
        val noteText = screenNavigator.getMultiLineUserInput()
        val note = Note(noteName, noteText)
        notes.add(note)
        screenNavigator.addMenuItem("${screenNavigator.n}. $noteName") {openNote(note)}
    }

    private fun openNote(note: Note) {
        screenNavigator.printSeparator()
        println("Содержимое заметки:")
        println(note.textValue)
    }
}