package com.example.commentarybox.data.mapper

import com.example.commentarybox.data.remote.dto.PlayerDto
import com.example.commentarybox.domain.models.Player

fun PlayerDto.toDomain(): Player {
    return Player(
        id = id,
        name = fullname,
        imageUrl = image_path,
        role = position?.name ?: "Player",
        battingStyle = battingstyle,
        bowlingStyle = bowlingstyle,
        isCaptain = lineup.captain,
        isWicketKeeper = lineup.wicketkeeper,
        countryId = country_id
    )
}