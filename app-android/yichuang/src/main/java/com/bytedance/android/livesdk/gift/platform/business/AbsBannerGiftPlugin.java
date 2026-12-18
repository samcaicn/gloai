package com.bytedance.android.livesdk.gift.platform.business;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.gift.model.GiftBanner;
import com.bytedance.android.livesdk.gift.platform.business.dialog.topview.AbsGiftBannerView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.topview.GiftBannerView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.topview.GiftBannerViewManager;
import com.bytedance.android.livesdk.gift.platform.business.dialog.topview.IPanelTopViewService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.topview.PanelTopViewController;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.t;

/* compiled from: AbsBannerGiftPlugin.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 /2\u00020\u0001:\u0002/0B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0013H&J\u0012\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u001c\u0010\n\u001a\u0004\u0018\u00010\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u001c\u0010!\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010\"\u001a\u0004\u0018\u00010 H\u0016J\u0012\u0010#\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010 H\u0016J\b\u0010$\u001a\u00020\u001eH\u0016J\b\u0010%\u001a\u00020\u000eH\u0016J\u0016\u0010&\u001a\u00020\u000e2\f\u0010'\u001a\b\u0012\u0002\b\u0003\u0018\u00010(H\u0017J\u0010\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020+H\u0016J\u0016\u0010,\u001a\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u000e0\u000e0-H\u0016J\u0010\u0010.\u001a\u0004\u0018\u00010\u0013*\u0004\u0018\u00010\u0013H\u0002J\u0014\u0010.\u001a\u0004\u0018\u00010\u0013*\b\u0012\u0002\b\u0003\u0018\u00010(H\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u000e0\u000e0\rX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001a¨\u00061"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/AbsBannerGiftPlugin;", "Lcom/bytedance/android/livesdk/gift/platform/business/SimpleGiftPlugin;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "context", "Landroid/content/Context;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;Landroid/content/Context;)V", "_bannerView", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/AbsGiftBannerView;", "bannerView", "getBannerView", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/AbsGiftBannerView;", "bannerVisible", "Lio/reactivex/subjects/PublishSubject;", "", "kotlin.jvm.PlatformType", "getBannerVisible", "()Lio/reactivex/subjects/PublishSubject;", "curGift", "Lcom/bytedance/android/livesdk/gift/model/Gift;", "getCurGift", "()Lcom/bytedance/android/livesdk/gift/model/Gift;", "setCurGift", "(Lcom/bytedance/android/livesdk/gift/model/Gift;)V", "curGiftId", "", "Ljava/lang/Long;", "canShowBanner", "gift", "clickBanner", "", "uriString", "", "logDefaultGiftClick", "userId", "logDefaultGiftShow", "onDestroy", "onGiftPanelHide", "onGiftSelected", "panel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "onGiftSendSucceed", "result", "Lcom/bytedance/android/livesdk/gift/model/SendGiftResult;", "provideTopViewController", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/PanelTopViewController;", "asBannerGift", "Companion", "DefaultBannerView", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class AbsBannerGiftPlugin extends SimpleGiftPlugin {
    private com.bytedance.android.livesdk.gift.model.c b;
    private Long c;
    private final PublishSubject<Boolean> d;
    private AbsGiftBannerView e;
    public static final a a = new a(null);
    private static final long f = f;
    private static final long f = f;

    public abstract boolean b(com.bytedance.android.livesdk.gift.model.c cVar);

    /* compiled from: AbsBannerGiftPlugin.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"<anonymous>", "", "visible", "", "kotlin.jvm.PlatformType", "service", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/IPanelTopViewService;", "invoke", "(Ljava/lang/Boolean;Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/IPanelTopViewService;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function2<Boolean, IPanelTopViewService, ab> {
        c() {
            super(2);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"), (IPanelTopViewService) ZeusTransformUtils.preCheckCast(obj2, IPanelTopViewService.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(Boolean bool, IPanelTopViewService iPanelTopViewService) {
            IPanelTopViewService iPanelTopViewService2 = (IPanelTopViewService) ZeusTransformUtils.wrapperContextForParams(iPanelTopViewService, IPanelTopViewService.class, "com.byted.broadcast.lite");
            l.d(iPanelTopViewService2, "service");
            l.b(bool, "visible");
            if (bool.booleanValue()) {
                AbsGiftBannerView g = AbsBannerGiftPlugin.this.g();
                if (!iPanelTopViewService2.a() && g != null) {
                    iPanelTopViewService2.a(g.getB());
                }
                AbsBannerGiftPlugin.this.a(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
                return;
            }
            iPanelTopViewService2.b();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AbsBannerGiftPlugin(com.bytedance.ies.sdk.widgets.a r3, android.content.Context r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.String r0 = "dataCenter"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3, r4)
            io.reactivex.subjects.PublishSubject r3 = io.reactivex.subjects.PublishSubject.create()
            java.lang.String r4 = "PublishSubject.create<Boolean>()"
            kotlin.jvm.internal.l.b(r3, r4)
            r2.d = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.AbsBannerGiftPlugin.<init>(com.bytedance.ies.sdk.widgets.a, android.content.Context):void");
    }

    /* compiled from: AbsBannerGiftPlugin.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/AbsBannerGiftPlugin$Companion;", "", "()V", "MONKEY_GAME_GIFT_ID", "", "getMONKEY_GAME_GIFT_ID", "()J", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* renamed from: e, reason: from getter */
    public final com.bytedance.android.livesdk.gift.model.c getB() {
        return this.b;
    }

    public final PublishSubject<Boolean> f() {
        return this.d;
    }

    public final AbsGiftBannerView g() {
        return a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), getB());
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.SimpleGiftPlugin, com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        com.bytedance.android.livesdk.gift.model.c f2 = f(bVar);
        this.b = f2;
        if (f2 != null) {
            this.c = Long.valueOf(f2.d());
            AbsGiftBannerView g = g();
            if (g != null) {
                g.a(f2);
            }
            AbsGiftBannerView g2 = g();
            if (g2 != null) {
                g2.b(f2.I());
            }
            this.d.onNext(true);
        } else {
            this.c = 0L;
            this.d.onNext(false);
        }
        return super.a(bVar);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.SimpleGiftPlugin, com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin
    public void d() {
        super.d();
        GiftBannerViewManager.a.a();
        this.e = (AbsGiftBannerView) ZeusTransformUtils.preCheckCast((Object) null, AbsGiftBannerView.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.SimpleGiftPlugin, com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean a() {
        GiftBannerViewManager.a.a();
        this.e = (AbsGiftBannerView) ZeusTransformUtils.preCheckCast((Object) null, AbsGiftBannerView.class, "com.byted.broadcast.lite");
        return super.a();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.SimpleGiftPlugin, com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean a(com.bytedance.android.livesdk.gift.model.j jVar) {
        l.d(jVar, "result");
        AbsGiftBannerView g = g();
        if (g == null) {
            return false;
        }
        g.a(jVar);
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.SimpleGiftPlugin, com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin
    public PanelTopViewController<Boolean> c() {
        return new PanelTopViewController<>((Observable) ZeusTransformUtils.preCheckCast(this.d, Observable.class, "com.byted.broadcast.lite"), (Function2) ZeusTransformUtils.preCheckCast(new c(), Function2.class, "com.byted.broadcast.lite"));
    }

    private final com.bytedance.android.livesdk.gift.model.c f(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        Object y = bVar != null ? bVar.y() : null;
        if (!ZeusTransformUtils.instanceOf(y, com.bytedance.android.livesdk.gift.model.c.class)) {
            y = null;
        }
        com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
        if (cVar != null) {
            return c(cVar);
        }
        return null;
    }

    private final com.bytedance.android.livesdk.gift.model.c c(com.bytedance.android.livesdk.gift.model.c cVar) {
        if (cVar == null || !b(cVar)) {
            return null;
        }
        return cVar;
    }

    public void a(String str) {
        n[] nVarArr = new n[2];
        Object obj = this.c;
        if (obj == null) {
            obj = "";
        }
        nVarArr[0] = t.a("gift_id", obj.toString());
        if (str == null) {
            str = "";
        }
        nVarArr[1] = t.a("user_id", str.toString());
        com.bytedance.android.livesdk.log.h.a().a("livesdk_gift_bubble_banner_show", ak.a(nVarArr), new Object[]{Room.class, s.class});
    }

    public void a(String str, String str2) {
        Map a2 = ak.a(t.a("uri", String.valueOf(str)));
        com.bytedance.android.live.core.monitor.f.a("ttlive_default_gift_banner_click", 0, a2);
        com.bytedance.android.live.core.b_.a.b("ttlive_default_banner", "ttlive_default_gift_banner_click " + a2);
        n[] nVarArr = new n[2];
        Object obj = this.c;
        if (obj == null) {
            obj = "";
        }
        nVarArr[0] = t.a("gift_id", obj.toString());
        if (str2 == null) {
            str2 = "";
        }
        nVarArr[1] = t.a("user_id", str2.toString());
        Map a3 = ak.a(nVarArr);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_gift_bubble_banner_click", a3, new Object[]{Room.class, s.class});
        Long l = this.c;
        long j = f;
        if (l != null && l.longValue() == j) {
            com.bytedance.android.livesdk.log.h.a().a("livesdk_monkey_game_rank_click", a3, new Object[]{Room.class, s.class});
        }
    }

    public void b(String str) {
        try {
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null) {
                liveService.handleSchema((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Uri.parse(str != null ? str : ""));
            }
            a(str, ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
        } catch (Throwable th) {
            com.bytedance.android.live.core.b_.a.a(6, "ttlive_default_banner", "failed to open uri " + str, th);
        }
    }

    public AbsGiftBannerView a(Context context, com.bytedance.ies.sdk.widgets.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(aVar, "dataCenter");
        if (context2 != null && this.e == null) {
            this.e = (AbsGiftBannerView) ZeusTransformUtils.preCheckCast(new b(context2, aVar, this), AbsGiftBannerView.class, "com.byted.broadcast.lite");
        }
        return this.e;
    }

    /* compiled from: AbsBannerGiftPlugin.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/AbsBannerGiftPlugin$DefaultBannerView;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/GiftBannerView;", "context", "Landroid/content/Context;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "plugin", "Lcom/bytedance/android/livesdk/gift/platform/business/AbsBannerGiftPlugin;", "(Landroid/content/Context;Lcom/bytedance/ies/sdk/widgets/DataCenter;Lcom/bytedance/android/livesdk/gift/platform/business/AbsBannerGiftPlugin;)V", "mPlugin", "onClickBanner", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends GiftBannerView {
        private final AbsBannerGiftPlugin b;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public b(android.content.Context r7, com.bytedance.ies.sdk.widgets.a r8, com.bytedance.android.livesdk.gift.platform.business.AbsBannerGiftPlugin r9) {
            /*
                r6 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
                r1 = r7
                android.content.Context r1 = (android.content.Context) r1
                java.lang.String r7 = "context"
                kotlin.jvm.internal.l.d(r1, r7)
                java.lang.String r7 = "dataCenter"
                kotlin.jvm.internal.l.d(r8, r7)
                java.lang.String r7 = "plugin"
                kotlin.jvm.internal.l.d(r9, r7)
                r3 = 0
                r4 = 4
                r5 = 0
                r0 = r6
                r2 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                r6.b = r9
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.AbsBannerGiftPlugin.b.<init>(android.content.Context, com.bytedance.ies.sdk.widgets.a, com.bytedance.android.livesdk.gift.platform.business.a):void");
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.topview.GiftBannerView, com.bytedance.android.livesdk.gift.platform.business.dialog.topview.AbsGiftBannerView
        public void a() {
            String str;
            String queryParameter;
            GiftBanner e = getD();
            if (e == null || (str = e.e) == null) {
                str = "";
            }
            Uri parse = Uri.parse(str);
            if (((parse == null || (queryParameter = parse.getQueryParameter("hide_panel")) == null) ? 0 : Integer.parseInt(queryParameter)) == 1) {
                com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.d(), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
            }
            AbsBannerGiftPlugin absBannerGiftPlugin = this.b;
            GiftBanner e2 = getD();
            absBannerGiftPlugin.b(e2 != null ? e2.e : null);
        }
    }
}
