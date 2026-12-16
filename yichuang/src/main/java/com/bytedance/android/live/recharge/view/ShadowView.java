package com.bytedance.android.live.recharge.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ShadowView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/recharge/view/ShadowView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mPaint", "Landroid/graphics/Paint;", "mPaintColor", "mRectF", "Landroid/graphics/RectF;", "mRectHeight", "", "mRectRadius", "mRectWidth", "mShadowColor", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.recharge.view.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ShadowView extends View {
    private Paint a;
    private int b;
    private int c;
    private final float d;
    private final float e;
    private final float f;
    private final RectF g;

    public ShadowView(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), i);
        int i2;
        String str;
        this.a = new Paint(1);
        this.b = an.b(ZeusTransformUtils.mapRes(R.color.white, "color", "white"));
        if (i == 1) {
            i2 = R.color.ttlive_week_package_img_shadow;
            str = "ttlive_week_package_img_shadow";
        } else {
            i2 = R.color.ttlive_month_package_img_shadow;
            str = "ttlive_month_package_img_shadow";
        }
        this.c = an.b(ZeusTransformUtils.mapRes(i2, "color", str));
        float a = an.a(252.0f);
        this.d = a;
        float a2 = an.a(148.0f);
        this.e = a2;
        this.f = an.a(14.0f);
        this.g = new RectF(0.0f, 0.0f, a, a2);
        setLayerType(1, null);
        this.a.setColor(this.b);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.a.setShadowLayer(20.0f, 0.0f, 5.0f, this.c);
        if (canvas != null) {
            RectF rectF = this.g;
            float f = this.f;
            canvas.drawRoundRect(rectF, f, f, this.a);
        }
    }
}
