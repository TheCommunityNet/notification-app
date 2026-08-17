package wiki.comnet.broadcaster.features.logging.data.repository

import wiki.comnet.broadcaster.core.domain.repository.DeviceIdRepository
import wiki.comnet.broadcaster.features.logging.data.network.LogApi
import wiki.comnet.broadcaster.features.logging.data.room.dao.LogEntryDao
import wiki.comnet.broadcaster.features.logging.domain.model.LogLevel
import wiki.comnet.broadcaster.features.logging.domain.repository.LogRepository
import java.util.concurrent.TimeUnit
import javax.inject.Inject

class LogRepositoryImpl @Inject constructor(
    private val logEntryDao: LogEntryDao,
    private val logApi: LogApi,
    private val deviceIdRepository: DeviceIdRepository,
) : LogRepository {

    override suspend fun log(level: LogLevel, tag: String, message: String, throwable: Throwable?) {
        // SQLite log persistence is disabled.
    }

    override suspend fun syncPendingLogs(): Boolean {
        // Server log sync is disabled. Returning success prevents worker retries.
        return true
    }

    override suspend fun cleanUpOldLogs(retentionDays: Int) {
        val cutoff = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(retentionDays.toLong())
        logEntryDao.deleteSyncedLogsBefore(cutoff)

        val harderCutoff = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(retentionDays * 2L)
        logEntryDao.deleteLogsBefore(harderCutoff)
    }

    override suspend fun getUnsyncedCount(): Int {
        return logEntryDao.getUnsyncedCount()
    }

}
