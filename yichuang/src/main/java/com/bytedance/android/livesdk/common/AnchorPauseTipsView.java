package com.bytedance.android.livesdk.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AnchorPauseTipsView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u000b\u001a\u00020\u0007H\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0007J\u0016\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014J\u000e\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u000fR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdk/common/AnchorPauseTipsView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "webpAnimView", "Lcom/bytedance/android/live/core/widget/HSImageView;", "getLayoutResource", "updateContent", "", "content", "", "updateTextMarginBottom", "titleMarginBottom", "updateTextSize", "titleTextSizePx", "", "contentTextSizePx", "updateTitle", IHostAction.BUNDLE_TITLE, "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AnchorPauseTipsView extends ConstraintLayout {
    private HSImageView a;
    private HashMap b;

    public AnchorPauseTipsView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View b(int i) {
        if (this.b == null) {
            this.b = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.b.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public /* synthetic */ AnchorPauseTipsView(Context context, AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AnchorPauseTipsView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            int r4 = r2.getLayoutResource()
            java.lang.Class<android.view.ViewGroup> r5 = android.view.ViewGroup.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r1)
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            r0 = 1
            com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r3, r4, r5, r0, r1)
            int r3 = com.byted.broadcast.lite.R.id.anchor_leave_tips_iv
            java.lang.String r4 = "id"
            java.lang.String r5 = "anchor_leave_tips_iv"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r4, r5)
            android.view.View r3 = r2.findViewById(r3)
            java.lang.String r4 = "findViewById(R.id.anchor_leave_tips_iv)"
            kotlin.jvm.internal.l.b(r3, r4)
            java.lang.Class<com.bytedance.android.live.core.widget.HSImageView> r4 = com.bytedance.android.live.core.widget.HSImageView.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            com.bytedance.android.live.core.widget.HSImageView r3 = (com.bytedance.android.live.core.widget.HSImageView) r3
            r2.a = r3
            com.facebook.drawee.backends.pipeline.e r3 = com.facebook.drawee.backends.pipeline.c.a()
            java.lang.String r4 = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/anchor_leave_tip.webp"
            com.facebook.drawee.backends.pipeline.e r3 = r3.a(r4)
            com.facebook.drawee.b.b r3 = r3.c(r0)
            java.lang.Class<com.facebook.drawee.backends.pipeline.e> r4 = com.facebook.drawee.backends.pipeline.e.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            com.facebook.drawee.backends.pipeline.e r3 = (com.facebook.drawee.backends.pipeline.e) r3
            com.facebook.drawee.b.a r3 = r3.j()
            com.bytedance.android.live.core.widget.HSImageView r4 = r2.a
            java.lang.Class<com.facebook.drawee.g.a> r5 = com.facebook.drawee.g.a.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r5, r1)
            com.facebook.drawee.g.a r3 = (com.facebook.drawee.g.a) r3
            r4.setController(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.common.AnchorPauseTipsView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private final int getLayoutResource() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_anchor_pause_tips_view, "layout", "ttlive_anchor_pause_tips_view");
    }

    public final void a(float f, float f2) {
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.title_tv, "id", "title_tv")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "title_tv");
        textView.setTextSize(f);
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.ttlive_content_tv, "id", "ttlive_content_tv")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView2, "ttlive_content_tv");
        textView2.setTextSize(f2);
    }

    public final void a(int i) {
        UIUtils.updateLayoutMargin((TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.title_tv, "id", "title_tv")), TextView.class, "com.byted.broadcast.lite"), -3, -3, -3, i);
    }
}
