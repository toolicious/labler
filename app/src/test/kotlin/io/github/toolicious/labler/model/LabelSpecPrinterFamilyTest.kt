package io.github.toolicious.labler.model

import io.github.toolicious.labler.printer.MediaType
import io.github.toolicious.labler.printer.PrinterFamily
import io.github.toolicious.labler.data.SavedPrinter
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LabelSpecPrinterFamilyTest {

    @Test
    fun `GOOJPRT labels use the full 48 millimeter print head`() {
        val spec = LabelSpec.forFamily(PrinterFamily.GOOJPRT)

        assertEquals(384, spec.printHeightPx)
        assertEquals(48, spec.geometry.dotsToMm(spec.printHeightPx))
        assertEquals(58, spec.tapeWidthMm)
        assertEquals(MediaType.CONTINUOUS, spec.media)
        assertTrue(spec.autoLength)
    }

    @Test
    fun `a saved PT-210 overrides its old fallback family`() {
        val saved = SavedPrinter("address", "PT-210_1234", PrinterFamily.PHOMEMO)

        assertEquals(PrinterFamily.GOOJPRT, saved.effectiveFamily)
    }
}
