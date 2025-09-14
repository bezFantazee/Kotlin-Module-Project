class ArchiveManager(
    private val screenNavigator: ScreenNavigator
) {
    private val archives: MutableSet<Archive> = mutableSetOf() //список созданных архивов
    fun show(){
        screenNavigator.addMenuItem("${screenNavigator.n}. Создать архив") {createArchive()}

        while(true){
            screenNavigator.printSeparator()
            screenNavigator.displayMenu("Список архивов")
            val selection = screenNavigator.getIntUserInput()
            screenNavigator.printSeparator()
            if(selection==0) return
            screenNavigator.executeSelection(selection)
        }
    }

    private fun createArchive(){
        print("Введите название архива: ")
        val archiveName: String = screenNavigator.getStringUserInput()
        val archive = Archive(archiveName)
        archives.add(archive)
        screenNavigator.addMenuItem("${screenNavigator.n}. $archiveName") {openArchive(archive)}
    }

    private fun openArchive(archive: Archive){
        val noteManager = NoteManager(ScreenNavigator(), archive.notesValue)
        noteManager.show()
    }
}