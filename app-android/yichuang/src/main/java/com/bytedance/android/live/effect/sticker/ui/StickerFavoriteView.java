package com.bytedance.android.live.effect.sticker.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.effect.sticker.ui.StickerFavoriteImageView;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: StickerFavoriteView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u00013B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010,\u001a\u00020-H\u0002J\u0018\u0010.\u001a\u00020-2\b\u0010/\u001a\u0004\u0018\u00010\u00102\u0006\u00100\u001a\u00020\u0018J(\u0010.\u001a\u00020-2\b\u0010/\u001a\u0004\u0018\u00010\u00102\u0006\u00100\u001a\u00020\u00182\f\u00101\u001a\b\u0012\u0004\u0012\u00020-02H\u0002R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u0019\u001a\n \u001b*\u0004\u0018\u00010\u001a0\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010\u001f\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0016\u001a\u0004\b!\u0010\"R\u001b\u0010$\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u0016\u001a\u0004\b%\u0010\"R\u001a\u0010'\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u00064"}, d2 = {"Lcom/bytedance/android/live/effect/sticker/ui/StickerFavoriteView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "favoriteStatusListener", "Lcom/bytedance/android/live/effect/sticker/ui/StickerFavoriteView$IFavoriteStatusListener;", "getFavoriteStatusListener", "()Lcom/bytedance/android/live/effect/sticker/ui/StickerFavoriteView$IFavoriteStatusListener;", "setFavoriteStatusListener", "(Lcom/bytedance/android/live/effect/sticker/ui/StickerFavoriteView$IFavoriteStatusListener;)V", "mCurrentSticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "mIconIV", "Lcom/bytedance/android/live/effect/sticker/ui/StickerFavoriteImageView;", "getMIconIV", "()Lcom/bytedance/android/live/effect/sticker/ui/StickerFavoriteImageView;", "mIconIV$delegate", "Lkotlin/Lazy;", "mSelected", "", "mTipTV", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "getMTipTV", "()Landroid/widget/TextView;", "mTipTV$delegate", "mTipTextNormal", "", "getMTipTextNormal", "()Ljava/lang/String;", "mTipTextNormal$delegate", "mTipTextSelected", "getMTipTextSelected", "mTipTextSelected$delegate", "showEnable", "getShowEnable", "()Z", "setShowEnable", "(Z)V", "bindClickListener", "", "refresh", "sticker", "selected", "refreshStatus", "Lkotlin/Function0;", "IFavoriteStatusListener", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class StickerFavoriteView extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    private final kotlin.g f4112a;

    /* renamed from: b, reason: collision with root package name */
    private final kotlin.g f4113b;

    /* renamed from: c, reason: collision with root package name */
    private final kotlin.g f4114c;
    private final kotlin.g d;
    private boolean e;
    private Sticker f;
    private a g;
    private boolean h;

    /* compiled from: StickerFavoriteView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/effect/sticker/ui/StickerFavoriteView$IFavoriteStatusListener;", "", "change", "", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "addToFavorite", "", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void a(Sticker sticker, boolean z);
    }

    public StickerFavoriteView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final StickerFavoriteImageView getMIconIV() {
        return (StickerFavoriteImageView) ZeusTransformUtils.preCheckCast(this.f4112a.a(), StickerFavoriteImageView.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getMTipTV() {
        return (TextView) ZeusTransformUtils.preCheckCast(this.f4113b.a(), TextView.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getMTipTextNormal() {
        return (String) ZeusTransformUtils.preCheckCast(this.f4114c.a(), String.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getMTipTextSelected() {
        return (String) ZeusTransformUtils.preCheckCast(this.d.a(), String.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StickerFavoriteView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements View.OnClickListener {
        c() {
        }

        /* compiled from: StickerFavoriteView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.effect.sticker.ui.StickerFavoriteView$c$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class AnonymousClass1 extends m implements Function0<ab> {
            AnonymousClass1() {
                super(0);
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                TextView mTipTV = StickerFavoriteView.this.getMTipTV();
                l.b(mTipTV, "mTipTV");
                mTipTV.setText((CharSequence) ZeusTransformUtils.preCheckCast(StickerFavoriteView.this.e ? StickerFavoriteView.this.getMTipTextSelected() : StickerFavoriteView.this.getMTipTextNormal(), CharSequence.class, "com.byted.broadcast.lite"));
                StickerFavoriteView.this.getMIconIV().a();
            }
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            l.b(view, "it");
            if (view.getVisibility() != 0) {
                return;
            }
            StickerFavoriteView stickerFavoriteView = StickerFavoriteView.this;
            StickerFavoriteView.a(stickerFavoriteView, stickerFavoriteView.f, !StickerFavoriteView.this.e, (Function0) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function0.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public StickerFavoriteView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            com.bytedance.android.live.effect.sticker.ui.StickerFavoriteView$d r4 = new com.bytedance.android.live.effect.sticker.ui.StickerFavoriteView$d
            r4.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r5 = kotlin.jvm.functions.Function0.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            kotlin.g r4 = kotlin.h.a(r4)
            r2.f4112a = r4
            com.bytedance.android.live.effect.sticker.ui.StickerFavoriteView$e r4 = new com.bytedance.android.live.effect.sticker.ui.StickerFavoriteView$e
            r4.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r5 = kotlin.jvm.functions.Function0.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            kotlin.g r4 = kotlin.h.a(r4)
            r2.f4113b = r4
            com.bytedance.android.live.effect.sticker.ui.StickerFavoriteView$f r4 = new com.bytedance.android.live.effect.sticker.ui.StickerFavoriteView$f
            r4.<init>(r3)
            java.lang.Class<kotlin.jvm.functions.Function0> r5 = kotlin.jvm.functions.Function0.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            kotlin.g r4 = kotlin.h.a(r4)
            r2.f4114c = r4
            com.bytedance.android.live.effect.sticker.ui.StickerFavoriteView$g r4 = new com.bytedance.android.live.effect.sticker.ui.StickerFavoriteView$g
            r4.<init>(r3)
            java.lang.Class<kotlin.jvm.functions.Function0> r5 = kotlin.jvm.functions.Function0.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            kotlin.g r4 = kotlin.h.a(r4)
            r2.d = r4
            r4 = 1
            r2.h = r4
            int r4 = com.byted.broadcast.lite.R.layout.ttlive_effect_dialog_favorite_layout
            java.lang.String r5 = "layout"
            java.lang.String r0 = "ttlive_effect_dialog_favorite_layout"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r0)
            java.lang.Class<android.view.ViewGroup> r5 = android.view.ViewGroup.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r1)
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            android.widget.LinearLayout.inflate(r3, r4, r5)
            r2.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.sticker.ui.StickerFavoriteView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public /* synthetic */ StickerFavoriteView(Context context, AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    public static final /* synthetic */ void a(StickerFavoriteView stickerFavoriteView, Sticker sticker, boolean z, Function0 function0) {
        stickerFavoriteView.a(sticker, z, (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: StickerFavoriteView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/effect/sticker/ui/StickerFavoriteImageView;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d extends m implements Function0<StickerFavoriteImageView> {
        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final StickerFavoriteImageView invoke() {
            return (StickerFavoriteImageView) ZeusTransformUtils.preCheckCast(StickerFavoriteView.this.findViewById(ZeusTransformUtils.mapRes(R.id.favorite_icon_iv, "id", "favorite_icon_iv")), StickerFavoriteImageView.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: StickerFavoriteView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e extends m implements Function0<TextView> {
        e() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) ZeusTransformUtils.preCheckCast(StickerFavoriteView.this.findViewById(ZeusTransformUtils.mapRes(R.id.favorite_tip_tv, "id", "favorite_tip_tv")), TextView.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: StickerFavoriteView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class f extends m implements Function0<String> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f4120a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Context context) {
            super(0);
            this.f4120a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return this.f4120a.getString(ZeusTransformUtils.mapRes(R.string.ttlive_effect_favorite_text_normal, "string", "ttlive_effect_favorite_text_normal"));
        }
    }

    /* compiled from: StickerFavoriteView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class g extends m implements Function0<String> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f4121a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Context context) {
            super(0);
            this.f4121a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return this.f4121a.getString(ZeusTransformUtils.mapRes(R.string.ttlive_effect_favorite_text_selected, "string", "ttlive_effect_favorite_text_selected"));
        }
    }

    /* renamed from: getFavoriteStatusListener, reason: from getter */
    public final a getG() {
        return this.g;
    }

    public final void setFavoriteStatusListener(a aVar) {
        this.g = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    /* renamed from: getShowEnable, reason: from getter */
    public final boolean getH() {
        return this.h;
    }

    public final void setShowEnable(boolean z) {
        this.h = z;
    }

    private final void a() {
        View.OnClickListener onClickListener = (View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite");
        setOnClickListener(onClickListener);
        getMTipTV().setOnClickListener(onClickListener);
        getMIconIV().setOnClickListener(onClickListener);
        getMIconIV().setOnStateChangeListener((StickerFavoriteImageView.b) ZeusTransformUtils.preCheckCast(new b(), StickerFavoriteImageView.b.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: StickerFavoriteView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/effect/sticker/ui/StickerFavoriteView$bindClickListener$1", "Lcom/bytedance/android/live/effect/sticker/ui/StickerFavoriteImageView$OnStateChangeListener;", "onAnimationEnd", "", "onStateChange", "state", "", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements StickerFavoriteImageView.b {
        b() {
        }

        @Override // com.bytedance.android.live.effect.sticker.ui.StickerFavoriteImageView.b
        public void a(int i) {
            if (i == 1) {
                StickerFavoriteView.this.getMIconIV().setSelected(StickerFavoriteView.this.e);
            }
        }

        @Override // com.bytedance.android.live.effect.sticker.ui.StickerFavoriteImageView.b
        public void a() {
            a g = StickerFavoriteView.this.getG();
            if (g != null) {
                g.a(StickerFavoriteView.this.f, StickerFavoriteView.this.e);
            }
        }
    }

    private final void a(Sticker sticker, boolean z, Function0<ab> function0) {
        Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        if (!this.h) {
            setVisibility(8);
            return;
        }
        if (sticker == null) {
            setVisibility(4);
            return;
        }
        setVisibility(0);
        this.f = sticker;
        this.e = z;
        function02.invoke();
    }
}
