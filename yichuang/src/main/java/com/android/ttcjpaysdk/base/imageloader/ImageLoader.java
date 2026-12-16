package com.android.ttcjpaysdk.base.imageloader;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.widget.ImageView;
import com.android.ttcjpaysdk.base.CJPayPerformance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.x;
import kotlin.k;

/* compiled from: ImageLoader.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00182\u00020\u0001:\u0003\u0018\u0019\u001aB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u001a\u0010\r\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u001a\u0010\r\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0017R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/android/ttcjpaysdk/base/imageloader/ImageLoader;", "", "()V", "diskCache", "Lcom/android/ttcjpaysdk/base/imageloader/DiskCache;", "imageLoaderHandler", "Landroid/os/Handler;", "imageLoaderHandlerThread", "Landroid/os/HandlerThread;", "memoryCache", "Lcom/android/ttcjpaysdk/base/imageloader/MemoryCache;", "netCache", "Lcom/android/ttcjpaysdk/base/imageloader/NetCache;", "loadImage", "", "activity", "Landroid/app/Activity;", "url", "", "imageView", "Landroid/widget/ImageView;", "listener", "Lcom/android/ttcjpaysdk/base/imageloader/ImageLoader$OnImageLoaderListener;", "Lcom/android/ttcjpaysdk/base/imageloader/ImageLoader$OnImageLoaderStatusListener;", "Companion", "OnImageLoaderListener", "OnImageLoaderStatusListener", "base-image-loader_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ImageLoader {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final g instance$delegate = h.a(k.a, (Function0) ZeusTransformUtils.preCheckCast(ImageLoader$Companion$instance$2.INSTANCE, Function0.class, "com.byted.broadcast.lite"));
    private DiskCache diskCache;
    private Handler imageLoaderHandler;
    private HandlerThread imageLoaderHandlerThread;
    private MemoryCache memoryCache;
    private NetCache netCache;

    /* compiled from: ImageLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/android/ttcjpaysdk/base/imageloader/ImageLoader$OnImageLoaderListener;", "", "loadFinished", "", "bitmap", "Landroid/graphics/Bitmap;", "base-image-loader_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnImageLoaderListener {
        void loadFinished(Bitmap bitmap);
    }

    /* compiled from: ImageLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/android/ttcjpaysdk/base/imageloader/ImageLoader$OnImageLoaderStatusListener;", "", "loadError", "", "bitmap", "Landroid/graphics/Bitmap;", "loadSuccess", "base-image-loader_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnImageLoaderStatusListener {
        void loadError(Bitmap bitmap);

        void loadSuccess(Bitmap bitmap);
    }

    private ImageLoader() {
        this.imageLoaderHandlerThread = new HandlerThread("CJPay ImageLoader Thread");
        CJPayPerformance.getInstance().initByModule("com.android.ttcjpaysdk.base.imageloader");
        this.imageLoaderHandlerThread.start();
        this.imageLoaderHandler = new Handler(this.imageLoaderHandlerThread.getLooper());
        this.memoryCache = new MemoryCache();
        this.diskCache = new DiskCache();
        this.netCache = new NetCache();
        this.imageLoaderHandler.post((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.android.ttcjpaysdk.base.imageloader.ImageLoader.1
            @Override // java.lang.Runnable
            public final void run() {
                ImageLoader.this.diskCache.checkAndClearDisk();
            }
        }, Runnable.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ ImageLoader(kotlin.jvm.internal.g gVar) {
        this();
    }

    /* compiled from: ImageLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/android/ttcjpaysdk/base/imageloader/ImageLoader$Companion;", "", "()V", "instance", "Lcom/android/ttcjpaysdk/base/imageloader/ImageLoader;", "getInstance", "()Lcom/android/ttcjpaysdk/base/imageloader/ImageLoader;", "instance$delegate", "Lkotlin/Lazy;", "base-image-loader_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {
        static final /* synthetic */ kotlin.c.h[] $$delegatedProperties = {(kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(Companion.class), "instance", "getInstance()Lcom/android/ttcjpaysdk/base/imageloader/ImageLoader;")), kotlin.c.h.class, "com.byted.broadcast.lite")};

        public final ImageLoader getInstance() {
            g gVar = ImageLoader.instance$delegate;
            Companion companion = ImageLoader.INSTANCE;
            kotlin.c.h hVar = $$delegatedProperties[0];
            return (ImageLoader) ZeusTransformUtils.preCheckCast(gVar.a(), ImageLoader.class, "com.byted.broadcast.lite");
        }

        private Companion() {
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public final void loadImage(Activity activity, String url, final ImageView imageView) {
        final Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(url, CharSequence.class, "com.byted.broadcast.lite")) || activity2 == null || imageView == null) {
            return;
        }
        loadImage(url, (OnImageLoaderListener) ZeusTransformUtils.preCheckCast(new OnImageLoaderListener(activity2, imageView) { // from class: com.android.ttcjpaysdk.base.imageloader.ImageLoader$loadImage$1
            final /* synthetic */ Activity $activity;
            final /* synthetic */ ImageView $imageView;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.$activity = ZeusTransformUtils.wrapperContext2Activity((Activity) ZeusTransformUtils.wrapperContextForParams(activity2, Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
                this.$imageView = imageView;
            }

            @Override // com.android.ttcjpaysdk.base.imageloader.ImageLoader.OnImageLoaderListener
            public void loadFinished(Bitmap bitmap) {
                if (!l.a(bitmap != null ? Boolean.valueOf(bitmap.isRecycled()) : null, false) || this.$activity.isFinishing()) {
                    return;
                }
                this.$imageView.setImageBitmap(bitmap);
            }
        }, OnImageLoaderListener.class, "com.byted.broadcast.lite"));
    }

    public final void loadImage(String url, OnImageLoaderListener listener) {
        OnImageLoaderListener onImageLoaderListener = (OnImageLoaderListener) ZeusTransformUtils.wrapperContextForParams(listener, OnImageLoaderListener.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(url, CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        w.d dVar = new w.d();
        dVar.a = this.memoryCache.getBitmap(url);
        Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(dVar.a, Bitmap.class, "com.byted.broadcast.lite");
        if (!l.a(bitmap != null ? Boolean.valueOf(bitmap.isRecycled()) : null, false)) {
            this.imageLoaderHandler.post((Runnable) ZeusTransformUtils.preCheckCast(new ImageLoader$loadImage$2(this, dVar, url, onImageLoaderListener), Runnable.class, "com.byted.broadcast.lite"));
        } else if (onImageLoaderListener != null) {
            onImageLoaderListener.loadFinished((Bitmap) ZeusTransformUtils.preCheckCast(dVar.a, Bitmap.class, "com.byted.broadcast.lite"));
        }
    }

    public final void loadImage(String url, OnImageLoaderStatusListener listener) {
        OnImageLoaderStatusListener onImageLoaderStatusListener = (OnImageLoaderStatusListener) ZeusTransformUtils.wrapperContextForParams(listener, OnImageLoaderStatusListener.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(url, CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        w.d dVar = new w.d();
        dVar.a = this.memoryCache.getBitmap(url);
        Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(dVar.a, Bitmap.class, "com.byted.broadcast.lite");
        if (!l.a(bitmap != null ? Boolean.valueOf(bitmap.isRecycled()) : null, false)) {
            this.imageLoaderHandler.post((Runnable) ZeusTransformUtils.preCheckCast(new ImageLoader$loadImage$3(this, dVar, url, onImageLoaderStatusListener), Runnable.class, "com.byted.broadcast.lite"));
        } else if (onImageLoaderStatusListener != null) {
            onImageLoaderStatusListener.loadSuccess((Bitmap) ZeusTransformUtils.preCheckCast(dVar.a, Bitmap.class, "com.byted.broadcast.lite"));
        }
    }
}
