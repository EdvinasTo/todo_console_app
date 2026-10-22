package todo.repository

import todo.model.Identifiable

class InMemoryRepository<T : Identifiable> : Repository<T> {
    private val items = LinkedHashMap<Int, T>()
    private var counter = 0

    override fun all(): List<T> = items.values.toList()
    override fun find(id: Int): T? = items[id]
    override fun save(item: T) { items[item.id] = item }
    override fun remove(id: Int): Boolean = items.remove(id) != null
    override fun nextId(): Int = ++counter
}