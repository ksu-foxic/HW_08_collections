data class Note(
    var noteId: Int = 0,
    var title: String,
    var text: String,
    val comments: MutableList<Comment> = mutableListOf()
)

data class Comment(
    val noteId: Int,
    var commentId: Int = 0,
    var message: String,
)

interface Service<T> {
    fun add(item: T)
    fun get(): List<T>
    fun delete(id: Int): Boolean
    fun getById(id: Int): T?
    fun edit(id: Int, editItem: T): T?
}

class NotesService : Service<Note> {
    private val notes = mutableListOf<Note>()
    private var nextId = 1

    override fun add(item: Note) {
        if (item.noteId == 0) {
            item.noteId = nextId++
        }
        notes.add(item)
    }

    override fun get(): List<Note> {
        return notes.toList()
    }

    override fun delete(id: Int): Boolean {
        return notes.removeIf { it.noteId == id }
    }

    override fun getById(id: Int): Note? {
        return notes.find { it.noteId == id }
    }

    override fun edit(id: Int, editItem: Note): Note? {
        val note = getById(id)
        if (note != null) {
            note.title = editItem.title
            note.text = editItem.text
        }
        return note
    }

    fun clear () {
        notes.clear()
        nextId = 1
    }
}

class CommentService(private val notesService: NotesService) : Service<Comment> {
    private val comments = mutableListOf<Comment>()
    private val deleteComments = mutableListOf<Comment>()
    private var nextId = 1

    override fun add(item: Comment) {
        val newComment = item.copy(commentId = nextId++)
        comments.add(newComment)
        notesService.getById(item.noteId)?.comments?.add(newComment)
    }

    override fun get(): List<Comment> {
        return comments.toList()
    }

    override fun delete(id: Int): Boolean {
        val comment = getById(id)?:return false
        comments.remove(comment)
        deleteComments.add(comment)
        notesService.getById(comment.noteId)?.comments?.removeIf { it.commentId == id }
        return true
    }

    override fun getById(id: Int): Comment? {
        return comments.find { it.commentId == id }
    }

    override fun edit(id: Int, editItem: Comment): Comment? {
        val comment = getById(id)
        if (comment != null) {
            comment.message = editItem.message
        }
        return comment
    }

    fun restoreComment(id: Int): Comment? {
        val deleted = deleteComments.find { it.commentId == id}
        return if (deleted != null) {
            comments.add(deleted)
            notesService.getById(deleted.noteId)?.comments?.add(deleted)
            deleteComments.remove(deleted)
            deleted
        } else null
    }

    fun clear() {
        comments.clear()
        deleteComments.clear()
        nextId = 1
    }

}

fun main() {
    val notesService = NotesService()
    val commentService = CommentService(notesService)

    val note1 = Note(title = "Задача1", text = "текст1")
    val note2 = Note(title = "Задача2", text = "текст2")
    notesService.add(note1)
    notesService.add(note2)

    println(notesService.get())

    val comment1 = Comment(noteId = 1, message = "Комментарий 1")
    val comment2 = Comment(noteId = 2, message = "Комментарий 2")
    commentService.add(comment1)
    commentService.add(comment2)

    println(notesService.get())

    commentService.edit(1, Comment(1, message = "Комментарий 1 новый"))
    println("Измененный комментарий:")
    println(notesService.get())

    println(commentService.get())
    println(commentService.getById(1))

    commentService.delete(1)
    notesService.delete(2)
    println(notesService.get())

    val note3 = Note(title = "Задача3", text = "текст3")
    notesService.add(note3)
    println(notesService.get())

    notesService.edit(3, Note(3, title = "обновленная Задача3", text = "обновленный текст3"))

    println(notesService.get())

    commentService.restoreComment(1)
    println(notesService.get())
}

