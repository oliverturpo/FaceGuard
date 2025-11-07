package com.example.helloandroid.domain.repository

import android.graphics.Bitmap
import com.example.helloandroid.domain.model.FaceTemplate
import com.example.helloandroid.domain.model.FaceComparisonResult

interface FaceRepository {
    suspend fun detectFace(bitmap: Bitmap): Result<Boolean>
    suspend fun generateEmbedding(bitmap: Bitmap): Result<FaceTemplate>
    suspend fun compareFaces(template1: FaceTemplate, template2: FaceTemplate): FaceComparisonResult
    suspend fun saveFaceTemplate(template: FaceTemplate): Result<Unit>
    suspend fun getFaceTemplate(userId: String): Result<FaceTemplate?>
}
