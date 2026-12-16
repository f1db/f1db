package com.f1db.plugin.schema.mapper

import com.f1db.plugin.schema.single.Circuit
import com.f1db.plugin.schema.single.CircuitPreviousName
import org.mapstruct.AfterMapping
import org.mapstruct.Context
import org.mapstruct.Mapper
import org.mapstruct.Mapping
import org.mapstruct.MappingTarget
import com.f1db.plugin.schema.splitted.CircuitPreviousName as SplittedCircuitPreviousName

/**
 * The circuit previous name mapper.
 *
 * @author Marcel Overdijk
 */
@Mapper
interface CircuitPreviousNameMapper {

    @Mapping(target = "circuitId", ignore = true)
    fun toSplittedCircuitPreviousName(circuitPreviousName: CircuitPreviousName, @Context circuit: Circuit): SplittedCircuitPreviousName

    fun toSplittedCircuitPreviousNames(circuitPreviousNames: List<CircuitPreviousName>, @Context circuit: Circuit): List<SplittedCircuitPreviousName>

    @AfterMapping
    fun afterMapping(@MappingTarget splittedCircuitPreviousName: SplittedCircuitPreviousName, @Context circuit: Circuit) {
        splittedCircuitPreviousName.circuitId = circuit.id
    }
}
