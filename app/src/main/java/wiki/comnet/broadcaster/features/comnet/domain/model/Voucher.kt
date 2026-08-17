package wiki.comnet.broadcaster.features.comnet.domain.model


data class Voucher(
    val id: String,
    val name: String,
    val totalDataQuotaBytes: Long,
    val usedDataQuotaBytes: Long,
    val expiredIn: Int,
    val expiredAt: String,
)
