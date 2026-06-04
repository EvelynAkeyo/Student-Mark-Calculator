package com.example.studentmarkcalculator

class Student {


    private var name: String = ""
    private var test1: Int = 0
    private var test2: Int = 0

    constructor() {
        name = ""
        test1 = 0
        test2 = 0
    }

    constructor(n: String, t1: Int, t2: Int) {
        name = n
        test1 = t1
        test2 = t2
    }

    fun calcFinalMark(): Int {
        return (test1 + test2) / 2

    }
    fun calcFinalMark(): Int {
        return (test1 + test2) / 2

    }
}