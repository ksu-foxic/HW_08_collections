import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class ServiceTests {

    private lateinit var noteservice: NotesService
    private lateinit var commentService: CommentService

    @Before
    fun clearBeforeTest() {

        noteservice = NotesService()
        commentService = CommentService(noteservice)

        noteservice.clear()
        commentService.clear()
    }

    @Test
    fun addNote() {
        val note = Note(title = "Задача1", text = "текст1")
        noteservice.add(note)

        assertEquals(1, noteservice.get().size)
        assertEquals("текст1", note.text)
    }

    @Test
    fun addComment() {
        val comment = Comment(1, message = "Комментарий1")
        commentService.add(comment)

        assertEquals(1, commentService.get().size)
        assertEquals("Комментарий1", comment.message)
    }

    @Test
    fun getNote() {
        val note = Note(title = "Задача1", text = "текст1")
        noteservice.add(note)
        val getNote = noteservice.get()

        assertFalse(getNote.isEmpty())
    }

    @Test
    fun getComment() {
        val comment = Comment(1, message = "Комментарий1")
        commentService.add(comment)
        val getComment = commentService.get()

        assertFalse(getComment.isEmpty())
    }

    @Test
    fun deleteNoteTrue() {
        val note1 = Note(title = "Задача1", text = "текст1")
        val note2 = Note(title = "Задача2", text = "текст2")
        noteservice.add(note1)
        noteservice.add(note2)

        val result = noteservice.delete(1)
      assertTrue(result)
    }

    @Test
    fun deleteNoteFalse() {
        val note1 = Note(title = "Задача1", text = "текст1")
        val note2 = Note(title = "Задача2", text = "текст2")
        noteservice.add(note1)
        noteservice.add(note2)

        val result = noteservice.delete(12)
        assertFalse(result)
    }

    @Test
    fun deleteCommentTrue() {
        val comment1 = Comment(1, message = "Комментарий1")
        val comment2 = Comment(2, message = "Комментарий2")

        commentService.add(comment1)
        commentService.add(comment2)

        val result = commentService.delete(1)
        assertTrue(result)
    }

    @Test
    fun deleteCommentFalse() {
        val comment1 = Comment(1, message = "Комментарий1")
        val comment2 = Comment(2, message = "Комментарий2")

        commentService.add(comment1)
        commentService.add(comment2)

        val result = commentService.delete(12)
        assertFalse(result)
    }

    @Test
    fun getByIdNote() {
        val note = Note(title = "Задача1", text = "текст1")
        noteservice.add(note)

        assertEquals(note.noteId, 1)
    }

    @Test
    fun getByIdComment() {
        val comment = Comment(1, message = "Комментарий1")
        commentService.add(comment)

        assertEquals(comment.noteId, 1)
    }

    @Test
    fun editNote() {
        val note = Note(title = "Задача1", text = "текст1")
        noteservice.add(note)
        noteservice.edit(1, Note(1, title = "обновленная Задача3", text = "обновленный текст3"))

        assertEquals(note.title, "обновленная Задача3")
    }
}