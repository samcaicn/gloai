package com.bytedance.android.livesdk.chatroom.viewmodule;

import com.bytedance.android.live.core.utils.TypeDelegationPrefs;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.x;

/* compiled from: LiveTicketExpandManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eR+\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR+\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u0007\"\u0004\b\u000e\u0010\tR+\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\tR+\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0016\u0010\u0007\"\u0004\b\u0017\u0010\t¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/LiveTicketExpandManager;", "Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs;", "()V", "<set-?>", "", "enterRoomTodayShowCnt", "getEnterRoomTodayShowCnt", "()I", "setEnterRoomTodayShowCnt", "(I)V", "enterRoomTodayShowCnt$delegate", "Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs$PrefDailyKey;", "enterRoomTotalShowCnt", "getEnterRoomTotalShowCnt", "setEnterRoomTotalShowCnt", "enterRoomTotalShowCnt$delegate", "Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs$PrefKey;", "exitRoomTodayShowCnt", "getExitRoomTodayShowCnt", "setExitRoomTodayShowCnt", "exitRoomTodayShowCnt$delegate", "exitRoomTotalShowCnt", "getExitRoomTotalShowCnt", "setExitRoomTotalShowCnt", "exitRoomTotalShowCnt$delegate", "enterRoom", "", "exitRoom", "", "afterInterceptRunnable", "Ljava/lang/Runnable;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.m, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveTicketExpandManager extends av {
    static final /* synthetic */ kotlin.c.h[] a = {(kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new p(x.b(LiveTicketExpandManager.class), "enterRoomTodayShowCnt", "getEnterRoomTodayShowCnt()I")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new p(x.b(LiveTicketExpandManager.class), "enterRoomTotalShowCnt", "getEnterRoomTotalShowCnt()I")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new p(x.b(LiveTicketExpandManager.class), "exitRoomTodayShowCnt", "getExitRoomTodayShowCnt()I")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new p(x.b(LiveTicketExpandManager.class), "exitRoomTotalShowCnt", "getExitRoomTotalShowCnt()I")), kotlin.c.h.class, "com.byted.broadcast.lite")};
    public static final LiveTicketExpandManager b;
    private static final av.a c;
    private static final av.b d;
    private static final av.a e;
    private static final av.b f;

    private final void a(int i) {
        c.a(this, a[0], Integer.valueOf(i));
    }

    private final void b(int i) {
        d.a(this, a[1], Integer.valueOf(i));
    }

    private final int c() {
        return ((Number) ZeusTransformUtils.preCheckCast(c.a(this, a[0]), Number.class, "com.byted.broadcast.lite")).intValue();
    }

    private final void c(int i) {
        e.a(this, a[2], Integer.valueOf(i));
    }

    private final int d() {
        return ((Number) ZeusTransformUtils.preCheckCast(d.a(this, a[1]), Number.class, "com.byted.broadcast.lite")).intValue();
    }

    private final void d(int i) {
        glide.a(this, a[3], Integer.valueOf(i));
    }

    private final int e() {
        return ((Number) ZeusTransformUtils.preCheckCast(e.a(this, a[2]), Number.class, "com.byted.broadcast.lite")).intValue();
    }

    private final int f() {
        return ((Number) ZeusTransformUtils.preCheckCast(glide.a(this, a[3]), Number.class, "com.byted.broadcast.lite")).intValue();
    }

    private LiveTicketExpandManager() {
        super((String) null, (Function0) null, 2, (kotlin.jvm.internal.g) null);
    }

    static {
        LiveTicketExpandManager liveTicketExpandManager = new LiveTicketExpandManager();
        b = liveTicketExpandManager;
        c = new av.a(liveTicketExpandManager, "enter_room_ticket_expand_today_show_cnt", 0);
        d = new av.b(liveTicketExpandManager, "enter_room_ticket_expand_total_show_cnt", 0);
        e = new av.a(liveTicketExpandManager, "exit_room_ticket_expand_today_show_cnt", 0);
        f = new av.b(liveTicketExpandManager, "exit_room_ticket_expand_total_show_cnt", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b() {
        /*
            r7 = this;
            com.bytedance.android.livesdk.al.d r0 = com.bytedance.android.livesdk.TTLiveSDKContext.getHostService()
            com.bytedance.android.livesdkapi.commerce.IHostCommerceServiceLive r0 = r0.i()
            if (r0 == 0) goto L73
            com.bytedance.android.live.core.setting.SettingKey<com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting> r1 = com.bytedance.android.livesdk.config.LiveConfigSettingKeys.LIVE_TICKET_EXPAND_SETTING
            java.lang.String r2 = "LiveConfigSettingKeys.LIVE_TICKET_EXPAND_SETTING"
            kotlin.jvm.internal.l.b(r1, r2)
            java.lang.Object r1 = r1.getValue()
            java.lang.Class<com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting> r3 = com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting.class
            java.lang.String r4 = "com.byted.broadcast.lite"
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r3, r4)
            com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting r1 = (com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting) r1
            boolean r1 = r1.freqControlEnable
            r3 = 1
            if (r1 == 0) goto L70
            int r1 = r7.c()
            com.bytedance.android.live.core.setting.SettingKey<com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting> r5 = com.bytedance.android.livesdk.config.LiveConfigSettingKeys.LIVE_TICKET_EXPAND_SETTING
            kotlin.jvm.internal.l.b(r5, r2)
            java.lang.Object r5 = r5.getValue()
            java.lang.Class<com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting> r6 = com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r4)
            com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting r5 = (com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting) r5
            int r5 = r5.enterRoomDailyShowLimit
            if (r1 >= r5) goto L58
            int r1 = r7.d()
            com.bytedance.android.live.core.setting.SettingKey<com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting> r5 = com.bytedance.android.livesdk.config.LiveConfigSettingKeys.LIVE_TICKET_EXPAND_SETTING
            kotlin.jvm.internal.l.b(r5, r2)
            java.lang.Object r2 = r5.getValue()
            java.lang.Class<com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting> r5 = com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r4)
            com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting r2 = (com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting) r2
            int r2 = r2.enterRoomTotalShowLimit
            if (r1 >= r2) goto L58
            r1 = 1
            goto L59
        L58:
            r1 = 0
        L59:
            boolean r0 = r0.showEnterRoomTicketExpandDialog(r1)
            if (r0 == 0) goto L73
            int r0 = r7.c()
            int r0 = r0 + r3
            r7.a(r0)
            int r0 = r7.d()
            int r0 = r0 + r3
            r7.b(r0)
            goto L73
        L70:
            r0.showEnterRoomTicketExpandDialog(r3)
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.LiveTicketExpandManager.b():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0062, code lost:
    
        if (r3 < ((com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6.getValue(), com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting.class, "com.byted.broadcast.lite")).exitRoomTotalShowLimit) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(java.lang.Runnable r9) {
        /*
            r8 = this;
            java.lang.Class<java.lang.Runnable> r0 = java.lang.Runnable.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r9, r0, r1)
            java.lang.Runnable r9 = (java.lang.Runnable) r9
            java.lang.String r0 = "afterInterceptRunnable"
            kotlin.jvm.internal.l.d(r9, r0)
            com.bytedance.android.livesdk.al.d r0 = com.bytedance.android.livesdk.TTLiveSDKContext.getHostService()
            com.bytedance.android.livesdkapi.commerce.IHostCommerceServiceLive r0 = r0.i()
            r2 = 0
            if (r0 == 0) goto L91
            com.bytedance.android.live.core.setting.SettingKey<com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting> r3 = com.bytedance.android.livesdk.config.LiveConfigSettingKeys.LIVE_TICKET_EXPAND_SETTING
            java.lang.String r4 = "LiveConfigSettingKeys.LIVE_TICKET_EXPAND_SETTING"
            kotlin.jvm.internal.l.b(r3, r4)
            java.lang.Object r3 = r3.getValue()
            java.lang.Class<com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting> r5 = com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r5, r1)
            com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting r3 = (com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting) r3
            boolean r3 = r3.freqControlEnable
            r5 = 1
            if (r3 == 0) goto L64
            int r3 = r8.e()
            com.bytedance.android.live.core.setting.SettingKey<com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting> r6 = com.bytedance.android.livesdk.config.LiveConfigSettingKeys.LIVE_TICKET_EXPAND_SETTING
            kotlin.jvm.internal.l.b(r6, r4)
            java.lang.Object r6 = r6.getValue()
            java.lang.Class<com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting> r7 = com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r7, r1)
            com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting r6 = (com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting) r6
            int r6 = r6.exitRoomDailyShowLimit
            if (r3 >= r6) goto L65
            int r3 = r8.f()
            com.bytedance.android.live.core.setting.SettingKey<com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting> r6 = com.bytedance.android.livesdk.config.LiveConfigSettingKeys.LIVE_TICKET_EXPAND_SETTING
            kotlin.jvm.internal.l.b(r6, r4)
            java.lang.Object r6 = r6.getValue()
            java.lang.Class<com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting> r7 = com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r7, r1)
            com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting r6 = (com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting) r6
            int r6 = r6.exitRoomTotalShowLimit
            if (r3 >= r6) goto L65
        L64:
            r2 = 1
        L65:
            boolean r9 = r0.showExitRoomTicketExpandDialog(r2, r9)
            if (r9 == 0) goto L90
            com.bytedance.android.live.core.setting.SettingKey<com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting> r0 = com.bytedance.android.livesdk.config.LiveConfigSettingKeys.LIVE_TICKET_EXPAND_SETTING
            kotlin.jvm.internal.l.b(r0, r4)
            java.lang.Object r0 = r0.getValue()
            java.lang.Class<com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting> r2 = com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting r0 = (com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting) r0
            boolean r0 = r0.freqControlEnable
            if (r0 == 0) goto L90
            int r0 = r8.e()
            int r0 = r0 + r5
            r8.c(r0)
            int r0 = r8.f()
            int r0 = r0 + r5
            r8.d(r0)
        L90:
            return r9
        L91:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.LiveTicketExpandManager.a(java.lang.Runnable):boolean");
    }
}
