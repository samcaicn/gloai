package com.airbnb.lottie;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LottieManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00102\u00020\u0001:\u0003\u0010\u0011\u0012B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0004J \u0010\u000b\u001a\u00020\n2\u000e\u0010\f\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/airbnb/lottie/LottieManager;", "", "()V", "builder", "Lcom/airbnb/lottie/LottieManager$LottieConfigBuilder;", "curLottieAnimSet", "", "getCurLottieAnimSet", "()Ljava/lang/String;", "doInit", "", "reportError", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "lottieResId", "Companion", "LottieConfigBuilder", "LottieEventCallback", "lottie_release"}, k = 1, mv = {1, 1, 15})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LottieManager {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile LottieManager lottieManager;
    private LottieConfigBuilder builder;

    /* compiled from: LottieManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, d2 = {"Lcom/airbnb/lottie/LottieManager$LottieEventCallback;", "", "onEvent", "", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "resId", "", "lottie_release"}, k = 1, mv = {1, 1, 15})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface LottieEventCallback {
        void onEvent(Exception e, String resId);
    }

    public static final LottieManager getInstance() {
        return INSTANCE.getInstance();
    }

    private LottieManager() {
    }

    public /* synthetic */ LottieManager(g gVar) {
        this();
    }

    public final void reportError(Exception e, String lottieResId) {
        LottieEventCallback lottieEventCallback;
        LottieConfigBuilder lottieConfigBuilder = this.builder;
        if (lottieConfigBuilder != null && (lottieEventCallback = lottieConfigBuilder.getLottieEventCallback()) != null) {
            lottieEventCallback.onEvent(e, lottieResId);
        }
        LottieConfigBuilder lottieConfigBuilder2 = this.builder;
        if (lottieConfigBuilder2 != null && lottieConfigBuilder2.getIsDebug()) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new RuntimeException((Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite")), Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    public final String getCurLottieAnimSet() {
        String curCacheList = LottieCompositionFactory.getCurCacheList();
        l.b(curCacheList, "LottieCompositionFactory.getCurCacheList()");
        return curCacheList;
    }

    public final void doInit(LottieConfigBuilder builder) {
        l.d(builder, "builder");
        this.builder = builder;
    }

    /* compiled from: LottieManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000e\u001a\u00020\u0000J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\tR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/airbnb/lottie/LottieManager$LottieConfigBuilder;", "", "()V", "isDebug", "", "()Z", "setDebug", "(Z)V", "lottieEventCallback", "Lcom/airbnb/lottie/LottieManager$LottieEventCallback;", "getLottieEventCallback", "()Lcom/airbnb/lottie/LottieManager$LottieEventCallback;", "setLottieEventCallback", "(Lcom/airbnb/lottie/LottieManager$LottieEventCallback;)V", "build", "setLottieEventCallbackListener", "LottieEventCallback", "lottie_release"}, k = 1, mv = {1, 1, 15})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class LottieConfigBuilder {
        private boolean isDebug;
        private LottieEventCallback lottieEventCallback;

        public final LottieConfigBuilder build() {
            return this;
        }

        public final LottieEventCallback getLottieEventCallback() {
            return this.lottieEventCallback;
        }

        public final void setLottieEventCallback(LottieEventCallback lottieEventCallback) {
            this.lottieEventCallback = (LottieEventCallback) ZeusTransformUtils.wrapperContextForParams(lottieEventCallback, LottieEventCallback.class, "com.byted.broadcast.lite");
        }

        /* renamed from: isDebug, reason: from getter */
        public final boolean getIsDebug() {
            return this.isDebug;
        }

        /* renamed from: setDebug, reason: collision with other method in class */
        public final void m8setDebug(boolean z) {
            this.isDebug = z;
        }

        public final LottieConfigBuilder setLottieEventCallbackListener(LottieEventCallback LottieEventCallback) {
            LottieEventCallback lottieEventCallback = (LottieEventCallback) ZeusTransformUtils.wrapperContextForParams(LottieEventCallback, LottieEventCallback.class, "com.byted.broadcast.lite");
            l.d(lottieEventCallback, "LottieEventCallback");
            this.lottieEventCallback = lottieEventCallback;
            return this;
        }

        public final LottieConfigBuilder setDebug(boolean isDebug) {
            this.isDebug = isDebug;
            return this;
        }
    }

    /* compiled from: LottieManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/airbnb/lottie/LottieManager$Companion;", "", "()V", "instance", "Lcom/airbnb/lottie/LottieManager;", "instance$annotations", "getInstance", "()Lcom/airbnb/lottie/LottieManager;", "lottieManager", "lottie_release"}, k = 1, mv = {1, 1, 15})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {
        @JvmStatic
        public static /* synthetic */ void instance$annotations() {
        }

        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final LottieManager getInstance() {
            if (LottieManager.lottieManager == null) {
                synchronized (LottieManager.class) {
                    if (LottieManager.lottieManager == null) {
                        LottieManager.lottieManager = new LottieManager(null);
                    }
                    ab abVar = ab.a;
                }
            }
            LottieManager lottieManager = LottieManager.lottieManager;
            if (lottieManager == null) {
                l.a();
            }
            return lottieManager;
        }
    }
}
