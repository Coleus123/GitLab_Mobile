package com.example.project.feature.project.presentation.model



object ProjectReducer {

    fun ProjectUiState.startLoad() =
        copy(isLoading = true)

    fun ProjectUiState.finishLoad(project: ProjectUiState) =
        copy(
            name = project.name,
            pathWithNamespace = project.pathWithNamespace,
            statistics = project.statistics,
            description = project.description,
            visibility = project.visibility,
            starCount = project.starCount,
            lastActivityAt = project.lastActivityAt,
        )

    fun ProjectUiState.failed(error: String) =
        copy(error = error)

    fun ProjectUiState.effectHandled() = copy(effect = null)

    fun ProjectUiState.navigateToFiles() = copy(effect = ProjectUiEffect.NavigateToFiles)
    fun ProjectUiState.navigateToMergeRequests() = copy(effect = ProjectUiEffect.NavigateToMergeRequests)
    fun ProjectUiState.navigateToIssues() = copy(effect = ProjectUiEffect.NavigateToIssues)
    fun ProjectUiState.navigateToPipelines() = copy(effect = ProjectUiEffect.NavigateToPipelines)
}