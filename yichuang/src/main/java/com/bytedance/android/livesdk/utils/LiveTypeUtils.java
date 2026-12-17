package com.bytedance.android.livesdk.utils;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.Metadata;

/* compiled from: LiveTypeUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J,\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\bj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/utils/LiveTypeUtils;", "", "()V", "getEventLiveType", "", "liveMode", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "getInteractFunc", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.utils.LiveTypeUtils, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveTypeUtils {
    public static final LiveTypeUtils a = new LiveTypeUtils();

    private LiveTypeUtils() {
    }

    public final String a(LiveMode liveMode) {
        if (liveMode == null) {
            return "";
        }
        int i = as.a[liveMode.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "" : "voice_live" : "third_party" : LiveMode.SCENE_GAME : "video_live";
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        if (((r8 == null || (r8 = (java.lang.Long) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r8.get("8"), java.lang.Long.class, com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? 0 : r8.longValue()) > 0) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.HashMap<java.lang.String, java.lang.String> a(com.bytedance.android.livesdkapi.depend.model.live.Room r8) {
        /*
            r7 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            if (r8 != 0) goto L8
            return r0
        L8:
            boolean r1 = r8.isWithLinkMic()
            if (r1 == 0) goto L45
            boolean r1 = r8.isLiveTypeAudio()
            java.lang.String r2 = "com.byted.broadcast.lite"
            if (r1 != 0) goto L36
            java.util.Map<java.lang.String, java.lang.Long> r8 = r8.linkMap
            r3 = 0
            if (r8 == 0) goto L31
            java.lang.String r1 = "8"
            java.lang.Object r8 = r8.get(r1)
            java.lang.Class<java.lang.Long> r1 = java.lang.Long.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r8, r1, r2)
            java.lang.Long r8 = (java.lang.Long) r8
            if (r8 == 0) goto L31
            long r5 = r8.longValue()
            goto L32
        L31:
            r5 = r3
        L32:
            int r8 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r8 <= 0) goto L45
        L36:
            java.lang.Class<java.util.Map> r8 = java.util.Map.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r8, r2)
            java.util.Map r8 = (java.util.Map) r8
            java.lang.String r1 = "interact_function"
            java.lang.String r2 = "chat_room"
            r8.put(r1, r2)
        L45:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.utils.LiveTypeUtils.a(com.bytedance.android.livesdkapi.depend.model.live.Room):java.util.HashMap");
    }
}
