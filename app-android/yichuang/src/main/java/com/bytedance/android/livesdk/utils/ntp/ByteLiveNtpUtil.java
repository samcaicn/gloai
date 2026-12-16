package com.bytedance.android.livesdk.utils.ntp;

import android.util.Log;
import kotlin.Metadata;

/* compiled from: ByteLiveNtpUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/utils/ntp/ByteLiveNtpUtil;", "", "()V", "PULL_STREAM_NTP_DIFF_KEY", "", "ntp_diff", "", "getNtp_diff", "()J", "setNtp_diff", "(J)V", "initNtpDiff", "", "t1", "t2", "t3", "t4", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ByteLiveNtpUtil {
    public static final ByteLiveNtpUtil INSTANCE = new ByteLiveNtpUtil();
    public static final String PULL_STREAM_NTP_DIFF_KEY = "time_diff_server_and_client";
    private static long ntp_diff;

    private ByteLiveNtpUtil() {
    }

    public final long getNtp_diff() {
        return ntp_diff;
    }

    public final void setNtp_diff(long j) {
        ntp_diff = j;
    }

    public final void initNtpDiff(long t1, long t2, long t3, long t4) {
        ntp_diff = ((t2 - t1) - (t4 - t3)) / 2;
        Log.d("ByteLiveNtpUtil", "initNtpDiff t1: " + t1 + " , t2: " + t2 + " ,t3: " + t3 + " ,t4: " + t4 + ", ntpDiff: " + ntp_diff);
    }
}
