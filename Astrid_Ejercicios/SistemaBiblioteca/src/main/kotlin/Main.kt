package org.example

//TIP Para <b>Ejecutar</b> el código, presione <shortcut actionId="Run"/> o
// haga clic en el icono <icon src="AllIcons.Actions.Execute"/> en el margen.
fun main() {
    val name = "Kotlin"
    //TIP Presione <shortcut actionId="ShowIntentionActions"/> con el cursor en el texto resaltado
    // para ver cómo IntelliJ IDEA sugiere arreglarlo.
    println("Hello, " + name + "!")

    for (i in 1..5) {
        //TIP Presione <shortcut actionId="Debug"/> para comenzar a depurar su código. Hemos establecido un <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
        // para usted, pero siempre puede agregar más presionando <shortcut actionId="ToggleLineBreakpoint"/>.
        println("i = $i")
    }
}