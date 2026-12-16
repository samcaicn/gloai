package com.bytedance.android.livesdk.popup;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LiveRepelPopupRegion.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/popup/LiveRepelPopupRegion;", "", "region", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getRegion", "()Ljava/lang/String;", "NONE", "ROOM", "PREVIEW", "ROOM_FULL", "ROOM_TOP", "ROOM_BOTTOM", "PREVIEW_FULL", "PREVIEW_RIGHT", "PREVIEW_BOTTOM", "liveui_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.popup.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum LiveRepelPopupRegion {
    NONE("none"),
    ROOM("room"),
    PREVIEW("preview"),
    ROOM_FULL("room_full"),
    ROOM_TOP("room_top"),
    ROOM_BOTTOM("room_bottom"),
    PREVIEW_FULL("preview_full"),
    PREVIEW_RIGHT("preview_right"),
    PREVIEW_BOTTOM("preview_bottom");

    private final String k;

    public static LiveRepelPopupRegion valueOf(String str) {
        return (LiveRepelPopupRegion) ZeusTransformUtils.preCheckCast(Enum.valueOf(LiveRepelPopupRegion.class, str), LiveRepelPopupRegion.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    LiveRepelPopupRegion(String str) {
        this.k = str;
    }
}
