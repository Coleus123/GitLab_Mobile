package com.example.project.viewmodel.project

import com.example.project.dto.CommitDto
import com.example.project.dto.FileContentDto
import com.example.project.dto.FileDto
import com.example.project.dto.ProjectDto

data class ProjectUiState(
    val project: ProjectDto? = null,
    val files: List<FileDto> = emptyList(),
    val fileContent: FileContentDto? = null,
    val commits: List<CommitDto> = emptyList(),
    val activeLoads: Int = 0
) {
    val isLoading: Boolean get() = activeLoads > 0
}
