package com.bytedance.android.livesdk.slideuptip;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.log.l;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ILiveRoomListProvider;
import com.bytedance.android.livesdkapi.model.SlideUpTipABV2Config;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: SlideUpTipABUtilV2.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static String a = "huadongyindao_shoushi.png";
    private static String b = "live.pref.SHOW_SCROLL_TIPS";
    private static int c = 0;
    private static boolean d = false;
    private static Handler e;
    private static String f;
    private static String g;

    /* compiled from: SlideUpTipABUtilV2.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        boolean show(boolean z);
    }

    public static int h() {
        return -1;
    }

    public static void a(Activity activity, ILiveRoomListProvider iLiveRoomListProvider, boolean z, a aVar) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str = a;
        if (str != null) {
            Logger.e("FixResCheckUtil", str);
        }
        if (d) {
            b(activity2, iLiveRoomListProvider, z, aVar2);
        }
    }

    public static void a(Activity activity, Bundle bundle, final ILiveRoomListProvider iLiveRoomListProvider, final boolean z, a aVar) {
        final Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        final a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!e() || z || !com.bytedance.ies.e.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(b, true) || a(bundle)) {
            return;
        }
        if (k() <= 1) {
            b(activity2, iLiveRoomListProvider, z, aVar2);
            return;
        }
        if (e == null) {
            e = new Handler(Looper.getMainLooper());
        }
        e.removeCallbacksAndMessages(null);
        e.postDelayed(new Runnable() { // from class: com.bytedance.android.livesdk.slideuptip.-$$Lambda$b$aoR9_CFWzfI339SKMwB8MCyKvog
            @Override // java.lang.Runnable
            public final void run() {
                b.c(activity2, iLiveRoomListProvider, z, aVar2);
            }
        }, k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(Activity activity, ILiveRoomListProvider iLiveRoomListProvider, boolean z, a aVar) {
        b((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), iLiveRoomListProvider, z, (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static boolean a(Bundle bundle) {
        Bundle b2;
        if (!e() || bundle == null || (b2 = LiveBundleOptUtils.b(bundle, "live.intent.extra.ENTER_LIVE_EXTRA")) == null || !"homepage_follow".equals(b2.getString("enter_from_merge"))) {
            return false;
        }
        long j = bundle.getLong(ILiveRoomPlayFragment.EXTRA_ROOM_ID);
        long[] longArray = bundle.getLongArray(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_IDS);
        return longArray != null && longArray.length > 1 && longArray[longArray.length - 1] == j;
    }

    public static boolean a() {
        return c == 2;
    }

    public static void b() {
        c();
    }

    public static void c() {
        Handler handler = e;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            e = null;
        }
    }

    private static void b(Activity activity, ILiveRoomListProvider iLiveRoomListProvider, boolean z, a aVar) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (e()) {
            if (activity2 == null || activity2.getRequestedOrientation() != 0) {
                d = false;
                c = 0;
                Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getCurrentRoom();
                if (currentRoom != null && currentRoom.isD3Room()) {
                    c = 1;
                    return;
                }
                if (com.bytedance.android.livesdk.b_.a().d()) {
                    c = 1;
                    return;
                }
                if (SlideTaskManager.a.b()) {
                    c = 1;
                    return;
                }
                if (iLiveRoomListProvider == null || iLiveRoomListProvider.size() <= 1 || aVar2 == null) {
                    c = 1;
                    a(iLiveRoomListProvider, b);
                    return;
                }
                if (z) {
                    c = 1;
                    return;
                }
                com.bytedance.ies.e.a a2 = com.bytedance.ies.e.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                if (!a2.a(b, true)) {
                    aVar2.show(false);
                    return;
                }
                if (a2.a(b + "_time", 0) + 1 >= g()) {
                    a2.a(b, (Object) false).c();
                }
                aVar2.show(true);
                c = 2;
            }
        }
    }

    private static void a(ILiveRoomListProvider iLiveRoomListProvider, String str) {
        if (!com.bytedance.ies.e.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(str, true) || iLiveRoomListProvider == null || iLiveRoomListProvider.size() > 1) {
            return;
        }
        d = true;
    }

    public static boolean d() {
        if (e()) {
            return !(com.bytedance.ies.e.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(b, true) ^ true) || c == 2;
        }
        return false;
    }

    public static boolean e() {
        return j() != null;
    }

    public static boolean f() {
        return LiveConfigSettingKeys.SLIDE_UP_TIP_CONFIGS.getValue() != null && ((Map) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.SLIDE_UP_TIP_CONFIGS.getValue(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).size() > 0;
    }

    private static long k() {
        return (j() != null ? j().delaySeconds : 0) * 1000;
    }

    public static long g() {
        if (j() != null) {
            return j().maxTimes;
        }
        return 1L;
    }

    public static void i() {
        if (c != 0) {
            c = 0;
            com.bytedance.ies.e.a a2 = com.bytedance.ies.e.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            String str = b + "_time";
            a2.a(str, Integer.valueOf(a2.a(str, 0) + 1)).c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(String str, String str2, String str3) {
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getCurrentRoom();
        if (currentRoom != null && currentRoom.getOwner() != null) {
            g = currentRoom.getOwner().getIdStr();
            f = String.valueOf(currentRoom.getId());
        }
        h.a().a(str, new s(), Room.class, l.a.a().a("enter_from_merge", str2).a("enter_method", str3).a("anchor_id", g).a(IPerformanceManager.Params.room_id, f).a("orientation", Room.USER_FROM_TIMELINE).a("action_type", "click").b());
    }

    public static void a(String str, String str2) {
        a("livesdk_draw_guide_use", str, str2);
    }

    public static void b(final String str, final String str2) {
        if (e == null) {
            e = new Handler(Looper.getMainLooper());
        }
        e.post(new Runnable() { // from class: com.bytedance.android.livesdk.slideuptip.-$$Lambda$b$1LlhKhOjBnogqUE6DdIoB3VFqTA
            @Override // java.lang.Runnable
            public final void run() {
                b.a("livesdk_draw_guide_show", str, str2);
            }
        });
    }

    public static SlideUpTipABV2Config j() {
        Log.d("SlideUpTipABUtilV2", "key:" + com.bytedance.android.livesdk.chatroom.e.a().d());
        if (LiveConfigSettingKeys.SLIDE_UP_TIP_CONFIGS.getValue() != null) {
            return (SlideUpTipABV2Config) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.SLIDE_UP_TIP_CONFIGS.getValue(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get(com.bytedance.android.livesdk.chatroom.e.a().d()), SlideUpTipABV2Config.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }
}
