package wiki.comnet.broadcaster.features.comnet.data.model

import com.google.gson.annotations.SerializedName

data class VoucherDto(
    val id: String,
    val name: String,
    @SerializedName("total_data_quota_bytes")
    val totalDataQuotaBytes: Long,
    @SerializedName("used_data_quota_bytes")
    val usedDataQuotaBytes: Long,
    @SerializedName("expired_at")
    val expiredAt: String,
    @SerializedName("expired_in")
    val expiredIn: Int,
)
