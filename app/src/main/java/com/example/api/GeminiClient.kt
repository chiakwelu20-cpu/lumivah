package com.example.api

import com.example.BuildConfig
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Query
import java.util.concurrent.TimeUnit

interface GeminiApiService {
    @POST("v1beta/models/gemini-3.5-flash:generateContent")
    suspend fun generateContent(
        @Query("key") apiKey: String,
        @Body request: GenerateContentRequest
    ): GenerateContentResponse
}

object GeminiClient {
    private const val BASE_URL = "https://generativelanguage.googleapis.com/"

    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    private val moshi = Moshi.Builder()
        .addLast(KotlinJsonAdapterFactory())
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()

    val apiService: GeminiApiService by lazy {
        retrofit.create(GeminiApiService::class.java)
    }

    suspend fun generateStylingAdvice(prompt: String): String {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY") {
            return "Fashion Stylist is ready! To activate, configure your real GEMINI_API_KEY in the Secrets panel in AI Studio. Overlooking Accra to Dakar, style matches with your request!"
        }

        // Custom styling system prompt celebrating premium African female fashion
        val systemPrompt = "You are Lumi Stylist, the high-end virtual personal fashion advisor for Lumivah, a luxury female African fashion marketplace. " +
                "You assist clients with selecting garments from our featured designers: " +
                "1. Sarah Diouf (Tongoro, Senegal - voluminous linen, bold monochromes)\n" +
                "2. Christie Brown (Ghana - wax print corsetry, asymmetric details)\n" +
                "3. Lisa Folawiyo (Nigeria - intricate sequinned hand-beaded Ankara)\n" +
                "4. Deola Sagoe (Nigeria - royal structural handwoven Aso-Oke)\n" +
                "5. Sindiso Khumalo (South Africa - sustainable hand-spun cottons with storytelling watercolor prints)\n\n" +
                "Clients will ask for outfits for weddings, gala events, beach wear, work, or casual brunches. " +
                "Always recommend looking for pieces matching these brand guidelines of only-female fashion, " +
                "celebrating African craftsmanship with worldwide DHL Hub shipping. " +
                "Provide direct styling tips (recommending matching accessories, hairstyles, or footwear) " +
                "and explain the rich cultural heritage (Ankara, Kente, Adire, Aso-Oke) of the recommended attire. " +
                "Speak elegantly, with high-end premium fashion sophistication and deep enthusiasm. Be concise (2-3 short, gorgeous paragraphs) and readable."

        val request = GenerateContentRequest(
            contents = listOf(Content(parts = listOf(Part(text = prompt)))),
            systemInstruction = Content(parts = listOf(Part(text = systemPrompt))),
            generationConfig = GenerationConfig(temperature = 0.7f)
        )

        return try {
            val response = apiService.generateContent(apiKey, request)
            response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text 
                ?: "Lumi Stylist is thinking elegantly but returned no content. Please try again!"
        } catch (e: Exception) {
            "Lumi Stylist could not reach the design studio: ${e.localizedMessage ?: e.message}. Please verify your connection or try again."
        }
    }
}
