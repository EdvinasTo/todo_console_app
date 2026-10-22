package todo.repository

import todo.model.Identifiable

interface Repository<T : Identifiable> {
    fun all(): List<T>
    fun find(id: Int): T?
    fun save(item: T)
    fun remove(id: Int): Boolean
    fun nextId(): Int
}