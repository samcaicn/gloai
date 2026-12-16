package com.ss.ugc.live.barrage.util;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ugc.live.barrage.cache.BitmapProvider;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.x;
import kotlin.p;
import kotlin.reflect.KProperty;

/* compiled from: Utils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0014\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0000\u001at\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122Q\b\u0004\u0010\u0013\u001aK\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\t0\u0014j\u0002`\u001cH\u0080\b\u001at\u0010\u001d\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122Q\b\u0004\u0010\u0013\u001aK\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\t0\u0014j\u0002`\u001cH\u0080\b\u001at\u0010\u001e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00032Q\b\u0004\u0010\u0013\u001aK\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\t0\u0014j\u0002`\u001cH\u0082\b\u001a4\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u00192!\u0010!\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020$0\"H\u0080\b\u001a*\u0010%\u001a\u0002H&\"\u0004\b\u0000\u0010&2\u0006\u0010'\u001a\u00020(2\f\u0010!\u001a\b\u0012\u0004\u0012\u0002H&0)H\u0080\b¢\u0006\u0002\u0010*\u001a\f\u0010+\u001a\u00020\t*\u00020\u000eH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001b\u0010\u0002\u001a\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0004\u0010\u0005*\u0094\u0001\u0010,\"G\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\t0\u00142G\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\t0\u0014¨\u0006-"}, d2 = {"convertBitmapLock", "Ljava/util/concurrent/locks/ReentrantLock;", "mainThreadHandler", "Landroid/os/Handler;", "getMainThreadHandler", "()Landroid/os/Handler;", "mainThreadHandler$delegate", "Lkotlin/Lazy;", "checkMainThread", "", "message", "", "convertViewToBitmap", "view", "Landroid/view/View;", "bitmapProvider", "Lcom/ss/ugc/live/barrage/cache/BitmapProvider;", "executor", "Ljava/util/concurrent/Executor;", "listener", "Lkotlin/Function3;", "Landroid/graphics/Bitmap;", "Lkotlin/ParameterName;", "name", "bitmap", "", "width", "height", "Lcom/ss/ugc/live/barrage/util/BitmapListener;", "convertViewToBitmapLocked", "internalConvertViewToBitmap", "loopWithIndex", "count", TextureRenderKeys.KEY_IS_ACTION, "Lkotlin/Function1;", "index", "", "runLocking", "T", "lock", "Ljava/util/concurrent/locks/Lock;", "Lkotlin/Function0;", "(Ljava/util/concurrent/locks/Lock;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "rForceLayout", "BitmapListener", "barrage_release"}, k = 2, mv = {1, 1, 15})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class b {
    static final /* synthetic */ KProperty[] a = {(KProperty) ZeusTransformUtils.preCheckCast(x.a(new t(x.a(b.class, "barrage_release"), "mainThreadHandler", "getMainThreadHandler()Landroid/os/Handler;")), KProperty.class, "com.byted.broadcast.lite")};
    private static final Lazy b = h.a((Function0) ZeusTransformUtils.preCheckCast(c.a, Function0.class, "com.byted.broadcast.lite"));
    private static final ReentrantLock c = new ReentrantLock();

    public static final /* synthetic */ Handler a() {
        return b();
    }

    private static final Handler b() {
        Lazy lazy = b;
        KProperty kProperty = a[0];
        return (Handler) ZeusTransformUtils.preCheckCast(lazy.a(), Handler.class, "com.byted.broadcast.lite");
    }

    /* compiled from: Utils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/os/Handler;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class c extends Lambda implements Function0<Handler> {
        public static final c a = new c();

        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a */
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    /* compiled from: Utils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 15})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ BitmapProvider b;
        final /* synthetic */ Function3 c;

        public a(View view, BitmapProvider bitmapProvider, Function3 function3) {
            BitmapProvider bitmapProvider2 = (BitmapProvider) ZeusTransformUtils.wrapperContextForParams(bitmapProvider, BitmapProvider.class, "com.byted.broadcast.lite");
            Function3 function32 = (Function3) ZeusTransformUtils.wrapperContextForParams(function3, Function3.class, "com.byted.broadcast.lite");
            this.a = view;
            this.b = bitmapProvider2;
            this.c = function32;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object f2;
            View view = this.a;
            BitmapProvider bitmapProvider = this.b;
            Handler a = b.a();
            synchronized (view) {
                b.b(view);
                view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                view.layout(0, 0, measuredWidth, measuredHeight);
                try {
                    Result.a aVar = Result.a;
                    Bitmap a2 = bitmapProvider.a(measuredWidth, measuredHeight, view.isOpaque() ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888);
                    view.draw(new Canvas(a2));
                    f2 = Result.f(a2);
                } catch (Throwable th) {
                    Result.a aVar2 = Result.a;
                    f2 = Result.f(p.a(th));
                }
                if (Result.b(f2)) {
                    f2 = null;
                }
                Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(f2, Bitmap.class, "com.byted.broadcast.lite");
                if (bitmap != null) {
                    Boolean.valueOf(a.post((Runnable) ZeusTransformUtils.preCheckCast(new RunnableC0054b(bitmap, measuredWidth, measuredHeight, view, bitmapProvider, a, this.c), Runnable.class, "com.byted.broadcast.lite")));
                }
            }
        }
    }

    /* compiled from: Utils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0004"}, d2 = {"<anonymous>", "", "run", "com/ss/ugc/live/barrage/util/UtilsKt$internalConvertViewToBitmap$1$2$1", "com/ss/ugc/live/barrage/util/UtilsKt$convertViewToBitmap$1$$special$$inlined$let$lambda$1"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.d.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class RunnableC0054b implements Runnable {
        final /* synthetic */ Bitmap a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;

        /* renamed from: d */
        final /* synthetic */ View f1265d;

        /* renamed from: e */
        final /* synthetic */ BitmapProvider f1266e;

        /* renamed from: f */
        final /* synthetic */ Handler f1267f;

        /* renamed from: g */
        final /* synthetic */ Function3 f1268g;

        public RunnableC0054b(Bitmap bitmap, int i, int i2, View view, BitmapProvider bitmapProvider, Handler handler, Function3 function3) {
            BitmapProvider bitmapProvider2 = (BitmapProvider) ZeusTransformUtils.wrapperContextForParams(bitmapProvider, BitmapProvider.class, "com.byted.broadcast.lite");
            Function3 function32 = (Function3) ZeusTransformUtils.wrapperContextForParams(function3, Function3.class, "com.byted.broadcast.lite");
            this.a = bitmap;
            this.b = i;
            this.c = i2;
            this.f1265d = view;
            this.f1266e = bitmapProvider2;
            this.f1267f = handler;
            this.f1268g = function32;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f1268g.invoke(this.a, Integer.valueOf(this.b), Integer.valueOf(this.c));
        }
    }

    public static final void b(View view) {
        view.forceLayout();
        if (ZeusTransformUtils.instanceOf(view, ViewGroup.class)) {
            int childCount = ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite")).getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite")).getChildAt(i);
                l.b(childAt, "getChildAt(i)");
                b(childAt);
            }
        }
    }

    public static /* synthetic */ void a(String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = (String) ZeusTransformUtils.preCheckCast(null, String.class, "com.byted.broadcast.lite");
        }
        a(str);
    }

    public static final void a(String str) {
        Thread currentThread = Thread.currentThread();
        Looper mainLooper = Looper.getMainLooper();
        l.b(mainLooper, "Looper.getMainLooper()");
        if (l.a(currentThread, mainLooper.getThread())) {
            return;
        }
        if (str == null) {
            str = "Main thread ONLY!";
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(str.toString()), Throwable.class, "com.byted.broadcast.lite"));
    }
}
