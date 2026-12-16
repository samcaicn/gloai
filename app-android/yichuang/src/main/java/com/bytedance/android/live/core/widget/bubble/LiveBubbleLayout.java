package com.bytedance.android.live.core.widget.bubble;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: LiveBubbleLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u0000 u2\u00020\u0001:\u0001uB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0006\u0010_\u001a\u00020+J\u0006\u0010`\u001a\u00020\tJ\u0018\u0010a\u001a\u00020b2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0010\u0010c\u001a\u00020b2\u0006\u0010d\u001a\u00020eH\u0014J\u0010\u0010f\u001a\u00020b2\u0006\u0010g\u001a\u000201H\u0015J\u0018\u0010h\u001a\u00020b2\u0006\u0010i\u001a\u00020\t2\u0006\u0010j\u001a\u00020\tH\u0015J\u0018\u0010k\u001a\u00020\u001c2\u0006\u0010l\u001a\u00020+2\u0006\u0010m\u001a\u00020+H\u0002J\b\u0010n\u001a\u00020bH\u0002J\u000e\u0010o\u001a\u00020b2\u0006\u0010p\u001a\u00020\tJ\u0016\u0010q\u001a\u00020b2\u0006\u0010p\u001a\u00020\t2\u0006\u0010r\u001a\u00020+J\u000e\u0010s\u001a\u00020b2\u0006\u0010t\u001a\u00020>R\u001a\u0010\u000b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u000fR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\"X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\r\"\u0004\b)\u0010\u000fR\u000e\u0010*\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010,\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0015\"\u0004\b.\u0010\u0017R\u000e\u0010/\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000R\u001a\u00102\u001a\u000203X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001a\u00108\u001a\u00020+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010=\u001a\u00020>X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001a\u0010C\u001a\u00020>X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010@\"\u0004\bE\u0010BR\u001a\u0010F\u001a\u00020>X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010@\"\u0004\bH\u0010BR\u001a\u0010I\u001a\u00020>X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010@\"\u0004\bK\u0010BR\u001a\u0010L\u001a\u00020>X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010@\"\u0004\bN\u0010BR\u001a\u0010O\u001a\u00020+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010:\"\u0004\bQ\u0010<R\u001a\u0010R\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\u0015\"\u0004\bT\u0010\u0017R\u000e\u0010U\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010V\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010\r\"\u0004\bX\u0010\u000fR\u001a\u0010Y\u001a\u00020+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010:\"\u0004\b[\u0010<R\u001a\u0010\\\u001a\u00020>X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010@\"\u0004\b^\u0010B¨\u0006v"}, d2 = {"Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleLayout;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mBgColor", "getMBgColor", "()I", "setMBgColor", "(I)V", "mBitmap", "Landroid/graphics/Bitmap;", "mBorderBubbleArrowPath", "Landroid/graphics/Path;", "getMBorderBubbleArrowPath", "()Landroid/graphics/Path;", "setMBorderBubbleArrowPath", "(Landroid/graphics/Path;)V", "mBorderColor", "getMBorderColor", "setMBorderColor", "mBorderMatrix", "Landroid/graphics/Matrix;", "getMBorderMatrix", "()Landroid/graphics/Matrix;", "setMBorderMatrix", "(Landroid/graphics/Matrix;)V", "mBorderRoundRect", "Landroid/graphics/RectF;", "getMBorderRoundRect", "()Landroid/graphics/RectF;", "setMBorderRoundRect", "(Landroid/graphics/RectF;)V", "mBorderWidth", "getMBorderWidth", "setMBorderWidth", "mBubbleArrowOffset", "", "mBubbleArrowPath", "getMBubbleArrowPath", "setMBubbleArrowPath", "mBubbleOrientation", "mCanvas", "Landroid/graphics/Canvas;", "mFillPaint", "Landroid/graphics/Paint;", "getMFillPaint", "()Landroid/graphics/Paint;", "setMFillPaint", "(Landroid/graphics/Paint;)V", "mHeight", "getMHeight", "()F", "setMHeight", "(F)V", "mNeedAddColor", "", "getMNeedAddColor", "()Z", "setMNeedAddColor", "(Z)V", "mNeedArrow", "getMNeedArrow", "setMNeedArrow", "mNeedPath", "getMNeedPath", "setMNeedPath", "mNeedPressFade", "getMNeedPressFade", "setMNeedPressFade", "mNeedShadow", "getMNeedShadow", "setMNeedShadow", "mPadding", "getMPadding", "setMPadding", "mPath", "getMPath", "setMPath", "mRoundRect", "mShadowColor", "getMShadowColor", "setMShadowColor", "mWidth", "getMWidth", "setMWidth", "useDefaultView", "getUseDefaultView", "setUseDefaultView", "getBubbleOffset", "getPADDING", "init", "", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onDraw", "canvas", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "renderBubbleArrowMatrix", "width", "height", "renderBubbleLegPrototype", "setBubbleOrientation", "bubbleOrientation", "setBubbleParams", "bubbleArrowOffset", "setNeedAddColor", "need", "Companion", "liveui_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.widget.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveBubbleLayout extends LinearLayout {
    private static int A;
    private static float B;
    private static float C;
    private static float D;
    private static int E;
    private static int F;
    public static final a g = new a(null);
    private static int z;

    /* renamed from: a, reason: collision with root package name */
    public Paint f3747a;

    /* renamed from: b, reason: collision with root package name */
    public Path f3748b;

    /* renamed from: c, reason: collision with root package name */
    public Path f3749c;
    public Path d;
    public RectF e;
    public Matrix f;
    private float h;
    private RectF i;
    private float j;
    private float k;
    private int l;
    private Bitmap m;
    private Canvas n;
    private int o;
    private int p;
    private int q;
    private boolean r;
    private float s;
    private int t;
    private boolean u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean y;

    /* compiled from: LiveBubbleLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u001c\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001a\u0010\u0019\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R\u001a\u0010\u001c\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000b\"\u0004\b\u001e\u0010\rR\u001a\u0010\u001f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\u0012R\u001a\u0010\"\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u000b\"\u0004\b$\u0010\r¨\u0006%"}, d2 = {"Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleLayout$Companion;", "", "()V", "BOTTOM", "", "LEFT", "RIGHT", "TOP", "cornerRadius", "", "getCornerRadius", "()F", "setCornerRadius", "(F)V", "defaultHeight", "getDefaultHeight", "()I", "setDefaultHeight", "(I)V", "defaultPadding", "getDefaultPadding", "setDefaultPadding", "defaultWidth", "getDefaultWidth", "setDefaultWidth", "legHalfBase", "getLegHalfBase", "setLegHalfBase", "minArrowDistance", "getMinArrowDistance", "setMinArrowDistance", "padding", "getPadding", "setPadding", "strokeWidth", "getStrokeWidth", "setStrokeWidth", "liveui_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.widget.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final void a(int i) {
            LiveBubbleLayout.E = i;
        }

        public final void b(int i) {
            LiveBubbleLayout.F = i;
        }
    }

    /* renamed from: getMPadding, reason: from getter */
    public final float getH() {
        return this.h;
    }

    public final void setMPadding(float f) {
        this.h = f;
    }

    public final Paint getMFillPaint() {
        Paint paint = this.f3747a;
        if (paint == null) {
            l.c("mFillPaint");
        }
        return paint;
    }

    public final void setMFillPaint(Paint paint) {
        l.d(paint, "<set-?>");
        this.f3747a = paint;
    }

    public final Path getMPath() {
        Path path = this.f3748b;
        if (path == null) {
            l.c("mPath");
        }
        return path;
    }

    public final void setMPath(Path path) {
        l.d(path, "<set-?>");
        this.f3748b = path;
    }

    public final Path getMBubbleArrowPath() {
        Path path = this.f3749c;
        if (path == null) {
            l.c("mBubbleArrowPath");
        }
        return path;
    }

    public final void setMBubbleArrowPath(Path path) {
        l.d(path, "<set-?>");
        this.f3749c = path;
    }

    /* renamed from: getMWidth, reason: from getter */
    public final float getJ() {
        return this.j;
    }

    public final void setMWidth(float f) {
        this.j = f;
    }

    /* renamed from: getMHeight, reason: from getter */
    public final float getK() {
        return this.k;
    }

    public final void setMHeight(float f) {
        this.k = f;
    }

    public final Path getMBorderBubbleArrowPath() {
        Path path = this.d;
        if (path == null) {
            l.c("mBorderBubbleArrowPath");
        }
        return path;
    }

    public final void setMBorderBubbleArrowPath(Path path) {
        l.d(path, "<set-?>");
        this.d = path;
    }

    public final RectF getMBorderRoundRect() {
        RectF rectF = this.e;
        if (rectF == null) {
            l.c("mBorderRoundRect");
        }
        return rectF;
    }

    public final void setMBorderRoundRect(RectF rectF) {
        l.d(rectF, "<set-?>");
        this.e = rectF;
    }

    /* renamed from: getMBorderWidth, reason: from getter */
    public final int getL() {
        return this.l;
    }

    public final void setMBorderWidth(int i) {
        this.l = i;
    }

    public final Matrix getMBorderMatrix() {
        Matrix matrix = this.f;
        if (matrix == null) {
            l.c("mBorderMatrix");
        }
        return matrix;
    }

    public final void setMBorderMatrix(Matrix matrix) {
        l.d(matrix, "<set-?>");
        this.f = matrix;
    }

    /* renamed from: getMBgColor, reason: from getter */
    public final int getO() {
        return this.o;
    }

    public final void setMBgColor(int i) {
        this.o = i;
    }

    /* renamed from: getMBorderColor, reason: from getter */
    public final int getP() {
        return this.p;
    }

    public final void setMBorderColor(int i) {
        this.p = i;
    }

    /* renamed from: getMShadowColor, reason: from getter */
    public final int getQ() {
        return this.q;
    }

    public final void setMShadowColor(int i) {
        this.q = i;
    }

    /* renamed from: getMNeedShadow, reason: from getter */
    public final boolean getR() {
        return this.r;
    }

    public final void setMNeedShadow(boolean z2) {
        this.r = z2;
    }

    /* renamed from: getMNeedPath, reason: from getter */
    public final boolean getU() {
        return this.u;
    }

    public final void setMNeedPath(boolean z2) {
        this.u = z2;
    }

    /* renamed from: getMNeedPressFade, reason: from getter */
    public final boolean getV() {
        return this.v;
    }

    public final void setMNeedPressFade(boolean z2) {
        this.v = z2;
    }

    /* renamed from: getMNeedArrow, reason: from getter */
    public final boolean getW() {
        return this.w;
    }

    public final void setMNeedArrow(boolean z2) {
        this.w = z2;
    }

    /* renamed from: getMNeedAddColor, reason: from getter */
    public final boolean getX() {
        return this.x;
    }

    public final void setMNeedAddColor(boolean z2) {
        this.x = z2;
    }

    /* renamed from: getUseDefaultView, reason: from getter */
    public final boolean getY() {
        return this.y;
    }

    public final void setUseDefaultView(boolean z2) {
        this.y = z2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveBubbleLayout(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r0 = 0
            r2.<init>(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.widget.bubble.LiveBubbleLayout.<init>(android.content.Context):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveBubbleLayout(android.content.Context r3, android.util.AttributeSet r4) {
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
            r0 = 0
            r2.<init>(r3, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.widget.bubble.LiveBubbleLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveBubbleLayout(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            r5 = 1094713344(0x41400000, float:12.0)
            r2.h = r5
            r5 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r2.q = r5
            r5 = 1061158912(0x3f400000, float:0.75)
            r2.s = r5
            r5 = 1
            r2.t = r5
            r2.u = r5
            r2.w = r5
            r2.x = r5
            r2.y = r5
            r2.a(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.widget.bubble.LiveBubbleLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public final void a(Context context, AttributeSet attributeSet) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        this.l = (int) UIUtils.dip2Px(context2, 0.7f);
        z = (int) UIUtils.dip2Px(context2, 7.0f);
        B = 2.0f;
        C = UIUtils.dip2Px(context2, 8.0f);
        D = UIUtils.dip2Px(context2, 3.0f);
        E = (int) UIUtils.dip2Px(context2, 40.0f);
        F = (int) UIUtils.dip2Px(context2, 56.0f);
        this.f3747a = new Paint();
        this.f3748b = new Path();
        this.d = new Path();
        this.f3749c = new Path();
        Paint paint = this.f3747a;
        if (paint == null) {
            l.c("mFillPaint");
        }
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = this.f3747a;
        if (paint2 == null) {
            l.c("mFillPaint");
        }
        paint2.setStrokeCap(Paint.Cap.BUTT);
        Paint paint3 = this.f3747a;
        if (paint3 == null) {
            l.c("mFillPaint");
        }
        paint3.setAntiAlias(true);
        Paint paint4 = this.f3747a;
        if (paint4 == null) {
            l.c("mFillPaint");
        }
        paint4.setStrokeWidth(B);
        Paint paint5 = this.f3747a;
        if (paint5 == null) {
            l.c("mFillPaint");
        }
        paint5.setStrokeJoin(Paint.Join.MITER);
        this.o = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_uikit_const_sdPrimary, "color", "ttlive_uikit_const_sdPrimary"));
        this.p = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_reverse_lPrimary2, "color", "ttlive_reverse_lPrimary2"));
        Paint paint6 = this.f3747a;
        if (paint6 == null) {
            l.c("mFillPaint");
        }
        paint6.setColor(this.o);
        Paint paint7 = this.f3747a;
        if (paint7 == null) {
            l.c("mFillPaint");
        }
        setLayerType(1, paint7);
        if (this.r) {
            Paint paint8 = this.f3747a;
            if (paint8 == null) {
                l.c("mFillPaint");
            }
            paint8.setShadowLayer(2.0f, 2.0f, 5.0f, this.q);
        }
        a();
        setBackgroundColor(0);
        setClipChildren(false);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        l.d(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
    }

    private final void a() {
        Path path = this.f3749c;
        if (path == null) {
            l.c("mBubbleArrowPath");
        }
        path.moveTo(0.0f, 0.0f);
        Path path2 = this.f3749c;
        if (path2 == null) {
            l.c("mBubbleArrowPath");
        }
        path2.lineTo(z, -r3);
        Path path3 = this.f3749c;
        if (path3 == null) {
            l.c("mBubbleArrowPath");
        }
        int i = z;
        path3.lineTo(i, i);
        Path path4 = this.f3749c;
        if (path4 == null) {
            l.c("mBubbleArrowPath");
        }
        path4.close();
        Path path5 = this.d;
        if (path5 == null) {
            l.c("mBorderBubbleArrowPath");
        }
        path5.moveTo(0.0f, 0.0f);
        Path path6 = this.d;
        if (path6 == null) {
            l.c("mBorderBubbleArrowPath");
        }
        path6.lineTo((float) (z + (this.l * Math.sqrt(2.0d))), (float) ((-z) - (this.l * Math.sqrt(2.0d))));
        Path path7 = this.d;
        if (path7 == null) {
            l.c("mBorderBubbleArrowPath");
        }
        path7.lineTo((float) (z + (this.l * Math.sqrt(2.0d))), (float) (z + (this.l * Math.sqrt(2.0d))));
        Path path8 = this.d;
        if (path8 == null) {
            l.c("mBorderBubbleArrowPath");
        }
        path8.close();
    }

    public final void a(int i, float f) {
        this.s = f;
        this.t = i;
    }

    public final void setBubbleOrientation(int bubbleOrientation) {
        this.t = bubbleOrientation;
    }

    private final Matrix a(float f, float f2) {
        float max = Math.max(this.s, D);
        Matrix matrix = new Matrix();
        this.f = new Matrix();
        int i = this.t;
        if (i == 0) {
            float min = Math.min(max, f - D);
            matrix.postRotate(90.0f);
            Matrix matrix2 = this.f;
            if (matrix2 == null) {
                l.c("mBorderMatrix");
            }
            matrix2.postRotate(90.0f);
            Matrix matrix3 = this.f;
            if (matrix3 == null) {
                l.c("mBorderMatrix");
            }
            matrix3.postTranslate((((r0 * 3) / 2) + min) - ((z * 3) / 2), this.l + 0.0f);
            setPadding(0, z, 0, 0);
            setGravity(17);
            this.i = new RectF(0.0f, z, this.j, this.k);
            int i2 = this.l;
            matrix.postTranslate((min + ((i2 * 3) / 2)) - ((z * 3) / 2), 0.0f + ((i2 * 3) / 2));
        } else if (i == 1) {
            float min2 = Math.min(max, f2 - D);
            setPadding(z, 0, 0, 0);
            setGravity(17);
            Matrix matrix4 = this.f;
            if (matrix4 == null) {
                l.c("mBorderMatrix");
            }
            matrix4.postTranslate(this.l + 0.0f, ((r0 * 2) + min2) - ((z * 3) / 2));
            this.i = new RectF(z, 0.0f, this.j, this.k);
            int i3 = this.l;
            matrix.postTranslate(0.0f + ((i3 * 3) / 2), (min2 + (i3 * 2)) - ((z * 3) / 2));
        } else if (i == 2) {
            float min3 = Math.min(max, f2 - D);
            matrix.postRotate(180.0f);
            Matrix matrix5 = this.f;
            if (matrix5 == null) {
                l.c("mBorderMatrix");
            }
            matrix5.postRotate(180.0f);
            Matrix matrix6 = this.f;
            if (matrix6 == null) {
                l.c("mBorderMatrix");
            }
            int i4 = this.l;
            matrix6.postTranslate((i4 * 2) + f, ((i4 * 2) + min3) - ((z * 3) / 2));
            setPadding(0, 0, z, 0);
            setGravity(17);
            this.i = new RectF(0.0f, 0.0f, this.j - z, this.k);
            int i5 = this.l;
            matrix.postTranslate(f + ((i5 * 3) / 2), (min3 + (i5 * 2)) - ((z * 3) / 2));
        } else if (i == 3) {
            float min4 = Math.min(max, f - D);
            matrix.postRotate(270.0f);
            Matrix matrix7 = this.f;
            if (matrix7 == null) {
                l.c("mBorderMatrix");
            }
            matrix7.postRotate(270.0f);
            Matrix matrix8 = this.f;
            if (matrix8 == null) {
                l.c("mBorderMatrix");
            }
            int i6 = this.l;
            matrix8.postTranslate((((i6 * 3) / 2) + min4) - ((z * 3) / 2), (i6 * 2) + f2);
            setPadding(0, 0, 0, z);
            setGravity(17);
            this.i = new RectF(0.0f, 0.0f, this.j, this.k - z);
            int i7 = this.l;
            matrix.postTranslate((min4 + ((i7 * 3) / 2)) - ((z * 3) / 2), f2 + ((i7 * 3) / 2));
        }
        RectF rectF = this.i;
        if (rectF == null) {
            l.c("mRoundRect");
        }
        rectF.left += (this.l * 3) / 2;
        RectF rectF2 = this.i;
        if (rectF2 == null) {
            l.c("mRoundRect");
        }
        rectF2.top += (this.l * 3) / 2;
        RectF rectF3 = this.i;
        if (rectF3 == null) {
            l.c("mRoundRect");
        }
        rectF3.right += (this.l * 3) / 2;
        RectF rectF4 = this.i;
        if (rectF4 == null) {
            l.c("mRoundRect");
        }
        rectF4.bottom += (this.l * 3) / 2;
        RectF rectF5 = new RectF();
        this.e = rectF5;
        RectF rectF6 = this.i;
        if (rectF6 == null) {
            l.c("mRoundRect");
        }
        rectF5.left = rectF6.left - (this.l / 2);
        RectF rectF7 = this.e;
        if (rectF7 == null) {
            l.c("mBorderRoundRect");
        }
        RectF rectF8 = this.i;
        if (rectF8 == null) {
            l.c("mRoundRect");
        }
        rectF7.top = rectF8.top - (this.l / 2);
        RectF rectF9 = this.e;
        if (rectF9 == null) {
            l.c("mBorderRoundRect");
        }
        RectF rectF10 = this.i;
        if (rectF10 == null) {
            l.c("mRoundRect");
        }
        rectF9.right = rectF10.right + (this.l / 2);
        RectF rectF11 = this.e;
        if (rectF11 == null) {
            l.c("mBorderRoundRect");
        }
        RectF rectF12 = this.i;
        if (rectF12 == null) {
            l.c("mRoundRect");
        }
        rectF11.bottom = rectF12.bottom + (this.l / 2);
        return matrix;
    }

    public final float getBubbleOffset() {
        float max = Math.max(this.s, D);
        int i = this.t;
        if (i == 0) {
            return Math.min(max, this.j - D);
        }
        if (i == 1) {
            return Math.min(max, this.k - D);
        }
        if (i == 2) {
            return Math.min(max, this.k - D);
        }
        if (i != 3) {
            return 0.0f;
        }
        return Math.min(max, this.j - D);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int measuredWidth;
        char c2;
        int measuredWidth2;
        int measuredHeight;
        int measureText;
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        A = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.h + 5.0f);
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast((Object) null, TextView.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(getChildAt(0), TextView.class)) {
            View childAt = getChildAt(0);
            if (childAt == null) {
                throw new u("null cannot be cast to non-null type android.widget.TextView");
            }
            textView = (TextView) ZeusTransformUtils.preCheckCast(childAt, TextView.class, "com.byted.broadcast.lite");
        }
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        if (textView != null) {
            if (((int) textView.getPaint().measureText(textView.getText().toString())) > UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 197.0f)) {
                measureText = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 197.0f);
                String obj = textView.getText().toString();
                if (n.c((CharSequence) ZeusTransformUtils.preCheckCast(obj, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("\n", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                    TextPaint paint = textView.getPaint();
                    int a2 = n.a((CharSequence) ZeusTransformUtils.preCheckCast(obj, CharSequence.class, "com.byted.broadcast.lite"), "\n", 0, false, 6, (Object) null);
                    Objects.requireNonNull(obj, "null cannot be cast to non-null type java.lang.String");
                    String substring = obj.substring(0, a2);
                    l.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    int measureText2 = (int) paint.measureText(substring);
                    if (measureText2 < measureText) {
                        measureText = measureText2;
                    }
                }
                c2 = 2;
            } else {
                measureText = (int) textView.getPaint().measureText(textView.getText().toString());
                c2 = 1;
            }
            measuredWidth = measureText + textView.getPaddingLeft() + textView.getPaddingRight();
        } else {
            measuredWidth = getMeasuredWidth();
            c2 = 0;
        }
        if (this.y) {
            int i = this.t;
            if (i == 2 || i == 1) {
                int i2 = E;
                if (measuredWidth > i2) {
                    i2 = (A * 2) + measuredWidth;
                }
                measuredWidth2 = i2 + z;
            } else {
                measuredWidth2 = E;
                if (measuredWidth > measuredWidth2) {
                    measuredWidth2 = (A * 2) + measuredWidth;
                }
            }
            if (c2 == 1) {
                measuredHeight = F;
            } else {
                measuredHeight = F + 19;
            }
        } else {
            PopupWindow popupWindow = new PopupWindow(getChildAt(0), -2, -2, true);
            popupWindow.getContentView().measure(0, 0);
            View contentView = popupWindow.getContentView();
            l.b(contentView, "pop.contentView");
            measuredWidth2 = contentView.getMeasuredWidth() + (z * 3) + A;
            View contentView2 = popupWindow.getContentView();
            l.b(contentView2, "pop.contentView");
            measuredHeight = contentView2.getMeasuredHeight() + (z * 3) + A;
        }
        int i3 = this.l;
        int i4 = measuredWidth2 + (i3 * 3);
        int i5 = measuredHeight + (i3 * 3);
        if (mode == Integer.MIN_VALUE && mode2 == Integer.MIN_VALUE) {
            setMeasuredDimension(i4, i5);
        } else if (mode == Integer.MIN_VALUE) {
            setMeasuredDimension(i4, size2);
        } else if (mode2 == Integer.MIN_VALUE) {
            setMeasuredDimension(size, i5);
        }
        this.j = getMeasuredWidth() - (z * 2);
        this.k = getMeasuredHeight() - (z * 2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        l.d(canvas, "canvas");
        if (this.m == null) {
            this.m = Bitmap.createBitmap(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            this.n = new Canvas(this.m);
        }
        Matrix a2 = a(this.j, this.k);
        if (this.r) {
            Paint paint = this.f3747a;
            if (paint == null) {
                l.c("mFillPaint");
            }
            paint.setShadowLayer(2.0f, 2.0f, 5.0f, this.q);
        }
        if (this.u) {
            Paint paint2 = this.f3747a;
            if (paint2 == null) {
                l.c("mFillPaint");
            }
            paint2.setColor(this.p);
            Paint paint3 = this.f3747a;
            if (paint3 == null) {
                l.c("mFillPaint");
            }
            paint3.setStyle(Paint.Style.STROKE);
            Paint paint4 = this.f3747a;
            if (paint4 == null) {
                l.c("mFillPaint");
            }
            paint4.setStrokeWidth(this.l);
            Path path = this.f3748b;
            if (path == null) {
                l.c("mPath");
            }
            path.reset();
            Path path2 = this.f3748b;
            if (path2 == null) {
                l.c("mPath");
            }
            RectF rectF = this.e;
            if (rectF == null) {
                l.c("mBorderRoundRect");
            }
            float f = C;
            int i = this.l;
            path2.addRoundRect(rectF, (i / 2) + f, f + (i / 2), Path.Direction.CW);
            if (this.w) {
                Path path3 = this.f3748b;
                if (path3 == null) {
                    l.c("mPath");
                }
                Path path4 = this.d;
                if (path4 == null) {
                    l.c("mBorderBubbleArrowPath");
                }
                Matrix matrix = this.f;
                if (matrix == null) {
                    l.c("mBorderMatrix");
                }
                path3.addPath(path4, matrix);
            }
            Canvas canvas2 = this.n;
            if (canvas2 == null) {
                l.c("mCanvas");
            }
            Path path5 = this.f3748b;
            if (path5 == null) {
                l.c("mPath");
            }
            Paint paint5 = this.f3747a;
            if (paint5 == null) {
                l.c("mFillPaint");
            }
            canvas2.drawPath(path5, paint5);
            if (this.x) {
                Paint paint6 = this.f3747a;
                if (paint6 == null) {
                    l.c("mFillPaint");
                }
                paint6.setColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_uikit_const_tPrimary, "color", "ttlive_uikit_const_tPrimary")));
                Paint paint7 = this.f3747a;
                if (paint7 == null) {
                    l.c("mFillPaint");
                }
                paint7.setStyle(Paint.Style.STROKE);
                Path path6 = this.f3748b;
                if (path6 == null) {
                    l.c("mPath");
                }
                path6.reset();
                if (this.w) {
                    Path path7 = this.f3748b;
                    if (path7 == null) {
                        l.c("mPath");
                    }
                    Path path8 = this.d;
                    if (path8 == null) {
                        l.c("mBorderBubbleArrowPath");
                    }
                    Matrix matrix2 = this.f;
                    if (matrix2 == null) {
                        l.c("mBorderMatrix");
                    }
                    path7.addPath(path8, matrix2);
                }
                Path path9 = this.f3748b;
                if (path9 == null) {
                    l.c("mPath");
                }
                RectF rectF2 = this.e;
                if (rectF2 == null) {
                    l.c("mBorderRoundRect");
                }
                float f2 = C;
                int i2 = this.l;
                path9.addRoundRect(rectF2, (i2 / 2) + f2, f2 + (i2 / 2), Path.Direction.CW);
                Canvas canvas3 = this.n;
                if (canvas3 == null) {
                    l.c("mCanvas");
                }
                Path path10 = this.f3748b;
                if (path10 == null) {
                    l.c("mPath");
                }
                Paint paint8 = this.f3747a;
                if (paint8 == null) {
                    l.c("mFillPaint");
                }
                canvas3.drawPath(path10, paint8);
            }
        }
        Paint paint9 = this.f3747a;
        if (paint9 == null) {
            l.c("mFillPaint");
        }
        paint9.setXfermode((Xfermode) ZeusTransformUtils.preCheckCast(new PorterDuffXfermode(PorterDuff.Mode.SRC), Xfermode.class, "com.byted.broadcast.lite"));
        Paint paint10 = this.f3747a;
        if (paint10 == null) {
            l.c("mFillPaint");
        }
        paint10.setColor(this.o);
        Paint paint11 = this.f3747a;
        if (paint11 == null) {
            l.c("mFillPaint");
        }
        paint11.setStyle(Paint.Style.FILL);
        Path path11 = this.f3748b;
        if (path11 == null) {
            l.c("mPath");
        }
        path11.reset();
        Path path12 = this.f3748b;
        if (path12 == null) {
            l.c("mPath");
        }
        RectF rectF3 = this.i;
        if (rectF3 == null) {
            l.c("mRoundRect");
        }
        float f3 = C;
        path12.addRoundRect(rectF3, f3, f3, Path.Direction.CW);
        if (this.w) {
            Path path13 = this.f3748b;
            if (path13 == null) {
                l.c("mPath");
            }
            Path path14 = this.f3749c;
            if (path14 == null) {
                l.c("mBubbleArrowPath");
            }
            path13.addPath(path14, a2);
        }
        Canvas canvas4 = this.n;
        if (canvas4 == null) {
            l.c("mCanvas");
        }
        Path path15 = this.f3748b;
        if (path15 == null) {
            l.c("mPath");
        }
        Paint paint12 = this.f3747a;
        if (paint12 == null) {
            l.c("mFillPaint");
        }
        canvas4.drawPath(path15, paint12);
        Paint paint13 = this.f3747a;
        if (paint13 == null) {
            l.c("mFillPaint");
        }
        paint13.setXfermode((Xfermode) ZeusTransformUtils.preCheckCast((Object) null, Xfermode.class, "com.byted.broadcast.lite"));
        canvas.drawBitmap(this.m, z - UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 1.4f), z - UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 1.3f), (Paint) null);
    }

    public final int getPADDING() {
        return z / 2;
    }

    public final void setNeedAddColor(boolean need) {
        this.x = need;
    }
}
