package com.bytedance.android.live.textmessage.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.ss.android.ugc.live.async_pre_layout_view.widget.PreLayoutView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: TextMessagePreLayoutView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u0018\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0014J\u0016\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\fR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/textmessage/widget/TextMessagePreLayoutView;", "Lcom/ss/android/ugc/live/async_pre_layout_view/widget/PreLayoutView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "isUseMinLayout", "", "minWidthPreLayout", "Landroid/text/Layout;", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "setMinWidthLayout", "preLayout", "minWidthLayout", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class TextMessagePreLayoutView extends b {
    private Layout a;
    private boolean b;

    public TextMessagePreLayoutView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    public /* synthetic */ TextMessagePreLayoutView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TextMessagePreLayoutView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.textmessage.widget.TextMessagePreLayoutView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public final void a(Layout layout, Layout layout2) {
        l.d(layout, "preLayout");
        l.d(layout2, "minWidthLayout");
        this.a = layout2;
        b.a(this, layout, false, 2, (Object) null);
    }

    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Layout layout;
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        if (getLayout() != null) {
            Layout layout2 = getLayout();
            if (layout2 == null) {
                l.a();
            }
            int width = layout2.getWidth() + getPaddingLeft() + getPaddingRight();
            Layout layout3 = getLayout();
            if (layout3 == null) {
                l.a();
            }
            int height = layout3.getHeight() + getPaddingTop() + getPaddingBottom();
            if (size < width && (layout = this.a) != null) {
                this.b = true;
                if (layout == null) {
                    l.a();
                }
                int width2 = layout.getWidth() + getPaddingLeft() + getPaddingRight();
                Layout layout4 = this.a;
                if (layout4 == null) {
                    l.a();
                }
                setMeasuredDimension(width2, layout4.getHeight() + getPaddingTop() + getPaddingBottom());
                return;
            }
            this.b = false;
            setMeasuredDimension(width, height);
            return;
        }
        setMeasuredDimension(0, 0);
    }

    public void onDraw(Canvas canvas) {
        if (canvas != null) {
            canvas.save();
            if (this.b) {
                if (this.a != null) {
                    canvas.translate(getPaddingLeft(), getPaddingTop());
                    Layout layout = this.a;
                    if (layout == null) {
                        l.a();
                    }
                    layout.draw(canvas);
                }
            } else if (getLayout() != null) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
                Layout layout2 = getLayout();
                if (layout2 == null) {
                    l.a();
                }
                layout2.draw(canvas);
            }
            canvas.restore();
        }
    }
}
