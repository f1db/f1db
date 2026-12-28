package com.f1db.plugin.writer.sql.mapper

import com.f1db.plugin.schema.splitted.CircuitPreviousName
import com.f1db.plugin.writer.sql.tables.records.CircuitPreviousNameRecord
import org.jooq.RecordUnmapper
import org.mapstruct.Mapper
import org.mapstruct.Mapping

/**
 * The circuit previous name mapper.
 *
 * @author Marcel Overdijk
 */
@Mapper(config = BaseMapperConfig::class)
interface CircuitPreviousNameMapper : RecordUnmapper<CircuitPreviousName, CircuitPreviousNameRecord> {

    @Mapping(target = "nameNormalized", source = "name", qualifiedByName = ["normalize"])
    @Mapping(target = "fullNameNormalized", source = "fullName", qualifiedByName = ["normalize"])
    override fun unmap(source: CircuitPreviousName): CircuitPreviousNameRecord

    fun unmap(sources: List<CircuitPreviousName>): List<CircuitPreviousNameRecord>
}
