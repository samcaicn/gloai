package com.bytedance.android.live.liveinteract.chatroom.chatroom.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class PKListItemShadowView extends ConstraintLayout {

    /* renamed from: a, reason: collision with root package name */
    private int f5267a;

    /* renamed from: b, reason: collision with root package name */
    private float f5268b;

    /* renamed from: c, reason: collision with root package name */
    private float f5269c;
    private float d;
    private float e;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return 0;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return 0;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PKListItemShadowView(android.content.Context r3, android.util.AttributeSet r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4)
            r0 = 1
            r2.j = r0
            r0 = 0
            r2.k = r0
            r2.a(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.PKListItemShadowView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i <= 0 || i2 <= 0) {
            return;
        }
        if (getBackground() == null || this.j || this.k) {
            this.k = false;
            a(i, i2);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.k) {
            this.k = false;
            a(i3 - i, i4 - i2);
        }
    }

    public void setInvalidateShadowOnSizeChanged(boolean z) {
        this.j = z;
    }

    private void a(Context context, AttributeSet attributeSet) {
        b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        int abs = (int) (this.f5268b + Math.abs(this.d));
        int abs2 = (int) (this.f5268b + Math.abs(this.e));
        int i = this.f ? abs : 0;
        int i2 = this.h ? abs2 : 0;
        if (!this.g) {
            abs = 0;
        }
        if (!this.i) {
            abs2 = 0;
        }
        setPadding(i, i2, abs, abs2);
    }

    private void a(int i, int i2) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite"), a(i, i2, this.f5269c, this.f5268b, this.d, this.e, this.f5267a, 0));
        if (Build.VERSION.SDK_INT <= 16) {
            setBackgroundDrawable(bitmapDrawable);
        } else {
            setBackground(bitmapDrawable);
        }
    }

    private void b(Context context, AttributeSet attributeSet) {
        TypedArray a2 = a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), R.styleable.PKListItemShadowView);
        if (a2 == null) {
            return;
        }
        try {
            this.f = a2.getBoolean(ZeusTransformUtils.mapRes(R.styleable.PKListItemShadowView_leftShow, "styleable", "PKListItemShadowView_leftShow"), true);
            this.g = a2.getBoolean(ZeusTransformUtils.mapRes(R.styleable.PKListItemShadowView_rightShow, "styleable", "PKListItemShadowView_rightShow"), true);
            this.i = a2.getBoolean(ZeusTransformUtils.mapRes(R.styleable.PKListItemShadowView_bottomShow, "styleable", "PKListItemShadowView_bottomShow"), true);
            this.h = a2.getBoolean(ZeusTransformUtils.mapRes(R.styleable.PKListItemShadowView_topShow, "styleable", "PKListItemShadowView_topShow"), true);
            this.f5269c = a2.getDimension(ZeusTransformUtils.mapRes(R.styleable.PKListItemShadowView_cornerRadius, "styleable", "PKListItemShadowView_cornerRadius"), 0.0f);
            this.f5268b = a2.getDimension(ZeusTransformUtils.mapRes(R.styleable.PKListItemShadowView_shadowLimit, "styleable", "PKListItemShadowView_shadowLimit"), 0.0f);
            this.d = a2.getDimension(ZeusTransformUtils.mapRes(R.styleable.PKListItemShadowView_dx, "styleable", "PKListItemShadowView_dx"), 0.0f);
            this.e = a2.getDimension(ZeusTransformUtils.mapRes(R.styleable.PKListItemShadowView_dy, "styleable", "PKListItemShadowView_dy"), 0.0f);
            this.f5267a = a2.getColor(ZeusTransformUtils.mapRes(R.styleable.PKListItemShadowView_shadowColor, "styleable", "PKListItemShadowView_shadowColor"), ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_pk_list_item_shadow_default_color, "color", "ttlive_pk_list_item_shadow_default_color")));
        } finally {
            a2.recycle();
        }
    }

    private TypedArray a(Context context, AttributeSet attributeSet, int[] iArr) {
        return ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).obtainStyledAttributes((AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), iArr, 0, 0);
    }

    private Bitmap a(int i, int i2, float f, float f2, float f3, float f4, int i3, int i4) {
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        RectF rectF = new RectF(f2, f2, i - f2, i2 - f2);
        if (f4 > 0.0f) {
            rectF.top += f4;
            rectF.bottom -= f4;
        } else if (f4 < 0.0f) {
            rectF.top += Math.abs(f4);
            rectF.bottom -= Math.abs(f4);
        }
        if (f3 > 0.0f) {
            rectF.left += f3;
            rectF.right -= f3;
        } else if (f3 < 0.0f) {
            rectF.left += Math.abs(f3);
            rectF.right -= Math.abs(f3);
        }
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(i4);
        paint.setStyle(Paint.Style.FILL);
        if (!isInEditMode()) {
            paint.setShadowLayer(f2, f3, f4, i3);
        }
        canvas.drawRoundRect(rectF, f, f, paint);
        return createBitmap;
    }
}
