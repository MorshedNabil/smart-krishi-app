package com.nabil.smartkrishi.data.mapper

import com.nabil.smartkrishi.data.local.entity.DistrictEntity
import com.nabil.smartkrishi.data.local.entity.DivisionEntity
import com.nabil.smartkrishi.data.local.entity.VillageEntity
import com.nabil.smartkrishi.data.remote.dto.DistrictDto
import com.nabil.smartkrishi.data.remote.dto.DivisionDto
import com.nabil.smartkrishi.data.remote.dto.VillageDto

// ============================================================================
// MAPPER FUNCTIONS: DTO -> Room Entity
// ============================================================================

fun DivisionDto.toEntity(): DivisionEntity {
    return DivisionEntity(
        id = id,
        name = name
    )
}

fun DistrictDto.toEntity(divisionId: Int, divisionName: String): DistrictEntity {
    return DistrictEntity(
        id = id,
        divisionId = divisionId,
        divisionName = divisionName,
        name = name
    )
}

fun VillageDto.toEntity(districtId: Int, districtName: String): VillageEntity {
    return VillageEntity(
        id = id,
        districtId = districtId,
        districtName = districtName,
        name = name
    )
}
