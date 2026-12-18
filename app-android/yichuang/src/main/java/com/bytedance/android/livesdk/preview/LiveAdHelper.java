package com.bytedance.android.livesdk.preview;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.livesdk.log.model.j;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: LiveAdHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J:\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042&\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\tj\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\nH\u0002J2\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0011H\u0002J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004J\u001a\u0010\u0014\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ&\u0010\u0015\u001a\u00020\f2\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00112\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0012\u0010\u0016\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002J!\u0010\u0017\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0002\u0010\u001aJ!\u0010\u001b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0002\u0010\u001aJ\b\u0010\u001c\u001a\u00020\fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/livesdk/preview/LiveAdHelper;", "", "()V", "TAG", "", "configAdLiveSdkInfoExtra", "", "liveSDKInfoExtra", "map", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "configAdLogParamsFromServer", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "bundle", "Landroid/os/Bundle;", "", "getLiveAdData", "data", "injectAdRoomEnterBundle", "injectAdRoomEventMap", "isAdRoom", "logAdClick", "position", "", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Ljava/lang/Integer;)V", "logAdShow", "resetLiveAdLog", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.preview.LiveAdHelper, reason: from Kotlin metadata */
/* loaded from: /Volumes/LiveAdHelper/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveAdHelper {
    public static final LiveAdHelper a = new LiveAdHelper();

    private LiveAdHelper() {
    }

    private final boolean a(Room room) {
        if (room != null) {
            return !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(room.adRawString, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0253  */
    /* JADX WARN: Type inference failed for: r8v18, types: [com.bytedance.android.livesdk.config.feed.LiveFeedAdParams] */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(com.bytedance.android.livesdkapi.depend.model.live.Room r19, android.os.Bundle r20, java.util.Map<java.lang.String, java.lang.String> r21) {
        /*
            Method dump skipped, instructions count: 660
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.preview.LiveAdHelper.a(com.bytedance.android.livesdkapi.depend.model.live.Room, android.os.Bundle, java.util.Map):void");
    }

    private final boolean a(String str, HashMap<String, String> hashMap) {
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            com.bytedance.android.live.core.b_.a.c("LiveAdHelper", "configAdLiveSdkInfoExtra: liveSDKInfoExtra is empty");
            Log.i("LiveAdHelper", "configAdLiveSdkInfoExtra: liveSDKInfoExtra is empty");
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("is_other_channel", "");
            String optString2 = jSONObject.optString("log_extra", "");
            String optString3 = jSONObject.optString("value", "");
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(optString, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(optString2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(optString3, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    l.b(str2, "next");
                    map.put(str2, jSONObject.optString(str2));
                }
                return true;
            }
            com.bytedance.android.live.core.b_.a.c("LiveAdHelper", "configAdLiveSdkInfoExtra: check liveSDKInfoExtra");
            Log.i("LiveAdHelper", "configAdLiveSdkInfoExtra: empty=> channel=" + TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(optString, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) + "; extra=" + TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(optString2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) + "; createId=" + TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(optString3, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
            return false;
        } catch (Exception e) {
            com.bytedance.android.live.core.b_.a.e("LiveAdHelper", "configAdLiveSdkInfoExtra - crash - " + e.getMessage());
            return false;
        }
    }

    public static /* synthetic */ void a(LiveAdHelper liveAdHelper, Room room, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = -1;
        }
        liveAdHelper.a(room, num);
    }

    public final void a(Room room, Integer num) {
        if (a(room)) {
            com.bytedance.android.livesdk.ac.a a2 = com.bytedance.android.livesdk.ac.a.a.a();
            if (room == null) {
                l.a();
            }
            a2.a(room, "draw_ad", num);
        }
    }

    public static /* synthetic */ void b(LiveAdHelper liveAdHelper, Room room, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = -1;
        }
        liveAdHelper.b(room, num);
    }

    public final void b(Room room, Integer num) {
        if (a(room)) {
            com.bytedance.android.livesdk.ac.a a2 = com.bytedance.android.livesdk.ac.a.a.a();
            if (room == null) {
                l.a();
            }
            a2.b(room, "draw_ad", num);
        }
    }

    public final void a(Bundle bundle, Room room) {
        if (room == null || bundle == null || !a(room)) {
            return;
        }
        a(room, bundle, null);
    }

    public final void a(Map<String, String> map, Room room) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null || room == null) {
            return;
        }
        a();
        if (a(room)) {
            a(room, null, map2);
        }
    }

    public final String a(String str) {
        if (str != null) {
            try {
                return a.a(str);
            } catch (Exception e) {
                com.bytedance.android.live.core.b_.a.b("LiveAdHelper", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
        return null;
    }

    private final void a() {
        com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(s.class);
        if (a2 != null) {
            a2.a("is_other_channel");
        }
        com.bytedance.android.livesdk.log.filter.i a3 = com.bytedance.android.livesdk.log.h.a().a(j.class);
        if (a3 != null) {
            a3.a("is_other_channel");
        }
        a3.a(ILiveRoomPlayFragment.IES_LIVE_EFFECT_AD_TRACK_EXTRA_SERVICE);
        j.a().e();
    }
}
