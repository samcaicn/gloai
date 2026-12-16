package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.utils.bs;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class GradientStrokeView extends View {
    private Paint a;
    private Paint b;
    private int c;
    private RectF d;
    private RectF e;
    private boolean f;

    public GradientStrokeView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    public GradientStrokeView(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), i);
        a();
    }

    private void a() {
        int b = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 89.0f);
        int b2 = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 33.0f);
        int b3 = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 1.0f);
        float f = b3 / 2;
        this.c = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 17.0f);
        float f2 = b;
        float f3 = b2;
        this.d = new RectF(f, f, f2, f3);
        float f4 = 2.0f * f;
        this.e = new RectF(f4, f4, f2 - f, f3 - f);
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        this.a.setColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_gift_group_item_normal_color, "color", "ttlive_gift_group_item_normal_color")));
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setAntiAlias(true);
        LinearGradient linearGradient = new LinearGradient(0.0f, f3, f2, 0.0f, ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_gift_group_item_selected_start_color, "color", "ttlive_gift_group_item_selected_start_color")), ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_gift_group_item_selected_end_color, "color", "ttlive_gift_group_item_selected_end_color")), Shader.TileMode.CLAMP);
        this.b.setStyle(Paint.Style.STROKE);
        this.b.setShader(linearGradient);
        this.b.setStrokeWidth(b3);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.d;
        int i = this.c;
        canvas.drawRoundRect(rectF, i, i, this.a);
        if (this.f) {
            RectF rectF2 = this.e;
            int i2 = this.c;
            canvas.drawRoundRect(rectF2, i2, i2, this.b);
        }
    }

    public void setShowStroke(boolean z) {
        this.f = z;
        postInvalidate();
    }
}
