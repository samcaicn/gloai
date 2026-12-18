package com.bytedance.android.livesdk.chatroom.barrage.viewholder;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Xfermode;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.view.View;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.OnCompositionLoadedListener;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.chatroom.barrage.view.StrokeColorTextView;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.setting.PrivilegeDanmakuSettingConfig;
import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import com.ss.ugc.live.barrage.barrage.MultilineBarrage;
import com.ss.ugc.live.barrage.controller.ScrollBarrageController;
import com.ss.ugc.live.barrage.view.BarrageLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.k;

/* compiled from: SupremeBarrageViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0002\u0010\u0013J\b\u00103\u001a\u00020\nH\u0016J\u0010\u00104\u001a\u0002052\u0006\u00106\u001a\u000207H\u0016J\u0018\u00108\u001a\u0002052\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0003J\b\u00109\u001a\u000205H\u0016J\b\u0010:\u001a\u000205H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0019\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/barrage/viewholder/SupremeBarrage;", "Lcom/ss/ugc/live/barrage/barrage/MultilineBarrage;", "content", "", "userName", "scrollBarrageController", "Lcom/ss/ugc/live/barrage/controller/ScrollBarrageController;", "mView", "Lcom/ss/ugc/live/barrage/view/BarrageLayout;", "isPortrait", "", "itemView", "Landroid/view/View;", "mContext", "Landroid/content/Context;", "speed", "Lcom/ss/ugc/live/barrage/controller/ScrollBarrageController$SpeedStrategy;", "danmakuSettingConfig", "Lcom/bytedance/android/livesdk/setting/PrivilegeDanmakuSettingConfig;", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/ugc/live/barrage/controller/ScrollBarrageController;Lcom/ss/ugc/live/barrage/view/BarrageLayout;ZLandroid/view/View;Landroid/content/Context;Lcom/ss/ugc/live/barrage/controller/ScrollBarrageController$SpeedStrategy;Lcom/bytedance/android/livesdk/setting/PrivilegeDanmakuSettingConfig;)V", "count", "", "drawRect", "mBarragePaint", "Landroid/graphics/Paint;", "mBitmapPaint", "getMBitmapPaint", "()Landroid/graphics/Paint;", "mBitmapPaint$delegate", "Lkotlin/Lazy;", "mCoverGradient", "Landroid/graphics/LinearGradient;", "mCoverMatrix", "Landroid/graphics/Matrix;", "mCurAlpha", "", "mGap", "mGradientColors", "", "mGradientPosition", "", "mLottieDrawable", "Lcom/airbnb/lottie/LottieDrawable;", "mMaskPaint", "mMaskRect", "Landroid/graphics/RectF;", "mTestPaint", "mTextGradientColors", "mTextGradientPosition", "mainBarrageBitmap", "Landroid/graphics/Bitmap;", "blockLine", "draw", "", "canvas", "Landroid/graphics/Canvas;", "generateBitmap", "onHide", "onPrepare", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.barrage.d.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class SupremeBarrage extends d {
    private final View A;
    private final Context B;
    private final d.h C;
    private final PrivilegeDanmakuSettingConfig D;
    private final LottieDrawable a;
    private Paint f;
    private Paint g;
    private final int[] h;
    private final float[] i;
    private int[] j;
    private final float[] k;
    private float l;
    private RectF m;
    private int n;
    private int o;
    private LinearGradient p;
    private Matrix q;
    private Paint r;
    private boolean s;
    private final g t;
    private Bitmap u;
    private final String v;
    private final String w;
    private final com.ss.ugc.live.barrage.controller.ScrollBarrageController x;
    private final BarrageLayout y;
    private final boolean z;

    private final Paint u() {
        return (Paint) ZeusTransformUtils.preCheckCast(this.t.a(), Paint.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SupremeBarrageViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "bitmap", "Landroid/graphics/Bitmap;", "<anonymous parameter 1>", "", "<anonymous parameter 2>", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.barrage.d.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends m implements Function3<Bitmap, Integer, Integer, ab> {
        a() {
            super(3);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((Bitmap) ZeusTransformUtils.preCheckCast(obj, Bitmap.class, "com.byted.broadcast.lite"), ((Number) ZeusTransformUtils.preCheckCast(obj2, Number.class, "com.byted.broadcast.lite")).intValue(), ((Number) ZeusTransformUtils.preCheckCast(obj3, Number.class, "com.byted.broadcast.lite")).intValue());
            return ab.a;
        }

        public final void a(Bitmap bitmap, int i, int i2) {
            l.d(bitmap, "bitmap");
            SupremeBarrage.this.u = bitmap;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupremeBarrage(String str, String str2, com.ss.ugc.live.barrage.controller.ScrollBarrageController dVar, BarrageLayout barrageLayout, boolean z, View view, Context context, d.h hVar, PrivilegeDanmakuSettingConfig privilegeDanmakuSettingConfig) {
        super(view, z ? privilegeDanmakuSettingConfig.getH() : privilegeDanmakuSettingConfig.getG(), barrageLayout.getWidth(), privilegeDanmakuSettingConfig.getE(), (a.b) null, 16, (kotlin.jvm.internal.g) null);
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        d.h hVar2 = (d.h) ZeusTransformUtils.wrapperContextForParams(hVar, d.h.class, "com.byted.broadcast.lite");
        l.d(str, "content");
        l.d(str2, "userName");
        l.d(dVar, "scrollBarrageController");
        l.d(barrageLayout, "mView");
        l.d(view, "itemView");
        l.d(context2, "mContext");
        l.d(hVar2, "speed");
        l.d(privilegeDanmakuSettingConfig, "danmakuSettingConfig");
        this.v = str;
        this.w = str2;
        this.x = dVar;
        this.y = barrageLayout;
        this.z = z;
        this.A = view;
        this.B = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.C = hVar2;
        this.D = privilegeDanmakuSettingConfig;
        this.a = new LottieDrawable();
        this.f = new Paint(1);
        Paint paint = new Paint(1);
        paint.setStrokeWidth(2.0f);
        paint.setColor(-65536);
        paint.setStyle(Paint.Style.STROKE);
        this.g = paint;
        int[] iArr = {0, -1, -1, 0};
        this.h = iArr;
        float[] fArr = {0.0f, 0.1f, 0.9f, 1.0f};
        this.i = fArr;
        this.j = privilegeDanmakuSettingConfig.getA().getF();
        this.k = new float[]{0.0f, 0.5f, 1.0f};
        this.m = new RectF();
        this.n = privilegeDanmakuSettingConfig.getA().getS();
        this.p = new LinearGradient(0.0f, 1.0f, 1.0f, 1.0f, iArr, fArr, Shader.TileMode.CLAMP);
        this.q = new Matrix();
        Paint paint2 = new Paint();
        paint2.setColor(-65536);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(an.a(1.0f));
        this.r = paint2;
        this.t = h.a(k.c, (Function0) ZeusTransformUtils.preCheckCast(new b(), Function0.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: SupremeBarrageViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/graphics/Paint;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.barrage.d.g$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0<Paint> {
        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Paint invoke() {
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.FILL);
            paint.setDither(true);
            paint.setAntiAlias(true);
            paint.setAlpha((int) ((SupremeBarrage.this.D.getD() / 100.0f) * NormalGiftView.ALPHA_255));
            return paint;
        }
    }

    /* compiled from: SupremeBarrageViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "composition", "Lcom/airbnb/lottie/LottieComposition;", "onCompositionLoaded"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.barrage.d.g$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements OnCompositionLoadedListener {
        c() {
        }

        public final void onCompositionLoaded(LottieComposition lottieComposition) {
            SupremeBarrage.this.a.setComposition(lottieComposition);
            SupremeBarrage.this.a.setImagesAssetsFolder("supreme/images");
            SupremeBarrage.this.a.playAnimation();
            SupremeBarrage.this.a.loop(true);
            SupremeBarrage.this.a.setCallback((Drawable.Callback) ZeusTransformUtils.preCheckCast(SupremeBarrage.this.y, Drawable.Callback.class, "com.byted.broadcast.lite"));
        }
    }

    public void I_() {
        LottieComposition.Factory.fromAssetFileName(this.B, "supreme/data.json", (OnCompositionLoadedListener) ZeusTransformUtils.preCheckCast(new c(), OnCompositionLoadedListener.class, "com.byted.broadcast.lite"));
        this.f.setXfermode((Xfermode) ZeusTransformUtils.preCheckCast(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT), Xfermode.class, "com.byted.broadcast.lite"));
        this.o = (int) ((this.D.getD() / 100.0f) * NormalGiftView.ALPHA_255);
        e().setAlpha(this.o);
        a(this.v, this.w);
        super.I_();
    }

    private final void a(String str, String str2) {
        StrokeColorTextView strokeColorTextView = new StrokeColorTextView(this.B, null, 0, 6, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
            spannableStringBuilder.append((CharSequence) ZeusTransformUtils.preCheckCast("  " + str2 + (char) 65306, CharSequence.class, "com.byted.broadcast.lite"));
            spannableStringBuilder.setSpan(new StyleSpan(1), 0, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) ZeusTransformUtils.preCheckCast(((com.bytedance.android.live.emoji.api.a) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.emoji.api.a_.class), com.bytedance.android.live.emoji.api.a_.class, "com.byted.broadcast.lite")).parseEmojiWithFontSize((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), this.D.getA().getC(), false), CharSequence.class, "com.byted.broadcast.lite"));
        spannableStringBuilder.append((CharSequence) ZeusTransformUtils.preCheckCast("  ", CharSequence.class, "com.byted.broadcast.lite"));
        strokeColorTextView.setText((CharSequence) ZeusTransformUtils.preCheckCast(spannableStringBuilder, CharSequence.class, "com.byted.broadcast.lite"));
        strokeColorTextView.setTextSize(0, this.D.getA().getC());
        strokeColorTextView.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_barrage_supreme_background, "drawable", "ttlive_barrage_supreme_background")));
        strokeColorTextView.a(this.j, this.k);
        if (!this.z) {
            strokeColorTextView.a(an.a(0.5f), this.D.getA().getH());
        } else {
            strokeColorTextView.a(an.a(0.5f), this.D.getA().getG());
        }
        a((View) ZeusTransformUtils.preCheckCast(strokeColorTextView, View.class, "com.byted.broadcast.lite"), this.d.d, this.d.e, (Function3) ZeusTransformUtils.preCheckCast(new a(), Function3.class, "com.byted.broadcast.lite"));
    }

    public void a(Canvas canvas) {
        l.d(canvas, "canvas");
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getWidth(), null, 31);
        if (this.c.left <= this.y.getWidth()) {
            this.c.offset(this.l, 0.0f);
            this.l -= this.x.l();
        }
        this.x.l();
        super.a(canvas);
        if (this.s) {
            canvas.drawRect(this.c, this.r);
        }
        this.c.offset(-this.l, 0.0f);
        Bitmap bitmap = this.u;
        if (bitmap != null) {
            float f = this.c.left;
            float height = (this.c.top + (this.c.height() * 0.5f)) - (bitmap.getHeight() * 0.5f);
            float width = bitmap.getWidth() + f;
            float height2 = bitmap.getHeight() + height;
            this.f.setShader((Shader) ZeusTransformUtils.preCheckCast(this.p, Shader.class, "com.byted.broadcast.lite"));
            this.q.reset();
            this.q.setTranslate(f - this.n, height);
            this.q.postScale((width - f) + (r9 * 2), height2 - height, f - this.n, height);
            this.p.setLocalMatrix(this.q);
            this.m.left = f - this.n;
            this.m.right = width + this.n;
            this.m.top = height;
            this.m.bottom = height2;
            canvas.drawRoundRect(this.m, bitmap.getHeight(), bitmap.getHeight(), this.f);
            canvas.drawBitmap(bitmap, f, height, u());
            canvas.save();
            canvas.translate(f, this.c.top + (this.c.height() * 0.25f));
            canvas.scale(0.5f, 0.5f);
            this.a.setAlpha(this.o);
            this.a.draw(canvas);
            canvas.restore();
            canvas.restoreToCount(saveLayer);
        }
    }

    public boolean c() {
        return (this.c.right + q()) / this.C.getSpeed((com.ss.ugc.live.barrage.barrage.AbsBarrage) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.barrage.barrage.AbsBarrage.class, "com.byted.broadcast.lite")) > ((float) this.y.getWidth());
    }

    public void d() {
        Bitmap bitmap = this.u;
        if (bitmap != null) {
            this.d.d.a(bitmap);
        }
    }
}
