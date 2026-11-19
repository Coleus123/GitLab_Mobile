package com.example.project.viewmodel.projecttools

import com.example.project.dto.IssueDto
import com.example.project.dto.JobDto
import com.example.project.dto.PipelineDto

data class ProjectToolsUiState(
    val issues: List<IssueDto> = emptyList(),
    val pipelines: List<PipelineDto> = emptyList(),
    val jobs: List<JobDto> = emptyList(),
    val activeLoads: Int = 0
) {
    val isLoading: Boolean get() = activeLoads > 0
}
