package com.f1db.plugin.reader.databind

import com.f1db.plugin.schema.single.LeadingLap
import com.fasterxml.jackson.databind.util.StdConverter

/**
 * The leading lap converter.
 *
 * @author Marcel Overdijk
 */
class LeadingLapConverter : StdConverter<LeadingLap, LeadingLap>() {

    override fun convert(leadingLap: LeadingLap): LeadingLap {
        leadingLap.positionNumber = leadingLap.positionText.toIntOrNull()
        return leadingLap
    }
}
