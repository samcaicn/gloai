package com.airbnb.lottie.opt;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.CompositionLayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Random;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class OptConfig {
    public static boolean DEBUG = false;
    public static final int DEFAULT_MAX_ASYNC_THREADS = 2;
    public static boolean TRACE_STACK_LOG_OPEN = false;
    public static String TRACE_TAG = "LOTTIE.TRACE";
    static Random sRandom;
    private static Handler uiHandler;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class AB {
        public static boolean optAsyncDraw = false;
        public static boolean optAutoRenderMode = false;
        public static boolean optBitmapDrawFlagInLowDevice = false;
        public static boolean optBugFix = true;
        public static boolean optClearCache = false;
        public static boolean optFrameRate = false;
        public static boolean optInit = false;
        public static boolean optInvisibleLeak = false;
        public static boolean optMemory = false;
        public static boolean optMemoryInLowDevice = false;
        public static boolean optSafeMode = false;
        public static boolean optSwitch = false;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface ICompositionAsyncCallback {
        void onCompleted(boolean z);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface ICompositionLayerAsyncCallback {
        void onCompleted(CompositionLayer compositionLayer);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class Builder {
        protected boolean optSwitch = false;
        protected boolean optInit = false;
        protected boolean optFrameRate = false;
        protected boolean optAsyncDraw = false;
        protected boolean optAutoRenderMode = false;
        protected boolean optSafeMode = false;
        protected boolean optMemory = false;
        protected boolean optClearCache = false;
        protected boolean optMemoryInLowDevice = false;
        protected boolean optBitmapDrawFlagInLowDevice = false;
        protected boolean isLowDevice = false;
        protected boolean debug = false;
        protected boolean traceStackLogOpen = false;
        protected boolean optInvisibleLeak = false;
        protected int maxAsyncDrawThreads = 2;

        public Builder debug(boolean z) {
            this.debug = z;
            return this;
        }

        public Builder traceStackLogOpen(boolean z) {
            this.traceStackLogOpen = z;
            return this;
        }

        public Builder optSwitch(boolean z) {
            this.optSwitch = z;
            return this;
        }

        public Builder optInit(boolean z) {
            this.optInit = z;
            return this;
        }

        public Builder optFrameRate(boolean z) {
            this.optFrameRate = z;
            return this;
        }

        public Builder optAsyncDraw(boolean z) {
            this.optAsyncDraw = z;
            return this;
        }

        public Builder optAutoRenderMode(boolean z) {
            this.optAutoRenderMode = z;
            return this;
        }

        public Builder optSafeMode(boolean z) {
            this.optSafeMode = z;
            return this;
        }

        public Builder optMemory(boolean z) {
            this.optMemory = z;
            return this;
        }

        public Builder optMemoryInLowDevice(boolean z) {
            this.optMemoryInLowDevice = z;
            return this;
        }

        public Builder optBitmapDrawFlagInLowDevice(boolean z) {
            this.optBitmapDrawFlagInLowDevice = z;
            return this;
        }

        public Builder optClearCache(boolean z) {
            this.optClearCache = z;
            return this;
        }

        public Builder setDeviceType(boolean z) {
            this.isLowDevice = z;
            return this;
        }

        public Builder setMaxAsyncDrawThreads(int i) {
            this.maxAsyncDrawThreads = i;
            return this;
        }

        public Builder optInvisibleLeak(boolean z) {
            this.optInvisibleLeak = z;
            return this;
        }

        public String toString() {
            return "Builder{optSwitch=" + this.optSwitch + ", optInit=" + this.optInit + ", optFrameRate=" + this.optFrameRate + ", optAsyncDraw=" + this.optAsyncDraw + ", optAutoRenderMode=" + this.optAutoRenderMode + ", optSafeMode=" + this.optSafeMode + ", optMemory=" + this.optMemory + ", optMemoryInLowDevice=" + this.optMemoryInLowDevice + ", optBitmapDrawFlagInLowDevice=" + this.optBitmapDrawFlagInLowDevice + ", optClearCache=" + this.optClearCache + ", isLowDevice=" + this.isLowDevice + ", maxAsyncDrawThreads=" + this.maxAsyncDrawThreads + '}';
        }
    }

    public static void config(Builder builder) {
        if (builder.debug) {
            DEBUG = true;
        }
        if (builder.traceStackLogOpen) {
            TRACE_STACK_LOG_OPEN = true;
        }
        if (builder.optSwitch) {
            AB.optSwitch = true;
            AB.optInit = builder.optInit;
            AB.optFrameRate = builder.optFrameRate;
            AB.optAsyncDraw = builder.optAsyncDraw;
            AB.optAutoRenderMode = builder.optAutoRenderMode;
            AB.optSafeMode = builder.optSafeMode;
            AB.optMemory = builder.optMemory;
            AB.optMemoryInLowDevice = builder.optMemoryInLowDevice;
            AB.optBitmapDrawFlagInLowDevice = builder.optBitmapDrawFlagInLowDevice;
            AB.optClearCache = builder.optClearCache;
            AB.optInvisibleLeak = builder.optInvisibleLeak;
            Settings.isLowDevice = builder.isLowDevice;
            Settings.maxAsyncDrawThreads = Math.max(builder.maxAsyncDrawThreads, 1);
        } else {
            AB.optSwitch = false;
            AB.optInit = false;
            AB.optFrameRate = false;
            AB.optAsyncDraw = false;
            AB.optAutoRenderMode = false;
            AB.optSafeMode = false;
            AB.optMemory = false;
            AB.optMemoryInLowDevice = false;
            AB.optBitmapDrawFlagInLowDevice = false;
            AB.optClearCache = false;
            Settings.isLowDevice = false;
        }
        if (DEBUG) {
            Log.d(L.TAG, "config builder: " + builder);
        }
    }

    static {
        OptConfigInitInject.callInit();
        uiHandler = null;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class Settings {
        public static final int MAX_OPT_ASYNC_DRAW_SIZE = 1500750;
        public static final int MAX_OPT_ASYNC_DRAW_SIZE_FOR_LOW = 1000500;
        public static final int MIN_OPT_BITMAP_SIZE = 32;
        public static boolean isLowDevice = false;
        private static boolean isLowPixelsDevice = false;
        private static boolean isLowPixelsDeviceHasInit = false;
        public static int maxAsyncDrawThreads = 2;

        public static void checkAndInitIsLowPixelsDevice(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            if (isLowPixelsDeviceHasInit || context2 == null) {
                return;
            }
            if (ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite") != null && ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getDisplayMetrics() != null) {
                float f = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getDisplayMetrics().density;
                if (f < 2.0f && f > 0.01f) {
                    isLowPixelsDevice = true;
                } else if (AB.optMemoryInLowDevice && isLowDevice) {
                    isLowPixelsDevice = true;
                }
                isLowPixelsDeviceHasInit = true;
            }
            if (OptConfig.DEBUG) {
                Log.i(L.TAG, "checkAndInitIsLowPixelsDevice isLowPixelsDevice: " + isLowPixelsDevice + " isLowDevice:" + isLowDevice);
            }
        }

        public static boolean isLowPixelsDevice() {
            return isLowPixelsDevice;
        }

        public static void setLowPixelsDevice(boolean z) {
            isLowPixelsDevice = z;
        }
    }

    private static void checkAndInit() {
        if (uiHandler == null) {
            uiHandler = new Handler(Looper.getMainLooper());
        }
    }

    public static Handler getUiHandler() {
        checkAndInit();
        return uiHandler;
    }

    public static void traceLottieDrawableCreate(LottieDrawable lottieDrawable) {
        if (DEBUG) {
            Log.d(L.TAG, "traceLottieDrawableCreate {optSwitch=" + AB.optSwitch + ", optInit=" + AB.optInit + ", optFrameRate=" + AB.optFrameRate + ", optAsyncDraw=" + AB.optAsyncDraw + ", optAutoRenderMode=" + AB.optAutoRenderMode + ", optMemory=" + AB.optMemory + ", optMemoryInLowDevice=" + AB.optMemoryInLowDevice + ", optBitmapDrawFlagInLowDevice=" + AB.optBitmapDrawFlagInLowDevice + ", optClearCache=" + AB.optClearCache + ", isLowDevice=" + Settings.isLowDevice + ", isLowPixelsDevice=" + Settings.isLowPixelsDevice + ", \ndrawable=" + lottieDrawable.hashCode() + "}");
            traceStack();
        }
    }

    public static void tracePlayAnimation(LottieDrawable lottieDrawable) {
        if (DEBUG) {
            Log.d(L.TAG, "tracePlayAnimation {drawable=" + lottieDrawable.hashCode() + " visible:" + lottieDrawable.isVisible() + "}\n");
            traceStack();
        }
    }

    public static void tracePauseAnimation(LottieDrawable lottieDrawable) {
        if (DEBUG) {
            Log.d(L.TAG, "tracePauseAnimation {drawable=" + lottieDrawable.hashCode() + " visible:" + lottieDrawable.isVisible() + "}\n");
            traceStack();
        }
    }

    public static void traceCancelAnimation(LottieDrawable lottieDrawable) {
        if (DEBUG) {
            Log.d(L.TAG, "traceCancelAnimation {drawable=" + lottieDrawable.hashCode() + " visible:" + lottieDrawable.isVisible() + "}\n");
            traceStack();
        }
    }

    public static void traceResumeAnimation(LottieDrawable lottieDrawable) {
        if (DEBUG) {
            Log.d(L.TAG, "traceResumeAnimation {drawable=" + lottieDrawable.hashCode() + " visible:" + lottieDrawable.isVisible() + "}\n");
            traceStack();
        }
    }

    public static void traceEndAnimation(LottieDrawable lottieDrawable) {
        if (DEBUG) {
            Log.d(L.TAG, "traceEndAnimation {drawable=" + lottieDrawable.hashCode() + " visible:" + lottieDrawable.isVisible() + "}\n");
            traceStack();
        }
    }

    public static void traceDrawableSetComposition(LottieDrawable lottieDrawable) {
        if (DEBUG) {
            Log.d(L.TAG, "traceDrawableSetComposition {drawable=" + lottieDrawable.hashCode() + " visible:" + lottieDrawable.isVisible() + "}\n");
            traceStack();
        }
    }

    public static void traceDrawableSetCompositionAsync(LottieDrawable lottieDrawable) {
        if (DEBUG) {
            Log.d(L.TAG, "traceDrawableSetCompositionAsync {drawable=" + lottieDrawable.hashCode() + " visible:" + lottieDrawable.isVisible() + "}\n");
            traceStack();
        }
    }

    public static void traceSetLayoutSize(LottieDrawable lottieDrawable, int i, int i2) {
        if (DEBUG) {
            Log.d(L.TAG, "traceSetLayoutSize {drawable=" + lottieDrawable.hashCode() + " visible:" + lottieDrawable.isVisible() + " width:" + i + " height:" + i2 + "}\n");
            traceStack();
        }
    }

    public static void traceUpdateAnimation(LottieDrawable lottieDrawable) {
        if (DEBUG) {
            if (sRandom == null) {
                sRandom = new Random();
            }
            if (sRandom.nextFloat() < 0.01d) {
                LottieAnimationView host = lottieDrawable.getHost();
                if (host != null) {
                    Log.d(L.TAG, "traceUpdateAnimation {drawable=" + lottieDrawable.hashCode() + " lottie:" + host.hashCode() + " visible:" + lottieDrawable.isVisible() + " name:" + host.getAnimationName() + " isShown:" + host.isShown() + " context:" + ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(host.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) + "}");
                    return;
                }
                Log.d(L.TAG, "traceUpdateAnimation {drawable=" + lottieDrawable.hashCode() + " visible:" + lottieDrawable.isVisible() + "}");
            }
        }
    }

    public static void traceAsyncDrawBitmap(LottieDrawable lottieDrawable) {
        if (DEBUG) {
            if (sRandom == null) {
                sRandom = new Random();
            }
            if (sRandom.nextFloat() < 0.01d) {
                Log.d(L.TAG, "traceAsyncDrawBitmap {drawable=" + lottieDrawable.hashCode() + " visible:" + lottieDrawable.isVisible() + "}\n");
            }
        }
    }

    public static void traceLottieViewSetAnimation(LottieAnimationView lottieAnimationView, LottieDrawable lottieDrawable, Object obj) {
        if (DEBUG) {
            StringBuilder sb = new StringBuilder();
            sb.append("traceLottieViewSetAnimation  {value=");
            sb.append(obj);
            sb.append("  view=");
            sb.append(lottieAnimationView.hashCode());
            sb.append(" visibility:");
            sb.append(lottieAnimationView.getVisibility());
            sb.append(" drawable=");
            sb.append(lottieDrawable != null ? Integer.valueOf(lottieDrawable.hashCode()) : null);
            sb.append(" visible:");
            sb.append(lottieAnimationView.isShown());
            sb.append("}");
            Log.d(L.TAG, sb.toString());
            traceStack();
        }
    }

    public static void traceLottieViewOnVisibilityChanged(LottieAnimationView lottieAnimationView, LottieDrawable lottieDrawable, boolean z) {
        if (DEBUG) {
            StringBuilder sb = new StringBuilder();
            sb.append("traceLottieViewOnVisibilityChanged  {isShown=");
            sb.append(lottieAnimationView.isShown());
            sb.append(" visibility:");
            sb.append(lottieAnimationView.getVisibility());
            sb.append("  wasAnimatingWhenNotShown=");
            sb.append(z);
            sb.append("  view=");
            sb.append(lottieAnimationView.hashCode());
            sb.append(" drawable=");
            sb.append(lottieDrawable != null ? Integer.valueOf(lottieDrawable.hashCode()) : null);
            sb.append(" visible:");
            sb.append(lottieAnimationView.isShown());
            sb.append("}");
            Log.d(L.TAG, sb.toString());
            traceStack();
        }
    }

    public static void traceLottieViewOnAttachedToWindow(LottieAnimationView lottieAnimationView, LottieDrawable lottieDrawable) {
        if (DEBUG) {
            StringBuilder sb = new StringBuilder();
            sb.append("traceLottieViewOnAttachedToWindow  {isShown=");
            sb.append(lottieAnimationView.isShown());
            sb.append(" visibility:");
            sb.append(lottieAnimationView.getVisibility());
            sb.append("  view=");
            sb.append(lottieAnimationView.hashCode());
            sb.append(" drawable=");
            sb.append(lottieDrawable != null ? Integer.valueOf(lottieDrawable.hashCode()) : null);
            sb.append(" visible:");
            sb.append(lottieAnimationView.isShown());
            sb.append("}");
            Log.d(L.TAG, sb.toString());
            traceStack();
        }
    }

    public static void traceClearCache() {
        if (DEBUG) {
            Log.d(L.TAG, "traceClearCache optSwitch:" + AB.optSwitch + " optMemory:" + AB.optMemory + " optClearCache:" + AB.optClearCache);
        }
    }

    public static void traceLottieViewOnDetachedFromWindow(LottieAnimationView lottieAnimationView, LottieDrawable lottieDrawable) {
        if (DEBUG) {
            StringBuilder sb = new StringBuilder();
            sb.append("traceLottieViewOnDetachedFromWindow  {isShown=");
            sb.append(lottieAnimationView.isShown());
            sb.append(" visibility:");
            sb.append(lottieAnimationView.getVisibility());
            sb.append("  view=");
            sb.append(lottieAnimationView.hashCode());
            sb.append(" drawable=");
            sb.append(lottieDrawable != null ? Integer.valueOf(lottieDrawable.hashCode()) : null);
            sb.append(" visible:");
            sb.append(lottieAnimationView.isShown());
            sb.append("}");
            Log.d(L.TAG, sb.toString());
            traceStack();
        }
    }

    private static void traceStack() {
        if (TRACE_STACK_LOG_OPEN) {
            Log.d(TRACE_TAG, "traceStack, not crash.", new Throwable("FOR LOTTIE DEBUG"));
        }
    }
}
