package com.example.helloandroid.domain.model

data class FaceTemplate(
    val userId: String,
    val embeddings: FloatArray,
    val createdAt: Long
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false
        other as FaceTemplate
        return userId == other.userId && embeddings.contentEquals(other.embeddings)
    }

    override fun hashCode(): Int {
        var result = userId.hashCode()
        result = 31 * result + embeddings.contentHashCode()
        return result
    }
}

data class FaceComparisonResult(
    val similarity: Float,
    val isMatch: Boolean
)
