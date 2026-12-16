package com.bytedance.android.livesdk.interactivity.comment;

import android.content.Context;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.message.model.dr;
import com.bytedance.android.livesdk.u.c.j;
import com.bytedance.android.livesdk.u.c.p;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.c.u;
import com.bytedance.android.livesdk.u.c.w;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.lighten.a.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: CommentPromoteTimer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {
    public static void a(dr drVar, Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        w wVar = new w();
        if (drVar != null) {
            wVar.a(drVar.h());
        }
        map2.put("is_gaming", ((IBroadcastService) ZeusTransformUtils.preCheckCast(e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isPlayingGame() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        LiveAccessibilityHelper.a((Map<String, String>) map2, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.u.h.a().a("audience_live_message", map2, new Object[]{p.class, wVar, Room.class, new s().a("live_detail").c("comment"), u.class, j.a()});
    }
}
