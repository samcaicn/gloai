package com.android.ttcjpaysdk.base.theme.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayFlexibleRoundCornerImageView extends AppCompatImageView {
    public static final int ALL = 15;
    public static final int BOTTOM_LEFT = 4;
    public static final int BOTTOM_RIGHT = 8;
    public static final int NONE = 0;
    public static final int TOP_LEFT = 1;
    public static final int TOP_RIGHT = 2;
    private int mBackgroundColor;
    private BitmapShader mBitmapShader;
    private int mBorderRadius;
    private int mCorners;
    private Matrix mMatrix;
    private Paint mPaint;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPayFlexibleRoundCornerImageView(android.content.Context r4) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            r3.<init>(r4)
            java.lang.String r0 = "#FE2C55"
            int r0 = android.graphics.Color.parseColor(r0)
            r3.mBackgroundColor = r0
            android.content.Context r0 = r3.getContext()
            android.content.Context r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r0, r1)
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.content.Context r0 = (android.content.Context) r0
            r1 = 1082130432(0x40800000, float:4.0)
            int r0 = com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.dipToPX(r0, r1)
            r3.mBorderRadius = r0
            r0 = 0
            r3.mCorners = r0
            r0 = 0
            r3.initView(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.theme.widget.CJPayFlexibleRoundCornerImageView.<init>(android.content.Context):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPayFlexibleRoundCornerImageView(android.content.Context r4, android.util.AttributeSet r5) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.util.AttributeSet r5 = (android.util.AttributeSet) r5
            r3.<init>(r4, r5)
            java.lang.String r0 = "#FE2C55"
            int r0 = android.graphics.Color.parseColor(r0)
            r3.mBackgroundColor = r0
            android.content.Context r0 = r3.getContext()
            android.content.Context r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r0, r1)
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.content.Context r0 = (android.content.Context) r0
            r1 = 1082130432(0x40800000, float:4.0)
            int r0 = com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.dipToPX(r0, r1)
            r3.mBorderRadius = r0
            r0 = 0
            r3.mCorners = r0
            r3.initView(r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.theme.widget.CJPayFlexibleRoundCornerImageView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPayFlexibleRoundCornerImageView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4, r5)
            java.lang.String r5 = "#FE2C55"
            int r5 = android.graphics.Color.parseColor(r5)
            r2.mBackgroundColor = r5
            android.content.Context r5 = r2.getContext()
            android.content.Context r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r5, r1)
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            r0 = 1082130432(0x40800000, float:4.0)
            int r5 = com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.dipToPX(r5, r0)
            r2.mBorderRadius = r5
            r5 = 0
            r2.mCorners = r5
            r2.initView(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.theme.widget.CJPayFlexibleRoundCornerImageView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void initView(Context context, AttributeSet attributeSet) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        AttributeSet attributeSet2 = (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite");
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet2, R.styleable.CJPayFlexibleRoundCornerImageView);
            if (obtainStyledAttributes != null) {
                this.mBorderRadius = (int) obtainStyledAttributes.getDimension(ZeusTransformUtils.mapRes(R.styleable.CJPayFlexibleRoundCornerImageView_CJPayCornersRadius, "styleable", "CJPayFlexibleRoundCornerImageView_CJPayCornersRadius"), CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 4.0f));
                this.mCorners = obtainStyledAttributes.getInteger(ZeusTransformUtils.mapRes(R.styleable.CJPayFlexibleRoundCornerImageView_CJPayCorners, "styleable", "CJPayFlexibleRoundCornerImageView_CJPayCorners"), CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 15.0f));
                obtainStyledAttributes.recycle();
            }
            this.mMatrix = new Matrix();
            Paint paint = new Paint();
            this.mPaint = paint;
            paint.setAntiAlias(true);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (getDrawable() == null || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        Bitmap drawableToBitmap = drawableToBitmap(getDrawable());
        this.mBitmapShader = new BitmapShader(drawableToBitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        float max = (drawableToBitmap.getWidth() == getWidth() && drawableToBitmap.getHeight() == getHeight()) ? 1.0f : Math.max((getWidth() * 1.0f) / drawableToBitmap.getWidth(), (getHeight() * 1.0f) / drawableToBitmap.getHeight());
        this.mMatrix.setScale(max, max);
        this.mBitmapShader.setLocalMatrix(this.mMatrix);
        this.mPaint.setShader(this.mBitmapShader);
        RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        int i = this.mBorderRadius;
        canvas.drawRoundRect(rectF, i, i, this.mPaint);
        int i2 = this.mCorners ^ 15;
        if ((i2 & 1) != 0) {
            canvas.drawRect(0.0f, 0.0f, getWidth() / 2.0f, getHeight() / 2.0f, this.mPaint);
        }
        if ((i2 & 2) != 0) {
            canvas.drawRect(getWidth() / 2.0f, 0.0f, getWidth(), getHeight() / 2.0f, this.mPaint);
        }
        if ((i2 & 4) != 0) {
            canvas.drawRect(0.0f, getHeight() / 2.0f, getWidth() / 2.0f, getHeight(), this.mPaint);
        }
        if ((i2 & 8) != 0) {
            canvas.drawRect(getWidth() / 2.0f, getHeight() / 2.0f, getWidth(), getHeight(), this.mPaint);
        }
    }

    private Bitmap drawableToBitmap(Drawable drawable) {
        if (ZeusTransformUtils.instanceOf(drawable, BitmapDrawable.class)) {
            return ((BitmapDrawable) ZeusTransformUtils.preCheckCast(drawable, BitmapDrawable.class, "com.byted.broadcast.lite")).getBitmap();
        }
        int width = drawable.getIntrinsicWidth() <= 0 ? getWidth() : drawable.getIntrinsicWidth();
        int height = drawable.getIntrinsicHeight() <= 0 ? getHeight() : drawable.getIntrinsicHeight();
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, width, height);
        drawable.draw(canvas);
        return createBitmap;
    }
}
