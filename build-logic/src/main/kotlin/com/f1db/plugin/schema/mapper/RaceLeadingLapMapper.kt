package com.f1db.plugin.schema.mapper

import com.f1db.plugin.schema.single.LeadingLap
import com.f1db.plugin.schema.single.Race
import org.mapstruct.AfterMapping
import org.mapstruct.Context
import org.mapstruct.Mapper
import org.mapstruct.Mapping
import org.mapstruct.MappingTarget
import com.f1db.plugin.schema.splitted.LeadingLap as SplittedLeadingLap

/**
 * The leading lap mapper.
 *
 * @author Marcel Overdijk
 */
@Mapper
interface RaceLeadingLapMapper {

    @Mapping(target = "raceId", ignore = true)
    @Mapping(target = "year", ignore = true)
    @Mapping(target = "round", ignore = true)
    fun toSplittedLeadingLap(fastestLap: LeadingLap, @Context race: Race): SplittedLeadingLap

    fun toSplittedLeadingLaps(fastestLaps: List<LeadingLap>, @Context race: Race): List<SplittedLeadingLap>

    @AfterMapping
    fun afterMapping(@MappingTarget splittedFastestLap: SplittedLeadingLap, @Context race: Race) {
        splittedFastestLap.raceId = race.id
        splittedFastestLap.year = race.year
        splittedFastestLap.round = race.round
    }
}
