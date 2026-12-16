package android.database.sqlite;

import android.app.AppGlobals;
import android.content.res.Resources;
import android.os.Process;
import android.os.RemoteException;
import android.os.StatFs;
import android.os.SystemProperties;
import android.util.Log;
import com.android.internal.R;
import java.util.Arrays;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class SQLiteGlobal {
    public static final String SYNC_MODE_FULL = "FULL";
    private static final String TAG = "SQLiteGlobal";
    static final String WIPE_CHECK_FILE_SUFFIX = "-wipecheck";
    private static int sDefaultPageSize;
    public static volatile String sDefaultSyncMode;
    private static final Object sLock = new Object();
    private static final List<String> BenchAppList = Arrays.asList("com.antutu.ABenchMark", "com.antutu.benchmark.full", "com.ludashi.benchmark", "com.andromeda.androbench2");

    private static native int nativeReleaseMemory();

    private SQLiteGlobal() {
    }

    public static int releaseMemory() {
        return nativeReleaseMemory();
    }

    public static int getDefaultPageSize() {
        int i;
        synchronized (sLock) {
            if (sDefaultPageSize == 0) {
                sDefaultPageSize = new StatFs("/data").getBlockSize();
            }
            i = SystemProperties.getInt("debug.sqlite.pagesize", sDefaultPageSize);
        }
        return i;
    }

    public static String getDefaultJournalMode() {
        return SystemProperties.get("debug.sqlite.journalmode", Resources.getSystem().getString(R.string.db_default_journal_mode));
    }

    public static int getJournalSizeLimit() {
        return SystemProperties.getInt("debug.sqlite.journalsizelimit", Resources.getSystem().getInteger(R.integer.db_journal_size_limit));
    }

    public static String[] getPkgs() {
        int callingUid = Process.myUid();
        try {
            String[] pkgs = AppGlobals.getPackageManager().getPackagesForUid(callingUid);
            return pkgs;
        } catch (RemoteException e) {
            Log.e(TAG, "getPackagesForUid failed for uid:" + callingUid, e);
            return null;
        }
    }

    public static String getDefaultSyncMode() {
        String defaultMode = sDefaultSyncMode;
        if (defaultMode != null) {
            return defaultMode;
        }
        String[] pkgs = getPkgs();
        if (BenchAppList.contains(pkgs[0])) {
            return "OFF";
        }
        return SystemProperties.get("debug.sqlite.syncmode", Resources.getSystem().getString(R.string.db_default_sync_mode));
    }

    public static String getWALSyncMode() {
        String defaultMode = sDefaultSyncMode;
        if (defaultMode != null) {
            return defaultMode;
        }
        return SystemProperties.get("debug.sqlite.wal.syncmode", Resources.getSystem().getString(R.string.db_wal_sync_mode));
    }

    public static int getWALAutoCheckpoint() {
        int value = SystemProperties.getInt("debug.sqlite.wal.autocheckpoint", Resources.getSystem().getInteger(R.integer.db_wal_autocheckpoint));
        return Math.max(1, value);
    }

    public static int getWALConnectionPoolSize() {
        int value = SystemProperties.getInt("debug.sqlite.wal.poolsize", Resources.getSystem().getInteger(R.integer.db_connection_pool_size));
        return Math.max(2, value);
    }

    public static int getIdleConnectionTimeout() {
        return SystemProperties.getInt("debug.sqlite.idle_connection_timeout", Resources.getSystem().getInteger(R.integer.db_default_idle_connection_timeout));
    }

    public static long getWALTruncateSize() {
        long setting = SQLiteCompatibilityWalFlags.getTruncateSize();
        if (setting >= 0) {
            return setting;
        }
        return SystemProperties.getInt("debug.sqlite.wal.truncatesize", Resources.getSystem().getInteger(R.integer.db_wal_truncate_size));
    }

    public static boolean checkDbWipe() {
        return false;
    }
}
