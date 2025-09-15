import java.util.Scanner

class ScreenNavigator {
    private var scanner = Scanner(System.`in`)
    //список пунктов меню
    private val menuItems: MutableList<Pair<String, () -> Unit>> = mutableListOf()

    private var _n: Int = 1 // переменная для посчета пунктов меню
    val n: Int
        get() = _n

    fun addMenuItem(name: String, action: () -> Unit){
        menuItems.add(Pair(name, action))
        _n++
    }

    fun displayMenu(name: String){
        println(name)
        println("0. Выход") //присутствует в любом меню
        for(item in menuItems){
            println(item.first)
        }
    }

    fun getIntUserInput(): Int{
        print("Введите пункт меню: ")
        while(true){
            val input = getStringUserInput()
            try{
                return input.toInt()
            }
            catch(e: Exception){
                println("Неверный ввод. пожалуйста введите целое число.")
                print("Повторите ввод: ")
            }
        }

    }

    fun getStringUserInput(): String{
        while(true){
            val input = scanner.nextLine()
            if(input.isEmpty()) {
                println("Ввод не может быть пустым. Пожалуйста повторите опытку.")
                print("Повторите ввод: ")
            }
            else
                return input
        }
    }

    //многострочный ввод для текста заметок(чтобы закончить ввод необходимо ввести \end)
    fun getMultiLineUserInput(): String{
        val stringBuilder = StringBuilder()
        while(true){
            val input = scanner.nextLine()
            if(input.endsWith("\\end")) {
                stringBuilder.appendLine(input.removeSuffix("\\end").trim())
                if (stringBuilder.isEmpty() || stringBuilder.toString().trim().isEmpty()) {
                    println("Заметка не может быть пустой")
                    stringBuilder.clear()
                }
                else
                    break
            }
            else{
                stringBuilder.appendLine(input)
            }
        }
        return stringBuilder.toString()
    }

    //выполнение пункта меню
    fun executeSelection(selection: Int){
        if (selection in 1..menuItems.size) {
            menuItems[selection-1].second.invoke()
        }
        else{
            println("Такой пункт меню еще не добавлен. Пожалуйста, попробуйте снова.")
            executeSelection(getIntUserInput())
        }
    }

    //визуальное разделение экранов
    fun printSeparator(){
        println("-----------------------------------------------------")
    }
}