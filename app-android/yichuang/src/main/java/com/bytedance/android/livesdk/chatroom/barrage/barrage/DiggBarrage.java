package com.bytedance.android.livesdk.chatroom.barrage.barrage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.util.KotlinExtsKt;
import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import com.ss.ugc.live.barrage.barrage.ImageBarrage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: DiggBarrage.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 $2\u00020\u0001:\u0001$B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0010\"\u0004\b\u001f\u0010\u0012¨\u0006%"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/barrage/barrage/DiggBarrage;", "Lcom/ss/ugc/live/barrage/barrage/ImageBarrage;", "bitmap", "Landroid/graphics/Bitmap;", "random", "", "(Landroid/graphics/Bitmap;D)V", "alpha", "", "getAlpha", "()I", "setAlpha", "(I)V", "degrees", "", "getDegrees", "()F", "setDegrees", "(F)V", "matrix", "Landroid/graphics/Matrix;", "getMatrix", "()Landroid/graphics/Matrix;", "matrix$delegate", "Lkotlin/Lazy;", "getRandom", "()D", "setRandom", "(D)V", "scaled", "getScaled", "setScaled", "draw", "", "canvas", "Landroid/graphics/Canvas;", "Companion", "livebarrage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.barrage.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DiggBarrage extends c {
    public static final a a = new a(null);
    private final g f;
    private int g;
    private float h;
    private float i;
    private double j;

    private final Matrix p() {
        return (Matrix) ZeusTransformUtils.preCheckCast(this.f.a(), Matrix.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiggBarrage(Bitmap bitmap, double d) {
        super(bitmap, (a.b) null, 2, (kotlin.jvm.internal.g) null);
        l.d(bitmap, "bitmap");
        this.j = d;
        this.f = KotlinExtsKt.mainThreadLazy((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, "com.byted.broadcast.lite"));
        this.g = (int) 153.0d;
        this.h = 1.0f;
        RectF rectF = this.c;
        rectF.right = rectF.left;
        rectF.bottom = rectF.top;
    }

    /* renamed from: c, reason: from getter */
    public final double getJ() {
        return this.j;
    }

    /* compiled from: DiggBarrage.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/barrage/barrage/DiggBarrage$Companion;", "", "()V", "FLOAT_05", "", "livebarrage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.barrage.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: DiggBarrage.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/graphics/Matrix;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.barrage.a.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0<Matrix> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Matrix invoke() {
            return new Matrix();
        }
    }

    /* renamed from: a, reason: from getter */
    public final int getG() {
        return this.g;
    }

    public final void a(int i) {
        this.g = i;
    }

    public final void a(float f) {
        this.h = f;
    }

    /* renamed from: b, reason: from getter */
    public final float getH() {
        return this.h;
    }

    public final void b(float f) {
        this.i = f;
    }

    public void a(Canvas canvas) {
        l.d(canvas, "canvas");
        if (k() != a.d.d || l().isRecycled()) {
            return;
        }
        e().setAlpha(this.g);
        float width = this.c.width();
        float height = this.c.height();
        float f = 2;
        float f2 = width / f;
        float f3 = height / f;
        p().setRotate(this.i, f2, f3);
        Matrix p = p();
        float f4 = this.h;
        p.postScale(f4, f4);
        float f5 = 1;
        p().postTranslate((this.c.left + ((width * 0.5f) * (f5 - this.h))) - f2, (this.c.top + ((height * 0.5f) * (f5 - this.h))) - f3);
        canvas.drawBitmap(l(), p(), e());
    }
}
