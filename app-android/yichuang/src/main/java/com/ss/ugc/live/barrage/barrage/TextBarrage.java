package com.ss.ugc.live.barrage.barrage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;
import kotlin.reflect.KProperty;

/* compiled from: TextBarrage.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B?\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020!H\u0016J\u0010\u0010%\u001a\u00020!2\u0006\u0010&\u001a\u00020\u001aH\u0014R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u00078\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u00058\u0004X\u0085\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u00020\u00058\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u00020\u00038\u0004X\u0085\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u0015X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0006\u001a\u00020\u00078\u0004X\u0085\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0018\u001a\u00020\u00078\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0019\u001a\u00020\u001a8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u0010\u0010\u0004\u001a\u00020\u00058\u0004X\u0085\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u001f\u001a\u00020\u00078\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\t8\u0004X\u0085\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/ss/ugc/live/barrage/barrage/TextBarrage;", "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage;", "text", "", "textSize", "", "textColor", "", "typeface", "Landroid/graphics/Typeface;", "minWidth", "config", "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage$Config;", "(Ljava/lang/String;FILandroid/graphics/Typeface;FLcom/ss/ugc/live/barrage/barrage/AbsBarrage$Config;)V", "bitmap", "Landroid/graphics/Bitmap;", "getBitmap", "()Landroid/graphics/Bitmap;", "bottomToBaseLine", "realPaddingHorizontal", "textBounds", "Landroid/graphics/Rect;", "getTextBounds", "()Landroid/graphics/Rect;", "textHeight", "textPaint", "Landroid/graphics/Paint;", "getTextPaint", "()Landroid/graphics/Paint;", "textPaint$delegate", "Lkotlin/Lazy;", "textWidth", "draw", "", "canvas", "Landroid/graphics/Canvas;", "onPrepare", "prepareWithPaint", "paint", "barrage_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.ss.ugc.live.barrage.a.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class TextBarrage extends AbsBarrage {

    /* renamed from: f, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f1243f = {(KProperty) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(TextBarrage.class), "textPaint", "getTextPaint()Landroid/graphics/Paint;")), KProperty.class, "com.byted.broadcast.lite")};
    private final Lazy a;

    /* renamed from: g, reason: collision with root package name */
    protected int f1244g;
    protected int h;
    protected float i;
    protected int j;
    protected final String k;
    protected final float l;
    protected final int m;
    protected final Typeface n;
    protected final float o;
    private final Rect p;
    private final Bitmap q;

    public final Paint r() {
        Lazy lazy = this.a;
        KProperty kProperty = f1243f[0];
        return (Paint) ZeusTransformUtils.preCheckCast(lazy.a(), Paint.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextBarrage(String text, float f2, int i, Typeface typeface, float f3, AbsBarrage.Config config) {
        super(config);
        l.d(text, "text");
        l.d(config, "config");
        this.k = text;
        this.l = f2;
        this.m = i;
        this.n = typeface;
        this.o = f3;
        this.i = -1.0f;
        this.a = h.a(LazyThreadSafetyMode.NONE, (Function0) ZeusTransformUtils.preCheckCast(new a(config), Function0.class, "com.byted.broadcast.lite"));
        this.p = new Rect();
    }

    /* compiled from: TextBarrage.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/graphics/Paint;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.a.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class a extends Lambda implements Function0<Paint> {
        final /* synthetic */ AbsBarrage.Config b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AbsBarrage.Config config) {
            super(0);
            this.b = config;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Paint invoke() {
            Paint e2 = TextBarrage.super.e();
            e2.setTextSize(TextBarrage.this.l);
            e2.setColor(Color.argb((int) (this.b.alpha * (Color.alpha(TextBarrage.this.m) / 255)), Color.red(TextBarrage.this.m), Color.green(TextBarrage.this.m), Color.blue(TextBarrage.this.m)));
            e2.setTypeface(TextBarrage.this.n);
            e2.setTextAlign(Paint.Align.LEFT);
            return e2;
        }
    }

    @Override // com.ss.ugc.live.barrage.barrage.AbsBarrage
    /* renamed from: l, reason: from getter */
    public Bitmap getQ() {
        return this.q;
    }

    @Override // com.ss.ugc.live.barrage.barrage.AbsBarrage
    public void I_() {
        a(r());
    }

    public void a(Paint paint) {
        l.d(paint, "paint");
        Rect rect = this.p;
        String str = this.k;
        paint.getTextBounds(str, 0, str.length(), rect);
        this.j = this.p.bottom;
        this.f1244g = this.p.width();
        this.h = this.p.height();
        float f2 = 2;
        a(Math.max(this.f1244g, this.o), this.h + (this.f1232d.paddingVertical * f2));
        if (this.c.width() == this.o + (this.f1232d.paddingHorizontal * 2)) {
            this.i = (this.c.width() - this.f1244g) / f2;
        }
        a(true);
    }

    @Override // com.ss.ugc.live.barrage.barrage.AbsBarrage
    public void a(Canvas canvas) {
        l.d(canvas, "canvas");
        String str = this.k;
        float f2 = this.c.left;
        float f3 = this.i;
        if (f3 <= 0) {
            f3 = this.f1232d.paddingHorizontal;
        }
        canvas.drawText(str, f2 + f3, (this.c.bottom - this.j) + this.f1232d.paddingVertical, r());
    }
}
