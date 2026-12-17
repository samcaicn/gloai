package com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.android.livesdk.config.DrawerGuideConfig;
import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DrawerGuideUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0015\u001a\u00020\rJ\u0006\u0010\u0016\u001a\u00020\rJ\u0006\u0010\u0017\u001a\u00020\rJ\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0019J\u000e\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0010J\u0006\u0010\u001d\u001a\u00020\u0019J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\u0006\u0010 \u001a\u00020\u0006J\u0006\u0010!\u001a\u00020\u0006J\u0010\u0010\"\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010$J\u0010\u0010%\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010$J\u0006\u0010&\u001a\u00020\u0006J\u0006\u0010'\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/drawer/entrance/DrawerGuideUtils;", "", "()V", "TAG", "", "isEntranceIconAnimShowed", "", "()Z", "setEntranceIconAnimShowed", "(Z)V", "isEntranceSwipeAnimShowed", "setEntranceSwipeAnimShowed", "mDrawerSlideGuideShowTime", "", "mHasNewEntranceAnimShowed", "mHideSlideGuideAction", "Ljava/lang/Runnable;", "mIsSlideGuideShowing", "mSlideGuideEnterRoomLastTime", "mSlideGuideFastRoomCount", "", "getNewEntranceGuideDuration", "getNewGestureGuideShowTime", "getNewGestureGuideWatchTime", "onNewEntranceAnimShow", "", "onOpenDrawerBySlide", "onSlideGuideShow", "action", "resetSlideGuideInfo", "settings", "Lcom/bytedance/android/livesdk/config/DrawerGuideConfig;", "shouldShowBackDialog", "shouldShowNewEntranceAnim", "shouldShowNewGestureGuideWhenEnterRoom", "context", "Landroid/content/Context;", "shouldShowNewGestureGuideWhenWatchLive", "shouldUseNewEntrance", "shouldUseNewGestureGuide", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DrawerGuideUtils {
    public static final DrawerGuideUtils a = new DrawerGuideUtils();
    private static boolean b;
    private static boolean c;
    private static boolean d;
    private static int e;
    private static long f;
    private static boolean g;
    private static long h;
    private static Runnable i;

    private DrawerGuideUtils() {
    }

    public final void a(boolean z) {
        b = z;
    }

    public final boolean a() {
        return b;
    }

    public final void b(boolean z) {
        c = z;
    }

    public final boolean b() {
        return c;
    }

    public final boolean c() {
        int b2 = m().getB();
        return b2 == 2 || b2 == 4;
    }

    public final boolean d() {
        c<String> cVar = com.bytedance.android.livesdk.ao.b.cb;
        l.b(cVar, "LivePluginProperties.LAST_FIRST_MORE_ANCHOR_GUIDE");
        if (l.a((String) ZeusTransformUtils.preCheckCast(cVar.getValue(), String.class, "com.byted.broadcast.lite"), "result")) {
            return false;
        }
        int d2 = m().getD();
        if (d2 == 0) {
            l.b(com.bytedance.android.livesdk.ao.b.fq, "LivePluginProperties.HAS…NEW_DRAWER_ENTRANCE_GUIDE");
            return !((Boolean) ZeusTransformUtils.preCheckCast(r0.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }
        if (d2 == 1) {
            return !d;
        }
        return false;
    }

    public final void e() {
        d = true;
        c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.fq;
        l.b(cVar, "LivePluginProperties.HAS…NEW_DRAWER_ENTRANCE_GUIDE");
        cVar.setValue(true);
        c<String> cVar2 = com.bytedance.android.livesdk.ao.b.cb;
        l.b(cVar2, "LivePluginProperties.LAST_FIRST_MORE_ANCHOR_GUIDE");
        cVar2.setValue("result");
    }

    public final long f() {
        return m().getC();
    }

    public final boolean g() {
        int b2 = m().getB();
        return b2 == 0 || b2 == 2 || b2 == 3;
    }

    public final boolean h() {
        int b2 = m().getB();
        return b2 == 3 || b2 == 4;
    }

    public final boolean a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || !h()) {
            return false;
        }
        c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.ft;
        l.b(cVar, "LivePluginProperties.HAS_OPEN_DRAWER_BY_SLIDE");
        Boolean value = cVar.getValue();
        l.b(value, "LivePluginProperties.HAS…PEN_DRAWER_BY_SLIDE.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return false;
        }
        c<Boolean> cVar2 = com.bytedance.android.livesdk.ao.b.fr;
        l.b(cVar2, "LivePluginProperties.HAS…OW_NEW_DRAWER_SLIDE_GUIDE");
        Boolean value2 = cVar2.getValue();
        l.b(value2, "LivePluginProperties.HAS…_DRAWER_SLIDE_GUIDE.value");
        return (((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue() || com.bytedance.ies.e.a.a(context2).a("live.pref.SHOW_ENTRANCE_GUIDE", 1) == 3) ? false : true;
    }

    public final boolean b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || !h()) {
            return false;
        }
        c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.ft;
        l.b(cVar, "LivePluginProperties.HAS_OPEN_DRAWER_BY_SLIDE");
        Boolean value = cVar.getValue();
        l.b(value, "LivePluginProperties.HAS…PEN_DRAWER_BY_SLIDE.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return false;
        }
        c<Boolean> cVar2 = com.bytedance.android.livesdk.ao.b.fr;
        l.b(cVar2, "LivePluginProperties.HAS…OW_NEW_DRAWER_SLIDE_GUIDE");
        Boolean value2 = cVar2.getValue();
        l.b(value2, "LivePluginProperties.HAS…_DRAWER_SLIDE_GUIDE.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue() || com.bytedance.ies.e.a.a(context2).a("live.pref.SHOW_ENTRANCE_GUIDE", 1) == 3) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis() - f;
        f = System.currentTimeMillis();
        if (currentTimeMillis <= m().getG()) {
            e++;
            Logger.d("DrawerGuideUtils", "duration = " + currentTimeMillis + ", count = " + e);
            return e >= 2;
        }
        e = 0;
        Logger.d("DrawerGuideUtils", "duration = " + currentTimeMillis + ", reset count to 0");
        return false;
    }

    public final long i() {
        return m().getE();
    }

    public final long j() {
        return m().getF();
    }

    public final void a(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        l.d(runnable2, "action");
        g = true;
        h = System.currentTimeMillis();
        c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.fr;
        l.b(cVar, "LivePluginProperties.HAS…OW_NEW_DRAWER_SLIDE_GUIDE");
        cVar.setValue(true);
        i = runnable2;
    }

    public final void k() {
        g = false;
        h = 0L;
        i = (Runnable) ZeusTransformUtils.preCheckCast((Object) null, Runnable.class, "com.byted.broadcast.lite");
    }

    public final void l() {
        String str;
        h author;
        String id;
        String str2;
        c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.ft;
        l.b(cVar, "LivePluginProperties.HAS_OPEN_DRAWER_BY_SLIDE");
        cVar.setValue(true);
        if (g) {
            IService a2 = e.a(m.class);
            l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
            Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(a2, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            if (h > 0 && System.currentTimeMillis() - h <= m().getE()) {
                Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
                String str3 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
                if (currentRoom == null || (str = String.valueOf(currentRoom.getId())) == null) {
                    str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
                }
                map.put(DefaultLivePlayerActivity.ROOM_ID, str);
                if (currentRoom != null && (author = currentRoom.author()) != null && (id = author.getId()) != null && (str2 = id.toString()) != null) {
                    str3 = str2;
                }
                map.put("anchor_id", str3);
                map.put("duration", String.valueOf(System.currentTimeMillis() - h));
                com.bytedance.android.livesdk.log.h.a().a("livesdk_guide_after_draw", map, new Object[0]);
            }
            Runnable runnable = i;
            if (runnable != null) {
                runnable.run();
            }
        }
        k();
        i = (Runnable) ZeusTransformUtils.preCheckCast((Object) null, Runnable.class, "com.byted.broadcast.lite");
    }

    private final DrawerGuideConfig m() {
        DrawerGuideConfig _live_drawer_entrance_redesign = LiveInitSettingKeys.get_LIVE_DRAWER_ENTRANCE_REDESIGN();
        return _live_drawer_entrance_redesign != null ? _live_drawer_entrance_redesign : new DrawerGuideConfig();
    }
}
