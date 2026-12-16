package com.ss.videoarch.live.ttquic;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class PreloadManager {
    private static final String EVENT_THREAD_NAME = "tt_preload_event";
    public static final int PRELOAD_EVENT_END = 1;
    public static final int PRELOAD_EVENT_FAIL = 2;
    public static final int PRELOAD_EVENT_START = 0;
    private static boolean mInitialized = false;
    private Context mContext;
    private Handler mEventHandler;
    private HandlerThread mEventThread;
    private b mListener;
    private long mNativePtr;
    private final Map<String, Integer> mRunningTask;

    private native int native_cancel(long j, String str);

    private native int native_destroy(long j);

    private native long native_init(TTEngineParam tTEngineParam, Handler handler);

    private native int native_preload(long j, TTRequestParam tTRequestParam);

    public static PreloadManager getInstance() {
        return a.a;
    }

    public int init(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (mInitialized) {
            return 0;
        }
        this.mContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        int loadLibrary = loadLibrary();
        if (loadLibrary != 0) {
            return loadLibrary;
        }
        TTEngineParam tTEngineParam = new TTEngineParam();
        int parseConfigs = parseConfigs(str, tTEngineParam);
        if (parseConfigs != 0) {
            return parseConfigs;
        }
        initContext();
        initEvent();
        long native_init = native_init(tTEngineParam, this.mEventHandler);
        this.mNativePtr = native_init;
        if (native_init == 0) {
            return AVMDLDataLoader.AVMDLErrorIsInvalidRequestInfo;
        }
        mInitialized = true;
        return 0;
    }

    public void destroy() {
        long j = this.mNativePtr;
        if (j != 0) {
            native_destroy(j);
            this.mNativePtr = 0L;
        }
        destroyEvent();
        if (this.mListener != null) {
            this.mListener = null;
        }
        mInitialized = false;
    }

    public void setPreloadListener(b bVar) {
        this.mListener = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
    }

    public int preloadResource(int i, TTRequestParam tTRequestParam) {
        long j = this.mNativePtr;
        int native_preload = j != 0 ? native_preload(j, tTRequestParam) : -1;
        this.mRunningTask.put(tTRequestParam.url, Integer.valueOf(i));
        Log.d("tt_preload", "PreloadManager >>> preloadResource >>> ret = " + native_preload + "\tplayerId = " + i + "\trequestParam = " + tTRequestParam);
        return native_preload;
    }

    public int cancelPreloadResource(int i, String str) {
        Log.d("tt_preload", "cancelPreloadResource >>> playerId = " + i + "\tkey = " + str);
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.mRunningTask.get(str), Integer.class, "com.byted.broadcast.lite");
        if (num == null || i != num.intValue()) {
            return -1;
        }
        native_cancel(this.mNativePtr, str);
        return 0;
    }

    private PreloadManager() {
        this.mNativePtr = 0L;
        this.mListener = null;
        this.mEventThread = null;
        this.mEventHandler = null;
        this.mRunningTask = new HashMap();
    }

    private void initContext() {
        try {
            Class forName = ZeusTransformUtils.forName("com.ss.avframework.transport.ContextUtils", "com.byted.broadcast.lite");
            if (forName != null) {
                Method method = forName.getMethod("initApplicationContext", Context.class);
                method.setAccessible(true);
                method.invoke(null, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.mContext.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            }
            Class forName2 = ZeusTransformUtils.forName("com.ss.avframework.transport.JNIUtils", "com.byted.broadcast.lite");
            if (forName2 != null) {
                Method method2 = forName2.getMethod("setClassLoader", ClassLoader.class);
                method2.setAccessible(true);
                method2.invoke(null, this.mContext.getClassLoader());
            }
        } catch (Throwable th) {
            Log.d("tt_preload", "initContext : " + th.toString());
        }
    }

    private int parseConfigs(String str, TTEngineParam tTEngineParam) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("cacheMaxSize")) {
                tTEngineParam.cacheMaxSize = jSONObject.optInt("cacheMaxSize");
            }
            if (tTEngineParam.cacheMaxSize <= 0) {
                tTEngineParam.cacheMaxSize = 209715200;
            }
            tTEngineParam.cachePath = this.mContext.getFilesDir().getAbsolutePath() + File.separator + "live_preload";
            StringBuilder sb = new StringBuilder();
            sb.append("parseConfigs cachePath = ");
            sb.append(tTEngineParam.cachePath);
            Log.d("tt_preload", sb.toString());
            File file = new File(tTEngineParam.cachePath);
            if (file.exists() || file.mkdirs()) {
                return 0;
            }
            Log.w("tt_preload", "create live preload dir failed.");
            return -1;
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    private void initEvent() {
        HandlerThread handlerThread = new HandlerThread(EVENT_THREAD_NAME);
        this.mEventThread = handlerThread;
        handlerThread.start();
        this.mEventHandler = new Handler(this.mEventThread.getLooper(), new Handler.Callback() { // from class: com.ss.videoarch.live.ttquic.PreloadManager.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                int i = message.what;
                TTEvent tTEvent = (TTEvent) ZeusTransformUtils.preCheckCast(message.obj, TTEvent.class, "com.byted.broadcast.lite");
                if (i == 0) {
                    Log.d("tt_preload", "preload start >>> " + tTEvent);
                    if (PreloadManager.this.mListener != null) {
                        PreloadManager.this.mListener.a(tTEvent.url);
                    }
                } else if (i == 1) {
                    Log.d("tt_preload", "preload success >>> " + tTEvent);
                    if (PreloadManager.this.mListener != null) {
                        PreloadManager.this.mListener.b(tTEvent.url);
                    }
                } else if (i == 2) {
                    Log.w("tt_preload", "preload failed >>> " + tTEvent);
                    if (PreloadManager.this.mListener != null) {
                        PreloadManager.this.mListener.a(tTEvent.url, tTEvent.code, tTEvent.error);
                    }
                }
                return true;
            }
        });
    }

    private void destroyEvent() {
        Handler handler = this.mEventHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.mEventHandler = null;
        }
        HandlerThread handlerThread = this.mEventThread;
        if (handlerThread != null) {
            handlerThread.quit();
            this.mEventThread = null;
        }
    }

    private int loadLibrary() {
        try {
            com.ss.videoarch.live.ttquic.a.a("ttffmpeg");
            Log.d("tt_preload", "ttffmpeg lib is load success");
            try {
                com.ss.videoarch.live.ttquic.a.a("ttmcmaf");
                Log.d("tt_preload", "ttmcmaf lib is load success");
                try {
                    com.ss.videoarch.live.ttquic.a.a("ttquic");
                    Log.d("tt_preload", "ttquic lib is load success");
                    return 0;
                } catch (Throwable th) {
                    Log.w("tt_preload", "ttquic lib is load failed : " + th.toString());
                    return AVMDLDataLoader.AVMDLErrorIsTheSameKeyTask;
                }
            } catch (Throwable th2) {
                Log.w("tt_preload", "ttmcmaf lib is load failed : " + th2.toString());
                return AVMDLDataLoader.AVMDLErrorIsTooManyTask;
            }
        } catch (Throwable th3) {
            Log.w("tt_preload", "ttffmpeg lib is load failed : " + th3.toString());
            return -1003;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static class a {
        private static final PreloadManager a = new PreloadManager();
    }
}
