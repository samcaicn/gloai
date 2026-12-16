package com.ss.ugc.live.barrage.barrage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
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

/* compiled from: StrokeTextBarrage.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0002\u0010\u0010J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020!H\u0016R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u000f\u001a\u00020\u0007X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\r\u001a\u00020\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u000e\u001a\u00020\u0007X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u001b\u0010\u001a\u001a\u00020\u001b8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001d¨\u0006%"}, d2 = {"Lcom/ss/ugc/live/barrage/barrage/StrokeTextBarrage;", "Lcom/ss/ugc/live/barrage/barrage/TextBarrage;", "text", "", "textSize", "", "textColor", "", "typeface", "Landroid/graphics/Typeface;", "minWidth", "config", "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage$Config;", "stroke", "strokeColor", "shadowColor", "(Ljava/lang/String;FILandroid/graphics/Typeface;FLcom/ss/ugc/live/barrage/barrage/AbsBarrage$Config;FII)V", "bitmap", "Landroid/graphics/Bitmap;", "getBitmap", "()Landroid/graphics/Bitmap;", "getShadowColor", "()I", "getStroke", "()F", "getStrokeColor", "strokedTextPaint", "Landroid/graphics/Paint;", "getStrokedTextPaint", "()Landroid/graphics/Paint;", "strokedTextPaint$delegate", "Lkotlin/Lazy;", "draw", "", "canvas", "Landroid/graphics/Canvas;", "onPrepare", "barrage_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.ss.ugc.live.barrage.a.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class StrokeTextBarrage extends TextBarrage {
    static final /* synthetic */ KProperty[] a = {(KProperty) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(StrokeTextBarrage.class), "strokedTextPaint", "getStrokedTextPaint()Landroid/graphics/Paint;")), KProperty.class, "com.byted.broadcast.lite")};
    private final Lazy p;
    private final Bitmap q;
    private final float r;
    private final int s;
    private final int t;

    public final Paint a() {
        Lazy lazy = this.p;
        KProperty kProperty = a[0];
        return (Paint) ZeusTransformUtils.preCheckCast(lazy.a(), Paint.class, "com.byted.broadcast.lite");
    }

    /* renamed from: c, reason: from getter */
    public final float getR() {
        return this.r;
    }

    /* renamed from: p, reason: from getter */
    public final int getS() {
        return this.s;
    }

    /* renamed from: q, reason: from getter */
    public final int getT() {
        return this.t;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StrokeTextBarrage(String text, float f2, int i, Typeface typeface, float f3, AbsBarrage.Config config, float f4, int i2, int i3) {
        super(text, f2, i, typeface, f3, config);
        l.d(text, "text");
        l.d(config, "config");
        this.r = f4;
        this.s = i2;
        this.t = i3;
        this.p = h.a(LazyThreadSafetyMode.NONE, (Function0) ZeusTransformUtils.preCheckCast(new a(f2, typeface, config), Function0.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: StrokeTextBarrage.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/graphics/Paint;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.a.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class a extends Lambda implements Function0<Paint> {
        final /* synthetic */ float b;
        final /* synthetic */ Typeface c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ AbsBarrage.Config f1242d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(float f2, Typeface typeface, AbsBarrage.Config config) {
            super(0);
            this.b = f2;
            this.c = typeface;
            this.f1242d = config;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Paint invoke() {
            Paint paint = new Paint();
            paint.setTextSize(this.b);
            paint.setTypeface(this.c);
            paint.setTextAlign(Paint.Align.LEFT);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(StrokeTextBarrage.this.getR());
            float f2 = 255;
            paint.setColor(Color.argb((int) (this.f1242d.alpha * (Color.alpha(StrokeTextBarrage.this.getS()) / f2)), Color.red(StrokeTextBarrage.this.getS()), Color.green(StrokeTextBarrage.this.getS()), Color.blue(StrokeTextBarrage.this.getS())));
            paint.setShadowLayer(StrokeTextBarrage.this.getR(), StrokeTextBarrage.this.getR(), StrokeTextBarrage.this.getR(), Color.argb((int) (this.f1242d.alpha * (Color.alpha(StrokeTextBarrage.this.getT()) / f2)), Color.red(StrokeTextBarrage.this.getT()), Color.green(StrokeTextBarrage.this.getT()), Color.blue(StrokeTextBarrage.this.getT())));
            return paint;
        }
    }

    @Override // com.ss.ugc.live.barrage.barrage.TextBarrage, com.ss.ugc.live.barrage.barrage.AbsBarrage
    /* renamed from: l, reason: from getter */
    public Bitmap getQ() {
        return this.q;
    }

    @Override // com.ss.ugc.live.barrage.barrage.TextBarrage, com.ss.ugc.live.barrage.barrage.AbsBarrage
    public void I_() {
        a(a());
    }

    @Override // com.ss.ugc.live.barrage.barrage.TextBarrage, com.ss.ugc.live.barrage.barrage.AbsBarrage
    public void a(Canvas canvas) {
        l.d(canvas, "canvas");
        float f2 = 0;
        if (this.r > f2) {
            canvas.drawText(this.k, this.c.left + (this.i > f2 ? this.i : this.f1232d.paddingHorizontal), (this.c.bottom - this.j) + this.f1232d.paddingVertical, a());
        }
        super.a(canvas);
    }
}
