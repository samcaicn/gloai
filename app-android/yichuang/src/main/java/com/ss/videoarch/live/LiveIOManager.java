package com.ss.videoarch.live;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.ss.android.socialbase.downloader.constants.DownloadErrorCode;
import com.ss.videoarch.strategy.LiveStrategyManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class LiveIOManager implements Handler.Callback {
    private static final String LIVE_IO_LIB = "liveio";
    public static final String PRECONN_RESULT = "preconnect_result";
    public static final int RET_FAIL = -1;
    public static final int RET_SUCC = 0;
    public static final int STATE_CLOSE = 2;
    public static final int STATE_NOT_RUNNING = 0;
    public static final int STATE_RUNNING = 1;
    private static final String TAG = "LiveIO";
    private static LiveIOManager mInstance = null;
    private static boolean mIsLibraryLoaded = false;
    private c mALogListener = null;
    private g mStatisticsListener = null;
    private String mSettings = null;
    private String mCacheDir = null;
    private boolean mIsNativeCreate = false;
    private Handler mHandler = null;
    private Thread mThread = null;
    private volatile int mState = 0;

    private native void _close();

    private native int _create();

    private native long _getLongValue(int i);

    private native long _getLongValueByStr(String str, int i);

    private native String _getStringValue(int i);

    private native String _getStringValueByStr(String str, int i);

    private native void _notifyFnish(String str, String str2);

    private native void _preConnect(String str, String str2);

    private native void _prepare(String str, String str2);

    private native void _setConfig(int i, String str);

    private native void _setInt64Value(int i, long j);

    private native void _setInt64ValueByStrKey(int i, String str, long j);

    private native void _setIntValue(int i, int i2);

    private native void _setStringValue(int i, String str);

    private native int _start();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private final class a {
        private String b;
        private String c;

        public a(String str, String str2) {
            this.b = str;
            this.c = str2;
        }

        public String a() {
            return this.b;
        }

        public String b() {
            return this.c;
        }
    }

    public static synchronized int loadNative() {
        synchronized (LiveIOManager.class) {
            if (mIsLibraryLoaded) {
                return 0;
            }
            try {
                try {
                    System.loadLibrary(LIVE_IO_LIB);
                    mIsLibraryLoaded = true;
                } catch (Throwable th) {
                    Log.e(TAG, "liveio library load fail with OtherError: " + th);
                }
            } catch (UnsatisfiedLinkError e2) {
                Log.e(TAG, "liveio library load fail with UnsatisfiedLinkError:" + e2);
            }
            if (!mIsLibraryLoaded) {
                return -1;
            }
            Log.i(TAG, "LiveIO load native library successfully");
            return 0;
        }
    }

    public static LiveIOManager getInstance() {
        if (mInstance == null) {
            synchronized (LiveIOManager.class) {
                if (mInstance == null) {
                    mInstance = new LiveIOManager();
                }
            }
        }
        return mInstance;
    }

    public void setConfig(int i, String str) {
        synchronized (this) {
            try {
                if (i == 1000) {
                    this.mSettings = str;
                } else {
                    Log.e(TAG, "should not set config of key:" + i);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void setListener(int i, f fVar) {
        f fVar2 = (f) ZeusTransformUtils.wrapperContextForParams(fVar, glide.class, "com.byted.broadcast.lite");
        synchronized (this) {
            if (i == 2000) {
                if (ZeusTransformUtils.instanceOf(fVar2, c.class)) {
                    this.mALogListener = (c) ZeusTransformUtils.preCheckCast(fVar2, c.class, "com.byted.broadcast.lite");
                }
            } else if (i == 2001 && ZeusTransformUtils.instanceOf(fVar2, g.class)) {
                this.mStatisticsListener = (g) ZeusTransformUtils.preCheckCast(fVar2, g.class, "com.byted.broadcast.lite");
            }
        }
    }

    public int start() {
        synchronized (this) {
            if (TextUtils.isEmpty(this.mSettings)) {
                Log.e(TAG, "should not start LiveIO with empty settings");
                return -1;
            }
            parseSettingsAndInit(this.mSettings);
            int i = 1;
            if (!this.mIsNativeCreate) {
                try {
                    this.mIsNativeCreate = _create() == 0;
                    this.mIsNativeCreate = true;
                } catch (Throwable th) {
                    this.mIsNativeCreate = false;
                    this.mState = 0;
                    th.printStackTrace();
                    Log.e(TAG, "create native exception" + th);
                    return -1;
                }
            }
            _setConfig(1000, this.mSettings);
            initHandler(this);
            Log.i(TAG, "init LiveIO native successfully, starting...");
            try {
                if (_start() != 0) {
                    i = 0;
                }
                this.mState = i;
                Log.i(TAG, "start LiveIO successfully");
                return 0;
            } catch (Throwable th2) {
                th2.printStackTrace();
                Log.e(TAG, "start LiveIO fail:" + th2);
                return -1;
            }
        }
    }

    public boolean isRunning() {
        return this.mState == 1;
    }

    public void prepare(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            Log.e(TAG, "should not prepare with empty session id or vpass config");
            return;
        }
        synchronized (this) {
            try {
                if (this.mIsNativeCreate) {
                    _prepare(str, str2);
                }
            } finally {
            }
        }
    }

    public void notifyFinish(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            Log.e(TAG, "should not notify task finish with empty sessionId");
            return;
        }
        synchronized (this) {
            try {
                if (this.mIsNativeCreate) {
                    _notifyFnish(str, str2);
                }
            } finally {
            }
        }
    }

    public void close() {
        synchronized (this) {
            if (this.mState == 2) {
                Log.e(TAG, "should not close LiveIO again");
                return;
            }
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                this.mHandler = null;
            }
            try {
                if (this.mIsNativeCreate) {
                    _close();
                }
                this.mIsNativeCreate = false;
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                    this.mIsNativeCreate = false;
                } catch (Throwable th2) {
                    this.mIsNativeCreate = false;
                    this.mState = 2;
                    throw th2;
                }
            }
            this.mState = 2;
        }
    }

    public void setIntValue(int i, int i2) {
        synchronized (this) {
            try {
                if (this.mIsNativeCreate) {
                    _setIntValue(i, i2);
                }
            } finally {
            }
        }
    }

    public void setLongValue(int i, long j) {
        if (this.mState != 1) {
            return;
        }
        synchronized (this) {
            try {
                if (this.mIsNativeCreate) {
                    _setInt64Value(i, j);
                }
            } finally {
            }
        }
    }

    public void setInt64ValueByStrKey(int i, String str, long j) {
        if (this.mState != 1) {
            return;
        }
        synchronized (this) {
            try {
                if (this.mIsNativeCreate) {
                    _setInt64ValueByStrKey(i, str, j);
                }
            } finally {
            }
        }
    }

    public void setStringValue(int i, String str) {
        if (!TextUtils.isEmpty(str) && this.mState == 1) {
            synchronized (this) {
                try {
                    if (this.mIsNativeCreate) {
                        _setStringValue(i, str);
                    }
                } finally {
                }
            }
        }
    }

    public long getLongValue(int i) {
        long j;
        synchronized (this) {
            j = -1;
            try {
                if (this.mIsNativeCreate) {
                    j = _getLongValue(i);
                }
            } finally {
                Log.d(TAG, "getLongValue key: " + i + " result: " + j);
                return j;
            }
        }
        Log.d(TAG, "getLongValue key: " + i + " result: " + j);
        return j;
    }

    public long getLongValueByStr(String str, int i) {
        long j = -1;
        if (this.mState != 1 || TextUtils.isEmpty(str)) {
            return -1L;
        }
        synchronized (this) {
            try {
                if (this.mIsNativeCreate) {
                    j = _getLongValueByStr(str, i);
                }
            } finally {
                return j;
            }
        }
        return j;
    }

    public String getStringValue(int i) {
        String str = null;
        if (this.mState != 1) {
            return null;
        }
        synchronized (this) {
            try {
                if (this.mIsNativeCreate) {
                    str = _getStringValue(i);
                }
            } finally {
                return str;
            }
        }
        return str;
    }

    public String getStringValueByStr(String str, int i) {
        String str2 = null;
        if (this.mState != 1) {
            return null;
        }
        synchronized (this) {
            try {
                if (this.mIsNativeCreate) {
                    str2 = _getStringValueByStr(str, i);
                }
            } finally {
                return str2;
            }
        }
        return str2;
    }

    private void initHandler(Handler.Callback callback) {
        Thread thread = new Thread(this, (Handler.Callback) ZeusTransformUtils.wrapperContextForParams(callback, Handler.Callback.class, "com.byted.broadcast.lite")) { // from class: com.ss.videoarch.live.LiveIOManager.1
            final /* synthetic */ Handler.Callback a;
            final /* synthetic */ LiveIOManager b;

            {
                Handler.Callback callback2 = (Handler.Callback) ZeusTransformUtils.wrapperContextForParams(r4, Handler.Callback.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = callback2;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                if (Looper.myLooper() == null) {
                    Looper.prepare();
                }
                this.b.mHandler = new Handler(this.a);
                Looper.loop();
            }
        };
        this.mThread = thread;
        thread.setName("LiveIO_Java_Loop");
        this.mThread.start();
    }

    private void createDir(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    public void preConnect(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this) {
            try {
                if (this.mIsNativeCreate) {
                    _preConnect(str, str2);
                }
            } finally {
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        switch (message.what) {
            case DownloadErrorCode.ERROR_CRONET_HTTP_ERROR_BASE /* 3000 */:
                c cVar = this.mALogListener;
                if (cVar == null) {
                    return true;
                }
                cVar.a((String) ZeusTransformUtils.preCheckCast(message.obj, String.class, "com.byted.broadcast.lite"));
                return true;
            case 3001:
                if (this.mStatisticsListener == null) {
                    return true;
                }
                a aVar = (a) ZeusTransformUtils.preCheckCast(message.obj, a.class, "com.byted.broadcast.lite");
                this.mStatisticsListener.a(aVar.a(), aVar.b());
                return true;
            case 3002:
                LiveStrategyManager.inst().notifyInfo(2, 0, (String) ZeusTransformUtils.preCheckCast(message.obj, String.class, "com.byted.broadcast.lite"));
                return true;
            default:
                return true;
        }
    }

    private void parseSettingsAndInit(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                Log.e(TAG, "empty settings error");
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.isNull("cache_dir")) {
                this.mCacheDir = jSONObject.getString("cache_dir");
                Log.w(TAG, "mdl live json cache_dir:" + this.mCacheDir);
            }
            if (TextUtils.isEmpty(this.mCacheDir)) {
                return;
            }
            createDir(this.mCacheDir);
        } catch (Exception e2) {
            Log.e(TAG, "parse json config fail:" + e2.toString());
        }
    }

    private void nativeRecall(int i, long j, long j2, long j3, long j4, String str, String str2, String str3, String str4) {
        if (this.mHandler == null) {
            return;
        }
        switch (i) {
            case DownloadErrorCode.ERROR_CRONET_HTTP_ERROR_BASE /* 3000 */:
                if (this.mALogListener == null || TextUtils.isEmpty(str)) {
                    return;
                }
                Handler handler = this.mHandler;
                handler.sendMessage(handler.obtainMessage(i, str));
                return;
            case 3001:
                if (this.mStatisticsListener == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                    return;
                }
                a aVar = new a(str, str2);
                Handler handler2 = this.mHandler;
                handler2.sendMessage(handler2.obtainMessage(i, aVar));
                return;
            case 3002:
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                Handler handler3 = this.mHandler;
                handler3.sendMessage(handler3.obtainMessage(i, str));
                return;
            default:
                return;
        }
    }
}
