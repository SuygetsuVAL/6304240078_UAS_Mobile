package com.example.a6304240078_uas_mobile.data.model

import com.example.a6304240078_uas_mobile.data.api.ApiConfig
import com.google.gson.annotations.SerializedName

data class SeminarsResponse(
    @SerializedName("seminars")
    val seminars: List<SeminarItem> = emptyList()
)

data class SeminarItem(
    @SerializedName("id")
    val id: Int = 0,
    @SerializedName("code")
    val code: String = "",
    @SerializedName("title")
    val title: String = "",
    @SerializedName("category")
    val category: String = "",
    @SerializedName("speaker")
    val speaker: String = "",
    @SerializedName("organizer")
    val organizer: String = "",
    @SerializedName("event_date")
    val eventDate: String = "",
    @SerializedName("location")
    val location: String = "",
    @SerializedName("quota")
    val quota: Int = 0,
    @SerializedName("registered_count")
    val registeredCount: Int = 0,
    @SerializedName("attended_count")
    val attendedCount: Int = 0,
    @SerializedName("remaining_quota")
    val remainingQuota: Int = 0,
    @SerializedName("description")
    val description: String = "",
    @SerializedName("status")
    val status: String = "",
    @SerializedName("banner_image")
    val bannerImage: String? = null,
    @SerializedName("brochure_image")
    val brochureImage: String? = null,
    @SerializedName("org_name")
    val orgName: String = "",
    @SerializedName("org_plan")
    val orgPlan: String = "",
    @SerializedName("public_url")
    val publicUrl: String? = null
) {
    fun fullBannerUrl(): String? {
        val path = bannerImage?.takeIf { it.isNotBlank() } ?: return null
        return if (path.startsWith("http://") || path.startsWith("https://")) {
            path
        } else {
            ApiConfig.BASE_URL.trimEnd('/') + "/" + path.trimStart('/')
        }
    }
}
