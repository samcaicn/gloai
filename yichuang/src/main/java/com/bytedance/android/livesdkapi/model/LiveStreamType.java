package com.bytedance.android.livesdkapi.model;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LiveStreamType.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdkapi/model/LiveStreamType;", "", "(Ljava/lang/String;I)V", "VIDEO", "AUDIO", "OBS", "SCREENSHOT", "UNDEFINE", "Companion", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum LiveStreamType {
    VIDEO,
    AUDIO,
    OBS,
    SCREENSHOT,
    UNDEFINE;


    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static LiveStreamType valueOf(String str) {
        return (LiveStreamType) ZeusTransformUtils.preCheckCast(Enum.valueOf(LiveStreamType.class, str), LiveStreamType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: LiveStreamType.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdkapi/model/LiveStreamType$Companion;", "", "()V", "mapWithLiveModeEnumIndex", "Lcom/bytedance/android/livesdkapi/model/LiveStreamType;", "mode", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final LiveStreamType mapWithLiveModeEnumIndex(LiveMode mode) {
            l.e(mode, "mode");
            if (mode.ordinal() >= 0 && mode.ordinal() < LiveStreamType.values().length) {
                return LiveStreamType.values()[mode.ordinal()];
            }
            return LiveStreamType.UNDEFINE;
        }
    }
}
