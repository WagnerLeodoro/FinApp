package com.wagnerleodoro.finapp

object OperationsRepository {
    private val operations = mutableListOf<Operations>()

    fun addOperation(operation: Operations) {
        operations.add(operation)
    }
    fun getOperations(): List<Operations> {
        return operations
    }
}