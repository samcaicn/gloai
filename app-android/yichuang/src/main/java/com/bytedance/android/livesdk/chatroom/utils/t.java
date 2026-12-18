package com.bytedance.android.livesdk.chatroom.utils;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.rank.IRankService;
import com.bytedance.android.livesdk.rank.b;
import com.bytedance.android.livesdk.rank.c;
import com.bytedance.android.livesdk.rank.d;
import com.bytedance.android.livesdk.rank.f;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.sdk.widgets.a;
import com.bytedance.ies.sdk.widgets.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;

/* compiled from: RankUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class t {
    private static WeakReference<c> a;

    public static f a(LiveRecyclableWidget liveRecyclableWidget) {
        b(liveRecyclableWidget);
        if (ZeusTransformUtils.instanceOf(liveRecyclableWidget, glide.class)) {
            return (f) ZeusTransformUtils.preCheckCast(liveRecyclableWidget, glide.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    public static Class<? extends LiveRecyclableWidget> a(int i) {
        return ((IRankService) ZeusTransformUtils.preCheckCast(e.a(IRankService.class), IRankService.class, "com.byted.broadcast.lite")).getRankWidget(i, (a) null);
    }

    public static Class<? extends LiveRecyclableWidget> a(int i, a aVar) {
        return ((IRankService) ZeusTransformUtils.preCheckCast(e.a(IRankService.class), IRankService.class, "com.byted.broadcast.lite")).getRankWidget(i, aVar);
    }

    public static LiveRecyclableWidget a(g gVar, int i, int i2) {
        LiveRecyclableWidget a2 = gVar.a(i, a(i2, gVar.j));
        b(a2);
        return a2;
    }

    private static void b(LiveRecyclableWidget liveRecyclableWidget) {
        if (ZeusTransformUtils.instanceOf(liveRecyclableWidget, d.class)) {
            ((d) ZeusTransformUtils.preCheckCast(liveRecyclableWidget, d.class, "com.byted.broadcast.lite")).a(c());
        }
    }

    public static b a() {
        return ((IRankService) ZeusTransformUtils.preCheckCast(e.a(IRankService.class), IRankService.class, "com.byted.broadcast.lite")).getRankMonitor();
    }

    public static n<com.bytedance.android.livesdk.rank.e> b() {
        return ((IRankService) ZeusTransformUtils.preCheckCast(e.a(IRankService.class), IRankService.class, "com.byted.broadcast.lite")).getWatchUserPresenter();
    }

    public static c c() {
        WeakReference<c> weakReference = a;
        if (weakReference != null && weakReference.get() != null) {
            return (c) ZeusTransformUtils.preCheckCast(a.get(), c.class, "com.byted.broadcast.lite");
        }
        c cVar = new c() { // from class: com.bytedance.android.livesdk.chatroom.n.t.1
            public void a(Activity activity, a aVar, Bundle bundle, int i) {
                Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
                if (bundle != null) {
                    bundle.putInt("back_source", i);
                }
                com.bytedance.android.livesdk.chatroom.helper.a.a(activity2, aVar, bundle);
            }

            public boolean a(a aVar) {
                return r.a(aVar);
            }

            public boolean b(a aVar) {
                return r.a(aVar);
            }
        };
        a = new WeakReference<>(cVar);
        return cVar;
    }

    static {
        Logger.d("prepare_word.webp");
    }
}
