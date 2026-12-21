package io.github.toolicious.labler.printer

/**
 * GOOJPRT PT-210 variant using the BLE print path already supported by the app, with its
 * 384-dot-wide head and continuous 58 mm receipt roll.
 */
object GoojprtProtocol : PrinterProtocol by PhomemoProtocol {

    const val HEAD_DOTS = 384
    const val DOTS_PER_MM = 8f
    const val PAPER_WIDTH_MM = 58

    override val family = PrinterFamily.GOOJPRT

    override val geometry = HeadGeometry(
        headDots = HEAD_DOTS,
        headDotsPerMm = DOTS_PER_MM,
        feedDotsPerMm = DOTS_PER_MM,
        bytesPerColumn = HEAD_DOTS / 8,
        minLengthMm = 10,
        maxLengthMm = 500,
        minTapeMm = PAPER_WIDTH_MM,
        maxTapeMm = PAPER_WIDTH_MM,
        tapeWidthsMm = listOf(PAPER_WIDTH_MM),
        diecutPresets = emptyList(),
    )

    override val ble = PhomemoProtocol.ble.copy(
        namePrefixes = listOf("PT-210", "PT210", "GOOJPRT"),
        nameSuffix = null,
        ignoreNameCase = true,
    )

    override val transport = PhomemoProtocol.transport.copy(
        chunkSize = PhomemoProtocol.transport.requestedMtu - TransportProfile.ATT_OVERHEAD,
        chunkDelayMs = 0L,
    )

    override val supportedMedia = setOf(MediaType.CONTINUOUS)

    override val statusQueries: StatusQueries? = null

    override val supportsDensity = false

    override val tunables = emptySet<Tunable>()

    override fun buildJob(image: MonoImage, media: MediaType, density: Int?): ByteArray {
        require(media in supportedMedia) { "$media is not supported by $family" }
        return PhomemoProtocol.buildJobForGeometry(image, media, null, geometry)
    }

    override fun withTuning(tuning: ProtocolTuning): PrinterProtocol {
        require(tuning.isEmpty) { "$family does not support protocol tuning" }
        return this
    }
}
