package android.net;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class NetworkStatsHistoryExtImpl {
    public static long hookRecordHistory(long val, long def) {
        return val < 0 ? def : val;
    }
}
