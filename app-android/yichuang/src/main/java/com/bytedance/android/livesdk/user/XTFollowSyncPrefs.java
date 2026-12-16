package com.bytedance.android.livesdk.user;

import com.bytedance.android.live.core.utils.av;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.x;

/* compiled from: XTFollowSyncUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001e\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R+\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR+\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u0007\"\u0004\b\u000e\u0010\tR+\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\tR+\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0016\u0010\u0007\"\u0004\b\u0017\u0010\tR+\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR+\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\u0010\u001a\u0004\b\u001f\u0010\u0007\"\u0004\b \u0010\t¨\u0006\""}, d2 = {"Lcom/bytedance/android/livesdk/user/XTFollowSyncPrefs;", "Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs;", "()V", "<set-?>", "", "anchorDialogCntToday", "getAnchorDialogCntToday", "()I", "setAnchorDialogCntToday", "(I)V", "anchorDialogCntToday$delegate", "Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs$PrefUserDailyKey;", "anchorDialogCntTotal", "getAnchorDialogCntTotal", "setAnchorDialogCntTotal", "anchorDialogCntTotal$delegate", "Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs$PrefUserKey;", "followDialogCntToday", "getFollowDialogCntToday", "setFollowDialogCntToday", "followDialogCntToday$delegate", "followDialogCntTotal", "getFollowDialogCntTotal", "setFollowDialogCntTotal", "followDialogCntTotal$delegate", "followDialogCntWeek", "getFollowDialogCntWeek", "setFollowDialogCntWeek", "followDialogCntWeek$delegate", "Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs$PrefUserWeekKey;", "syncFollowSucToastCnt", "getSyncFollowSucToastCnt", "setSyncFollowSucToastCnt", "syncFollowSucToastCnt$delegate", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.user.n, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class XTFollowSyncPrefs extends av {
    static final /* synthetic */ kotlin.c.h[] a = {(kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new p(x.b(XTFollowSyncPrefs.class), "syncFollowSucToastCnt", "getSyncFollowSucToastCnt()I")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new p(x.b(XTFollowSyncPrefs.class), "anchorDialogCntToday", "getAnchorDialogCntToday()I")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new p(x.b(XTFollowSyncPrefs.class), "anchorDialogCntTotal", "getAnchorDialogCntTotal()I")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new p(x.b(XTFollowSyncPrefs.class), "followDialogCntToday", "getFollowDialogCntToday()I")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new p(x.b(XTFollowSyncPrefs.class), "followDialogCntTotal", "getFollowDialogCntTotal()I")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new p(x.b(XTFollowSyncPrefs.class), "followDialogCntWeek", "getFollowDialogCntWeek()I")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)};
    public static final XTFollowSyncPrefs b;
    private static final av.d c;
    private static final av.c d;
    private static final av.d e;
    private static final av.c f;
    private static final av.d g;
    private static final av.e h;

    public final void a(int i) {
        c.a(this, a[0], Integer.valueOf(i));
    }

    public final int b() {
        return ((Number) ZeusTransformUtils.preCheckCast(c.a(this, a[0]), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
    }

    public final void b(int i) {
        d.a(this, a[1], Integer.valueOf(i));
    }

    public final int c() {
        return ((Number) ZeusTransformUtils.preCheckCast(d.a(this, a[1]), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
    }

    public final void c(int i) {
        e.a(this, a[2], Integer.valueOf(i));
    }

    public final int d() {
        return ((Number) ZeusTransformUtils.preCheckCast(e.a(this, a[2]), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
    }

    public final void d(int i) {
        f.a(this, a[3], Integer.valueOf(i));
    }

    public final int e() {
        return ((Number) ZeusTransformUtils.preCheckCast(f.a(this, a[3]), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
    }

    public final void e(int i) {
        g.a(this, a[4], Integer.valueOf(i));
    }

    public final int f() {
        return ((Number) ZeusTransformUtils.preCheckCast(g.a(this, a[4]), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
    }

    public final void f(int i) {
        h.a(this, a[5], Integer.valueOf(i));
    }

    public final int g() {
        return ((Number) ZeusTransformUtils.preCheckCast(h.a(this, a[5]), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
    }

    /* compiled from: XTFollowSyncUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.user.n$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class AnonymousClass1 extends kotlin.jvm.internal.m implements Function0<String> {
        public static final AnonymousClass1 a = new AnonymousClass1();

        AnonymousClass1() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            f g = TTLiveSDKContext.getHostService().g();
            kotlin.jvm.internal.l.b(g, "TTLiveSDKContext.getHostService().user()");
            String b = g.b();
            kotlin.jvm.internal.l.b(b, "TTLiveSDKContext.getHost…ce().user().currentUserId");
            return b;
        }
    }

    private XTFollowSyncPrefs() {
        super((String) null, (Function0) ZeusTransformUtils.preCheckCast(AnonymousClass1.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    static {
        XTFollowSyncPrefs xTFollowSyncPrefs = new XTFollowSyncPrefs();
        b = xTFollowSyncPrefs;
        c = new av.d(xTFollowSyncPrefs, "sync_follow_suc_cnt", 0);
        d = new av.c(xTFollowSyncPrefs, "anchor_dialog_cnt_today", 0);
        e = new av.d(xTFollowSyncPrefs, "anchor_dialog_cnt_total", 0);
        f = new av.c(xTFollowSyncPrefs, "follow_dialog_cnt_today", 0);
        g = new av.d(xTFollowSyncPrefs, "follow_dialog_cnt_total", 0);
        h = new av.e(xTFollowSyncPrefs, "follow_dialog_cnt_week", 0);
    }
}
