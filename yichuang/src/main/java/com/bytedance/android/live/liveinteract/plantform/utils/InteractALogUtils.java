package com.bytedance.android.live.liveinteract.plantform.utils;

import android.util.Log;
import com.bytedance.android.live.linkpk.d;
import com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: InteractALogUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/utils/InteractALogUtils;", "", "()V", "log", "", "event", "", "extra", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.g.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class InteractALogUtils {
    public static final InteractALogUtils a = new InteractALogUtils();

    private InteractALogUtils() {
    }

    @JvmStatic
    public static final void a(String str) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("event_name", str);
        d h = d.h();
        l.b(h, "LinkInRoomDataHolder.inst()");
        map.put("opened", (Boolean) ZeusTransformUtils.preCheckCast(h.q(), Boolean.class, "com.byted.broadcast.lite"));
        map.put("app_id", d.h().m);
        map.put("link_mic_id", d.h().d);
        a a2 = a.a();
        l.b(a2, "LinkPlayerState.inst()");
        map.put("state", (Integer) ZeusTransformUtils.preCheckCast(a2.q(), Integer.class, "com.byted.broadcast.lite"));
        map.put("mode", Integer.valueOf(a.a().g));
        j.b().a("ttlive_interact", map);
        Log.i("ttlive_interact", str);
    }

    @JvmStatic
    public static final void a(String str, String str2) {
        l.d(str, "event");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("event_name", str);
        map.put("extra", str2);
        d h = d.h();
        l.b(h, "LinkInRoomDataHolder.inst()");
        map.put("opened", (Boolean) ZeusTransformUtils.preCheckCast(h.q(), Boolean.class, "com.byted.broadcast.lite"));
        map.put("link_mic_id", d.h().d);
        a a2 = a.a();
        l.b(a2, "LinkPlayerState.inst()");
        map.put("state", (Integer) ZeusTransformUtils.preCheckCast(a2.q(), Integer.class, "com.byted.broadcast.lite"));
        j.b().a("ttlive_interact", map);
        Log.i("ttlive_interact", str);
    }
}
