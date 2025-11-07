package com.example.helloandroid.domain.repository

import android.nfc.Tag
import com.example.helloandroid.domain.model.DNIData

interface DNIRepository {
    suspend fun readDNI(tag: Tag, dniNumber: String, pin: String): Result<DNIData>
    suspend fun verifyPIN(dniData: DNIData, pin: String): Boolean
    fun isNFCAvailable(): Boolean
}
