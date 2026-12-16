package com.bytedance.android.livesdk.chatroom.viewmodule;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;

/* compiled from: BottomGuideManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u00020\u0004H\u0002R$\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000b\u0010\u0002\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/BottomGuideManager;", "", "()V", "canShow", "", "canShow$annotations", "getCanShow", "()Z", "setCanShow", "(Z)V", "hasShown", "hasShown$annotations", "getHasShown", "setHasShown", "appendShowCount", "", "getTodayCount", "", "isSameDay", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BottomGuideManager {
    public static final BottomGuideManager a = new BottomGuideManager();
    private static boolean b = true;
    private static boolean c;

    private BottomGuideManager() {
    }

    public static final void a(boolean z) {
        b = z;
    }

    public static final boolean a() {
        return b;
    }

    public static final void b(boolean z) {
        c = z;
    }

    public static final boolean b() {
        return c;
    }

    public final int c() {
        if (!e()) {
            com.bytedance.android.livesdk.ao.c<Integer> cVar = com.bytedance.android.livesdk.ao.b.fY;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_BOTTOM_GUIDE_SHOW_COUNT");
            cVar.setValue(0);
            return 0;
        }
        com.bytedance.android.livesdk.ao.c<Integer> cVar2 = com.bytedance.android.livesdk.ao.b.fY;
        kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.LIVE_BOTTOM_GUIDE_SHOW_COUNT");
        Integer value = cVar2.getValue();
        kotlin.jvm.internal.l.b(value, "LivePluginProperties.LIV…OM_GUIDE_SHOW_COUNT.value");
        return ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).intValue();
    }

    private final boolean e() {
        com.bytedance.android.livesdk.ao.c<Long> cVar = com.bytedance.android.livesdk.ao.b.fZ;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_BOTTOM_GUIDE_SHOW_TIME");
        Long l = (Long) ZeusTransformUtils.preCheckCast(cVar.getValue(), Long.class, "com.byted.broadcast.lite");
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        kotlin.jvm.internal.l.b(calendar, "showCal");
        kotlin.jvm.internal.l.b(l, "showTime");
        calendar.setTime(new Date(l.longValue()));
        kotlin.jvm.internal.l.b(calendar2, "currentCal");
        calendar2.setTime(new Date(currentTimeMillis));
        return calendar.get(6) == calendar2.get(6) && calendar.get(1) == calendar2.get(1);
    }

    public final void d() {
        com.bytedance.android.livesdk.ao.c<Integer> cVar = com.bytedance.android.livesdk.ao.b.fY;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_BOTTOM_GUIDE_SHOW_COUNT");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(cVar.getValue(), Integer.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.ao.c<Integer> cVar2 = com.bytedance.android.livesdk.ao.b.fY;
        kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.LIVE_BOTTOM_GUIDE_SHOW_COUNT");
        cVar2.setValue(Integer.valueOf(num.intValue() + 1));
        com.bytedance.android.livesdk.ao.c<Long> cVar3 = com.bytedance.android.livesdk.ao.b.fZ;
        kotlin.jvm.internal.l.b(cVar3, "LivePluginProperties.LIVE_BOTTOM_GUIDE_SHOW_TIME");
        cVar3.setValue(Long.valueOf(System.currentTimeMillis()));
    }
}
