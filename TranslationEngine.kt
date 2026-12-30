package com.jsublive.app

import android.content.Context
import com.google.mlkit.nl.translate.TranslateLanguage
import com.google.mlkit.nl.translate.Translation
import com.google.mlkit.nl.translate.TranslatorOptions

object TranslationEngine {
    @Volatile private var translatorReady = false
    private val translator by lazy {
        Translation.getClient(
            TranslatorOptions.Builder()
                .setSourceLanguage(TranslateLanguage.JAPANESE)
                .setTargetLanguage(TranslateLanguage.THAI)
                .build()
        )
    }

    fun translate(context: Context, source: String, callback: (String) -> Unit) {
        translator.downloadModelIfNeeded()
            .addOnSuccessListener {
                translatorReady = true
                translator.translate(source)
                    .addOnSuccessListener(callback)
                    .addOnFailureListener { callback("แปลไม่สำเร็จ: ${it.localizedMessage ?: "ลองอีกครั้ง"}") }
            }
            .addOnFailureListener { callback("กำลังดาวน์โหลดโมเดลแปลภาษาไม่สำเร็จ กรุณาตรวจสอบอินเทอร์เน็ต") }
    }
}
