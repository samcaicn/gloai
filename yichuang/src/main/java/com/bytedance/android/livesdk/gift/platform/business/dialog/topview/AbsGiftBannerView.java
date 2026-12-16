package com.bytedance.android.livesdk.gift.platform.business.dialog.topview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.live.core.utils.ae;
import com.bytedance.android.livesdk.gift.model.GiftBanner;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.gift.model.j;
import com.bytedance.android.livesdk.gift.platform.business.dialog.topview.IPanelTopViewCallback;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: AbsGiftBannerView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010$\u001a\u00020%H&J\u0010\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020(H\u0016J\u0012\u0010)\u001a\u00020%2\b\u0010*\u001a\u0004\u0018\u00010\nH&R(\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n@DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u0007X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u001dX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u0006+"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/AbsGiftBannerView;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/IPanelTopViewCallback;", "context", "Landroid/content/Context;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "layoutId", "", "(Landroid/content/Context;Lcom/bytedance/ies/sdk/widgets/DataCenter;I)V", "<set-?>", "Lcom/bytedance/android/livesdk/gift/model/GiftBanner;", "bannerInfo", "getBannerInfo", "()Lcom/bytedance/android/livesdk/gift/model/GiftBanner;", "setBannerInfo", "(Lcom/bytedance/android/livesdk/gift/model/GiftBanner;)V", "getContext", "()Landroid/content/Context;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "gift", "Lcom/bytedance/android/livesdk/gift/model/Gift;", "getGift", "()Lcom/bytedance/android/livesdk/gift/model/Gift;", "setGift", "(Lcom/bytedance/android/livesdk/gift/model/Gift;)V", "getLayoutId", "()I", "rootView", "Landroid/view/ViewGroup;", "getRootView", "()Landroid/view/ViewGroup;", "topView", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/PanelTopView;", "getTopView", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/PanelTopView;", "onClickBanner", "", "onGiftSendSucceed", "result", "Lcom/bytedance/android/livesdk/gift/model/SendGiftResult;", "updateBanner", "info", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class AbsGiftBannerView implements IPanelTopViewCallback {
    private final ViewGroup a;
    private final PanelTopView b;
    private c c;
    private GiftBanner d;
    private final Context e;
    private final com.bytedance.ies.sdk.widgets.a f;
    private final int g;

    public abstract void a();

    public void a(j jVar) {
        l.d(jVar, "result");
    }

    public abstract void b(GiftBanner giftBanner);

    public AbsGiftBannerView(Context context, com.bytedance.ies.sdk.widgets.a aVar, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(aVar, "dataCenter");
        Context wrapperContext = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.e = wrapperContext;
        this.f = aVar;
        this.g = i;
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(wrapperContext), i, (ViewGroup) ZeusTransformUtils.preCheckCast(new FrameLayout(wrapperContext), ViewGroup.class, "com.byted.broadcast.lite"), false, "com.byted.broadcast.lite");
        if (inflate == null) {
            throw new u("null cannot be cast to non-null type android.view.ViewGroup");
        }
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(inflate, ViewGroup.class, "com.byted.broadcast.lite");
        this.a = viewGroup;
        viewGroup.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        this.b = new PanelTopView((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite"), ae.a(viewGroup.getLayoutParams()), (IPanelTopViewCallback) ZeusTransformUtils.preCheckCast(this, IPanelTopViewCallback.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.topview.IPanelTopViewCallback
    public void g() {
        IPanelTopViewCallback.a.a(this);
    }

    /* renamed from: getContext, reason: from getter */
    public final Context getE() {
        return this.e;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.topview.IPanelTopViewCallback
    public void h() {
        IPanelTopViewCallback.a.b(this);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.topview.IPanelTopViewCallback
    public void i() {
        IPanelTopViewCallback.a.c(this);
    }

    /* renamed from: f, reason: from getter */
    public final com.bytedance.ies.sdk.widgets.a getF() {
        return this.f;
    }

    /* renamed from: b, reason: from getter */
    public final ViewGroup getA() {
        return this.a;
    }

    /* renamed from: c, reason: from getter */
    public final PanelTopView getB() {
        return this.b;
    }

    public final void a(c cVar) {
        this.c = cVar;
    }

    /* renamed from: d, reason: from getter */
    public final c getC() {
        return this.c;
    }

    public final void a(GiftBanner giftBanner) {
        this.d = giftBanner;
    }

    /* renamed from: e, reason: from getter */
    public final GiftBanner getD() {
        return this.d;
    }

    /* compiled from: AbsGiftBannerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/livesdk/gift/platform/business/dialog/topview/AbsGiftBannerView$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AbsGiftBannerView.this.a();
        }
    }
}
