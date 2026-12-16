package com.bytedance.android.livesdk.rank.entrance.view;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.rank.entrance.animator.IHorizontalRollingOverView;
import com.bytedance.android.livesdk.rank.entrance.animator.IVerticalRollingOverView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: RankAnimationViewV3.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010\u0017\u001a\u00020\u0018H\u0016J\n\u0010\u0019\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u001a\u001a\u00020\u000eH\u0016J\n\u0010\u001b\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u000e\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 J\u0006\u0010!\u001a\u00020\u001dR#\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R#\u0010\u0014\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0015\u0010\u0011¨\u0006\""}, d2 = {"Lcom/bytedance/android/livesdk/rank/entrance/view/RankAnimationViewV3;", "Landroid/widget/FrameLayout;", "Lcom/bytedance/android/livesdk/rank/entrance/animator/IVerticalRollingOverView;", "Lcom/bytedance/android/livesdk/rank/entrance/animator/IHorizontalRollingOverView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mGapText", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "getMGapText", "()Landroid/widget/TextView;", "mGapText$delegate", "Lkotlin/Lazy;", "mRankText", "getMRankText", "mRankText$delegate", "getLayout", "Landroid/view/View;", "getNormalView", "getTextView", "getTranslationView", "resetToNormal", "", "showInitRankText", "content", "", "showWithAlphaIn", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.rank.entrance.g.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RankAnimationViewV3 extends FrameLayout implements IHorizontalRollingOverView, IVerticalRollingOverView {
    private final g a;
    private final g b;

    private final TextView getMGapText() {
        return (TextView) ZeusTransformUtils.preCheckCast(this.b.a(), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final TextView getMRankText() {
        return (TextView) ZeusTransformUtils.preCheckCast(this.a.a(), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: RankAnimationViewV3.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.entrance.g.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends m implements Function0<TextView> {
        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) ZeusTransformUtils.preCheckCast(RankAnimationViewV3.this.findViewById(ZeusTransformUtils.mapRes(R.id.rank_text_v3, "id", "rank_text_v3")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* compiled from: RankAnimationViewV3.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.entrance.g.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a extends m implements Function0<TextView> {
        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) ZeusTransformUtils.preCheckCast(RankAnimationViewV3.this.findViewById(ZeusTransformUtils.mapRes(R.id.gap_text_v3, "id", "gap_text_v3")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public RankAnimationViewV3(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r0 = 0
            r2.<init>(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.rank.entrance.view.RankAnimationViewV3.<init>(android.content.Context):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public RankAnimationViewV3(android.content.Context r3, android.util.AttributeSet r4) {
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
            r0 = 0
            r2.<init>(r3, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.rank.entrance.view.RankAnimationViewV3.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public RankAnimationViewV3(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            com.bytedance.android.livesdk.rank.entrance.g.a$b r4 = new com.bytedance.android.livesdk.rank.entrance.g.a$b
            r4.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r5 = kotlin.jvm.functions.Function0.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            kotlin.g r4 = kotlin.h.a(r4)
            r2.a = r4
            com.bytedance.android.livesdk.rank.entrance.g.a$a r4 = new com.bytedance.android.livesdk.rank.entrance.g.a$a
            r4.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r5 = kotlin.jvm.functions.Function0.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            kotlin.g r4 = kotlin.h.a(r4)
            r2.b = r4
            int r4 = com.byted.broadcast.lite.R.layout.ttlive_view_rank_entrance_anim_v3
            java.lang.String r5 = "layout"
            java.lang.String r0 = "ttlive_view_rank_entrance_anim_v3"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r0)
            java.lang.Class<android.view.ViewGroup> r5 = android.view.ViewGroup.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r1)
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            android.widget.FrameLayout.inflate(r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.rank.entrance.view.RankAnimationViewV3.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public final void a(String str) {
        l.d(str, "content");
        TextView mRankText = getMRankText();
        l.b(mRankText, "mRankText");
        ay.c((View) ZeusTransformUtils.preCheckCast(mRankText, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        TextView mRankText2 = getMRankText();
        l.b(mRankText2, "mRankText");
        mRankText2.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdk.rank.entrance.animator.IVerticalRollingOverView
    public View getLayout() {
        return (View) ZeusTransformUtils.preCheckCast(this, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdk.rank.entrance.animator.IVerticalRollingOverView
    public TextView getTextView() {
        TextView mRankText = getMRankText();
        l.b(mRankText, "mRankText");
        return mRankText;
    }

    @Override // com.bytedance.android.livesdk.rank.entrance.animator.IHorizontalRollingOverView
    public TextView getNormalView() {
        return getMRankText();
    }

    @Override // com.bytedance.android.livesdk.rank.entrance.animator.IHorizontalRollingOverView
    public TextView getTranslationView() {
        return getMGapText();
    }

    @Override // com.bytedance.android.livesdk.rank.entrance.animator.IHorizontalRollingOverView
    public void a() {
        TextView normalView = getNormalView();
        if (normalView != null) {
            normalView.setAlpha(1.0f);
        }
        TextView normalView2 = getNormalView();
        if (normalView2 != null) {
            normalView2.setTranslationX(0.0f);
        }
        TextView translationView = getTranslationView();
        if (translationView != null) {
            ay.a((View) ZeusTransformUtils.preCheckCast(translationView, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }
}
