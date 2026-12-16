package android.os;

import android.content.Context;
import android.os.BatteryStats;
import java.io.PrintWriter;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface IBatteryStatsExt {
    default Context getContext() {
        return null;
    }

    default void setContext(Context context) {
    }

    default void registerRomUpdate() {
    }

    default void reportDailyProto() {
    }

    default int[] noteConnectivityChangedLocked(int type, String extra, int phoneDataConnectionType, int modStepMode, int curStepMode) {
        return new int[]{modStepMode, curStepMode};
    }

    default int[] notePhoneDataConnectionStateLocked(int dataType, boolean hasData, int bin, int modStepMode, int curStepMode) {
        return new int[]{modStepMode, curStepMode};
    }

    default void setInBatteryStatsImplInstance(Object impl) {
    }

    default boolean shouldSortItemsLocked() {
        return false;
    }

    default void setSortItemsLocked(boolean should) {
    }

    default void prepareStoreAndDumpItemLocked() {
    }

    default void storeHistoryItemLocked(PrintWriter pw, BatteryStats.HistoryItem rec, long baseTime, boolean checkin, boolean verbose, BatteryStats.HistoryPrinter hprinter) {
    }

    default void printStoredHistoryItemLocked(PrintWriter pw, long baseTime, boolean checkin, boolean verbose, BatteryStats.HistoryPrinter hprinter) {
    }

    default void finishStoreAndDumpItemLocked() {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
    public interface IStaticExt {
        default boolean haveNetworkMode(PrintWriter pw, boolean haveModes, long initMode, long modMode) {
            return haveModes;
        }
    }
}
