package com.studiopro.editor

import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Test
import java.io.File

class ModelTest {
    private fun clip(id: String, ms: Long, image: Boolean = false) =
        Clip(id = id, uri = "u", name = id, isImage = image, mime = "", sourceMs = ms)

    private val base = Project(clips = listOf(clip("a", 4000), clip("b", 6000)))

    @Test fun dividir_mantem_duracao_total() {
        val p = base.splitClip(5000)
        assertEquals(3, p.clips.size)
        assertEquals(10000, p.durationMs)
        assertEquals(1000, p.clips[1].outMs)
        assertEquals(1000, p.clips[2].inMs)
    }

    @Test fun dividir_na_borda_nao_altera() {
        assertSame(base, base.splitClip(4000))
        assertSame(base, base.splitClip(10000))
    }

    @Test fun dividir_imagem() {
        val p = Project(clips = listOf(clip("i", 3000, true))).splitClip(1000)
        assertEquals(listOf(1000L, 2000L), p.clips.map { it.durationMs })
    }

    @Test fun cortar_respeita_limites() {
        val c = base.trimClip("a", -50, 99999).clips[0]
        assertEquals(0, c.inMs)
        assertEquals(4000, c.outMs)
    }

    @Test fun mover_e_excluir() {
        assertEquals(listOf("b", "a"), base.moveClip("a", 1).clips.map { it.id })
        assertSame(base, base.moveClip("a", -1))
        assertEquals(6000, base.remove("a").durationMs)
    }

    @Test fun indice_pelo_tempo() {
        assertEquals(0, base.indexAt(3999))
        assertEquals(1, base.indexAt(4000))
        assertEquals(1, base.indexAt(10000))
        assertEquals(-1, Project().indexAt(0))
    }

    @Test fun dividir_audio() {
        val a = AudioItem(id = "m", uri = "u", name = "m", sourceMs = 8000, startMs = 1000)
        val p = Project(audios = listOf(a)).splitAudio("m", 3000)
        assertEquals(listOf(2000L, 6000L), p.audios.map { it.durationMs })
        assertEquals(3000, p.audios[1].startMs)
    }

    @Test fun desfazer_e_refazer() {
        val h = History(base)
        h.push(base.remove("a"))
        h.undo()
        assertEquals(base, h.current)
        h.redo()
        assertEquals(1, h.current.clips.size)
    }

    @Test fun faixas_sobrepostas() {
        assertEquals(listOf(0, 1, 0), lanes(listOf(0L to 100L, 50L to 150L, 100L to 200L)))
    }

    @Test fun resolucoes() {
        assertEquals(1080 to 1920, Aspect.VERTICAL.size(1080))
        assertEquals(1280 to 720, Aspect.HORIZONTAL.size(720))
        assertEquals(2160 to 2700, Aspect.PORTRAIT.size(2160))
    }

    @Test fun silencio_tem_tamanho_certo() {
        val f = File.createTempFile("sil", ".wav")
        writeSilenceWav(f, 1500)
        assertEquals(44L + 1500 * 192, f.length())
        f.delete()
    }
}
