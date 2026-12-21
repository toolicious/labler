package io.github.toolicious.labler.printer

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertSame

class GoojprtProtocolTest {

    @Test
    fun `PT-210 uses a 48 millimeter head and continuous receipt stock`() {
        assertEquals(384, GoojprtProtocol.geometry.headDots)
        assertEquals(48, GoojprtProtocol.geometry.dotsToMm(GoojprtProtocol.HEAD_DOTS))
        assertEquals(listOf(58), GoojprtProtocol.geometry.tapeWidthsMm)
        assertEquals(setOf(MediaType.CONTINUOUS), GoojprtProtocol.supportedMedia)
    }

    @Test
    fun `PT-210 name resolves to its own family`() {
        assertSame(GoojprtProtocol, PrinterProtocols.matchName("PT-210_1234"))
        assertSame(GoojprtProtocol, PrinterProtocols.matchName("goojprt"))
    }

    @Test
    fun `PT-210 transport uses full negotiated writes without Phomemo pacing`() {
        assertEquals(182, GoojprtProtocol.transport.chunkSize)
        assertEquals(0L, GoojprtProtocol.transport.chunkDelayMs)
        assertEquals(96, PhomemoProtocol.transport.chunkSize)
        assertEquals(30L, PhomemoProtocol.transport.chunkDelayMs)
    }

    @Test
    fun `PT-210 job raster uses 48 bytes per column`() {
        val image = MonoImage.blank(8, GoojprtProtocol.HEAD_DOTS)

        val job = GoojprtProtocol.buildJob(image, MediaType.CONTINUOUS)

        assertEquals(8 * 48, image.bytesPerColumn * image.width)
        assertEquals(48, job[26].toInt() and 0xFF)
        assertEquals(8, job[28].toInt() and 0xFF)
        assertEquals(421, job.size)
        assertFailsWith<IllegalArgumentException> {
            GoojprtProtocol.buildJob(
                MonoImage.blank(8, PhomemoProtocol.HEAD_DOTS),
                MediaType.CONTINUOUS,
            )
        }
    }
}
