package com.bytedance.android.livesdk.wminigame;

import com.bytedance.android.live.broadcast.api.model.InteractGameExtra;
import com.bytedance.android.live.broadcast.api.model.InteractItem;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: WMiniGameUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u001a\u0010\t\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/wminigame/WMiniGameUtil;", "", "()V", "addGameClickTime", "", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "gameItem", "Lcom/bytedance/android/live/broadcast/api/model/InteractItem;", "getGameClickTime", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.au.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class WMiniGameUtil {
    public static final WMiniGameUtil a = new WMiniGameUtil();

    private WMiniGameUtil() {
    }

    public final int a(a aVar, k kVar) {
        if (aVar != null && kVar != null && kVar.a() != null) {
            i a2 = kVar.a();
            if (a2 == null) {
                l.a();
            }
            long d = a2.d();
            Map map = (Map) ZeusTransformUtils.preCheckCast(aVar.b("data_game_icon_click_time", (Object) null), Map.class, "com.byted.broadcast.lite");
            if (map != null && map.get(Long.valueOf(d)) != null) {
                Object obj = map.get(Long.valueOf(d));
                if (obj == null) {
                    l.a();
                }
                return ((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue();
            }
        }
        return 0;
    }

    public final void b(a aVar, k kVar) {
        if (aVar == null || kVar == null || kVar.a() == null) {
            return;
        }
        i a2 = kVar.a();
        if (a2 == null) {
            l.a();
        }
        long d = a2.d();
        Map map = (Map) ZeusTransformUtils.preCheckCast(aVar.b("data_game_icon_click_time", (Object) null), Map.class, "com.byted.broadcast.lite");
        if (map == null) {
            map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            aVar.a("data_game_icon_click_time", map);
        }
        if (map.get(Long.valueOf(d)) == null) {
            map.put(Long.valueOf(d), 1);
            return;
        }
        Long valueOf = Long.valueOf(d);
        Object obj = map.get(Long.valueOf(d));
        if (obj == null) {
            l.a();
        }
        map.put(valueOf, Integer.valueOf(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue() + 1));
    }
}
