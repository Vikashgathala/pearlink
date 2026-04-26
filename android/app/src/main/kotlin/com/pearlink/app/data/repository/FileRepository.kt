package com.pearlink.app.data.repository

import com.pearlink.app.data.remote.GrpcClient
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FileRepository @Inject constructor(private val grpcClient: GrpcClient) {
    suspend fun listDirectory(path: String): List<FileEntry> {
        return listOf(
            FileEntry("DCIM", "/storage/emulated/0/DCIM", true, 0),
            FileEntry("Downloads", "/storage/emulated/0/Download", true, 0),
            FileEntry("Documents", "/storage/emulated/0/Documents", true, 0),
            FileEntry("Pictures", "/storage/emulated/0/Pictures", true, 0),
            FileEntry("Music", "/storage/emulated/0/Music", true, 0),
        )
    }
}

data class FileEntry(
    val name: String,
    val path: String,
    val isDirectory: Boolean,
    val size: Long
)
