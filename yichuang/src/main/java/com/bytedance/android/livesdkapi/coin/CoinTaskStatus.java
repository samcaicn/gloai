package com.bytedance.android.livesdkapi.coin;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.constant.MagicNumber;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: CoinTaskStatus.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdkapi/coin/CoinTaskStatus;", "", "logName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getLogName", "()Ljava/lang/String;", "UNKNOWN", "WATCH_FIRST", "WATCH_DAILY", "GIFT_FIRST", "GIFT_DAILY", "Companion", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum CoinTaskStatus {
    UNKNOWN(MagicNumber.UNKNOWN),
    WATCH_FIRST("duration_chest_first"),
    WATCH_DAILY("duration_chest_everyday"),
    GIFT_FIRST("send_gift_first"),
    GIFT_DAILY("send_gift_everyday");


    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String logName;

    public static CoinTaskStatus valueOf(String str) {
        return (CoinTaskStatus) ZeusTransformUtils.preCheckCast(Enum.valueOf(CoinTaskStatus.class, str), CoinTaskStatus.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    CoinTaskStatus(String str) {
        this.logName = str;
    }

    public final String getLogName() {
        return this.logName;
    }

    /* compiled from: CoinTaskStatus.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdkapi/coin/CoinTaskStatus$Companion;", "", "()V", "from", "Lcom/bytedance/android/livesdkapi/coin/CoinTaskStatus;", "string", "", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0009. Please report as an issue. */
        public final CoinTaskStatus from(String string) {
            l.d(string, "string");
            switch (string.hashCode()) {
                case -2037316153:
                    if (string.equals("duration_chest_first")) {
                        return CoinTaskStatus.WATCH_FIRST;
                    }
                    return CoinTaskStatus.UNKNOWN;
                case -670705622:
                    if (string.equals("duration_chest_everyday")) {
                        return CoinTaskStatus.WATCH_DAILY;
                    }
                    return CoinTaskStatus.UNKNOWN;
                case 829188185:
                    if (string.equals("send_gift_everyday")) {
                        return CoinTaskStatus.GIFT_DAILY;
                    }
                    return CoinTaskStatus.UNKNOWN;
                case 1446312952:
                    if (string.equals("send_gift_first")) {
                        return CoinTaskStatus.GIFT_FIRST;
                    }
                    return CoinTaskStatus.UNKNOWN;
                default:
                    return CoinTaskStatus.UNKNOWN;
            }
        }
    }
}
