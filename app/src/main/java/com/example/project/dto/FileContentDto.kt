package com.example.project.dto

data class FileContentDto(
    val fileName: String,
    val filePath: String,
    val size: Long,
    val encoding: String,
    val content: String
)