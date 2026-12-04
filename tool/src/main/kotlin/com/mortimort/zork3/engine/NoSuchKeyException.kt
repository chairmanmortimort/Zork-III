package com.mortimort.zork3.engine

internal class NoSuchKeyException : Exception {
    constructor() : super()
    constructor(s: String) : super(s)
}
