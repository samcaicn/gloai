package com.bytedance.vmsdk.worker;

import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.vmsdk.a_;
import com.bytedance.vmsdk.jsbridge.JSModuleManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class JsWorker {
    private static final String CACHE_PATH = "/woker_code_cache.bin";
    private static final long QJS = 0;
    private static final String TAG = "JsWorker";
    private static final long V8 = 1;
    private String mCachePath;
    private boolean mEnableCache;
    private long mNativeWorkerPtr;
    private IWorkerCallback mOnErrorCallback;
    private IWorkerCallback mOnMessageCallback;
    private boolean mRunning;
    private int mSrcID = -1;

    private native void nativeBind(long j, int i, int i2);

    private static native long nativeCreateWorker(JsWorker jsWorker, long j, JSModuleManager jSModuleManager);

    private static native long nativeCreateWorkerCache(JsWorker jsWorker, long j, JSModuleManager jSModuleManager, String str);

    private static native void nativeEvaluateJavaScript(long j, String str);

    private static native void nativeEvaluateJavaScriptCache(long j, String str, String str2);

    private static native void nativeInitInspector(long j, InspectorClient inspectorClient);

    private static native void nativeInitInspectorFactory(long j);

    private static native void nativePostMessage(long j, String str);

    private static native void nativeTerminate(long j);

    private static native void nativeV8PipeInit(long[] jArr);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum EngineType {
        QUICKJS,
        V8;

        public static EngineType valueOf(String str) {
            return (EngineType) ZeusTransformUtils.preCheckCast(Enum.valueOf(EngineType.class, str), EngineType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public static boolean initialize() {
        try {
            System.loadLibrary("quick");
            System.loadLibrary("napi");
            System.loadLibrary("worker");
            return true;
        } catch (Throwable th) {
            Log.d(TAG, "initialize error: " + th.getMessage());
            return false;
        }
    }

    public static boolean preLoadPlugin(String str) {
        return a.a(str);
    }

    public static boolean initializeWithPlugin(String str) {
        try {
            return a.a() && a.b(str);
        } catch (Throwable th) {
            Log.d(TAG, "initializeWithPlugin error: " + th.getMessage());
            return false;
        }
    }

    public static boolean initializeWithPlugin2(String str) {
        try {
            return a.a(str, "quick") && a.b(str);
        } catch (Throwable th) {
            Log.d(TAG, "initializeWithPlugin error: " + th.getMessage());
            return false;
        }
    }

    public JsWorker() {
        init(null, EngineType.QUICKJS, null);
    }

    public JsWorker(JSModuleManager jSModuleManager) {
        init(jSModuleManager, EngineType.QUICKJS, null);
    }

    public JsWorker(JSModuleManager jSModuleManager, EngineType engineType) {
        init(jSModuleManager, engineType, null);
    }

    public JsWorker(JSModuleManager jSModuleManager, EngineType engineType, String str) {
        init(jSModuleManager, engineType, str + CACHE_PATH);
    }

    private void init(JSModuleManager jSModuleManager, EngineType engineType, String str) {
        this.mRunning = true;
        long j = engineType == EngineType.QUICKJS ? 0L : 1L;
        if (str == null) {
            this.mNativeWorkerPtr = nativeCreateWorker(this, j, jSModuleManager);
        } else {
            this.mEnableCache = true;
            this.mNativeWorkerPtr = nativeCreateWorkerCache(this, j, jSModuleManager, str);
        }
    }

    public void evaluateJavaScript(String str) {
        if (this.mRunning) {
            nativeEvaluateJavaScript(this.mNativeWorkerPtr, str);
        }
    }

    public void evaluateJavaScript(String str, String str2) {
        if (this.mRunning) {
            if (this.mEnableCache) {
                nativeEvaluateJavaScriptCache(this.mNativeWorkerPtr, str, str2);
            } else {
                nativeEvaluateJavaScript(this.mNativeWorkerPtr, str);
            }
        }
    }

    public void terminate() {
        if (this.mRunning) {
            this.mRunning = false;
            nativeTerminate(this.mNativeWorkerPtr);
        }
    }

    public void postMessage(String str) {
        if (this.mRunning) {
            nativePostMessage(this.mNativeWorkerPtr, str);
        }
    }

    public void setOnMessageCallback(IWorkerCallback iWorkerCallback) {
        this.mOnMessageCallback = (IWorkerCallback) ZeusTransformUtils.wrapperContextForParams(iWorkerCallback, IWorkerCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void setOnErrorCallback(IWorkerCallback iWorkerCallback) {
        this.mOnErrorCallback = (IWorkerCallback) ZeusTransformUtils.wrapperContextForParams(iWorkerCallback, IWorkerCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public boolean isRunning() {
        return this.mRunning;
    }

    public static boolean initDevtool() {
        try {
            Long l = (Long) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName("com.bytedance.vmsdk.devtool.DevtoolManager", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getMethod("initialize", new Class[0]).invoke(null, new Object[0]), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (l == null || l.longValue() == 0) {
                return false;
            }
            nativeInitInspectorFactory(l.longValue());
            return true;
        } catch (Throwable th) {
            Log.i("VMSDK", "[Devtool] Initialize devtool failed:", th);
            return false;
        }
    }

    public void initInspector(InspectorClient inspectorClient) {
        nativeInitInspector(this.mNativeWorkerPtr, (InspectorClient) ZeusTransformUtils.wrapperContextForParams(inspectorClient, InspectorClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static String getCacheFilePath(String str) {
        return str + CACHE_PATH;
    }

    public static void v8pipeInit(long[] jArr) {
        if (jArr == null || jArr.length <= 3) {
            return;
        }
        nativeV8PipeInit(jArr);
    }

    public int id() {
        return this.mSrcID;
    }

    public void bind(int i, int i2) {
        this.mSrcID = i;
        nativeBind(this.mNativeWorkerPtr, i, i2);
        Log.d(TAG, "JsWorker id : " + i + ", " + i2);
    }

    private void onMessage(String str) {
        this.mOnMessageCallback.execute(str);
        Log.d(TAG, "Message from native: " + str);
    }

    private void onError(String str) {
        this.mOnErrorCallback.execute(str);
        Log.d(TAG, "Error from native: " + str);
    }
}
