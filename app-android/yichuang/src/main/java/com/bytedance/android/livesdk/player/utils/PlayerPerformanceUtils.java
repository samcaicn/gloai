package com.bytedance.android.livesdk.player.utils;

import kotlin.Metadata;

/* compiled from: PlayerPerformanceUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bJ\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00132\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdk/player/utils/PlayerPerformanceUtils;", "", "()V", "CPU_RATE", "", "CPU_SPEED", "MAX_DURATION_LIMIT", "", "MEM_PSS_DALVIK", "MEM_PSS_TOTAL", "NUM_1024L", "", "cachedDeviceRamSizeKb", "firstGetPerformanceInfo", "", "getCostDuration", "start", "end", "getPerformanceInfo", "", "hostService", "Lcom/bytedance/android/livesdkapi/host/ILivePlayerHostService;", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.e.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PlayerPerformanceUtils {
    private static boolean b;
    public static final PlayerPerformanceUtils a = new PlayerPerformanceUtils();
    private static long c = -1;

    public final long a(long j, long j2) {
        long j3 = j2 - j;
        if (j3 > 3600000 || j2 < j || j <= 0 || j2 <= 0) {
            return -1L;
        }
        return j3;
    }

    private PlayerPerformanceUtils() {
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00c6 A[Catch: all -> 0x0197, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x0030, B:7:0x0038, B:10:0x0041, B:12:0x004d, B:14:0x005c, B:16:0x0074, B:18:0x0088, B:24:0x00a3, B:25:0x00b4, B:27:0x00c6, B:33:0x00e0, B:36:0x00f6, B:38:0x0115, B:40:0x012b, B:42:0x0133, B:44:0x0145, B:47:0x0152, B:49:0x0159, B:51:0x016b, B:54:0x0178, B:57:0x017b), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized java.util.Map<java.lang.String, java.lang.String> a(com.bytedance.android.livesdkapi.host.ILivePlayerHostService r19) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.utils.PlayerPerformanceUtils.a(com.bytedance.android.livesdkapi.host.ILivePlayerHostService):java.util.Map");
    }
}
