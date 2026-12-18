package com.ss.videoarch.strategy;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.NetWorkUtilsHook;
import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor;
import com.ss.videoarch.strategy.b_.c;
import com.ss.videoarch.strategy.b_.e;
import com.ss.videoarch.strategy.inferenceEngine.b.a;
import com.ss.videoarch.strategy.inferenceEngine.networkStrategy.a;
import com.ss.videoarch.strategy.utils.JNINamespace;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class LiveStrategyManager extends NativeObject {
    private static final int MSG_WHAT_RECEIVE_PTY_CALLBACK = 1026;
    private static final int MSG_WHAT_REFRESH = 1024;
    private static final int MSG_WHAT_SR_PREDICT = 1025;
    public static String REAL_SDK_APP_ID = "330361";
    public static String SDK_APP_ID = "330361";
    public static String SDK_APP_ID_OVERSEA = "330360";
    static final String TAG = "LiveStrategyManager";
    private static final long TTL_MIN_THRES = 300000;
    public static com.ss.videoarch.strategy.inferenceEngine.b.a mDnsOptimizer = null;
    private static List<String> mLibraryList = null;
    public static com.ss.videoarch.strategy.a_.a.a mLiveIOEngine = null;
    private static long mLoadLibraryTime = -1;
    private static boolean mLoadSoSuccess = false;
    public static com.ss.videoarch.strategy.c.a mPitayaWrapper = null;
    public static com.ss.videoarch.strategy.inferenceEngine.a.a mSRPredictEngine = null;
    private static long mStartStrategyTime = -1;
    public static com.ss.videoarch.strategy.inferenceEngine.c.a mStaticConfigStrategy;
    private static volatile LiveStrategyManager sInstance;
    private com.ss.videoarch.strategy.a mAppInfoBundle;
    private Context mContext;
    private b mFunctionStartPTYInit;
    public JSONObject mInitInfo;
    private ThreadPoolExecutor mThreadPool;
    private final int DEFAULT_TIME_OUT = 5000;
    private final long DEFAULT_START_UP_DELAY = 0;
    private long mTTLMs = TTL_MIN_THRES;
    private long mLastSessionTime = 0;
    private long mDelayTime = 0;
    private int mCount = 0;
    private long mStartUpDelay = 0;
    private boolean mIsRunning = false;
    private e.a mSettingsListener = null;
    private Boolean mRetryFlag = false;
    private Boolean mStaticConfigInitFlag = false;
    private IFunctionCalledByStrategyEngine mEngine = null;
    private a.d mOnParseDnsCompletionListener = new a.d() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.1
        @Override // com.ss.videoarch.strategy.inferenceEngine.b.a.d
        public void a(final String str) {
            if (LiveStrategyManager.this.mEnablePerformanceOptimization == 1) {
                LiveStrategyManager.this.mHandler.post(new Runnable() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        c.a().b().a(str, LiveStrategyManager.this.mHandler);
                    }
                });
            } else {
                c.a().b().a(str);
            }
        }
    };
    private a.c mOnDoPreconnectListener = new a.c() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.2
        @Override // com.ss.videoarch.strategy.inferenceEngine.b.a.c
        public void a(String str, String str2) {
            if (LiveStrategyManager.mLiveIOEngine != null) {
                LiveStrategyManager.mLiveIOEngine.a(str, str2);
            }
            if (LiveStrategyManager.this.mEnableLSHotDomainPrecon == 1) {
                com.ss.videoarch.strategy.inferenceEngine.networkStrategy.a.a().a(str, str2);
            }
        }
    };
    private a.b mLSPreconnListener = new a.b() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.3
        @Override // com.ss.videoarch.strategy.inferenceEngine.networkStrategy.a.b
        public String a(String str) {
            if (LiveStrategyManager.mDnsOptimizer == null) {
                Log.w(LiveStrategyManager.TAG, "Dns optimizer is null");
                return null;
            }
            JSONObject a2 = LiveStrategyManager.mDnsOptimizer.a(str);
            if (a2 == null) {
                return null;
            }
            Log.w(LiveStrategyManager.TAG, " LSPreconn did get dns optimizer info " + a2);
            if (a2.has("Ip")) {
                return a2.optString("Ip");
            }
            Log.w(LiveStrategyManager.TAG, " LSPreconn didn't get ip for:" + str);
            return "";
        }
    };
    public Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: com.ss.videoarch.strategy.LiveStrategyManager.4
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message != null) {
                int i = message.what;
                if (i != 1024) {
                    if (i != 1026) {
                        return;
                    }
                    LiveStrategyManager.this.mThreadPool.submit(new Runnable() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (LiveStrategyManager.this.mFunctionStartPTYInit != null) {
                                Log.d(LiveStrategyManager.TAG, "functionCalledResult:" + Boolean.valueOf(LiveStrategyManager.this.mFunctionStartPTYInit.a()));
                            }
                        }
                    });
                } else if (LiveStrategyManager.this.mEnableDnsOptimizer == 1 && LiveStrategyManager.mDnsOptimizer != null) {
                    LiveStrategyManager.mDnsOptimizer.a(LiveStrategyManager.this.mOnParseDnsCompletionListener, (String) null);
                } else {
                    c.a().b().a((String) null);
                }
            }
        }
    };
    private int mEnableDnsOptimizer = -1;
    private int mEnableUseIpv6 = -1;
    private int mEnableHttpDns = -1;
    private int mSendHttpDnsByLocalDnsTimeout = -1;
    private int mEnableDomainType = 2;
    private long mLocalDnsTimeOut = 1;
    private int mEnableStaticConfigDecison = -1;
    private int mEnableStartPlayBuffer = -1;
    private int mEnableNetConnectionTypeStrategy = -1;
    private int mEnablePerformanceOptimization = -1;
    private int mEnableOpenPreconnect = -1;
    private int mEnableLiveIO = -1;
    private boolean mStartLiveIOPreconnect = false;
    private int mEnableIPV6Probe = -1;
    private int mEnableListenerThread = -1;
    private int mEnableRefresh = -1;
    private int mEnableThreadTimeOut = -1;
    private int mEnableLSHotDomainPrecon = -1;
    private int mEnableSR = -1;
    private int mEnableTransParams = -1;
    private int mEnableSimulateLocalDNSFail = -1;
    private long mSimulateLocalDNSTimeout = 5000;
    private int mEnableUsePTY = -1;
    private int mEnableInitPtyByStrategy = -1;
    private String mTransParamsDefaultBandWidth = "";
    private int mEnableLSRoomPrecon = -1;
    private int mEnablePreconnUDPProbe = -1;
    private com.ss.videoarch.strategy.b_.a_.a mStaticConfigSettings = null;
    private final PluginBroadcastReceiver networkReceiver = new PluginBroadcastReceiver() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.5
        public void onReceive(Context context, Intent intent) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            if (!isInitialStickyBroadcast() && "android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                if (!LiveStrategyManager.access$600(context2)) {
                    if (LiveStrategyManager.mDnsOptimizer == null || !LiveStrategyManager.mDnsOptimizer.b) {
                        return;
                    }
                    LiveStrategyManager.this.mHandler.removeMessages(1024);
                    LiveStrategyManager.this.mHandler.post(new Runnable() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            LiveStrategyManager.mDnsOptimizer.b();
                            LiveStrategyManager.mDnsOptimizer.x = true;
                        }
                    });
                    return;
                }
                if (LiveStrategyManager.mDnsOptimizer != null && LiveStrategyManager.mDnsOptimizer.b) {
                    LiveStrategyManager.this.mHandler.removeMessages(1024);
                    LiveStrategyManager.this.mHandler.post(new Runnable() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.5.2
                        @Override // java.lang.Runnable
                        public void run() {
                            LiveStrategyManager.mDnsOptimizer.b();
                            LiveStrategyManager.mDnsOptimizer.x = true;
                            LiveStrategyManager.mDnsOptimizer.o = false;
                            LiveStrategyManager.mDnsOptimizer.p = -1;
                            LiveStrategyManager.mDnsOptimizer.a(LiveStrategyManager.this.mOnParseDnsCompletionListener, (String) null);
                        }
                    });
                }
                if (LiveStrategyManager.mLiveIOEngine != null) {
                    LiveStrategyManager.mLiveIOEngine.b();
                }
            }
        }
    };

    private native void nativeCreate();

    private native String nativeGetConfigAndStrategyBundle(int i, String str);

    private native double nativeGetDoubleConfigAndStrategyByKey(int i, double d2, String str);

    private native float nativeGetFloatConfigAndStrategyByKey(int i, float f2, String str);

    private native int nativeGetIntConfigAndStrategyByKey(int i, int i2, String str);

    private native Object nativeGetJObjectConfigAndStrategyByKey(int i, JSONObject jSONObject, String str);

    private native long nativeGetLongConfigAndStrategyByKey(int i, long j, String str);

    private native String nativeGetStringConfigAndStrategyByKey(int i, String str, String str2);

    private native void nativeSetStreamInfo(String str);

    private native void nativeStart();

    private native void nativeStop();

    private native void nativeStopSession(JSONObject jSONObject);

    public <T> T getInfo(String str, T t) {
        return null;
    }

    static /* synthetic */ int access$1706(LiveStrategyManager liveStrategyManager) {
        int i = liveStrategyManager.mCount - 1;
        liveStrategyManager.mCount = i;
        return i;
    }

    static /* synthetic */ int access$1708(LiveStrategyManager liveStrategyManager) {
        int i = liveStrategyManager.mCount;
        liveStrategyManager.mCount = i + 1;
        return i;
    }

    static /* synthetic */ boolean access$600(Context context) {
        return isNetworkAvailable((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    static {
        List asList = Arrays.asList("livestrategy");
        ArrayList arrayList = new ArrayList();
        mLibraryList = arrayList;
        arrayList.addAll(asList);
        Iterator<String> it = mLibraryList.iterator();
        while (it.hasNext()) {
            mLoadSoSuccess = loadLibrary((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"));
        }
        if (mLoadLibraryTime == -1) {
            mLoadLibraryTime = System.currentTimeMillis();
        }
    }

    public static LiveStrategyManager inst() {
        if (sInstance == null) {
            synchronized (LiveStrategyManager.class) {
                if (sInstance == null) {
                    sInstance = new LiveStrategyManager();
                }
            }
        }
        return sInstance;
    }

    private static boolean isNetworkAvailable(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getSystemService("connectivity"), ConnectivityManager.class, "com.byted.broadcast.lite");
            if (connectivityManager == null || (activeNetworkInfo = NetWorkUtilsHook.getActiveNetworkInfo(connectivityManager, "com.byted.broadcast.lite")) == null) {
                return false;
            }
            return activeNetworkInfo.isConnected();
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public void init(Context context, JSONObject jSONObject) throws Exception {
        this.mContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        if (mLoadSoSuccess) {
            nativeCreate();
        }
        if (jSONObject != null) {
            this.mInitInfo = jSONObject;
            if (jSONObject.has("host_aid") && (TextUtils.equals(jSONObject.optString("host_aid"), "1233") || TextUtils.equals(jSONObject.optString("host_aid"), "1180"))) {
                REAL_SDK_APP_ID = SDK_APP_ID_OVERSEA;
            }
        }
        if (this.mSettingsListener == null) {
            this.mSettingsListener = new e.a() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.6
                @Override // com.ss.videoarch.strategy.b_.e.a
                public void a(com.ss.videoarch.strategy.b_.a_.a aVar, String str) {
                    if (str != null) {
                        if (LiveStrategyManager.this.mEnableDnsOptimizer != 1 || LiveStrategyManager.mDnsOptimizer == null) {
                            return;
                        }
                        LiveStrategyManager.mDnsOptimizer.a(aVar, str);
                        return;
                    }
                    LiveStrategyManager.this.updateGlobalSettings(aVar);
                }
            };
            c.a().b().a(this.mSettingsListener);
        }
        ThreadPoolExecutor c = c.a().c();
        if (c == null) {
            PThreadPoolExecutor pThreadPoolExecutor = new PThreadPoolExecutor(2, 2, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a());
            this.mThreadPool = pThreadPoolExecutor;
            pThreadPoolExecutor.allowCoreThreadTimeOut(true);
            return;
        }
        this.mThreadPool = c;
    }

    private static boolean loadLibrary(String str) {
        try {
            com.ss.videoarch.strategy.utils.a.a(str);
            Log.d(TAG, "load library: " + str + ".so success");
            return true;
        } catch (Throwable th) {
            Log.e(TAG, "load library: " + str + ".so fail! " + th.getMessage());
            return false;
        }
    }

    public void start() {
        com.ss.videoarch.strategy.c.a aVar;
        if (this.mIsRunning) {
            Log.w(TAG, "livestrategy is already running");
            return;
        }
        this.mIsRunning = true;
        Log.w(TAG, "start livestrategy");
        ZeusTransformUtils.registerReceiver(this.mContext, this.networkReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"), "com.byted.broadcast.lite");
        initBySettingsBuddle();
        if (this.mEnableDnsOptimizer == 1) {
            Log.w(TAG, "enable dns optimizer");
            com.ss.videoarch.strategy.inferenceEngine.b.a aVar2 = new com.ss.videoarch.strategy.inferenceEngine.b.a(this.mOnParseDnsCompletionListener, this.mEnableThreadTimeOut);
            mDnsOptimizer = aVar2;
            aVar2.u = (int) (System.currentTimeMillis() - mLoadLibraryTime);
            mDnsOptimizer.f1357d = this.mEnableHttpDns;
            mDnsOptimizer.f1360g = this.mSendHttpDnsByLocalDnsTimeout;
            mDnsOptimizer.c = this.mEnableUseIpv6;
            mDnsOptimizer.h = this.mEnableDomainType;
            mDnsOptimizer.i = this.mLocalDnsTimeOut;
            mDnsOptimizer.l = this.mEnableOpenPreconnect;
            mDnsOptimizer.j = this.mEnablePerformanceOptimization;
            mDnsOptimizer.m = this.mEnableListenerThread;
            mDnsOptimizer.n = this.mEnableRefresh;
            mDnsOptimizer.z = this.mEnableSimulateLocalDNSFail;
            mDnsOptimizer.A = this.mSimulateLocalDNSTimeout;
            if (this.mEnableOpenPreconnect == 1) {
                mDnsOptimizer.a(this.mOnDoPreconnectListener);
                if (this.mEnableLiveIO == 1) {
                    com.ss.videoarch.strategy.a_.a.a aVar3 = new com.ss.videoarch.strategy.a_.a.a(this.mEngine);
                    mLiveIOEngine = aVar3;
                    aVar3.a(this.mAppInfoBundle);
                    mLiveIOEngine.a(this.mContext.getFilesDir().getAbsolutePath() + "/pullstream.scfg");
                }
                if (this.mEnableLSHotDomainPrecon == 1 || this.mEnableLSRoomPrecon == 1) {
                    com.ss.videoarch.strategy.inferenceEngine.networkStrategy.a.a().a(this.mLSPreconnListener);
                    com.ss.videoarch.strategy.inferenceEngine.networkStrategy.a.a().a(this.mContext, this.mAppInfoBundle);
                }
            }
            mDnsOptimizer.f1358e = this.mEnableIPV6Probe;
        }
        if (this.mEnableSR == 1) {
            com.ss.videoarch.strategy.inferenceEngine.a.a aVar4 = new com.ss.videoarch.strategy.inferenceEngine.a.a();
            mSRPredictEngine = aVar4;
            aVar4.a(this.mAppInfoBundle);
        }
        mStaticConfigStrategy = new com.ss.videoarch.strategy.inferenceEngine.c.a();
        Log.w(TAG, "enable static config strategy");
        if (this.mEnableUsePTY == 1) {
            Log.w(TAG, "enable pitaya");
            com.ss.videoarch.strategy.c.a aVar5 = new com.ss.videoarch.strategy.c.a(this.mInitInfo, REAL_SDK_APP_ID);
            mPitayaWrapper = aVar5;
            aVar5.c = this.mEnableInitPtyByStrategy;
        }
        if (this.mEnablePerformanceOptimization == 1) {
            this.mThreadPool.execute(new Runnable() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.7
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    LiveStrategyManager.this.createHandleForChildThread();
                    if (LiveStrategyManager.mDnsOptimizer != null) {
                        LiveStrategyManager.mDnsOptimizer.a(LiveStrategyManager.this.mHandler);
                    }
                    if (LiveStrategyManager.this.mEnableSR == 1 && LiveStrategyManager.mSRPredictEngine != null) {
                        LiveStrategyManager.mSRPredictEngine.a(LiveStrategyManager.this.mHandler);
                    }
                    if (LiveStrategyManager.this.mEnableUsePTY == 1 && LiveStrategyManager.mPitayaWrapper != null) {
                        LiveStrategyManager.mPitayaWrapper.a(LiveStrategyManager.this.mHandler);
                        LiveStrategyManager.mPitayaWrapper.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveStrategyManager.this.mContext, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LiveStrategyManager.this.mAppInfoBundle);
                    }
                    if (LiveStrategyManager.this.mStartUpDelay != 0) {
                        try {
                            Thread.sleep(LiveStrategyManager.this.mStartUpDelay);
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                        }
                    }
                    c.a().b().a((String) null, LiveStrategyManager.this.mHandler);
                    Looper.loop();
                }
            });
        } else {
            if (this.mEnableUsePTY == 1 && (aVar = mPitayaWrapper) != null) {
                aVar.a(this.mHandler);
                mPitayaWrapper.a(this.mContext, this.mAppInfoBundle);
            }
            c.a().b().a((String) null);
        }
        if (mLoadSoSuccess) {
            nativeStart();
        }
    }

    public void createHandleForChildThread() {
        this.mHandler = new Handler(Looper.myLooper()) { // from class: com.ss.videoarch.strategy.LiveStrategyManager.8
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                com.ss.videoarch.strategy.inferenceEngine.c.a_.a aVar;
                if (message != null) {
                    switch (message.what) {
                        case 1024:
                            if (LiveStrategyManager.this.mEnablePerformanceOptimization != 1) {
                                if (LiveStrategyManager.this.mEnableDnsOptimizer == 1 && LiveStrategyManager.mDnsOptimizer != null) {
                                    LiveStrategyManager.mDnsOptimizer.a(LiveStrategyManager.this.mOnParseDnsCompletionListener, (String) null);
                                    return;
                                } else {
                                    c.a().b().a((String) null);
                                    return;
                                }
                            }
                            long currentTimeMillis = System.currentTimeMillis();
                            if (LiveStrategyManager.mStaticConfigStrategy != null && LiveStrategyManager.mStaticConfigStrategy.j != null && (aVar = (com.ss.videoarch.strategy.inferenceEngine.c.a_.a) ZeusTransformUtils.preCheckCast(LiveStrategyManager.mStaticConfigStrategy.l.get(LiveStrategyManager.mStaticConfigStrategy.j), com.ss.videoarch.strategy.inferenceEngine.c.a_.a.class, "com.byted.broadcast.lite")) != null) {
                                LiveStrategyManager.this.mLastSessionTime = aVar.f1373d;
                            }
                            if ((currentTimeMillis - LiveStrategyManager.this.mLastSessionTime) - (LiveStrategyManager.this.mTTLMs + LiveStrategyManager.this.mDelayTime) > 0) {
                                LiveStrategyManager.access$1708(LiveStrategyManager.this);
                            } else {
                                LiveStrategyManager liveStrategyManager = LiveStrategyManager.this;
                                liveStrategyManager.mCount = Math.max(LiveStrategyManager.access$1706(liveStrategyManager), 0);
                            }
                            LiveStrategyManager.this.mDelayTime = Math.min(r8.mCount * LiveStrategyManager.this.mCount, 10) * 60 * 1000;
                            LiveStrategyManager.this.mHandler.postDelayed(new Runnable() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.8.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (LiveStrategyManager.this.mEnableDnsOptimizer == 1 && LiveStrategyManager.mDnsOptimizer != null) {
                                        LiveStrategyManager.mDnsOptimizer.a(LiveStrategyManager.this.mOnParseDnsCompletionListener, (String) null);
                                    } else {
                                        c.a().b().a((String) null, LiveStrategyManager.this.mHandler);
                                    }
                                }
                            }, LiveStrategyManager.this.mDelayTime);
                            return;
                        case 1025:
                            if (LiveStrategyManager.mSRPredictEngine != null) {
                                LiveStrategyManager.mSRPredictEngine.b(false);
                                return;
                            }
                            return;
                        case 1026:
                            LiveStrategyManager.this.mThreadPool.submit(new Runnable() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.8.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (LiveStrategyManager.this.mFunctionStartPTYInit != null) {
                                        Log.d(LiveStrategyManager.TAG, "functionCalledResult:" + Boolean.valueOf(LiveStrategyManager.this.mFunctionStartPTYInit.a()));
                                    }
                                }
                            });
                            return;
                        default:
                            return;
                    }
                }
            }
        };
    }

    public void stop() {
        if (this.mIsRunning) {
            this.mIsRunning = false;
            this.mStaticConfigInitFlag = false;
            this.mHandler.removeMessages(1024);
            this.mHandler.removeMessages(1025);
            this.mHandler.removeMessages(1026);
            ZeusTransformUtils.unregisterReceiver(this.mContext, this.networkReceiver, "com.byted.broadcast.lite");
            if (mDnsOptimizer != null) {
                this.mHandler.post(new Runnable() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.9
                    @Override // java.lang.Runnable
                    public void run() {
                        LiveStrategyManager.mDnsOptimizer.c();
                    }
                });
            }
            if (this.mSettingsListener != null) {
                c.a().b().b(this.mSettingsListener);
                this.mSettingsListener = null;
            }
            if (mLoadSoSuccess) {
                nativeStop();
            }
        }
    }

    public void initBySettingsBuddle() {
        com.ss.videoarch.strategy.a aVar = this.mAppInfoBundle;
        if (aVar != null) {
            this.mEnableDnsOptimizer = ((Integer) ZeusTransformUtils.preCheckCast(aVar.a("live_stream_open_optimizer_enable", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            this.mEnableUseIpv6 = ((Integer) ZeusTransformUtils.preCheckCast(this.mAppInfoBundle.a("live_stream_strategy_enable_ipv6", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            this.mEnableHttpDns = ((Integer) ZeusTransformUtils.preCheckCast(this.mAppInfoBundle.a("live_stream_strategy_enable_httpdns", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            this.mSendHttpDnsByLocalDnsTimeout = ((Integer) ZeusTransformUtils.preCheckCast(this.mAppInfoBundle.a("live_stream_strategy_send_httpdns_by_localdns_timeout", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            this.mEnableDomainType = ((Integer) ZeusTransformUtils.preCheckCast(this.mAppInfoBundle.a("live_stream_strategy_enable_domain_type", 2), Integer.class, "com.byted.broadcast.lite")).intValue();
            this.mLocalDnsTimeOut = ((Long) ZeusTransformUtils.preCheckCast(this.mAppInfoBundle.a("live_stream_strategy_localdns_timeout", 5000L), Long.class, "com.byted.broadcast.lite")).longValue();
            this.mEnableStaticConfigDecison = ((Integer) ZeusTransformUtils.preCheckCast(this.mAppInfoBundle.a("live_stream_strategy_enable_flv_strategy", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            this.mEnableStartPlayBuffer = ((Integer) ZeusTransformUtils.preCheckCast(this.mAppInfoBundle.a("live_stream_strategy_enable_play_buffer", 1), Integer.class, "com.byted.broadcast.lite")).intValue();
            this.mEnableNetConnectionTypeStrategy = ((Integer) ZeusTransformUtils.preCheckCast(this.mAppInfoBundle.a("live_stream_strategy_enable_net_connection", 1), Integer.class, "com.byted.broadcast.lite")).intValue();
            this.mEnablePerformanceOptimization = ((Integer) ZeusTransformUtils.preCheckCast(this.mAppInfoBundle.a("live_stream_strategy_enable_performance_optimization", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            this.mStartUpDelay = ((Long) ZeusTransformUtils.preCheckCast(this.mAppInfoBundle.a("live_stream_strategy_start_up_delay", 0L), Long.class, "com.byted.broadcast.lite")).longValue();
            this.mEnableOpenPreconnect = ((Integer) ZeusTransformUtils.preCheckCast(this.mAppInfoBundle.a("live_stream_strategy_enable_open_preconnect", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            this.mEnableLiveIO = ((Integer) ZeusTransformUtils.preCheckCast(this.mAppInfoBundle.a("live_sdk_enable_liveio", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            this.mEnableIPV6Probe = ((Integer) ZeusTransformUtils.preCheckCast(this.mAppInfoBundle.a("live_stream_strategy_enable_ipv6_probe", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            this.mEnableListenerThread = ((Integer) ZeusTransformUtils.preCheckCast(this.mAppInfoBundle.a("live_stream_strategy_enable_listener", 1), Integer.class, "com.byted.broadcast.lite")).intValue();
            this.mEnableRefresh = ((Integer) ZeusTransformUtils.preCheckCast(this.mAppInfoBundle.a("live_stream_strategy_enable_refresh", 1), Integer.class, "com.byted.broadcast.lite")).intValue();
            this.mEnableThreadTimeOut = ((Integer) ZeusTransformUtils.preCheckCast(this.mAppInfoBundle.a("live_stream_strategy_enable_thread_timeout", 1), Integer.class, "com.byted.broadcast.lite")).intValue();
            this.mEnableLSHotDomainPrecon = ((Integer) ZeusTransformUtils.preCheckCast(this.mAppInfoBundle.a("live_stream_strategy_enable_hot_domain_precnn", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            this.mEnableLSRoomPrecon = ((Integer) ZeusTransformUtils.preCheckCast(this.mAppInfoBundle.a("live_stream_strategy_enable_room_info_precnn", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            this.mEnablePreconnUDPProbe = ((Integer) ZeusTransformUtils.preCheckCast(this.mAppInfoBundle.a("live_stream_strategy_enable_precnn_probe", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            this.mEnableSR = ((Integer) ZeusTransformUtils.preCheckCast(this.mAppInfoBundle.a("live_sdk_super_resolution_enable", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            this.mEnableTransParams = ((Integer) ZeusTransformUtils.preCheckCast(this.mAppInfoBundle.a("live_stream_strategy_enable_trans_params", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            this.mTransParamsDefaultBandWidth = (String) ZeusTransformUtils.preCheckCast(this.mAppInfoBundle.a("live_stream_strategy_trans_params_default_bandwidth", ""), String.class, "com.byted.broadcast.lite");
            this.mEnableSimulateLocalDNSFail = ((Integer) ZeusTransformUtils.preCheckCast(this.mAppInfoBundle.a("live_stream_strategy_enable_simulate_localdns_fail", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            this.mSimulateLocalDNSTimeout = ((Long) ZeusTransformUtils.preCheckCast(this.mAppInfoBundle.a("live_stream_strategy_simulate_localdns_timeout", 5000L), Long.class, "com.byted.broadcast.lite")).longValue();
            this.mEnableUsePTY = ((Integer) ZeusTransformUtils.preCheckCast(this.mAppInfoBundle.a("live_stream_strategy_enable_use_pty", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            this.mEnableInitPtyByStrategy = ((Integer) ZeusTransformUtils.preCheckCast(this.mAppInfoBundle.a("live_stream_enable_init_pty_by_strategy", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        }
    }

    public void notifyInfo(int i, int i2, String str) {
        com.ss.videoarch.strategy.a_.a.a aVar;
        if (i == 2 && i2 == 0 && (aVar = mLiveIOEngine) != null) {
            aVar.b(str);
        }
    }

    public void setAppInfoBundle(com.ss.videoarch.strategy.a aVar) {
        this.mAppInfoBundle = (com.ss.videoarch.strategy.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.videoarch.strategy.a_.class, "com.byted.broadcast.lite");
    }

    public <T> T getAppInfoForKey(String str, T t) {
        com.ss.videoarch.strategy.a aVar = this.mAppInfoBundle;
        return (aVar == null || str == null) ? t : (T) aVar.a(str, t);
    }

    public int getIntValue(int i, int i2) {
        String str;
        switch (i) {
            case 9:
                str = "min_start_play_buffer";
                break;
            case 10:
                str = "max_start_play_buffer";
                break;
            case 11:
                str = "attenuation_time_offset";
                break;
            default:
                str = null;
                break;
        }
        return ((Integer) ZeusTransformUtils.preCheckCast(getAppInfoForKey(str, Integer.valueOf(i2)), Integer.class, "com.byted.broadcast.lite")).intValue();
    }

    public long getInt64Value(String str, long j) {
        return ((Long) ZeusTransformUtils.preCheckCast(getAppInfoForKey(str, Long.valueOf(j)), Long.class, "com.byted.broadcast.lite")).longValue();
    }

    public float getFloatValue(int i, float f2) {
        try {
            return ((Float) ZeusTransformUtils.preCheckCast(getAppInfoForKey(i != 12 ? null : "attenuation_coefficient", Float.valueOf(f2)), Float.class, "com.byted.broadcast.lite")).floatValue();
        } catch (Exception unused) {
            return f2;
        }
    }

    public void setRoomInfo(String str, int i, long j) {
        if (mLoadSoSuccess && i == 50 && this.mEnableLSRoomPrecon == 1) {
            com.ss.videoarch.strategy.inferenceEngine.networkStrategy.a.a().a(str);
        }
    }

    public void setStreamInfo(String str, String str2, String str3) {
        if (mLoadSoSuccess) {
            nativeSetStreamInfo(str3);
        }
    }

    public void triggerSRPredict(JSONObject jSONObject) {
        com.ss.videoarch.strategy.inferenceEngine.a.a aVar = mSRPredictEngine;
        if (aVar != null) {
            aVar.c(jSONObject);
        }
    }

    public void setFunctionStartPTYInit(b bVar) {
        this.mFunctionStartPTYInit = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
    }

    public void stopSession(JSONObject jSONObject) {
        com.ss.videoarch.strategy.inferenceEngine.c.a aVar = mStaticConfigStrategy;
        if (aVar != null) {
            aVar.a(jSONObject, this.mEnableTransParams);
        }
        if (mLoadSoSuccess) {
            nativeStopSession(jSONObject);
        }
        com.ss.videoarch.strategy.inferenceEngine.a.a aVar2 = mSRPredictEngine;
        if (aVar2 != null) {
            aVar2.b(jSONObject);
        }
    }

    public void setSupportSRScene(boolean z) {
        com.ss.videoarch.strategy.inferenceEngine.a.a aVar = mSRPredictEngine;
        if (aVar != null) {
            aVar.a(z);
        }
    }

    public void setIFunctionCalledByStrategyEngine(IFunctionCalledByStrategyEngine iFunctionCalledByStrategyEngine) {
        IFunctionCalledByStrategyEngine iFunctionCalledByStrategyEngine2 = (IFunctionCalledByStrategyEngine) ZeusTransformUtils.wrapperContextForParams(iFunctionCalledByStrategyEngine, IFunctionCalledByStrategyEngine.class, "com.byted.broadcast.lite");
        Log.d(TAG, "setIFunctionCalledByStrategyEngine, engine: " + iFunctionCalledByStrategyEngine2);
        this.mEngine = iFunctionCalledByStrategyEngine2;
        if (mLiveIOEngine != null) {
            Log.w(TAG, "set liveio engine");
            mLiveIOEngine.a(iFunctionCalledByStrategyEngine2);
        }
    }

    public String getConfigAndStrategyBundle(int i, String str) {
        com.ss.videoarch.strategy.b_.a_.a aVar;
        JSONObject b;
        if (!this.mIsRunning) {
            return null;
        }
        String str2 = i != 0 ? i != 1 ? null : "1" : "2";
        if (str2 == null || (aVar = this.mStaticConfigSettings) == null || (b = aVar.b(str2)) == null) {
            return null;
        }
        return b.toString();
    }

    public <T> T getConfigAndStrategyByKeyStr(int i, String str, T t, String str2) {
        com.ss.videoarch.strategy.b_.a_.a aVar;
        T t2;
        if (!this.mIsRunning) {
            return t;
        }
        String str3 = null;
        if (i == 0) {
            str3 = "2";
        } else if (i == 1) {
            str3 = "1";
        }
        return (str3 == null || (aVar = this.mStaticConfigSettings) == null || (t2 = (T) aVar.a(str3, str)) == null) ? t : JSONObject.class.equals(t2.getClass()) ? (T) t2.toString() : t2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v29, types: [org.json.JSONObject, T] */
    public <T> T getConfigAndStrategyByKeyInt(int i, int i2, T t, String str) {
        JSONObject jSONObject;
        com.ss.videoarch.strategy.inferenceEngine.c.a aVar;
        com.ss.videoarch.strategy.inferenceEngine.c.a aVar2;
        com.ss.videoarch.strategy.c.a aVar3;
        com.ss.videoarch.strategy.b_.a_.a aVar4;
        if (!this.mIsRunning) {
            if (i2 != 13) {
                return t;
            }
            var r6 = (T) new JSONObject();
            try {
                r6.put("StartStrategySDKCost", -1);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return r6;
        }
        String str2 = i != 0 ? i != 1 ? null : "1" : "2";
        if (str2 == null || (aVar4 = this.mStaticConfigSettings) == null) {
            jSONObject = null;
        } else {
            jSONObject = aVar4.b(str2);
            if (jSONObject == null) {
                return t;
            }
        }
        com.ss.videoarch.strategy.a aVar5 = this.mAppInfoBundle;
        String str3 = aVar5 != null ? (String) ZeusTransformUtils.preCheckCast(aVar5.a("TTNet_NQE_INFO", ""), String.class, "com.byted.broadcast.lite") : null;
        switch (i2) {
            case 12:
                return (this.mEnableStaticConfigDecison == 1 && (aVar = mStaticConfigStrategy) != null && this.mEnableStartPlayBuffer == 1) ? (T) aVar.a((com.ss.videoarch.strategy.inferenceEngine.c.a) ZeusTransformUtils.preCheckCast(t, Long.class, "com.byted.broadcast.lite"), str, jSONObject, str3) : t;
            case 13:
                com.ss.videoarch.strategy.inferenceEngine.b.a aVar6 = mDnsOptimizer;
                return aVar6 != null ? (T) aVar6.a(str) : t;
            case 14:
                return (this.mEnableStaticConfigDecison == 1 && (aVar2 = mStaticConfigStrategy) != null && this.mEnableNetConnectionTypeStrategy == 1) ? (T) aVar2.b(jSONObject, str3) : t;
            case 15:
                com.ss.videoarch.strategy.a_.a.a aVar7 = mLiveIOEngine;
                if (aVar7 == null) {
                    return t;
                }
                T t2 = (T) aVar7.c(str);
                if (this.mStartLiveIOPreconnect) {
                    return t2;
                }
                this.mStartLiveIOPreconnect = true;
                return t2;
            case 16:
                com.ss.videoarch.strategy.inferenceEngine.b.a aVar8 = mDnsOptimizer;
                return aVar8 != null ? (T) Integer.valueOf(aVar8.a(0, ((Integer) ZeusTransformUtils.preCheckCast(t, Integer.class, "com.byted.broadcast.lite")).intValue())) : t;
            case 17:
                com.ss.videoarch.strategy.inferenceEngine.b.a aVar9 = mDnsOptimizer;
                if (aVar9 != null) {
                    t = (T) Integer.valueOf(aVar9.a(1, ((Integer) ZeusTransformUtils.preCheckCast(t, Integer.class, "com.byted.broadcast.lite")).intValue()));
                }
                if (this.mEnablePreconnUDPProbe != 1) {
                    return t;
                }
                T t3 = (T) Integer.valueOf(com.ss.videoarch.strategy.inferenceEngine.networkStrategy.a.a().b() ? 1 : 0);
                Log.d(TAG, "LSPreconn UDPProbe result: " + t3);
                return t3;
            case 18:
                return (T) str3;
            case 19:
                com.ss.videoarch.strategy.inferenceEngine.a.a aVar10 = mSRPredictEngine;
                return aVar10 != null ? (T) aVar10.a() : t;
            case 20:
                if (mStaticConfigStrategy == null || this.mEnableTransParams != 1) {
                    return t;
                }
                if (this.mEnableUsePTY == 1 && (aVar3 = mPitayaWrapper) != null && aVar3.a()) {
                    return (T) mStaticConfigStrategy.a(str3, str, true, mPitayaWrapper);
                }
                return (T) mStaticConfigStrategy.a(str3, str, false, mPitayaWrapper);
            default:
                return t;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateGlobalSettings(com.ss.videoarch.strategy.b_.a_.a aVar) {
        com.ss.videoarch.strategy.inferenceEngine.b.a aVar2;
        this.mStaticConfigSettings = aVar;
        if (mStaticConfigStrategy != null && !this.mStaticConfigInitFlag.booleanValue()) {
            updateStaticConfigStrategy();
        }
        com.ss.videoarch.strategy.inferenceEngine.a.a aVar3 = mSRPredictEngine;
        if (aVar3 != null) {
            aVar3.a(this.mStaticConfigSettings);
        }
        long j = aVar.f1333d * 1000;
        long j2 = TTL_MIN_THRES;
        if (j >= TTL_MIN_THRES) {
            j2 = aVar.f1333d * 1000;
        }
        this.mTTLMs = j2;
        if (this.mEnableDnsOptimizer == 1 && (aVar2 = mDnsOptimizer) != null) {
            aVar2.a(this.mStaticConfigSettings, (String) null);
        }
        this.mHandler.removeMessages(1024);
        this.mHandler.sendEmptyMessageDelayed(1024, this.mTTLMs);
    }

    private void updateStaticConfigStrategy() {
        com.ss.videoarch.strategy.b_.a_.a aVar = this.mStaticConfigSettings;
        if (aVar != null) {
            JSONObject b = aVar.b("2");
            if (this.mEnableStaticConfigDecison == 1) {
                mStaticConfigStrategy.a(b);
            }
            if (this.mEnableTransParams == 1) {
                mStaticConfigStrategy.a(b, this.mTransParamsDefaultBandWidth);
            }
            this.mStaticConfigInitFlag = true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static class a implements ThreadFactory {
        private final ThreadGroup a;
        private final AtomicInteger b;
        private final String c;

        private a() {
            ThreadGroup threadGroup;
            this.b = new AtomicInteger(1);
            SecurityManager securityManager = System.getSecurityManager();
            if (securityManager != null) {
                threadGroup = securityManager.getThreadGroup();
            } else {
                threadGroup = Thread.currentThread().getThreadGroup();
            }
            this.a = threadGroup;
            this.c = "live-stream-strategy-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
            Thread thread = new Thread(this.a, runnable2, this.c + this.b.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 1) {
                thread.setPriority(1);
            }
            return thread;
        }
    }
}
