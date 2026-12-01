package com.ceej.common.expensetracker.data.remote.mapper

import com.ceej.common.domain.model.User
import com.ceej.common.expensetracker.data.remote.dto.UserDto

fun UserDto.toDomain(): User {
    return User(
        id = id,
        fullName = fullName,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}
