package com.example.project.remoteDataSource

import com.example.project.dto.*
import kotlinx.coroutines.delay
import java.io.IOException
import kotlin.random.Random
import kotlin.time.Duration.Companion.seconds

class FakeRemoteDataSource : RemoteDataSource {

    override suspend fun getUser(id: Long): UserDto {
        simulateNetwork()
        return UserDto(id, "user$id", "User $id", null)
    }

    override suspend fun getProjects(): List<ProjectDto> {
        simulateNetwork()
        return listOf(ProjectDto(1, "Project", "description", "https://gitlab.com"))
    }

    override suspend fun getProject(id: Long): ProjectDto {
        simulateNetwork()
        return ProjectDto(id, "Project $id", "description", "https://gitlab.com/$id")
    }

    override suspend fun getFiles(projectId: Long, ref: String): List<FileDto> {
        simulateNetwork()
        return listOf(FileDto("README.md", "docs/README.md", "blob"))
    }

    override suspend fun getFileContent(
        projectId: Long,
        filePath: String,
        ref: String
    ): FileContentDto {
        simulateNetwork()
        return FileContentDto(filePath, filePath, 100, "base64", "IyBNeSBQcm9qZWN0")
    }

    override suspend fun getCommits(projectId: Long): List<CommitDto> {
        simulateNetwork()
        return listOf(CommitDto("123", "Test commit", "Alexandr", "2026-12-10"))
    }

    override suspend fun getMergeRequests(projectId: Long): List<MergeRequestDto> {
        simulateNetwork()
        return listOf(
            MergeRequestDto(
                1, 1, "MR", "opened",
                "TestBranch1", "TestBranch2",
                UserDto(1, "username", "name", null)
            )
        )
    }

    override suspend fun getIssues(projectId: Long): List<IssueDto> {
        simulateNetwork()
        return listOf(
            IssueDto(
                1, 1, "Issue", "opened",
                UserDto(1, "username", "name", null)
            )
        )
    }

    override suspend fun getPipelines(projectId: Long): List<PipelineDto> {
        simulateNetwork()
        return listOf(PipelineDto(1, "success", "main"))
    }

    override suspend fun getJobs(projectId: Long, pipelineId: Long): List<JobDto> {
        simulateNetwork()
        return listOf(JobDto(1, "build", "build", "success"))
    }

    private suspend fun simulateNetwork() {
        delay(1.seconds)
        if (Random.nextInt(10) < 3) throw IOException()
    }
}