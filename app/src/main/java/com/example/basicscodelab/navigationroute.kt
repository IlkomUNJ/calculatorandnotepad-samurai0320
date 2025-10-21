package com.example.basicscodelab

sealed class Screen(val route: String) {
    object Home : Screen("home")

    object Calculator : Screen("calculator")
    object NotepadScreen : Screen("editor")



}