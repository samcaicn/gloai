package com.bytedance.android.livesdk.gift.effect.entry.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.text.Spannable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.model.aj;
import com.bytedance.android.livesdk.chatroom.textmessage.e;
import com.bytedance.android.livesdk.gift.effect.entry.asset.LocalImageProvider;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.ex;
import com.bytedance.android.livesdkapi.message.PieceType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.message.TextPiece;
import com.bytedance.android.livesdkapi.message.TextPieceUser;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.g.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: UserSpecialEntryView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000S\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u000e\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u0017R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/livesdk/gift/effect/entry/view/UserSpecialEntryView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "bannerBackground", "Lcom/facebook/drawee/view/SimpleDraweeView;", "bannerText", "Landroid/widget/TextView;", "controllerListener", "com/bytedance/android/livesdk/gift/effect/entry/view/UserSpecialEntryView$controllerListener$1", "Lcom/bytedance/android/livesdk/gift/effect/entry/view/UserSpecialEntryView$controllerListener$1;", "displayDuration", "scrollContent", "Landroid/view/View;", "scrollView", "userHonorBadge", "Lcom/bytedance/android/live/core/widget/HSImageView;", "setupUi", "", "message", "Lcom/bytedance/android/livesdk/gift/effect/entry/model/BaseUserMessage;", "colorConfig", "Lcom/bytedance/android/livesdk/chatroom/textmessage/TextPieceHelper$ParseConfig;", "startDisplay", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class UserSpecialEntryView extends FrameLayout {
    public static final a a = new a(null);
    private final SimpleDraweeView b;
    private final TextView c;
    private final View d;
    private final View e;
    private final HSImageView f;
    private int g;
    private final b h;

    public UserSpecialEntryView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    /* compiled from: UserSpecialEntryView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/base/model/ImageModel;", "it", "Lcom/bytedance/android/livesdkapi/message/TextPiece;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function1<TextPiece, ImageModel> {
        public static final c a = new c();

        c() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a((TextPiece) ZeusTransformUtils.preCheckCast(obj, TextPiece.class, "com.byted.broadcast.lite"));
        }

        public final ImageModel a(TextPiece textPiece) {
            TextPieceUser userValue;
            User user;
            com.bytedance.android.live.base.model.user.m userHonor;
            if (textPiece == null || (userValue = textPiece.getUserValue()) == null || (user = userValue.getUser()) == null || (userHonor = user.getUserHonor()) == null) {
                return null;
            }
            return userHonor.e();
        }
    }

    public /* synthetic */ UserSpecialEntryView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public UserSpecialEntryView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4, r5)
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            int r4 = com.byted.broadcast.lite.R.layout.ttlive_view_user_special_entry_banner
            java.lang.String r5 = "layout"
            java.lang.String r0 = "ttlive_view_user_special_entry_banner"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r0)
            java.lang.Class<android.view.ViewGroup> r5 = android.view.ViewGroup.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r1)
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r3, r4, r5, r1)
            int r3 = com.byted.broadcast.lite.R.id.banner_background
            java.lang.String r4 = "id"
            java.lang.String r5 = "banner_background"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r4, r5)
            android.view.View r3 = r2.findViewById(r3)
            java.lang.Class<com.facebook.drawee.view.SimpleDraweeView> r5 = com.facebook.drawee.view.SimpleDraweeView.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r5, r1)
            com.facebook.drawee.view.SimpleDraweeView r3 = (com.facebook.drawee.view.SimpleDraweeView) r3
            r2.b = r3
            int r3 = com.byted.broadcast.lite.R.id.banner_scroll_view
            java.lang.String r5 = "banner_scroll_view"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r4, r5)
            android.view.View r3 = r2.findViewById(r3)
            r2.d = r3
            int r3 = com.byted.broadcast.lite.R.id.banner_content
            java.lang.String r5 = "banner_content"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r4, r5)
            android.view.View r3 = r2.findViewById(r3)
            r2.e = r3
            int r3 = com.byted.broadcast.lite.R.id.banner_text
            java.lang.String r5 = "banner_text"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r4, r5)
            android.view.View r3 = r2.findViewById(r3)
            java.lang.Class<android.widget.TextView> r5 = android.widget.TextView.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r5, r1)
            android.widget.TextView r3 = (android.widget.TextView) r3
            r2.c = r3
            int r3 = com.byted.broadcast.lite.R.id.banner_user_honor_badge
            java.lang.String r5 = "banner_user_honor_badge"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r4, r5)
            android.view.View r3 = r2.findViewById(r3)
            java.lang.Class<com.bytedance.android.live.core.widget.HSImageView> r4 = com.bytedance.android.live.core.widget.HSImageView.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            com.bytedance.android.live.core.widget.HSImageView r3 = (com.bytedance.android.live.core.widget.HSImageView) r3
            r2.f = r3
            com.bytedance.android.livesdk.gift.effect.entry.view.UserSpecialEntryView$b r3 = new com.bytedance.android.livesdk.gift.effect.entry.view.UserSpecialEntryView$b
            r3.<init>()
            r2.h = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.effect.entry.view.UserSpecialEntryView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* compiled from: UserSpecialEntryView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/gift/effect/entry/view/UserSpecialEntryView$Companion;", "", "()V", "BANNER_HEIGHT_DP", "", "IMAGE_HEIGHT_FALLBACK", "", "IMAGE_WIDTH_FALLBACK", "TAG", "", "setViewWidth", "", "view", "Landroid/view/View;", "widthPx", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(View view, int i) {
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = i;
                }
                view.requestLayout();
            }
        }
    }

    public final void a(com.bytedance.android.livesdk.gift.effect.entry.e.a aVar, e.a aVar2) {
        Spannable spannable;
        List pieces;
        l.d(aVar, "message");
        l.d(aVar2, "colorConfig");
        if (aVar.l()) {
            LocalImageProvider.a aVar3 = LocalImageProvider.a;
            ex.a k = aVar.k();
            l.b(k, "message.effectConfig");
            ImageModel e = k.e();
            l.b(e, "message.effectConfig.textIcon");
            String a2 = aVar3.a(e);
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence == null || charSequence.length() == 0) {
                return;
            }
            com.facebook.drawee.b.a j = ((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(a2).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).a((com.facebook.drawee.b.e) ZeusTransformUtils.preCheckCast(this.h, com.facebook.drawee.b.e.class, "com.byted.broadcast.lite")), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j();
            SimpleDraweeView simpleDraweeView = this.b;
            if (simpleDraweeView != null) {
                simpleDraweeView.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
            }
            ex.a k2 = aVar.k();
            l.b(k2, "message.effectConfig");
            Text d = k2.d();
            Object obj = null;
            if (d != null) {
                aj a3 = e.a(d.getDefaultPattern(), d, aVar2);
                l.b(a3, "TextPieceHelper.parsePat…Pattern, it, colorConfig)");
                spannable = a3.a();
            } else {
                spannable = null;
            }
            TextView textView = this.c;
            if (textView != null) {
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(spannable, CharSequence.class, "com.byted.broadcast.lite"));
            }
            ex.a k3 = aVar.k();
            l.b(k3, "message.effectConfig");
            this.g = k3.a();
            Function1 function1 = (Function1) ZeusTransformUtils.preCheckCast(c.a, Function1.class, "com.byted.broadcast.lite");
            if (d != null && (pieces = d.getPieces()) != null) {
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(pieces, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    TextPiece textPiece = (TextPiece) ZeusTransformUtils.preCheckCast(next, TextPiece.class, "com.byted.broadcast.lite");
                    l.b(textPiece, "it");
                    if (textPiece.getType() == PieceType.USER.getPieceType() && function1.invoke(textPiece) != null) {
                        obj = next;
                        break;
                    }
                }
                obj = (TextPiece) ZeusTransformUtils.preCheckCast(obj, TextPiece.class, "com.byted.broadcast.lite");
            }
            ImageModel imageModel = (ImageModel) ZeusTransformUtils.preCheckCast(function1.invoke(obj), ImageModel.class, "com.byted.broadcast.lite");
            if (imageModel != null) {
                HSImageView hSImageView = this.f;
                if (hSImageView != null) {
                    com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, imageModel);
                    return;
                }
                return;
            }
            HSImageView hSImageView2 = this.f;
            if (hSImageView2 != null) {
                hSImageView2.setVisibility(8);
            }
        }
    }

    public final void a() {
        int width;
        View view = this.e;
        if (view == null || this.d == null || (width = view.getWidth() - this.d.getWidth()) <= 0) {
            return;
        }
        ObjectAnimator.ofInt(this.d, "scrollX", 0, width).setDuration(this.g).start();
    }

    /* compiled from: UserSpecialEntryView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J&\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u001c\u0010\r\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001c\u0010\u000e\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u000f\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u001c\u0010\u0010\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016¨\u0006\u0013"}, d2 = {"com/bytedance/android/livesdk/gift/effect/entry/view/UserSpecialEntryView$controllerListener$1", "Lcom/facebook/drawee/controller/ControllerListener;", "Lcom/facebook/imagepipeline/image/ImageInfo;", "onFailure", "", "id", "", "throwable", "", "onFinalImageSet", "imageInfo", "animatable", "Landroid/graphics/drawable/Animatable;", "onIntermediateImageFailed", "onIntermediateImageSet", "onRelease", "onSubmit", "callerContext", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements com.facebook.drawee.b.e<f> {
        public void a(String str, f fVar) {
        }

        public void onFailure(String id, Throwable throwable) {
        }

        public void onIntermediateImageFailed(String id, Throwable throwable) {
        }

        public void onRelease(String id) {
        }

        public void onSubmit(String id, Object callerContext) {
        }

        b() {
        }

        public /* synthetic */ void onFinalImageSet(String str, Object obj, Animatable animatable) {
            a(str, (f) ZeusTransformUtils.preCheckCast(obj, glide.class, "com.byted.broadcast.lite"), (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite"));
        }

        public /* synthetic */ void onIntermediateImageSet(String str, Object obj) {
            a(str, (f) ZeusTransformUtils.preCheckCast(obj, glide.class, "com.byted.broadcast.lite"));
        }

        public void a(String str, f fVar, Animatable animatable) {
            int i;
            f fVar2 = (f) ZeusTransformUtils.wrapperContextForParams(fVar, glide.class, "com.byted.broadcast.lite");
            int i2 = 0;
            if (fVar2 != null) {
                i2 = fVar2.a();
                i = fVar2.b();
            } else {
                i = 0;
            }
            if (i2 <= 0 || i <= 0) {
                com.bytedance.android.live.core.b_.a.e("UserSpecialEntryView", "Invalid image info received: (w=" + i2 + ",h=" + i + ')');
                i2 = 540;
                i = 32;
            }
            UserSpecialEntryView.a.a((View) ZeusTransformUtils.preCheckCast(UserSpecialEntryView.this, View.class, "com.byted.broadcast.lite"), kotlin.b_.a.a(i2 * (an.a(32.0f) / i)));
        }
    }
}
