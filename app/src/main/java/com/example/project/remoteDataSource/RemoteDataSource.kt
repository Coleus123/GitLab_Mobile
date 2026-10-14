package com.example.project.remoteDataSource

import com.example.project.dto.CommitDto
import com.example.project.dto.FileContentDto
import com.example.project.dto.FileDto
import com.example.project.dto.IssueDto
import com.example.project.dto.JobDto
import com.example.project.dto.MergeRequestDto
import com.example.project.dto.PipelineDto
import com.example.project.dto.ProjectDto
import com.example.project.dto.UserDto

interface RemoteDataSource {
    suspend fun getUser(id: Long): UserDto
    suspend fun getProjects(): List<ProjectDto>
    suspend fun getProject(id: Long): ProjectDto
    suspend fun getFiles(projectId: Long, ref: String): List<FileDto>
    suspend fun getFileContent(projectId: Long, filePath: String, ref: String): FileContentDto
    suspend fun getCommits(projectId: Long): List<CommitDto>
    suspend fun getMergeRequests(projectId: Long): List<MergeRequestDto>
    suspend fun getIssues(projectId: Long): List<IssueDto>
    suspend fun getPipelines(projectId: Long): List<PipelineDto>
    suspend fun getJobs(projectId: Long, pipelineId: Long): List<JobDto>
}