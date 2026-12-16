package com.bytedance.android.livesdk.chatroom.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: StrokeTextView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B#\b\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tB\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\b\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0019H\u0014J0\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007H\u0014J\u0018\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0007H\u0014J\u0010\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020%H\u0016J\u0016\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u0007J\u0010\u0010)\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u0012H\u0016J\u0018\u0010)\u001a\u00020\u00162\u0006\u0010+\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u0012H\u0016J\u0012\u0010,\u001a\u00020\u00162\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\u001a\u0010,\u001a\u00020\u00162\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010/\u001a\u00020\u0007H\u0016R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0001X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/StrokeTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "outlineTextView", "getOutlineTextView", "()Landroid/support/v7/widget/AppCompatTextView;", "setOutlineTextView", "(Landroid/support/v7/widget/AppCompatTextView;)V", "strokeColor", "strokeWidth", "", "withStroke", "", "init", "", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onLayout", "changed", "left", "top", "right", "bottom", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "setLayoutParams", "params", "Landroid/view/ViewGroup$LayoutParams;", "setStroke", "width", "color", "setTextSize", "size", "unit", "setTypeface", "tf", "Landroid/graphics/Typeface;", "style", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class StrokeTextView extends AppCompatTextView {
    private AppCompatTextView a;
    private float b;
    private int c;
    private boolean d;

    /* renamed from: getOutlineTextView, reason: from getter */
    public AppCompatTextView getA() {
        return this.a;
    }

    public void setOutlineTextView(AppCompatTextView appCompatTextView) {
        this.a = appCompatTextView;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public StrokeTextView(android.content.Context r7, android.util.AttributeSet r8, int r9) {
        /*
            r6 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
            android.content.Context r7 = (android.content.Context) r7
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
            android.util.AttributeSet r8 = (android.util.AttributeSet) r8
            r6.<init>(r7, r8, r9)
            if (r8 == 0) goto L56
            if (r7 == 0) goto L55
            int[] r0 = com.byted.broadcast.lite.R.styleable.StrokeTextView
            r2 = 0
            android.content.res.TypedArray r0 = r7.obtainStyledAttributes(r8, r0, r9, r2)
            if (r0 == 0) goto L55
            int r2 = com.byted.broadcast.lite.R.styleable.StrokeTextView_ttlive_stroke_width
            java.lang.String r3 = "styleable"
            java.lang.String r4 = "StrokeTextView_ttlive_stroke_width"
            int r2 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r3, r4)
            r4 = 0
            float r2 = r0.getFloat(r2, r4)
            r6.b = r2
            int r2 = com.byted.broadcast.lite.R.styleable.StrokeTextView_ttlive_stroke_color
            java.lang.String r4 = "StrokeTextView_ttlive_stroke_color"
            int r2 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r3, r4)
            android.content.res.Resources r1 = com.volcengine.zeus.transform.ZeusTransformUtils.getResources(r6, r1)
            int r3 = com.byted.broadcast.lite.R.color.ttlive_white
            java.lang.String r4 = "color"
            java.lang.String r5 = "ttlive_white"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r4, r5)
            int r1 = r1.getColor(r3)
            int r0 = r0.getColor(r2, r1)
            r6.c = r0
            goto L56
        L55:
            return
        L56:
            androidx.appcompat.widget.AppCompatTextView r0 = new androidx.appcompat.widget.AppCompatTextView
            r0.<init>(r7, r8, r9)
            r6.setOutlineTextView(r0)
            r6.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.StrokeTextView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public StrokeTextView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    private final void a() {
        if (this.b > 0) {
            this.d = true;
            AppCompatTextView a = getA();
            TextPaint paint = a != null ? a.getPaint() : null;
            if (paint != null) {
                paint.setStrokeWidth(this.b);
            }
            if (paint != null) {
                paint.setStyle(Paint.Style.STROKE);
            }
            AppCompatTextView a2 = getA();
            if (a2 != null) {
                a2.setTextColor(this.c);
            }
            AppCompatTextView a3 = getA();
            if (a3 != null) {
                a3.setGravity(getGravity());
                return;
            }
            return;
        }
        this.d = false;
    }

    public final void a(float f, int i) {
        this.b = f;
        this.c = i;
        a();
    }

    public void setTextSize(float size) {
        super.setTextSize(size);
        AppCompatTextView a = getA();
        if (a != null) {
            a.setTextSize(size);
        }
    }

    public void setTextSize(int unit, float size) {
        super.setTextSize(unit, size);
        AppCompatTextView a = getA();
        if (a != null) {
            a.setTextSize(unit, size);
        }
    }

    public void setTypeface(Typeface tf) {
        super.setTypeface(tf);
        AppCompatTextView a = getA();
        if (a != null) {
            a.setTypeface(tf);
        }
    }

    public void setTypeface(Typeface tf, int style) {
        super.setTypeface(tf, style);
        AppCompatTextView a = getA();
        if (a != null) {
            a.setTypeface(tf, style);
        }
    }

    public void setLayoutParams(ViewGroup.LayoutParams params) {
        kotlin.jvm.internal.l.d(params, "params");
        super.setLayoutParams(params);
        AppCompatTextView a = getA();
        if (a != null) {
            a.setLayoutParams(params);
        }
    }

    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (this.d) {
            if (!kotlin.jvm.internal.l.a(getA() != null ? r0.getText() : null, getText())) {
                AppCompatTextView a = getA();
                if (a != null) {
                    a.setText(getText());
                }
                postInvalidate();
                AppCompatTextView a2 = getA();
                if (a2 != null) {
                    a2.measure(widthMeasureSpec, heightMeasureSpec);
                }
            }
        }
    }

    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        AppCompatTextView a;
        super.onLayout(changed, left, top, right, bottom);
        if (!this.d || (a = getA()) == null) {
            return;
        }
        a.layout(left, top, right, bottom);
    }

    public void onDraw(Canvas canvas) {
        AppCompatTextView a;
        kotlin.jvm.internal.l.d(canvas, "canvas");
        if (this.d && (a = getA()) != null) {
            a.draw(canvas);
        }
        super.onDraw(canvas);
    }
}
