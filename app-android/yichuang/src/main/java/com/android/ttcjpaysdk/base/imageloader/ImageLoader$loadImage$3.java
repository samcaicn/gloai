package com.android.ttcjpaysdk.base.imageloader;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.imageloader.ImageLoader;
import com.android.ttcjpaysdk.base.imageloader.NetCache;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ImageLoader.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ImageLoader$loadImage$3 implements Runnable {
    final /* synthetic */ w.d $bitmap;
    final /* synthetic */ ImageLoader.OnImageLoaderStatusListener $listener;
    final /* synthetic */ String $url;
    final /* synthetic */ ImageLoader this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ImageLoader$loadImage$3(ImageLoader imageLoader, w.d dVar, String str, ImageLoader.OnImageLoaderStatusListener onImageLoaderStatusListener) {
        ImageLoader.OnImageLoaderStatusListener onImageLoaderStatusListener2 = (ImageLoader.OnImageLoaderStatusListener) ZeusTransformUtils.wrapperContextForParams(onImageLoaderStatusListener, ImageLoader.OnImageLoaderStatusListener.class, "com.byted.broadcast.lite");
        this.this$0 = imageLoader;
        this.$bitmap = dVar;
        this.$url = str;
        this.$listener = onImageLoaderStatusListener2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NetCache netCache;
        MemoryCache memoryCache;
        this.$bitmap.a = this.this$0.diskCache.getBitmap(this.$url);
        Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(this.$bitmap.a, Bitmap.class, "com.byted.broadcast.lite");
        if (l.a(bitmap != null ? Boolean.valueOf(bitmap.isRecycled()) : null, false)) {
            memoryCache = this.this$0.memoryCache;
            memoryCache.setBitmap(this.$url, (Bitmap) ZeusTransformUtils.preCheckCast(this.$bitmap.a, Bitmap.class, "com.byted.broadcast.lite"));
            new Handler(Looper.getMainLooper()).post((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.android.ttcjpaysdk.base.imageloader.ImageLoader$loadImage$3.1
                @Override // java.lang.Runnable
                public final void run() {
                    ImageLoader.OnImageLoaderStatusListener onImageLoaderStatusListener = ImageLoader$loadImage$3.this.$listener;
                    if (onImageLoaderStatusListener != null) {
                        onImageLoaderStatusListener.loadSuccess((Bitmap) ZeusTransformUtils.preCheckCast(ImageLoader$loadImage$3.this.$bitmap.a, Bitmap.class, "com.byted.broadcast.lite"));
                    }
                }
            }, Runnable.class, "com.byted.broadcast.lite"));
        } else {
            netCache = this.this$0.netCache;
            netCache.getBitmap(this.$url, (NetCache.OnNetworkListener) ZeusTransformUtils.preCheckCast(new AnonymousClass2(), NetCache.OnNetworkListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: ImageLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/android/ttcjpaysdk/base/imageloader/ImageLoader$loadImage$3$2", "Lcom/android/ttcjpaysdk/base/imageloader/NetCache$OnNetworkListener;", "onResult", "", "bitmap", "Landroid/graphics/Bitmap;", "base-image-loader_release"}, k = 1, mv = {1, 1, 13})
    /* renamed from: com.android.ttcjpaysdk.base.imageloader.ImageLoader$loadImage$3$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class AnonymousClass2 implements NetCache.OnNetworkListener {
        AnonymousClass2() {
        }

        @Override // com.android.ttcjpaysdk.base.imageloader.NetCache.OnNetworkListener
        public void onResult(final Bitmap bitmap) {
            Handler handler;
            if (l.a(bitmap != null ? Boolean.valueOf(bitmap.isRecycled()) : null, false)) {
                handler = ImageLoader$loadImage$3.this.this$0.imageLoaderHandler;
                handler.post((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.android.ttcjpaysdk.base.imageloader.ImageLoader$loadImage$3$2$onResult$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        MemoryCache memoryCache;
                        memoryCache = ImageLoader$loadImage$3.this.this$0.memoryCache;
                        memoryCache.setBitmap(ImageLoader$loadImage$3.this.$url, bitmap);
                        ImageLoader$loadImage$3.this.this$0.diskCache.setBitmap(ImageLoader$loadImage$3.this.$url, bitmap);
                        new Handler(Looper.getMainLooper()).post((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.android.ttcjpaysdk.base.imageloader.ImageLoader$loadImage$3$2$onResult$1.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                ImageLoader.OnImageLoaderStatusListener onImageLoaderStatusListener = ImageLoader$loadImage$3.this.$listener;
                                if (onImageLoaderStatusListener != null) {
                                    onImageLoaderStatusListener.loadSuccess(bitmap);
                                }
                            }
                        }, Runnable.class, "com.byted.broadcast.lite"));
                    }
                }, Runnable.class, "com.byted.broadcast.lite"));
                return;
            }
            ImageLoader.OnImageLoaderStatusListener onImageLoaderStatusListener = ImageLoader$loadImage$3.this.$listener;
            if (onImageLoaderStatusListener != null) {
                onImageLoaderStatusListener.loadError(null);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", ImageLoader$loadImage$3.this.$url);
            CJPayCallBackCenter.getInstance().onMonitor("wallet_rd_image_loader_failed", jSONObject);
        }
    }
}
