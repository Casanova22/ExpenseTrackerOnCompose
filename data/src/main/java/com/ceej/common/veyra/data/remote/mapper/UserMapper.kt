package com.ceej.common.veyra.data.remote.mapper

import com.ceej.common.domain.model.User
import com.ceej.common.veyra.data.remote.dto.UserDto

fun com.ceej.common.veyra.data.remote.dto.UserDto.toDomain(): User {
    return User(
        id = id,
        fullName = fullName,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}
