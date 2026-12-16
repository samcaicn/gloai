package com.airbnb.lottie;

import android.content.Context;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
abstract class LottieTaskRunnable implements Runnable {
    protected WeakReference<Context> weakCtx;
    protected WeakReference<ImageAssetDelegateAsync> weakDelegate;
    protected WeakReference<CompositionReadyListener> weakListener;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LottieTaskRunnable(ImageAssetDelegateAsync imageAssetDelegateAsync, CompositionReadyListener compositionReadyListener, Context context) {
        ImageAssetDelegateAsync imageAssetDelegateAsync2 = (ImageAssetDelegateAsync) ZeusTransformUtils.wrapperContextForParams(imageAssetDelegateAsync, ImageAssetDelegateAsync.class, "com.byted.broadcast.lite");
        CompositionReadyListener compositionReadyListener2 = (CompositionReadyListener) ZeusTransformUtils.wrapperContextForParams(compositionReadyListener, CompositionReadyListener.class, "com.byted.broadcast.lite");
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.weakDelegate = new WeakReference<>(imageAssetDelegateAsync2);
        this.weakListener = new WeakReference<>(compositionReadyListener2);
        this.weakCtx = new WeakReference<>(context2);
    }
}
