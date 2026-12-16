package com.bytedance.android.live.recharge.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: PeriodPriceMantleView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/live/recharge/view/PeriodPriceMantleView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "colors", "", "mHeight", "mLinearGradient", "Landroid/graphics/LinearGradient;", "paint", "Landroid/graphics/Paint;", "positions", "", "priceColor", "transparentColor", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PeriodPriceMantleView extends View {
    private final Paint a;
    private LinearGradient b;
    private final int c;
    private final int d;
    private int[] e;
    private float[] f;
    private final int g;

    public PeriodPriceMantleView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    public /* synthetic */ PeriodPriceMantleView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PeriodPriceMantleView(android.content.Context r9, android.util.AttributeSet r10, int r11) {
        /*
            r8 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r9, r0, r1)
            android.content.Context r9 = (android.content.Context) r9
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r10, r0, r1)
            android.util.AttributeSet r10 = (android.util.AttributeSet) r10
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r9, r0)
            r8.<init>(r9, r10, r11)
            android.graphics.Paint r9 = new android.graphics.Paint
            r10 = 1
            r9.<init>(r10)
            r8.a = r9
            int r9 = com.byted.broadcast.lite.R.color.ttlive_period_discount_container_color
            java.lang.String r11 = "color"
            java.lang.String r0 = "ttlive_period_discount_container_color"
            int r9 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r9, r11, r0)
            int r9 = com.bytedance.android.live.core.utils.an.b(r9)
            r8.c = r9
            int r0 = com.byted.broadcast.lite.R.color.transparent
            java.lang.String r1 = "transparent"
            int r11 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r11, r1)
            int r11 = com.bytedance.android.live.core.utils.an.b(r11)
            r8.d = r11
            r0 = 4
            int[] r1 = new int[r0]
            r2 = 0
            r1[r2] = r9
            r1[r10] = r11
            r10 = 2
            r1[r10] = r11
            r10 = 3
            r1[r10] = r9
            r8.e = r1
            float[] r9 = new float[r0]
            r9 = {x0074: FILL_ARRAY_DATA , data: [0, 1050924810, 1059648963, 1065353216} // fill-array
            r8.f = r9
            r9 = 1110441984(0x42300000, float:44.0)
            int r9 = com.bytedance.android.live.core.utils.an.a(r9)
            r8.g = r9
            android.graphics.LinearGradient r10 = new android.graphics.LinearGradient
            float r4 = (float) r9
            int[] r5 = r8.e
            float[] r6 = r8.f
            android.graphics.Shader$TileMode r7 = android.graphics.Shader.TileMode.CLAMP
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.b = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.recharge.view.PeriodPriceMantleView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.a.setShader((Shader) ZeusTransformUtils.preCheckCast(this.b, Shader.class, "com.byted.broadcast.lite"));
        if (canvas != null) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a);
        }
    }
}
