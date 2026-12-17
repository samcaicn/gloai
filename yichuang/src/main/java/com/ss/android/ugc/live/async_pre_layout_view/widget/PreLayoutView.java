package com.ss.android.ugc.live.async_pre_layout_view.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.ss.texturerender.TextureRenderKeys;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: PreLayoutView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u00002\u00020\u0001:\u00010B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011J\u001a\u0010\u001b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0002J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002J\u0018\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u0013H\u0002J\u0012\u0010#\u001a\u00020\u00172\b\u0010$\u001a\u0004\u0018\u00010%H\u0014J\u0018\u0010&\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0007H\u0014J\u0012\u0010)\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010*\u001a\u00020\u0017H\u0002J\u000e\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020\u000eJ\u001a\u0010-\u001a\u00020\u00172\b\u0010.\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010/\u001a\u00020\u000eR\u0012\u0010\t\u001a\u00060\nR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/ss/android/ugc/live/async_pre_layout_view/widget/PreLayoutView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "checkForSpanLongPressRunnable", "Lcom/ss/android/ugc/live/async_pre_layout_view/widget/PreLayoutView$CheckForSpanLongPressRunnable;", "currClickSpan", "Landroid/text/style/ClickableSpan;", "enableInterceptForClickSpan", "", "hasHandleSpanLongPress", "preLayout", "Landroid/text/Layout;", "touchDownX", "", "touchDownY", "touchSlop", "checkForSpanLongClick", "", "event", "Landroid/view/MotionEvent;", "getLayout", "getPressedSpan", "pressX", "pressY", "getText", "", "handleSpanLongClick", TextureRenderKeys.KEY_IS_X, TextureRenderKeys.KEY_IS_Y, "onDraw", "canvas", "Landroid/graphics/Canvas;", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onTouchEvent", "removeSpanLongClickCallback", "setEnableInterceptForClickSpan", "enable", "setLayout", "layout", "requestLayout", "CheckForSpanLongPressRunnable", "async_pre_layout_view_release"}, k = 1, mv = {1, 1, 13})
/* renamed from: com.ss.android.ugc.live.async_pre_layout_view.widget.PreLayoutView, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class PreLayoutView extends View {
    private Layout a;
    private int b;
    private float c;

    /* renamed from: d, reason: collision with root package name */
    private float f185d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f186e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f187f;

    /* renamed from: g, reason: collision with root package name */
    private ClickableSpan f188g;
    private a h;

    public PreLayoutView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    public /* synthetic */ PreLayoutView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast(null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PreLayoutView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            r3 = 1
            r2.f187f = r3
            com.ss.android.ugc.a.a.c.b$a r3 = new com.ss.android.ugc.a.a.c.b$a
            r3.<init>()
            r2.h = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.live.async_pre_layout_view.widget.PreLayoutView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public final void setEnableInterceptForClickSpan(boolean enable) {
        this.f187f = enable;
    }

    public static /* synthetic */ void a(PreLayoutView preLayoutView, Layout layout, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setLayout");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        preLayoutView.a(layout, z);
    }

    public final void a(Layout layout, boolean z) {
        this.a = layout;
        if (layout == null || !z) {
            return;
        }
        requestLayout();
    }

    /* renamed from: getLayout, reason: from getter */
    public final Layout getA() {
        return this.a;
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Layout layout = this.a;
        if (layout != null) {
            if (layout == null) {
                l.a();
            }
            int width = layout.getWidth() + getPaddingLeft() + getPaddingRight();
            Layout layout2 = this.a;
            if (layout2 == null) {
                l.a();
            }
            setMeasuredDimension(width, layout2.getHeight() + getPaddingTop() + getPaddingBottom());
            return;
        }
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (canvas != null) {
            canvas.save();
            if (this.a != null) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
                Layout layout = this.a;
                if (layout == null) {
                    l.a();
                }
                layout.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (!this.f187f) {
            return super.onTouchEvent(event);
        }
        if (this.a == null) {
            return false;
        }
        if (this.b == 0) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            l.b(viewConfiguration, "ViewConfiguration.get(context)");
            this.b = viewConfiguration.getScaledTouchSlop();
        }
        Integer valueOf = event != null ? Integer.valueOf(event.getAction()) : null;
        if (valueOf != null && valueOf.intValue() == 0) {
            this.f186e = false;
            this.c = event.getX();
            this.f185d = event.getY();
            if (ZeusTransformUtils.instanceOf(getText(), Spannable.class)) {
                this.f188g = a((int) event.getX(), (int) event.getY());
            }
            ClickableSpan clickableSpan = this.f188g;
            if (clickableSpan != null) {
                if (ZeusTransformUtils.instanceOf(clickableSpan, LongClickableSpan.class)) {
                    ClickableSpan clickableSpan2 = this.f188g;
                    if (clickableSpan2 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type com.ss.android.ugc.live.async_pre_layout_view.widget.LongClickableSpan");
                    }
                    if (((LongClickableSpan) ZeusTransformUtils.preCheckCast(clickableSpan2, LongClickableSpan.class, "com.byted.broadcast.lite")).getA()) {
                        a(event);
                    }
                }
                return true;
            }
        } else if (valueOf != null && valueOf.intValue() == 2) {
            if (this.f188g != null) {
                if (Math.max(Math.abs(event.getX() - this.c), Math.abs(event.getY() - this.f185d)) > this.b) {
                    this.f188g = (ClickableSpan) ZeusTransformUtils.preCheckCast(null, ClickableSpan.class, "com.byted.broadcast.lite");
                }
                return true;
            }
        } else if (valueOf != null && valueOf.intValue() == 1) {
            if (this.f188g != null && !this.f186e) {
                a();
                ClickableSpan clickableSpan3 = this.f188g;
                if (clickableSpan3 == null) {
                    l.a();
                }
                clickableSpan3.onClick((View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite"));
                return true;
            }
        } else if (valueOf != null && valueOf.intValue() == 3) {
            this.f188g = (ClickableSpan) ZeusTransformUtils.preCheckCast(null, ClickableSpan.class, "com.byted.broadcast.lite");
            a();
        }
        return super.onTouchEvent(event);
    }

    private final CharSequence getText() {
        Layout layout = this.a;
        if (layout != null) {
            return layout.getText();
        }
        return null;
    }

    private final ClickableSpan a(int i, int i2) {
        CharSequence text = getText();
        if (text == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.text.Spanned");
        }
        Spanned spanned = (Spanned) ZeusTransformUtils.preCheckCast(text, Spanned.class, "com.byted.broadcast.lite");
        if (spanned == null || this.a == null) {
            return null;
        }
        int paddingLeft = (i - getPaddingLeft()) + getScrollX();
        int paddingTop = (i2 - getPaddingTop()) + getScrollY();
        Layout layout = this.a;
        if (layout == null) {
            l.a();
        }
        int lineForVertical = layout.getLineForVertical(paddingTop);
        Layout layout2 = this.a;
        if (layout2 == null) {
            l.a();
        }
        int offsetForHorizontal = layout2.getOffsetForHorizontal(lineForVertical, paddingLeft);
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(offsetForHorizontal, offsetForHorizontal + 1, ClickableSpan.class);
        return clickableSpanArr.length > 0 ? clickableSpanArr[0] : (ClickableSpan) ZeusTransformUtils.preCheckCast(null, ClickableSpan.class, "com.byted.broadcast.lite");
    }

    private final void a(MotionEvent motionEvent) {
        this.f186e = false;
        this.h.a(motionEvent.getX(), motionEvent.getY());
        this.h.a();
        postDelayed((Runnable) ZeusTransformUtils.preCheckCast(this.h, Runnable.class, "com.byted.broadcast.lite"), ViewConfiguration.getLongPressTimeout());
    }

    private final void a() {
        removeCallbacks((Runnable) ZeusTransformUtils.preCheckCast(this.h, Runnable.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(float f2, float f3) {
        boolean z;
        ClickableSpan a2 = a((int) f2, (int) f3);
        if (ZeusTransformUtils.instanceOf(a2, LongClickableSpan.class)) {
            ((LongClickableSpan) ZeusTransformUtils.preCheckCast(a2, LongClickableSpan.class, "com.byted.broadcast.lite")).a((View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite"));
            z = true;
        } else {
            z = false;
        }
        if (z) {
            performHapticFeedback(0);
        }
        return z;
    }

    /* compiled from: PreLayoutView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010\f\u001a\u00020\u000bH\u0016J\u0016\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/ss/android/ugc/live/async_pre_layout_view/widget/PreLayoutView$CheckForSpanLongPressRunnable;", "Ljava/lang/Runnable;", "(Lcom/ss/android/ugc/live/async_pre_layout_view/widget/PreLayoutView;)V", "mOriginalPressState", "", "mOriginalWindowAttachCount", "", "mX", "", "mY", "rememberStateOnPress", "", "run", "setAnchor", TextureRenderKeys.KEY_IS_X, TextureRenderKeys.KEY_IS_Y, "async_pre_layout_view_release"}, k = 1, mv = {1, 1, 13})
    /* renamed from: com.ss.android.ugc.a.a.c.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public final class a implements Runnable {
        private int b;
        private boolean c;

        /* renamed from: d, reason: collision with root package name */
        private float f189d;

        /* renamed from: e, reason: collision with root package name */
        private float f190e;

        public a() {
        }

        public final void a(float f2, float f3) {
            this.f189d = f2;
            this.f190e = f3;
        }

        public final void a() {
            this.b = PreLayoutView.this.getWindowAttachCount();
            this.c = PreLayoutView.this.isPressed();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.c == PreLayoutView.this.isPressed() && PreLayoutView.this.getParent() != null && this.b == PreLayoutView.this.getWindowAttachCount()) {
                PreLayoutView preLayoutView = PreLayoutView.this;
                preLayoutView.f186e = preLayoutView.a(this.f189d, this.f190e);
            }
        }
    }
}
