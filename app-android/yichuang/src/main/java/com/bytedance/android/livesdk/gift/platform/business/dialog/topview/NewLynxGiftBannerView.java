package com.bytedance.android.livesdk.gift.platform.business.dialog.topview;

import android.content.Context;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.aa;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.gift.model.GiftBanner;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.gift.model.g;
import com.bytedance.android.livesdk.gift.model.j;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.util.LynxGiftBannerMonitor;
import com.bytedance.android.livesdk.gift.util.f;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.collections.s;
import kotlin.d.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.t;
import org.json.JSONObject;

/* compiled from: NewLynxGiftBannerView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0014\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fH\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0006\u0010\u0013\u001a\u00020\u000fJ\b\u0010\u0014\u001a\u00020\u000fH\u0016J\u0006\u0010\u0015\u001a\u00020\u000fJ\u0012\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/NewLynxGiftBannerView;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/AbsGiftBannerView;", "context", "Landroid/content/Context;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "layoutId", "", "(Landroid/content/Context;Lcom/bytedance/ies/sdk/widgets/DataCenter;I)V", "mCurrentHybridCard", "Lcom/bytedance/android/annie/api/card/HybridCard;", "getCommonParams", "", "", "onClickBanner", "", "onGiftSendSucceed", "result", "Lcom/bytedance/android/livesdk/gift/model/SendGiftResult;", "onHybridViewReady", "onPanelDestroyed", "release", "updateBanner", "info", "Lcom/bytedance/android/livesdk/gift/model/GiftBanner;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.a.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NewLynxGiftBannerView extends AbsGiftBannerView {
    private com.bytedance.android.annie.a.b.a a;

    /* compiled from: NewLynxGiftBannerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/gift/model/GiftResultData;", "kotlin.jvm.PlatformType", "it", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.a.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends m implements Function1<g, g> {
        public static final a a = new a();

        a() {
            super(1);
        }

        public final g a(g gVar) {
            return gVar;
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a((g) ZeusTransformUtils.preCheckCast(obj, g.class, "com.byted.broadcast.lite"));
        }
    }

    public /* synthetic */ NewLynxGiftBannerView(Context context, com.bytedance.ies.sdk.widgets.a aVar, int i, int i2, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), aVar, (i2 & 4) != 0 ? ZeusTransformUtils.mapRes(R.layout.ttlive_gift_top_lynx_banner, "layout", "ttlive_gift_top_lynx_banner") : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public NewLynxGiftBannerView(android.content.Context r3, com.bytedance.ies.sdk.widgets.a r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "dataCenter"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.topview.NewLynxGiftBannerView.<init>(android.content.Context, com.bytedance.ies.sdk.widgets.a, int):void");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.topview.AbsGiftBannerView
    public void b(GiftBanner giftBanner) {
        Map map;
        c d;
        String J;
        c d2 = getC();
        if (d2 != null) {
            JsonElement jsonTree = GsonHelper.getDefault().toJsonTree(((IGiftService) ZeusTransformUtils.preCheckCast(e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).findGiftExtraInfo(d2.d()));
            if (!ZeusTransformUtils.instanceOf(jsonTree, JsonObject.class)) {
                jsonTree = null;
            }
            JsonObject jsonObject = (JsonObject) ZeusTransformUtils.preCheckCast(jsonTree, JsonObject.class, "com.byted.broadcast.lite");
            if (jsonObject != null) {
                map = aa.a(jsonObject);
                k();
                d = getC();
                if (d != null || (J = d.J()) == null) {
                }
                com.bytedance.android.annie.a.b.a hybridCard = ((IBrowserService) ZeusTransformUtils.preCheckCast(e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).getHybridCard((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getE(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), com.bytedance.android.annie.a.a.a(com.bytedance.android.annie.a.g.a.a(J, l())), (com.bytedance.android.annie.a.e.a) ZeusTransformUtils.preCheckCast(new b(this, map), com.bytedance.android.annie.a.e.a.class, "com.byted.broadcast.lite"));
                this.a = hybridCard;
                getA().addView((View) ZeusTransformUtils.preCheckCast(hybridCard, View.class, "com.byted.broadcast.lite"));
                if (hybridCard != null) {
                    hybridCard.a((String) null, map);
                    return;
                }
                return;
            }
        }
        map = null;
        k();
        d = getC();
        if (d != null) {
        }
    }

    /* compiled from: NewLynxGiftBannerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\n¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/topview/NewLynxGiftBannerView$updateBanner$1$hybridCard$1", "Lcom/bytedance/android/annie/api/monitor/CommonLifecycle;", "onLoadFail", "", "view", "Landroid/view/View;", IHostAction.BUNDLE_URL, "", "reason", "onLoadSuccess", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.a.f$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends com.bytedance.android.annie.a.e.a {
        final /* synthetic */ NewLynxGiftBannerView a;
        final /* synthetic */ Map b;

        b(NewLynxGiftBannerView newLynxGiftBannerView, Map map) {
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            this.a = newLynxGiftBannerView;
            this.b = map2;
        }

        public void b(View view) {
            super.b(view);
            this.a.j();
        }

        public void a(View view, String str, String str2) {
            super.a(view, str, str2);
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.topview.AbsGiftBannerView
    public void a() {
        LynxGiftBannerMonitor lynxGiftBannerMonitor = LynxGiftBannerMonitor.a;
        c d = getC();
        String J = d != null ? d.J() : null;
        c d2 = getC();
        lynxGiftBannerMonitor.a(J, d2 != null ? Long.valueOf(d2.d()) : null);
        com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.d(), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.topview.AbsGiftBannerView
    public void a(j jVar) {
        kotlin.d.e r;
        kotlin.d.e d;
        l.d(jVar, "result");
        List<g> list = jVar.r;
        g gVar = (list == null || (r = s.r((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite"))) == null || (d = h.d(r, (Function1) ZeusTransformUtils.preCheckCast(a.a, Function1.class, "com.byted.broadcast.lite"))) == null) ? null : (g) ZeusTransformUtils.preCheckCast(h.b(d), g.class, "com.byted.broadcast.lite");
        if (gVar != null) {
            Map b2 = ak.b(new n[]{t.a("gift_banner", gVar.i), t.a("gift_id", Long.valueOf(gVar.c)), t.a("gift_extra", gVar.k)});
            com.bytedance.android.annie.a.b.a aVar = this.a;
            if (aVar != null) {
                aVar.a("H5_giftBannerStatusChange", GsonHelper.get().toJson(b2).toString());
            }
        }
    }

    private final Map<String, String> l() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        User.a ownRoom;
        List c;
        String str8;
        User owner;
        String secUid;
        String ownerUserId;
        String secUid2;
        String id;
        Room a2 = com.bytedance.android.live.core.utils.l.a(getF()).a();
        User f = glide.f();
        User user = (User) ZeusTransformUtils.preCheckCast(getF().b("data_user_in_room", (Object) null), User.class, "com.byted.broadcast.lite");
        n[] nVarArr = new n[9];
        String str9 = "";
        if (a2 == null || (str = String.valueOf(a2.getId())) == null) {
            str = "";
        }
        nVarArr[0] = t.a(DefaultLivePlayerActivity.ROOM_ID, str);
        if (user == null || (id = user.getId()) == null || (str2 = id.toString()) == null) {
            str2 = "";
        }
        nVarArr[1] = t.a("user_id", str2);
        if (user == null || (secUid2 = user.getSecUid()) == null || (str3 = secUid2.toString()) == null) {
            str3 = "";
        }
        nVarArr[2] = t.a("sec_user_id", str3);
        if (a2 == null || (ownerUserId = a2.getOwnerUserId()) == null || (str4 = ownerUserId.toString()) == null) {
            str4 = "";
        }
        nVarArr[3] = t.a("anchor_id", str4);
        if (a2 == null || (owner = a2.getOwner()) == null || (secUid = owner.getSecUid()) == null || (str5 = secUid.toString()) == null) {
            str5 = "";
        }
        nVarArr[4] = t.a("sec_anchor_id", str5);
        c d = getC();
        if (d == null || (str6 = String.valueOf(d.d())) == null) {
            str6 = "";
        }
        nVarArr[5] = t.a("gift_id", str6);
        c d2 = getC();
        if (d2 == null || (str7 = String.valueOf(d2.M())) == null) {
            str7 = "";
        }
        nVarArr[6] = t.a("req_extra_type", str7);
        nVarArr[7] = t.a("to_user_id", String.valueOf(f != null ? glide.getId() : null));
        if (f != null && (ownRoom = glide.getOwnRoom()) != null && (c = ownRoom.c()) != null) {
            List list = c.size() > 0 ? c : null;
            if (list != null && (str8 = (String) ZeusTransformUtils.preCheckCast(list.get(0), String.class, "com.byted.broadcast.lite")) != null) {
                str9 = str8;
            }
        }
        nVarArr[8] = t.a("to_room_id", str9);
        return ak.a(nVarArr);
    }

    public final void j() {
        GiftBanner I;
        JSONObject jSONObject = new JSONObject();
        c d = getC();
        jSONObject.put("click_scheme", (d == null || (I = d.I()) == null) ? null : I.e);
        jSONObject.put("eventName", "event_gift_banner_click_scheme");
        com.bytedance.android.annie.a.b.a aVar = this.a;
        if (aVar != null) {
            aVar.a("H5_webcastNotification", jSONObject);
        }
    }

    public final void k() {
        getA().removeAllViews();
        com.bytedance.android.annie.a.b.a aVar = this.a;
        if (aVar != null) {
            aVar.b_();
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.topview.AbsGiftBannerView, com.bytedance.android.livesdk.gift.platform.business.dialog.topview.IPanelTopViewCallback
    public void i() {
        k();
    }
}
