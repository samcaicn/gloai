package com.bytedance.android.livesdk.widget.roundcorner;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.byted.broadcast.lite.R;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: RoundCornerViewHelperImpl2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\"\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u0006H\u0016J\u0018\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006H\u0016J \u0010!\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\tH\u0002J(\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/bytedance/android/livesdk/widget/roundcorner/RoundCornerViewHelperImpl2;", "Lcom/bytedance/android/livesdk/widget/roundcorner/IRoundCornerViewHelper;", "view", "Lcom/bytedance/android/livesdk/widget/roundcorner/IRoundCornerView;", "(Lcom/bytedance/android/livesdk/widget/roundcorner/IRoundCornerView;)V", "lbRadius", "", "ltRadius", "paint", "Landroid/graphics/Paint;", "path", "Landroid/graphics/Path;", "radii", "", "rbRadius", "rect", "Landroid/graphics/RectF;", "rtRadius", "xfermode", "Landroid/graphics/PorterDuffXfermode;", "draw", "", "canvas", "Landroid/graphics/Canvas;", "init", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "onSizeChange", "width", "height", "saveCanvas", "updateRadius", "leftTop", "leftBottom", "rightTop", "rightBottom", "liveui_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.widget.roundcorner.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RoundCornerViewHelperImpl2 {
    private int a;
    private int b;
    private int c;
    private int d;
    private final RectF e;
    private final float[] f;
    private final Path g;
    private final Paint h;
    private final PorterDuffXfermode i;
    private final IRoundCornerView j;

    public RoundCornerViewHelperImpl2(IRoundCornerView iRoundCornerView) {
        IRoundCornerView iRoundCornerView2 = (IRoundCornerView) ZeusTransformUtils.wrapperContextForParams(iRoundCornerView, IRoundCornerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iRoundCornerView2, "view");
        this.j = iRoundCornerView2;
        this.e = new RectF();
        this.f = new float[8];
        this.g = new Path();
        this.h = new Paint(1);
        this.i = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
    }

    public void a(Context context, AttributeSet attributeSet, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        AttributeSet attributeSet2 = (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet2, R.styleable.ttlive_RoundCornerView, i, 0);
        if (obtainStyledAttributes != null) {
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(ZeusTransformUtils.mapRes(R.styleable.ttlive_RoundCornerView_ttlive_allRadius, "styleable", "ttlive_RoundCornerView_ttlive_allRadius"), 0);
            a(obtainStyledAttributes.getDimensionPixelSize(ZeusTransformUtils.mapRes(R.styleable.ttlive_RoundCornerView_ttlive_leftTopRadius, "styleable", "ttlive_RoundCornerView_ttlive_leftTopRadius"), dimensionPixelSize), obtainStyledAttributes.getDimensionPixelSize(ZeusTransformUtils.mapRes(R.styleable.ttlive_RoundCornerView_ttlive_leftBottomRadius, "styleable", "ttlive_RoundCornerView_ttlive_leftBottomRadius"), dimensionPixelSize), obtainStyledAttributes.getDimensionPixelSize(ZeusTransformUtils.mapRes(R.styleable.ttlive_RoundCornerView_ttlive_rightTopRadius, "styleable", "ttlive_RoundCornerView_ttlive_rightTopRadius"), dimensionPixelSize), obtainStyledAttributes.getDimensionPixelSize(ZeusTransformUtils.mapRes(R.styleable.ttlive_RoundCornerView_ttlive_rightBottomRadius, "styleable", "ttlive_RoundCornerView_ttlive_rightBottomRadius"), dimensionPixelSize));
            obtainStyledAttributes.recycle();
        }
    }

    public void a(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        float[] fArr = this.f;
        fArr[0] = i;
        fArr[1] = fArr[0];
        fArr[2] = i3;
        fArr[3] = fArr[2];
        fArr[4] = i4;
        fArr[5] = fArr[4];
        fArr[6] = i2;
        fArr[7] = fArr[6];
        if (i2 > 0 || i > 0 || i3 > 0 || i4 > 0) {
            IRoundCornerView iRoundCornerView = this.j;
            if (!ZeusTransformUtils.instanceOf(iRoundCornerView, ViewGroup.class)) {
                iRoundCornerView = null;
            }
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(iRoundCornerView, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (viewGroup != null) {
                viewGroup.setWillNotDraw(false);
            }
        }
        this.j.b();
    }

    public void a(int i, int i2) {
        if ((this.a == 0 && this.c == 0 && this.d == 0 && this.b == 0) || i == 0 || i2 == 0) {
            return;
        }
        this.e.set(0.0f, 0.0f, i, i2);
    }

    public void a(Canvas canvas) {
        if (canvas != null) {
            if (this.a == 0 && this.c == 0 && this.b == 0 && this.d == 0) {
                this.j.a(canvas);
                return;
            }
            int a = a(canvas, this.e, this.h);
            this.g.reset();
            this.g.addRoundRect(this.e, this.f, Path.Direction.CW);
            canvas.drawPath(this.g, this.h);
            this.h.setXfermode((Xfermode) ZeusTransformUtils.preCheckCast(this.i, Xfermode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            a(canvas, this.e, this.h);
            this.j.a(canvas);
            this.h.setXfermode((Xfermode) ZeusTransformUtils.preCheckCast((Object) null, Xfermode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.h.setColorFilter((ColorFilter) ZeusTransformUtils.preCheckCast((Object) null, ColorFilter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            canvas.restoreToCount(a);
        }
    }

    private final int a(Canvas canvas, RectF rectF, Paint paint) {
        if (Build.VERSION.SDK_INT >= 21) {
            return canvas.saveLayer(rectF, paint);
        }
        return canvas.saveLayer(rectF, paint, 31);
    }
}
