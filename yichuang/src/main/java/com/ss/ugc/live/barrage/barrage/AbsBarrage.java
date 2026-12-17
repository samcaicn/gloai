package com.ss.ugc.live.barrage.barrage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ugc.live.barrage.cache.BitmapProvider;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;
import kotlin.reflect.KProperty;
import org.chromium.wschannel.WsClientConstants;

/* compiled from: AbsBarrage.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b&\u0018\u0000 O2\u00020\u0001:\u0004OPQRB\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0017J\u0018\u0010>\u001a\u00020;2\u0006\u0010?\u001a\u0002032\u0006\u00102\u001a\u000203H\u0002J\b\u0010@\u001a\u00020;H\u0017J\b\u0010A\u001a\u00020;H\u0017J\b\u0010B\u001a\u00020;H\u0017J\b\u0010C\u001a\u00020;H\u0017J\u0018\u0010D\u001a\u00020\u00132\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020HH\u0017J\u0006\u0010I\u001a\u00020;J\u000e\u0010J\u001a\u00020;2\u0006\u0010K\u001a\u00020\u0010J\u001c\u0010L\u001a\u00020;2\b\b\u0002\u0010M\u001a\u00020\u00102\b\b\u0002\u0010N\u001a\u00020\u0010H\u0015R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001b\u0010&\u001a\u00020'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b(\u0010)R$\u0010-\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u0013@TX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017R\u0010\u00100\u001a\u0002018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R$\u00102\u001a\u0002032\u0006\u00102\u001a\u000203@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u000e\u00108\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006S"}, d2 = {"Lcom/ss/ugc/live/barrage/barrage/AbsBarrage;", "", "config", "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage$Config;", "(Lcom/ss/ugc/live/barrage/barrage/AbsBarrage$Config;)V", "bitmap", "Landroid/graphics/Bitmap;", "getBitmap", "()Landroid/graphics/Bitmap;", "currentDisplayLine", "", "getCurrentDisplayLine$barrage_release", "()I", "setCurrentDisplayLine$barrage_release", "(I)V", "downX", "", "downY", "hasTriggeredLongClick", "", "isGiftBarrage", "()Z", "setGiftBarrage", "(Z)V", "isHighPriority", "setHighPriority", "longClickDuration", "", "getLongClickDuration", "()J", "setLongClickDuration", "(J)V", "onClickListener", "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage$OnClickListener;", "getOnClickListener", "()Lcom/ss/ugc/live/barrage/barrage/AbsBarrage$OnClickListener;", "setOnClickListener", "(Lcom/ss/ugc/live/barrage/barrage/AbsBarrage$OnClickListener;)V", "paint", "Landroid/graphics/Paint;", "getPaint", "()Landroid/graphics/Paint;", "paint$delegate", "Lkotlin/Lazy;", "<set-?>", "readyToDraw", "getReadyToDraw", "setReadyToDraw", "rectF", "Landroid/graphics/RectF;", WsClientConstants.KEY_CONNECTION_STATE, "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage$State;", "getState", "()Lcom/ss/ugc/live/barrage/barrage/AbsBarrage$State;", "setState", "(Lcom/ss/ugc/live/barrage/barrage/AbsBarrage$State;)V", "triggerLongClickAction", "Ljava/lang/Runnable;", "draw", "", "canvas", "Landroid/graphics/Canvas;", "moveToState", "prev", "onAdd", "onHide", "onPrepare", "onShow", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "attachedView", "Landroid/view/View;", "resetAlpha", "setDanmuAlpha", TextureRenderKeys.KEY_IS_ALPHA, "setSize", "width", "height", "Companion", "Config", "OnClickListener", "State", "barrage_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.ss.ugc.live.barrage.barrage.AbsBarrage, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class AbsBarrage {
    static final /* synthetic */ KProperty[] b = {(KProperty) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(AbsBarrage.class), "paint", "getPaint()Landroid/graphics/Paint;")), KProperty.class, "com.byted.broadcast.lite")};

    /* renamed from: e, reason: collision with root package name */
    public static final a f1231e = new a(null);
    private static float q = 1.0f;
    private final Lazy a;
    public final RectF c;

    /* renamed from: d, reason: collision with root package name */
    public final Config f1232d;

    /* renamed from: f, reason: collision with root package name */
    private boolean f1233f;

    /* renamed from: g, reason: collision with root package name */
    private int f1234g;
    private c h;
    private boolean i;
    private boolean j;
    private volatile d k;
    private float l;
    private float m;
    private long n;
    private boolean o;
    private final Runnable p;

    /* compiled from: AbsBarrage.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&J \u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&¨\u0006\n"}, d2 = {"Lcom/ss/ugc/live/barrage/barrage/AbsBarrage$OnClickListener;", "", "onClick", "", "barrage", "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage;", "clickX", "", "clickY", "onLongClick", "barrage_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.a.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface c {
        void a(AbsBarrage absBarrage, float f2, float f3);

        void b(AbsBarrage absBarrage, float f2, float f3);
    }

    /* compiled from: AbsBarrage.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/ss/ugc/live/barrage/barrage/AbsBarrage$State;", "", "(Ljava/lang/String;I)V", "CREATED", "ADDED", "PREPARING", "VISIBLE", "HIDDEN", "barrage_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.a.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum d {
        CREATED,
        ADDED,
        PREPARING,
        VISIBLE,
        HIDDEN;

        public static d valueOf(String str) {
            return (d) ZeusTransformUtils.preCheckCast(Enum.valueOf(d.class, str), d.class, "com.byted.broadcast.lite");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbsBarrage() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public void d() {
    }

    public final Paint e() {
        Lazy lazy = this.a;
        KProperty kProperty = b[0];
        return (Paint) ZeusTransformUtils.preCheckCast(lazy.a(), Paint.class, "com.byted.broadcast.lite");
    }

    public abstract Bitmap l();

    public void m() {
    }

    public void n() {
    }

    public AbsBarrage(Config config) {
        l.d(config, "config");
        this.f1232d = config;
        this.a = h.a(LazyThreadSafetyMode.NONE, (Function0) ZeusTransformUtils.preCheckCast(new e(), Function0.class, "com.byted.broadcast.lite"));
        this.f1234g = -1;
        this.c = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.k = d.CREATED;
        this.n = 500L;
        this.p = (Runnable) ZeusTransformUtils.preCheckCast(new f(), Runnable.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ AbsBarrage(Config config, int i, g gVar) {
        this((i & 1) != 0 ? new Config(0, 0, 0, null, null, 31, null) : config);
    }

    /* compiled from: AbsBarrage.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u000f\u001a\u00020\tHÆ\u0003J;\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/ss/ugc/live/barrage/barrage/AbsBarrage$Config;", "", TextureRenderKeys.KEY_IS_ALPHA, "", "paddingHorizontal", "paddingVertical", "bitmapProvider", "Lcom/ss/ugc/live/barrage/cache/BitmapProvider;", "workingExecutor", "Ljava/util/concurrent/Executor;", "(IIILcom/ss/ugc/live/barrage/cache/BitmapProvider;Ljava/util/concurrent/Executor;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "barrage_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.a.a$b, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final /* data */ class Config {

        /* renamed from: a, reason: from toString */
        public final int alpha;

        /* renamed from: b, reason: from toString */
        public final int paddingHorizontal;

        /* renamed from: c, reason: from toString */
        public final int paddingVertical;

        /* renamed from: d, reason: collision with root package name and from toString */
        public final BitmapProvider bitmapProvider;

        /* renamed from: e, reason: collision with root package name and from toString */
        public final Executor workingExecutor;

        public Config() {
            this(0, 0, 0, null, null, 31, null);
        }

        public boolean equals(Object other) {
            if (this != other) {
                if (ZeusTransformUtils.instanceOf(other, Config.class)) {
                    Config config = (Config) ZeusTransformUtils.preCheckCast(other, Config.class, "com.byted.broadcast.lite");
                    if (this.alpha == config.alpha) {
                        if (this.paddingHorizontal == config.paddingHorizontal) {
                            if (!(this.paddingVertical == config.paddingVertical) || !l.a(this.bitmapProvider, config.bitmapProvider) || !l.a(this.workingExecutor, config.workingExecutor)) {
                            }
                        }
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            int i = ((((this.alpha * 31) + this.paddingHorizontal) * 31) + this.paddingVertical) * 31;
            BitmapProvider bitmapProvider = this.bitmapProvider;
            int hashCode = (i + (bitmapProvider != null ? bitmapProvider.hashCode() : 0)) * 31;
            Executor executor = this.workingExecutor;
            return hashCode + (executor != null ? executor.hashCode() : 0);
        }

        public String toString() {
            return "Config(alpha=" + this.alpha + ", paddingHorizontal=" + this.paddingHorizontal + ", paddingVertical=" + this.paddingVertical + ", bitmapProvider=" + this.bitmapProvider + ", workingExecutor=" + this.workingExecutor + ")";
        }

        public Config(int i, int i2, int i3, BitmapProvider bitmapProvider, Executor executor) {
            BitmapProvider bitmapProvider2 = (BitmapProvider) ZeusTransformUtils.wrapperContextForParams(bitmapProvider, BitmapProvider.class, "com.byted.broadcast.lite");
            Executor workingExecutor = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, "com.byted.broadcast.lite");
            l.d(bitmapProvider2, "bitmapProvider");
            l.d(workingExecutor, "workingExecutor");
            this.alpha = i;
            this.paddingHorizontal = i2;
            this.paddingVertical = i3;
            this.bitmapProvider = bitmapProvider2;
            this.workingExecutor = workingExecutor;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* synthetic */ Config(int r8, int r9, int r10, com.ss.ugc.live.barrage.cache.BitmapProvider r11, java.util.concurrent.Executor r12, int r13, kotlin.jvm.internal.g r14) {
            /*
                r7 = this;
                java.lang.Class<com.ss.ugc.live.barrage.b.a> r14 = com.ss.ugc.live.barrage.cache.BitmapProvider.class
                java.lang.String r0 = "com.byted.broadcast.lite"
                java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r11, r14, r0)
                com.ss.ugc.live.barrage.b.a r11 = (com.ss.ugc.live.barrage.cache.BitmapProvider) r11
                java.lang.Class<java.util.concurrent.Executor> r14 = java.util.concurrent.Executor.class
                java.lang.Object r12 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r12, r14, r0)
                java.util.concurrent.Executor r12 = (java.util.concurrent.Executor) r12
                r14 = r13 & 1
                if (r14 == 0) goto L1b
                r8 = 255(0xff, float:3.57E-43)
                r2 = 255(0xff, float:3.57E-43)
                goto L1c
            L1b:
                r2 = r8
            L1c:
                r8 = r13 & 2
                r14 = 0
                if (r8 == 0) goto L23
                r3 = 0
                goto L24
            L23:
                r3 = r9
            L24:
                r8 = r13 & 4
                if (r8 == 0) goto L2a
                r4 = 0
                goto L2b
            L2a:
                r4 = r10
            L2b:
                r8 = r13 & 8
                if (r8 == 0) goto L3a
                com.ss.ugc.live.barrage.b.c r8 = com.ss.ugc.live.barrage.cache.SimpleBitmapProvider.a
                java.lang.Class<com.ss.ugc.live.barrage.b.a> r9 = com.ss.ugc.live.barrage.cache.BitmapProvider.class
                java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r8, r9, r0)
                r11 = r8
                com.ss.ugc.live.barrage.b.a r11 = (com.ss.ugc.live.barrage.cache.BitmapProvider) r11
            L3a:
                r5 = r11
                r8 = r13 & 16
                if (r8 == 0) goto L46
                java.util.concurrent.Executor r12 = android.os.AsyncTask.THREAD_POOL_EXECUTOR
                java.lang.String r8 = "AsyncTask.THREAD_POOL_EXECUTOR"
                kotlin.jvm.internal.l.b(r12, r8)
            L46:
                r6 = r12
                r1 = r7
                r1.<init>(r2, r3, r4, r5, r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.live.barrage.barrage.AbsBarrage.Config.<init>(int, int, int, com.ss.ugc.live.barrage.b.a, java.util.concurrent.Executor, int, kotlin.jvm.internal.g):void");
        }
    }

    /* compiled from: AbsBarrage.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/graphics/Paint;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.a.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class e extends Lambda implements Function0<Paint> {
        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Paint invoke() {
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.FILL);
            paint.setDither(true);
            paint.setAntiAlias(true);
            paint.setAlpha((int) (AbsBarrage.f1231e.a() * AbsBarrage.this.f1232d.alpha));
            return paint;
        }
    }

    public void a(boolean z) {
        this.f1233f = z;
    }

    /* renamed from: f, reason: from getter */
    public boolean getF1233f() {
        return this.f1233f;
    }

    public final void b(int i) {
        this.f1234g = i;
    }

    /* renamed from: g, reason: from getter */
    public final int getF1234g() {
        return this.f1234g;
    }

    public final void a(c cVar) {
        this.h = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
    }

    /* renamed from: h, reason: from getter */
    public final c getH() {
        return this.h;
    }

    public final void b(boolean z) {
        this.i = z;
    }

    /* renamed from: i, reason: from getter */
    public final boolean getI() {
        return this.i;
    }

    public final void c(boolean z) {
        this.j = z;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getJ() {
        return this.j;
    }

    /* compiled from: AbsBarrage.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/ss/ugc/live/barrage/barrage/AbsBarrage$Companion;", "", "()V", "danmuAlpha", "", "getDanmuAlpha", "()F", "setDanmuAlpha", "(F)V", "barrage_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final float a() {
            return AbsBarrage.q;
        }
    }

    /* renamed from: k, reason: from getter */
    public final d getK() {
        return this.k;
    }

    public final void a(d state) {
        l.d(state, "state");
        d dVar = this.k;
        this.k = state;
        a(dVar, state);
    }

    /* compiled from: AbsBarrage.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.a.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbsBarrage.this.o = true;
            c h = AbsBarrage.this.getH();
            if (h != null) {
                AbsBarrage absBarrage = AbsBarrage.this;
                h.a(absBarrage, absBarrage.l, AbsBarrage.this.m);
            }
        }
    }

    public void I_() {
        if (l() != null) {
            a(r0.getWidth() + (this.f1232d.paddingHorizontal * 2), r0.getHeight() + (this.f1232d.paddingVertical * 2));
        }
        a(true);
    }

    public void a(Canvas canvas) {
        l.d(canvas, "canvas");
        Bitmap l = l();
        if (l == null || this.k != d.VISIBLE || l.isRecycled()) {
            return;
        }
        canvas.drawBitmap(l, this.c.left + this.f1232d.paddingHorizontal, this.c.top + this.f1232d.paddingVertical, e());
    }

    public boolean a(MotionEvent event, View attachedView) {
        c cVar;
        l.d(event, "event");
        l.d(attachedView, "attachedView");
        int action = event.getAction();
        if (action == 0) {
            this.l = event.getX();
            this.m = event.getY();
            this.o = false;
            attachedView.postDelayed(this.p, this.n);
        } else if (action == 1) {
            if (!this.o && (cVar = this.h) != null) {
                cVar.b(this, this.l, this.m);
            }
            attachedView.removeCallbacks(this.p);
            this.o = false;
        } else if (action == 2) {
            float f2 = 10;
            if (Math.abs(event.getX() - this.l) > f2 || Math.abs(event.getY() - this.m) > f2) {
                attachedView.removeCallbacks(this.p);
            }
        } else {
            if (action != 3) {
                return false;
            }
            attachedView.removeCallbacks(this.p);
            this.o = false;
        }
        return true;
    }

    public void a(float f2, float f3) {
        RectF rectF = this.c;
        rectF.right = rectF.left + f2 + (this.f1232d.paddingHorizontal * 2);
        rectF.bottom = rectF.top + f3 + (this.f1232d.paddingVertical * 2);
    }

    private final void a(d dVar, d dVar2) {
        if (dVar == dVar2) {
            return;
        }
        if (!(dVar.compareTo((d) ZeusTransformUtils.preCheckCast(dVar2, Enum.class, "com.byted.broadcast.lite")) < 0)) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(("Wrong state! Prev: " + dVar + ", Target: " + dVar2).toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
        int i = b.a[dVar2.ordinal()];
        if (i == 1) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Shouldn't set state to CREATED."), Throwable.class, "com.byted.broadcast.lite"));
        }
        if (i == 2) {
            m();
            return;
        }
        if (i == 3) {
            I_();
        } else if (i == 4) {
            n();
        } else {
            if (i != 5) {
                return;
            }
            d();
        }
    }
}
