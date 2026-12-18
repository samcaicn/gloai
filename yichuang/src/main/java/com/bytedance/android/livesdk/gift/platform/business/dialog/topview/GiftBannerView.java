package com.bytedance.android.livesdk.gift.platform.business.dialog.topview;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.textmessage.e;
import com.bytedance.android.livesdk.gift.model.GiftBanner;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.facebook.drawee.backends.pipeline.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: GiftBannerView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0016\u0018\u0000 '2\u00020\u0001:\u0001'B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\u001a\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u0016H\u0016J\b\u0010\u001d\u001a\u00020\u0016H\u0016J\u0018\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u0007H\u0016J\b\u0010 \u001a\u00020\u0016H\u0016J\b\u0010!\u001a\u00020\u0016H\u0016J\u0012\u0010\"\u001a\u00020\u00162\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u000e\u0010%\u001a\u00020\u0007*\u0004\u0018\u00010&H\u0002R\u0014\u0010\t\u001a\u00020\nX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\nX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\u0012X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006("}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/GiftBannerView;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/AbsGiftBannerView;", "context", "Landroid/content/Context;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "layoutId", "", "(Landroid/content/Context;Lcom/bytedance/ies/sdk/widgets/DataCenter;I)V", "background", "Lcom/bytedance/android/live/core/widget/HSImageView;", "getBackground", "()Lcom/bytedance/android/live/core/widget/HSImageView;", "boxAnimator", "Landroid/animation/ObjectAnimator;", "boxImage", "getBoxImage", "subTitle", "Landroid/widget/TextView;", "getSubTitle", "()Landroid/widget/TextView;", "animate", "", "cleanUp", "loadImage", "imageView", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "onAdded", "onClickBanner", "onImageLoadResult", "result", "onPanelDestroyed", "onRemoved", "updateBanner", "info", "Lcom/bytedance/android/livesdk/gift/model/GiftBanner;", "asColorInt", "", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class GiftBannerView extends AbsGiftBannerView {
    public static final a a = new a(null);
    private final TextView b;
    private final HSImageView c;
    private final HSImageView d;
    private ObjectAnimator e;

    public void a(ImageModel imageModel, int i) {
        l.d(imageModel, "imageModel");
    }

    public /* synthetic */ GiftBannerView(Context context, com.bytedance.ies.sdk.widgets.a aVar, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), aVar, (i2 & 4) != 0 ? ZeusTransformUtils.mapRes(R.layout.ttlive_blind_box_banner, "layout", "ttlive_blind_box_banner") : i);
    }

    /* compiled from: GiftBannerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/GiftBannerView$Companion;", "", "()V", "ALOG_TAG", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GiftBannerView(android.content.Context r3, com.bytedance.ies.sdk.widgets.a r4, int r5) {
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
            android.view.ViewGroup r3 = r2.getA()
            int r4 = com.byted.broadcast.lite.R.id.iv_background
            java.lang.String r5 = "id"
            java.lang.String r0 = "iv_background"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r0)
            android.view.View r4 = r3.findViewById(r4)
            java.lang.String r0 = "findViewById(R.id.iv_background)"
            kotlin.jvm.internal.l.b(r4, r0)
            java.lang.Class<com.bytedance.android.live.core.widget.HSImageView> r0 = com.bytedance.android.live.core.widget.HSImageView.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r0, r1)
            com.bytedance.android.live.core.widget.HSImageView r4 = (com.bytedance.android.live.core.widget.HSImageView) r4
            r2.c = r4
            int r4 = com.byted.broadcast.lite.R.id.tv_sub_title
            java.lang.String r0 = "tv_sub_title"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r0)
            android.view.View r4 = r3.findViewById(r4)
            java.lang.String r0 = "findViewById(R.id.tv_sub_title)"
            kotlin.jvm.internal.l.b(r4, r0)
            java.lang.Class<android.widget.TextView> r0 = android.widget.TextView.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r0, r1)
            android.widget.TextView r4 = (android.widget.TextView) r4
            r2.b = r4
            int r4 = com.byted.broadcast.lite.R.id.iv_box_image
            java.lang.String r0 = "iv_box_image"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r0)
            android.view.View r3 = r3.findViewById(r4)
            java.lang.String r4 = "findViewById(R.id.iv_box_image)"
            kotlin.jvm.internal.l.b(r3, r4)
            java.lang.Class<com.bytedance.android.live.core.widget.HSImageView> r4 = com.bytedance.android.live.core.widget.HSImageView.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            com.bytedance.android.live.core.widget.HSImageView r3 = (com.bytedance.android.live.core.widget.HSImageView) r3
            r2.d = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.topview.GiftBannerView.<init>(android.content.Context, com.bytedance.ies.sdk.widgets.a, int):void");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.topview.AbsGiftBannerView
    public void b(GiftBanner giftBanner) {
        a(giftBanner);
        if ((giftBanner != null ? giftBanner.d : null) != null) {
            Text text = giftBanner.a;
            if (text != null) {
                this.b.setText((CharSequence) ZeusTransformUtils.preCheckCast(e.a(text, (String) null), CharSequence.class, "com.byted.broadcast.lite"));
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(a(giftBanner.b));
            gradientDrawable.setCornerRadius(ay.a(6));
            gradientDrawable.setShape(0);
            this.b.setBackground((Drawable) ZeusTransformUtils.preCheckCast(gradientDrawable, Drawable.class, "com.byted.broadcast.lite"));
            a(this.c, giftBanner.d);
            a(this.d, giftBanner.c);
            return;
        }
        j();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.topview.AbsGiftBannerView
    public void a() {
        GiftBanner e = getD();
        String str = e != null ? e.e : null;
        try {
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null) {
                liveService.handleSchema((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getA().getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Uri.parse(str != null ? str : ""));
            }
        } catch (Throwable th) {
            com.bytedance.android.live.core.b_.a.a(6, "GiftBannerView", "failed to open uri " + str, th);
        }
    }

    private final void a(HSImageView hSImageView, ImageModel imageModel) {
        if (imageModel == null) {
            return;
        }
        hSImageView.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(c.a().a(com.bytedance.android.livesdk.chatroom.utils.l.c(imageModel)), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).b(hSImageView.getController()), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).a((com.facebook.drawee.b.e) ZeusTransformUtils.preCheckCast(new b(imageModel), com.facebook.drawee.b.e.class, "com.byted.broadcast.lite")), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j(), com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: GiftBannerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J&\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\r"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/topview/GiftBannerView$loadImage$1", "Lcom/facebook/drawee/controller/BaseControllerListener;", "", "onFailure", "", "id", "", "throwable", "", "onFinalImageSet", "imageInfo", "animatable", "Landroid/graphics/drawable/Animatable;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.a.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends com.facebook.drawee.b.c<Object> {
        final /* synthetic */ ImageModel b;

        b(ImageModel imageModel) {
            this.b = imageModel;
        }

        public void onFinalImageSet(String id, Object imageInfo, Animatable animatable) {
            GiftBannerView.this.a(this.b, 0);
        }

        public void onFailure(String id, Throwable throwable) {
            l.d(throwable, "throwable");
            GiftBannerView.this.a(this.b, 1);
        }
    }

    private final void j() {
        this.b.setText((CharSequence) ZeusTransformUtils.preCheckCast("", CharSequence.class, "com.byted.broadcast.lite"));
        this.c.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast((Object) null, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
        this.d.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast((Object) null, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
        ObjectAnimator objectAnimator = this.e;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.e = (ObjectAnimator) ZeusTransformUtils.preCheckCast((Object) null, ObjectAnimator.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.topview.AbsGiftBannerView, com.bytedance.android.livesdk.gift.platform.business.dialog.topview.IPanelTopViewCallback
    public void g() {
        getF().a("data_is_blind_box_banner_present", true);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.topview.AbsGiftBannerView, com.bytedance.android.livesdk.gift.platform.business.dialog.topview.IPanelTopViewCallback
    public void h() {
        getF().a("data_is_blind_box_banner_present", false);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.topview.AbsGiftBannerView, com.bytedance.android.livesdk.gift.platform.business.dialog.topview.IPanelTopViewCallback
    public void i() {
        j();
    }

    private final int a(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return Color.parseColor(str);
        } catch (Throwable th) {
            com.bytedance.android.live.core.b_.a.a(5, "GiftBannerView", "error parsing color " + str, th);
            return 0;
        }
    }
}
