package com.bytedance.android.livesdk.broadcast.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: MaxSizeFrameLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0003\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0014R\u001a\u0010\n\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/view/MaxSizeFrameLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "maxHeight", "getMaxHeight", "()I", "setMaxHeight", "(I)V", "maxWidth", "getMaxWidth", "setMaxWidth", "onMeasure", "", "widthMeasureSpec", "heightMeasureSpec", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.view.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class MaxSizeFrameLayout extends FrameLayout {
    private int a;
    private int b;

    public MaxSizeFrameLayout(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 0, 12, null);
    }

    public /* synthetic */ MaxSizeFrameLayout(Context context, AttributeSet attributeSet, int i, int i2, int i3, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i3 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MaxSizeFrameLayout(android.content.Context r4, android.util.AttributeSet r5, int r6, int r7) {
        /*
            r3 = this;
            java.lang.String r0 = "styleable"
            java.lang.Class<android.content.Context> r1 = android.content.Context.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r1, r2)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.Class<android.util.AttributeSet> r1 = android.util.AttributeSet.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r1, r2)
            android.util.AttributeSet r5 = (android.util.AttributeSet) r5
            java.lang.String r1 = "context"
            kotlin.jvm.internal.l.d(r4, r1)
            r3.<init>(r4, r5, r6, r7)
            r6 = -1
            r3.a = r6
            r3.b = r6
            int[] r7 = com.byted.broadcast.lite.R.styleable.MaxHeightFrameLayout
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r7)
            int r5 = com.byted.broadcast.lite.R.styleable.MaxHeightFrameLayout_max_width     // Catch: java.lang.Throwable -> L47
            java.lang.String r7 = "MaxHeightFrameLayout_max_width"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r0, r7)     // Catch: java.lang.Throwable -> L47
            int r5 = r4.getDimensionPixelSize(r5, r6)     // Catch: java.lang.Throwable -> L47
            r3.a = r5     // Catch: java.lang.Throwable -> L47
            int r5 = com.byted.broadcast.lite.R.styleable.MaxHeightFrameLayout_max_height     // Catch: java.lang.Throwable -> L47
            java.lang.String r7 = "MaxHeightFrameLayout_max_height"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r0, r7)     // Catch: java.lang.Throwable -> L47
            int r5 = r4.getDimensionPixelSize(r5, r6)     // Catch: java.lang.Throwable -> L47
            r3.b = r5     // Catch: java.lang.Throwable -> L47
            r4.recycle()
            return
        L47:
            r5 = move-exception
            r4.recycle()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.view.MaxSizeFrameLayout.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    /* renamed from: getMaxWidth, reason: from getter */
    public final int getA() {
        return this.a;
    }

    public final void setMaxWidth(int i) {
        this.a = i;
    }

    /* renamed from: getMaxHeight, reason: from getter */
    public final int getB() {
        return this.b;
    }

    public final void setMaxHeight(int i) {
        this.b = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r5, int r6) {
        /*
            r4 = this;
            super.onMeasure(r5, r6)
            int r0 = r4.a
            r1 = 1073741824(0x40000000, float:2.0)
            if (r0 < 0) goto L16
            int r0 = r4.getMeasuredWidth()
            int r2 = r4.a
            if (r0 <= r2) goto L16
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r1)
            goto L17
        L16:
            r0 = r5
        L17:
            int r2 = r4.b
            if (r2 < 0) goto L28
            int r2 = r4.getMeasuredHeight()
            int r3 = r4.b
            if (r2 <= r3) goto L28
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r1)
            goto L29
        L28:
            r1 = r6
        L29:
            if (r0 != r5) goto L2d
            if (r1 == r6) goto L30
        L2d:
            super.onMeasure(r0, r1)
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.view.MaxSizeFrameLayout.onMeasure(int, int):void");
    }
}
