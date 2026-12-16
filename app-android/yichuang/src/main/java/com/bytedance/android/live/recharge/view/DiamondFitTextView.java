package com.bytedance.android.live.recharge.view;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.LiveTextView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DiamondFitTextView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J,\u0010\u0015\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\rH\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0002J(\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\bH\u0014J\u001c\u0010!\u001a\u00020\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000fH\u0002J\u000e\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\rJ*\u0010$\u001a\u00020\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\u0006\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020'J\"\u0010(\u001a\u00020\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\u0006\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020'H\u0002R\u0014\u0010\u0007\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/bytedance/android/live/recharge/view/DiamondFitTextView;", "Lcom/bytedance/android/live/core/widget/LiveTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "availableWidth", "", "getAvailableWidth", "()I", "mDesTextColor", "mDesTextSize", "", "mDesc", "", "mDescTextPaint", "Landroid/graphics/Paint;", "mDiamond", "mMaxTextSize", "mTextPaint", "getTextSizeWithDesc", "diamond", "desc", "biggerSize", "smallerSize", "init", "", "onSizeChanged", "w", "h", "oldw", "oldh", "refitText", "setDesTextSize", "size", "setDescProp", "colorRes", "needRefit", "", "setDiamondText", "descSize", "refitSize", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DiamondFitTextView extends LiveTextView {
    private Paint c;
    private final Paint d;
    private float e;
    private float f;
    private int g;
    private String h;
    private String i;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DiamondFitTextView(android.content.Context r4, android.util.AttributeSet r5) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.util.AttributeSet r5 = (android.util.AttributeSet) r5
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r4, r0)
            r3.<init>(r4, r5)
            android.text.TextPaint r0 = new android.text.TextPaint
            r0.<init>()
            java.lang.Class<android.graphics.Paint> r2 = android.graphics.Paint.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.graphics.Paint r0 = (android.graphics.Paint) r0
            r3.d = r0
            if (r5 == 0) goto L4b
            int[] r0 = com.byted.broadcast.lite.R.styleable.ttlive_DiamondFitTextView
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r0)
            int r5 = com.byted.broadcast.lite.R.styleable.ttlive_DiamondFitTextView_ttlive_fit_des_text_size
            java.lang.String r0 = "styleable"
            java.lang.String r1 = "ttlive_DiamondFitTextView_ttlive_fit_des_text_size"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r0, r1)
            r0 = 1096810496(0x41600000, float:14.0)
            int r0 = com.bytedance.android.live.core.utils.an.a(r0)
            int r5 = r4.getDimensionPixelSize(r5, r0)
            float r5 = (float) r5
            r3.f = r5
            r4.recycle()
        L4b:
            r3.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.recharge.view.DiamondFitTextView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private final void a() {
        Paint paint = (Paint) ZeusTransformUtils.preCheckCast(new TextPaint(), Paint.class, "com.byted.broadcast.lite");
        this.c = paint;
        if (paint != null) {
            paint.set((Paint) ZeusTransformUtils.preCheckCast(getPaint(), Paint.class, "com.byted.broadcast.lite"));
        }
        this.e = getTextSize();
    }

    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        if (w != oldw) {
            a(this.h, this.i);
        }
    }

    private final int getAvailableWidth() {
        ViewParent parent = getParent();
        if (!ZeusTransformUtils.instanceOf(parent, ViewGroup.class) || ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).getWidth() == 0) {
            return 0;
        }
        int childCount = ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            if (((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).getChildAt(i2) != ((DiamondFitTextView) ZeusTransformUtils.preCheckCast(this, DiamondFitTextView.class, "com.byted.broadcast.lite"))) {
                View childAt = ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).getChildAt(i2);
                l.b(childAt, "parent.getChildAt(i)");
                i += childAt.getWidth();
            }
        }
        return (((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).getWidth() - i) - 20;
    }

    public final void a(String str, String str2, int i, boolean z) {
        this.h = str;
        this.i = str2;
        this.g = i;
        a(str, this.f, z);
    }

    private final void a(String str, float f, boolean z) {
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")) || f == 0.0f) {
            return;
        }
        if (z) {
            a(str, this.i);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((CharSequence) ZeusTransformUtils.preCheckCast(l.a(str, this.i), CharSequence.class, "com.byted.broadcast.lite"));
        AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan((int) f);
        if (str == null) {
            l.a();
        }
        int length = str.length();
        int length2 = str.length();
        String str2 = this.i;
        if (str2 == null) {
            l.a();
        }
        spannableStringBuilder.setSpan(absoluteSizeSpan, length, length2 + str2.length(), 33);
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(an.b(this.g));
        int length3 = str.length();
        int length4 = str.length();
        String str3 = this.i;
        if (str3 == null) {
            l.a();
        }
        spannableStringBuilder.setSpan(foregroundColorSpan, length3, length4 + str3.length(), 33);
        setText((CharSequence) ZeusTransformUtils.preCheckCast(spannableStringBuilder, CharSequence.class, "com.byted.broadcast.lite"));
    }

    private final void a(String str, String str2) {
        int availableWidth = getAvailableWidth();
        if (availableWidth > 0) {
            while (a(str, str2, this.e, this.f) > availableWidth) {
                this.e -= 1.0f;
                this.f -= 1.0f;
            }
        }
        setTextSize(0, this.e);
        a(str, this.f, false);
    }

    private final float a(String str, String str2, float f, float f2) {
        Paint paint = this.c;
        if (paint == null) {
            l.a();
        }
        paint.setTextSize(f);
        this.d.setTextSize(f2);
        Paint paint2 = this.c;
        if (paint2 == null) {
            l.a();
        }
        if (str == null) {
            l.a();
        }
        float measureText = paint2.measureText(str, 0, str.length());
        Paint paint3 = this.d;
        if (str2 == null) {
            l.a();
        }
        return measureText + paint3.measureText(str2, 0, str2.length());
    }

    public final void setDesTextSize(float size) {
        this.f = size;
    }
}
