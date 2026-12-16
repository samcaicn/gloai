package com.ss.mediakit.medialoader;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.b.a.a;
import com.ss.android.ugc.dex.maindexslimming.annotation.MainDexIgnore;
import com.ss.mediakit.net.AVMDLDNSInfo;
import com.ss.mediakit.net.AVMDLDNSParser;
import com.ss.mediakit.net.AVMDLMultiNetwork;
import com.ss.mediakit.net.IPCache;
import com.ss.mediakit.vcnlib.VcnlibloadWrapper;
import com.ss.ttm.player.MediaFormat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class AVMDLDataLoader implements Handler.Callback {
    public static final int AVMDLCopyErrorFileCopyFailed = -5;
    public static final int AVMDLCopyErrorFileHaveHole = -6;
    public static final int AVMDLCopyErrorFileKeyNotCaching = -4;
    public static final int AVMDLCopyErrorInvalidParameter = -1;
    public static final int AVMDLCopyErrorMdlNotRunning = -2;
    public static final int AVMDLCopyErrorNotCached = -3;
    public static final int AVMDLErrorIsCreateTask = -1000;
    public static final int AVMDLErrorIsInvalidContentLenth = -2000;
    public static final int AVMDLErrorIsInvalidFileWrite = -5000;
    public static final int AVMDLErrorIsInvalidRequestInfo = -4000;
    public static final int AVMDLErrorIsStatusCodeMoreThan400 = -3000;
    public static final int AVMDLErrorIsStatusCodeMoreThan500 = -3001;
    public static final int AVMDLErrorIsTheSameKeyTask = -1001;
    public static final int AVMDLErrorIsTooManyTask = -1002;
    public static final int AVMDLLoaderTypeNone = 10000;
    public static final int AVMDLTaskStateStart = 1;
    public static final int AVMDLTaskStateStop = 2;
    public static final int AVMDLTaskTypeDownloadTask = 3;
    public static final int AVMDLTaskTypePlayTask = 1;
    public static final int AVMDLTaskTypePreloadTask = 2;
    public static final int AVMDLoaderTypeAliP2P = 5;
    public static final int AVMDLoaderTypeHttp = 0;
    public static final int AVMDLoaderTypeKsyP2P = 3;
    public static final int AVMDLoaderTypeOwnLiveVDP = 7;
    public static final int AVMDLoaderTypeOwnVDP = 2;
    public static final int AVMDLoaderTypeWsuP2P = 6;
    public static final int AVMDLoaderTypeXYVod = 1;
    public static final int AVMDLoaderTypeYFP2P = 4;
    public static final int IsCellular = 1;
    public static final int IsClose = 5;
    public static final int IsComplete = 3;
    public static final int IsDefault = 0;
    public static final int IsFail = 2;
    public static final int IsInit = 0;
    public static final int IsStart = 1;
    public static final int IsStop = 4;
    public static final int IsWifi = 2;
    public static final int KeyIsAccessCheckLevel = 3511;
    public static final int KeyIsAllowTryTheLastUrl = 7357;
    public static final int KeyIsAlogEnable = 7225;
    public static final int KeyIsAlogInfo = 14;
    public static final int KeyIsByteMediaNetLoaderCronetBufSizeKB = 7351;
    public static final int KeyIsCDNLog = 6;
    public static final int KeyIsCacheDirListsStr = 7399;
    public static final int KeyIsCheckContentTypeMethod = 7407;
    public static final int KeyIsCloseFileCache = 800;
    public static final int KeyIsCloseThreadPool = 7408;
    public static final int KeyIsConnectPoolStragetyValue = 7363;
    public static final int KeyIsControlCDNRangeType = 703;
    public static final int KeyIsCopyOperation = 23;
    public static final int KeyIsCustomUA = 8222;
    public static final int KeyIsDNSLog = 15;
    public static final int KeyIsDownloadDir = 7300;
    public static final int KeyIsDownloadEnd = 21;
    public static final int KeyIsDownloadSuspend = 22;
    public static final int KeyIsDownloaderLog = 19;
    public static final int KeyIsDownloaderLogTTNet = 16;
    public static final int KeyIsDynamicPreconnectConfigStr = 7501;
    public static final int KeyIsEnableByteMediaNetLoader = 7350;
    public static final int KeyIsEnableCacheReqRange = 7358;
    public static final int KeyIsEnableCellularUp = 8215;
    public static final int KeyIsEnableDynamicSocketTimeout = 7362;
    public static final int KeyIsEnableEarlyData = 8219;
    public static final int KeyIsEnableEventInfo = 9999;
    public static final int KeyIsEnableExternDNS = 700;
    public static final int KeyIsEnableFileCacheV2 = 7222;
    public static final int KeyIsEnableFileRingBuffer = 7228;
    public static final int KeyIsEnableIOManager = 7391;
    public static final int KeyIsEnableIpBucket = 901;
    public static final int KeyIsEnableLazyBufferpool = 7332;
    public static final int KeyIsEnableLoaderLogExtractUrls = 7405;
    public static final int KeyIsEnableLoaderPreempt = 2510;
    public static final int KeyIsEnableLoaderSeek = 7369;
    public static final int KeyIsEnableMultiDownloadPath = 7411;
    public static final int KeyIsEnableNetScheduler = 7342;
    public static final int KeyIsEnableNewBufferpool = 7334;
    public static final int KeyIsEnableP2PPreDown = 7340;
    public static final int KeyIsEnableP2PUpload = 11000;
    public static final int KeyIsEnablePlayInfoCache = 7339;
    public static final int KeyIsEnablePlayLog = 7341;
    public static final int KeyIsEnablePreconnect = 2508;
    public static final int KeyIsEnablePreloadReUse = 105;
    public static final int KeyIsEnableSessionReuse = 5511;
    public static final int KeyIsEnableSocketReuse = 701;
    public static final int KeyIsEnableSpeedPredict = 8220;
    public static final int KeyIsEnableStorageModule = 10000;
    public static final int KeyIsEnableSyncDnsForPcdn = 7226;
    public static final int KeyIsEnableThreadPoolCheckIdle = 7413;
    public static final int KeyIsEnableUseFileExtendLoaderBuffer = 7229;
    public static final int KeyIsEnableUseOriginalUrl = 7404;
    public static final int KeyIsErrorStateTrustTime = 902;
    public static final int KeyIsFileCacheProgress = 3;
    public static final int KeyIsFileDeleteSizeByUsedTime = 902;
    public static final int KeyIsFileKeyRule = 12000;
    public static final int KeyIsFirstRangeLeftThreshold = 7346;
    public static final int KeyIsForbidByPassCookie = 1510;
    public static final int KeyIsGetAllCacheSize = 100;
    public static final int KeyIsGetCacheInfo = 101;
    public static final int KeyIsGetCacheSize = 103;
    public static final int KeyIsGetCostLog = 1011;
    public static final int KeyIsGetCustomHttpHeader = 1509;
    public static final int KeyIsGetEnableHls = 9407;
    public static final int KeyIsGetIOManagerHandle = 7390;
    public static final int KeyIsGetIOManagerInterfaceVersion = 7402;
    public static final int KeyIsGetLoaderVersion = 11;
    public static final int KeyIsGetLocalAddr = 4;
    public static final int KeyIsGetMdlProtocolHandle = 7218;
    public static final int KeyIsGetPlayLog = 1010;
    public static final int KeyIsGetResStatus = 7231;
    public static final int KeyIsGetSpeedStatus = 7230;
    public static final int KeyIsGetVersionInfo = 830;
    public static final int KeyIsGlobalSpeedSample = 703;
    public static final int KeyIsHeartBeatLog = 70;
    public static final int KeyIsHiJackError = 701;
    public static final int KeyIsIOSpeedInfo = 5;
    public static final int KeyIsIgnorePlayInfo = 9400;
    public static final int KeyIsInitialSocketTimeout = 7360;
    public static final int KeyIsIsCheckPreloadLevel = 6512;
    public static final int KeyIsIsChecksumLevel = 1504;
    public static final int KeyIsIsDownloadSource = 1506;
    public static final int KeyIsIsEnableDownloaderLog = 7347;
    public static final int KeyIsIsEnableTTNetLoader = 7348;
    public static final int KeyIsIsEncryptVersion = 1505;
    public static final int KeyIsIsGetChecksumInfo = 1503;
    public static final int KeyIsIsMaxTlsVersion = 5512;
    public static final int KeyIsIsPreloadCancel = 7;
    public static final int KeyIsIsTestSpeedVersion = 1502;
    public static final int KeyIsLiveCacheThresholdHttpToP2p = 8006;
    public static final int KeyIsLiveCacheThresholdP2pToHttp = 8007;
    public static final int KeyIsLiveContainerString = 8021;
    public static final int KeyIsLiveEnableMdlProto = 8102;
    public static final int KeyIsLiveGetCurrentBitRate = 8004;
    public static final int KeyIsLiveGetLoaderType = 8103;
    public static final int KeyIsLiveGetP2pState = 8002;
    public static final int KeyIsLiveGetPlayCacheSec = 8003;
    public static final int KeyIsLiveLoaderEnable = 8100;
    public static final int KeyIsLiveLoaderP2pEnable = 8101;
    public static final int KeyIsLiveMaxTrySwitchP2pTimes = 8008;
    public static final int KeyIsLiveMobileDownloadAllow = 8011;
    public static final int KeyIsLiveMobileUploadAllow = 8010;
    public static final int KeyIsLivePlayInfoAudioMixingEnd = 8014;
    public static final int KeyIsLivePlayInfoAudioMixingStart = 8013;
    public static final int KeyIsLivePlayInfoIsPreview = 8016;
    public static final int KeyIsLivePlayInfoIsStreamReceived = 8015;
    public static final int KeyIsLiveRecvDataTimeout = 8012;
    public static final int KeyIsLiveSetLoaderType = 8000;
    public static final int KeyIsLiveSetP2pAllow = 8001;
    public static final int KeyIsLiveSetPrepareTask = 8017;
    public static final int KeyIsLiveSetTaskFinish = 8018;
    public static final int KeyIsLiveWaitP2pReadyThreshold = 8009;
    public static final int KeyIsLiveWatchDurationThreshold = 8005;
    public static final int KeyIsLoadMonitorMinAllowLoadSize = 7397;
    public static final int KeyIsLoadMonitorTimeInternal = 7396;
    public static final int KeyIsLoaderCacheSize = 9216;
    public static final int KeyIsLoaderEventCancel = 72;
    public static final int KeyIsLoaderEventCompleted = 73;
    public static final int KeyIsLoaderEventStart = 71;
    public static final int KeyIsLoaderEventUnKnown = 74;
    public static final int KeyIsLoaderFactoryP2PLevel = 8216;
    public static final int KeyIsLoaderFactoryP2PStragetyLevel = 8218;
    public static final int KeyIsLoaderFactoryXYLibValue = 8217;
    public static final int KeyIsLoaderTypeSwitch = 12;
    public static final int KeyIsMAXIPV4Num = 7331;
    public static final int KeyIsMAXIPV6Num = 7330;
    public static final int KeyIsMarkedFileIOSpeed = 1508;
    public static final int KeyIsMaxFileMemCacheNum = 5515;
    public static final int KeyIsMaxFileMemCacheSize = 5513;
    public static final int KeyIsMaxIpCountEachDomain = 900;
    public static final int KeyIsMaxIpNum = 8301;
    public static final int KeyIsMaxKeepAliveHostNum = 7364;
    public static final int KeyIsMaxLoaderLogNum = 7406;
    public static final int KeyIsMaxSocketReuseNum = 7361;
    public static final int KeyIsNeedNetworkSwitch = 901;
    public static final int KeyIsNetCacheDir = 5510;
    public static final int KeyIsNetSchedulerBlockAllNetErr = 7343;
    public static final int KeyIsNetSchedulerBlockDurationMs = 7345;
    public static final int KeyIsNetSchedulerBlockErrCount = 7344;
    public static final int KeyIsNetSchedulerConfigStr = 7403;
    public static final int KeyIsNetworkAccessType = 7219;
    public static final int KeyIsNetworkChanged = 7217;
    public static final int KeyIsNewBufferPoolGrowBlockCount = 7337;
    public static final int KeyIsNewBufferpoolBlockSize = 7335;
    public static final int KeyIsNewBufferpoolResidentSize = 7336;
    public static final int KeyIsNewPreloadLog = 1002;
    public static final int KeyIsNewProtocolLog = 1001;
    public static final int KeyIsNewProxyLog = 1000;
    public static final int KeyIsNewTaskLog = 1003;
    public static final int KeyIsNextDownloadThreshold = 2511;
    public static final int KeyIsOnLiveLoaderError = 9;
    public static final int KeyIsOwnLiveLoaderLog = 10;
    public static final int KeyIsOwnLiveLoaderLogSample = 11;
    public static final int KeyIsOwnVdpLog = 1;
    public static final int KeyIsP2PConfigStr = 8221;
    public static final int KeyIsP2PFirstRangeLoaderType = 7372;
    public static final int KeyIsP2PPredownPeerCount = 7359;
    public static final int KeyIsPlayInfoBufferingEnd = 7214;
    public static final int KeyIsPlayInfoBufferingStart = 7213;
    public static final int KeyIsPlayInfoCurrentBuffer = 7215;
    public static final int KeyIsPlayInfoLoadPercent = 7212;
    public static final int KeyIsPlayInfoPlayingPos = 7211;
    public static final int KeyIsPlayInfoRenderStart = 7210;
    public static final int KeyIsPlayTaskCacheEnd = 52;
    public static final int KeyIsPlayTaskEnd = 51;
    public static final int KeyIsPlayTaskState = 50;
    public static final int KeyIsPreconnectNum = 2509;
    public static final int KeyIsPreloadEnd = 4;
    public static final int KeyIsPreloadFail = 8;
    public static final int KeyIsPreloadStragetyWhenPlay = 1030;
    public static final int KeyIsPreloadWaitListType = 1040;
    public static final int KeyIsQuickGetCacheSize = 106;
    public static final int KeyIsRingBufferSizeKB = 7221;
    public static final int KeyIsSessionTimeout = 7333;
    public static final int KeyIsSetAlogFuncPtr = 1100;
    public static final int KeyIsSetBackupLoaderType = 7227;
    public static final int KeyIsSetCacheDir = 0;
    public static final int KeyIsSetCurDiskSizeMB = 11003;
    public static final int KeyIsSetCurMemorySizeMB = 11005;
    public static final int KeyIsSetDMDomain = 9402;
    public static final int KeyIsSetDevDiskSizeMB = 11002;
    public static final int KeyIsSetDevMemorySizeMB = 11004;
    public static final int KeyIsSetDomains = 9404;
    public static final int KeyIsSetEnableMaxCacheAgeForAllDir = 111;
    public static final int KeyIsSetEnableOwnVdpPreloadNotify = 7395;
    public static final int KeyIsSetEnableReportTaskLog = 7371;
    public static final int KeyIsSetFileExtendSize = 7392;
    public static final int KeyIsSetForesightDomain = 9403;
    public static final int KeyIsSetGlobalSpeedSampleInterval = 7370;
    public static final int KeyIsSetKeyDomain = 9405;
    public static final int KeyIsSetKeyToken = 9406;
    public static final int KeyIsSetLiveListener = 107;
    public static final int KeyIsSetLoaderFactoryAppInfo = 10;
    public static final int KeyIsSetLoaderFactoryCacheDir = 9;
    public static final int KeyIsSetLoaderFactoryMaxCacheSize = 7;
    public static final int KeyIsSetLoaderFactoryMaxMemorySize = 8;
    public static final int KeyIsSetLoaderType = 6;
    public static final int KeyIsSetMaxCacheAge = 104;
    public static final int KeyIsSetMaxCacheSize = 1;
    public static final int KeyIsSetMdlExtensionOpts = 7500;
    public static final int KeyIsSetMinAllowSpeed = 7393;
    public static final int KeyIsSetNetSchedulerBlockHostErrIpCount = 7394;
    public static final int KeyIsSetOnlyUseCdn = 7216;
    public static final int KeyIsSetOpenTimeOut = 3;
    public static final int KeyIsSetPlayInfoSeekAction = 7338;
    public static final int KeyIsSetPreconnectState = 8223;
    public static final int KeyIsSetPreloadParallelNum = 102;
    public static final int KeyIsSetRWTimeOut = 2;
    public static final int KeyIsSetSettingsDomain = 9401;
    public static final int KeyIsSetSocketRecvBuffer = 7401;
    public static final int KeyIsSetSpeedSampleInterval = 7368;
    public static final int KeyIsSetTryCount = 5;
    public static final int KeyIsSetUseNewSingSpeedTest = 7400;
    public static final int KeyIsSetVdpExtDynamicInfo = 11006;
    public static final int KeyIsSetVdpExtGlobalInfo = 11001;
    public static final int KeyIsSocketIdleTimeout = 702;
    public static final int KeyIsSocketSendBufferKB = 7220;
    public static final int KeyIsSocketTrainingCenterConfigStr = 7398;
    public static final int KeyIsSpeedCoefficientValue = 1507;
    public static final int KeyIsSpeedInfo = 2;
    public static final int KeyIsSpeedTestSampledByTime = 700;
    public static final int KeyIsSpeedTestSampledByTimeV2 = 702;
    public static final int KeyIsStoIoWriteLimitKBTh1 = 10004;
    public static final int KeyIsStoIoWriteLimitKBTh2 = 10005;
    public static final int KeyIsStoMaxIdleTimeSec = 10006;
    public static final int KeyIsStoPlayDldWinSizeKBLS = 10002;
    public static final int KeyIsStoPlayDldWinSizeKBNM = 10001;
    public static final int KeyIsStoRingBufferSizeKB = 10003;
    public static final int KeyIsStoStrategyConfig = 10007;
    public static final int KeyIsTTNetLoaderCronetBufSizeKB = 7349;
    public static final int KeyIsTaskFail = 20;
    public static final int KeyIsTaskLog = 0;
    public static final int KeyIsTaskOpen = 24;
    public static final int KeyIsTemporaryOptStr = 7502;
    public static final int KeyIsThreadPoolIdleTTLSecond = 7414;
    public static final int KeyIsThreadPoolMinCount = 7415;
    public static final int KeyIsThreadStackSizeLevel = 7412;
    public static final int KeyIsUpdateNetworkScore = 7409;
    public static final int KeyIsUpdateNetworkStrength = 7410;
    public static final int KeyIsVdpABTestId = 7223;
    public static final int KeyIsVdpGroupId = 7224;
    public static final int KeyIsWriteFileNotifyIntervalMS = 110;
    public static final int LogInfoKeyIsPcdnTaskLog = 13;
    public static final long LongValueViaConfigNotReady = -998;
    public static final long LongValueViaUnknownKey = -1;
    public static final int S_FAIL = -1;
    public static final int S_OK = 0;
    private static final String TAG = "AVMDLDataLoader";
    private static boolean isSupportQueryEncode = true;
    private static Context mGlobalApplicationContext = null;
    private static AVMDLDataLoader mInstance = null;
    public static Boolean mIsByteMediaNetInit = false;
    private static volatile boolean mIsLibraryLoaded = false;
    private static volatile boolean mIsMdlByteMediaNetPluginLoaded = false;
    private static volatile boolean mIsMdlTtnetPluginLoaded = false;
    private boolean isSupportGetAuth;
    private AVMDLDataLoaderConfigure mConfigure;
    private long mEndTime;
    private LoaderListener mEventListener;
    private long mHandle;
    private AVMDLDataLoaderListener mLiveListener;
    private Thread mMsgThread;
    private final ReentrantReadWriteLock.ReadLock mReadLock;
    private final ReentrantReadWriteLock mReadWritedLock;
    private long mSartTime;
    private AVMDLStartCompleteListener mStartCompleteListener;
    private volatile int mState;
    private AVMDLTaskEventListener mTaskListener;
    private AVMDLDataLoaderListener mVodListener;
    private Map<String, AVMDLCopyOperation> mWaitingCopyItem;
    private final ReentrantReadWriteLock.WriteLock mWriteLock;
    private Handler mHandler = null;
    private Handler mLogHandler = null;
    private IAVMDLLibraryLoader mPluginLibraryLoader = null;

    private static native void _addDataSource(long j, int i, String str);

    private static native void _cancel(long j, String str);

    private static native void _cancelAll(long j);

    private static native void _cancelAllPreloadWaitReqs(long j);

    private static native void _clearAllCaches(long j);

    private static native long _clearAndGetCachesByUsedTime(long j, long j2, int i);

    private static native void _clearCachesByUsedTime(long j, long j2);

    private static native void _clearNetinfoCache(long j);

    private static native void _close(long j);

    private static native int _copyFile(long j, String str, String str2);

    private static native int _copyFileWithCustomDir(long j, String str, String str2, String str3);

    private final native long _create();

    private static native void _downloadResource(long j, String str);

    private static native String _encodeUrl(String str, int i);

    private static native void _forceClearAllCaches(long j);

    private static native void _forceRemoveCacheFile(long j, String str);

    private static native String _getAuth(long j, String str);

    private static native String _getCDNLog(long j, String str);

    private static native int _getIsFileCacheComplete(long j, String str);

    private static native long _getLongValue(long j, int i);

    private static native long _getLongValueByStr(long j, String str, int i);

    private static native long _getLongValueByStrStr(long j, String str, String str2, int i);

    private static native String _getStringValue(long j, int i);

    private static native String _getStringValueByStr(long j, String str, int i);

    private static native String _getStringValueByStrStr(long j, String str, String str2, int i);

    private static native void _makeFileAutoDeleteFlag(long j, String str, int i);

    private static native String _makeTsFileKey(String str, String str2);

    private static native int _onCellularAlwaysUp(long j, long j2, int i);

    private static native int _onInitMultiNetworkEnv(long j, int i);

    private static native void _p2pPredown(long j, String str);

    private static native void _preConnectByHost(long j, String str, int i);

    private static native void _preloadGroupResource(long j, String str, String str2, int i, int i2);

    private static native void _preloadResource(long j, String str, int i);

    private static native void _preloadResourceWithOffset(long j, String str, int i, int i2);

    private static native void _removeCacheFile(long j, String str);

    private static native void _resumeFileWriteIO(long j);

    private static native void _setInt64Value(long j, int i, long j2);

    private static native void _setInt64ValueByStrKey(long j, int i, String str, long j2);

    private static native void _setIntValue(long j, int i, int i2);

    private static native void _setStringValue(long j, int i, String str);

    private static native int _start(long j);

    private static native void _stop(long j);

    private static native void _suspendedDownload(long j, String str);

    private static native int _tryDownloadPlayReqByKey(long j, String str);

    private static native void _updateDNSInfo(long j, String str, String str2, long j2, String str3, int i);

    private boolean isNotifyInfo(int i) {
        return i == 4 || i == 20 || i == 50 || i == 8 || i == 3 || i == 21 || i == 51 || i == 7 || i == 22 || i == 52 || i == 901 || i == 24 || i == 902;
    }

    public static boolean isVCBasekitStaticLinked() {
        return true;
    }

    public static void initApplicationContext(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        synchronized (AVMDLDataLoader.class) {
            if (mGlobalApplicationContext == null) {
                mGlobalApplicationContext = context2;
            }
        }
    }

    public static Context getApplicationContext() {
        Context context;
        synchronized (AVMDLDataLoader.class) {
            context = mGlobalApplicationContext;
        }
        return context;
    }

    public static void initByteMediaNetEnv(Context context, ClassLoader classLoader) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        synchronized (AVMDLDataLoader.class) {
            if (mIsByteMediaNetInit.booleanValue()) {
                Log.e("bytemedianetinit", "has init, not need again");
                return;
            }
            try {
                Class forName = ZeusTransformUtils.forName("com.ss.avframework.transport.ContextUtils", "com.byted.broadcast.lite");
                if (forName != null) {
                    Method method = forName.getMethod("initApplicationContext", Context.class);
                    method.setAccessible(true);
                    method.invoke(null, context2);
                    Log.e("bytemedianetinit", "init application context");
                }
                Class forName2 = ZeusTransformUtils.forName("com.ss.avframework.transport.JNIUtils", "com.byted.broadcast.lite");
                if (forName2 != null) {
                    Method method2 = forName2.getMethod("setClassLoader", ClassLoader.class);
                    method2.setAccessible(true);
                    method2.invoke(null, classLoader);
                    Log.e("bytemedianetinit", "init classloader");
                }
                if (forName != null && forName2 != null) {
                    mIsByteMediaNetInit = true;
                    Log.e("bytemedianetinit", "init bytemedianet suc");
                }
            } catch (Throwable th) {
                Log.e("bytemedianetinit", "init bytemedianet exception, " + th.toString());
                Log.e("bytemedianetinit", "init bytemedianet exception,msg: " + th.getLocalizedMessage());
            }
        }
    }

    public static boolean tryLoadVcnverifylib() {
        AVMDLLog.d("vcn", "not need load vcnverify");
        return true;
    }

    private AVMDLDataLoader(AVMDLDataLoaderConfigure aVMDLDataLoaderConfigure) throws Exception {
        this.mState = -1;
        this.mConfigure = null;
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mReadWritedLock = reentrantReadWriteLock;
        this.mMsgThread = null;
        this.isSupportGetAuth = true;
        this.mStartCompleteListener = null;
        this.mWaitingCopyItem = new HashMap();
        this.mTaskListener = null;
        initNativeHandle();
        this.mReadLock = reentrantReadWriteLock.readLock();
        this.mWriteLock = reentrantReadWriteLock.writeLock();
        if (this.mHandle == 0) {
            throw new Exception("create native mdl fail");
        }
        initLogThread(this);
        this.mConfigure = aVMDLDataLoaderConfigure;
        this.mState = 0;
        this.isSupportGetAuth = true;
    }

    private void initLogThread(Handler.Callback callback) {
        Handler.Callback callback2 = (Handler.Callback) ZeusTransformUtils.wrapperContextForParams(callback, Handler.Callback.class, "com.byted.broadcast.lite");
        if (this.mMsgThread == null) {
            Thread thread = new Thread(this, callback2) { // from class: com.ss.mediakit.medialoader.AVMDLDataLoader.1
                final /* synthetic */ AVMDLDataLoader this$0;
                final /* synthetic */ Handler.Callback val$_cb;

                {
                    Handler.Callback callback3 = (Handler.Callback) ZeusTransformUtils.wrapperContextForParams(callback2, Handler.Callback.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.val$_cb = callback3;
                }

                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (Looper.myLooper() == null) {
                        Looper.prepare();
                    }
                    this.this$0.mLogHandler = new Handler(this.val$_cb);
                    Looper.loop();
                }
            };
            this.mMsgThread = thread;
            thread.setName("mdl_log_handler");
            this.mMsgThread.start();
        }
    }

    public static AVMDLDataLoader getInstance() {
        if (mInstance == null) {
            synchronized (AVMDLDataLoader.class) {
                if (mInstance == null) {
                    try {
                        mInstance = new AVMDLDataLoader(null);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        Log.e("ttmdljava", "create native exception" + e2);
                        mInstance = null;
                    }
                }
            }
        }
        return mInstance;
    }

    private void initNativeHandle() {
        if (this.mHandle != 0) {
            return;
        }
        try {
            this.mHandle = _create();
        } catch (Throwable th) {
            this.mHandle = 0L;
            th.printStackTrace();
        }
        if (this.mHandle == 0 || this.mHandler != null) {
            return;
        }
        if (Looper.myLooper() != null) {
            this.mHandler = new Handler(this);
        } else {
            this.mHandler = new Handler(Looper.getMainLooper(), this);
        }
    }

    private void setConfigureInternal(AVMDLDataLoaderConfigure aVMDLDataLoaderConfigure) {
        if (this.mHandle == 0 || aVMDLDataLoaderConfigure == null) {
            return;
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mCacheDir)) {
            String createFilePathBaseDir = createFilePathBaseDir(aVMDLDataLoaderConfigure.mCacheDir, "loaderFactory");
            if (!TextUtils.isEmpty(createFilePathBaseDir)) {
                _setStringValue(this.mHandle, 9, createFilePathBaseDir);
            }
            if (TextUtils.isEmpty(this.mConfigure.mNetCacheDir)) {
                aVMDLDataLoaderConfigure.mNetCacheDir = createFilePathBaseDir(aVMDLDataLoaderConfigure.mCacheDir, "netCache");
            }
            _setStringValue(this.mHandle, 0, aVMDLDataLoaderConfigure.mCacheDir);
        }
        if (!TextUtils.isEmpty(this.mConfigure.mNetCacheDir)) {
            _setStringValue(this.mHandle, KeyIsNetCacheDir, aVMDLDataLoaderConfigure.mNetCacheDir);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mAppInfo)) {
            _setStringValue(this.mHandle, 10, aVMDLDataLoaderConfigure.mAppInfo);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mDownloadDir)) {
            _setStringValue(this.mHandle, KeyIsDownloadDir, aVMDLDataLoaderConfigure.mDownloadDir);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mMdlExtensionOptsStr)) {
            _setStringValue(this.mHandle, KeyIsSetMdlExtensionOpts, aVMDLDataLoaderConfigure.mMdlExtensionOptsStr);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mTemporaryOptStr)) {
            _setStringValue(this.mHandle, KeyIsTemporaryOptStr, aVMDLDataLoaderConfigure.mTemporaryOptStr);
        }
        _setIntValue(this.mHandle, KeyIsLiveSetP2pAllow, aVMDLDataLoaderConfigure.mLiveP2pAllow);
        _setIntValue(this.mHandle, KeyIsLiveSetLoaderType, aVMDLDataLoaderConfigure.mLiveLoaderType);
        _setIntValue(this.mHandle, KeyIsLiveWatchDurationThreshold, aVMDLDataLoaderConfigure.mLiveWatchDurationThreshold);
        _setIntValue(this.mHandle, KeyIsLiveCacheThresholdHttpToP2p, aVMDLDataLoaderConfigure.mLiveCacheThresholdHttpToP2p);
        _setIntValue(this.mHandle, KeyIsLiveCacheThresholdP2pToHttp, aVMDLDataLoaderConfigure.mLiveCacheThresholdP2pToHttp);
        _setIntValue(this.mHandle, KeyIsLiveMaxTrySwitchP2pTimes, aVMDLDataLoaderConfigure.mLiveMaxTrySwitchP2pTimes);
        _setIntValue(this.mHandle, KeyIsLiveWaitP2pReadyThreshold, aVMDLDataLoaderConfigure.mLiveWaitP2pReadyThreshold);
        _setIntValue(this.mHandle, KeyIsLiveMobileUploadAllow, aVMDLDataLoaderConfigure.mLiveMobileUploadAllow);
        _setIntValue(this.mHandle, KeyIsLiveMobileDownloadAllow, aVMDLDataLoaderConfigure.mLiveMobileDownloadAllow);
        _setIntValue(this.mHandle, KeyIsLiveRecvDataTimeout, aVMDLDataLoaderConfigure.mLiveRecvDataTimeout);
        _setStringValue(this.mHandle, KeyIsLiveContainerString, aVMDLDataLoaderConfigure.mLiveContainerString);
        _setIntValue(this.mHandle, 1, aVMDLDataLoaderConfigure.mMaxCacheSize);
        _setIntValue(this.mHandle, 2, aVMDLDataLoaderConfigure.mRWTimeOut);
        _setIntValue(this.mHandle, 3, aVMDLDataLoaderConfigure.mOpenTimeOut);
        _setIntValue(this.mHandle, 5, aVMDLDataLoaderConfigure.mTryCount);
        _setIntValue(this.mHandle, 7, aVMDLDataLoaderConfigure.mMaxCacheSize);
        _setIntValue(this.mHandle, 8, aVMDLDataLoaderConfigure.mLoaderFactoryMaxMemorySize);
        _setIntValue(this.mHandle, 6, aVMDLDataLoaderConfigure.mLoaderType);
        _setIntValue(this.mHandle, 102, aVMDLDataLoaderConfigure.mPreloadParallelNum);
        _setIntValue(this.mHandle, 800, aVMDLDataLoaderConfigure.mIsCloseFileCache);
        if (aVMDLDataLoaderConfigure.mMaxCacheAge > 0) {
            _setIntValue(this.mHandle, 104, aVMDLDataLoaderConfigure.mMaxCacheAge);
        }
        _setIntValue(this.mHandle, 111, aVMDLDataLoaderConfigure.mEnableMaxCacheAgeForAllDir);
        _setIntValue(this.mHandle, 1030, aVMDLDataLoaderConfigure.mPreloadStrategy);
        _setIntValue(this.mHandle, 1040, aVMDLDataLoaderConfigure.mPreloadWaitListType);
        _setIntValue(this.mHandle, 105, aVMDLDataLoaderConfigure.mEnablePreloadReUse);
        _setIntValue(this.mHandle, 700, aVMDLDataLoaderConfigure.mEnableExternDNS);
        _setIntValue(this.mHandle, 701, aVMDLDataLoaderConfigure.mEnableSocketReuse);
        _setIntValue(this.mHandle, 703, aVMDLDataLoaderConfigure.mControlCDNRangeType);
        _setIntValue(this.mHandle, 702, aVMDLDataLoaderConfigure.mSocketIdleTimeOut);
        _setIntValue(this.mHandle, 800, aVMDLDataLoaderConfigure.mIsCloseFileCache);
        _setIntValue(this.mHandle, KeyIsLoaderFactoryP2PLevel, aVMDLDataLoaderConfigure.mLoaderFactoryP2PLevel);
        _setIntValue(this.mHandle, KeyIsIsTestSpeedVersion, aVMDLDataLoaderConfigure.mTestSpeedTypeVersion);
        _setIntValue(this.mHandle, KeyIsIsChecksumLevel, aVMDLDataLoaderConfigure.mCheckSumLevel);
        _setIntValue(this.mHandle, KeyIsIsEncryptVersion, aVMDLDataLoaderConfigure.mEncryptVersion);
        _setIntValue(this.mHandle, KeyIsSpeedCoefficientValue, aVMDLDataLoaderConfigure.mSpeedCoefficientValue);
        _setIntValue(this.mHandle, KeyIsMaxIpCountEachDomain, aVMDLDataLoaderConfigure.mMaxIpCountEachDomain);
        _setIntValue(this.mHandle, 901, aVMDLDataLoaderConfigure.mEnableIpBucket);
        _setIntValue(this.mHandle, 902, aVMDLDataLoaderConfigure.mErrorStateTrustTime);
        _setIntValue(this.mHandle, KeyIsEnablePreconnect, aVMDLDataLoaderConfigure.mEnablePreconnect);
        _setIntValue(this.mHandle, KeyIsPreconnectNum, aVMDLDataLoaderConfigure.mPreconnectNum);
        _setIntValue(this.mHandle, KeyIsEnableLoaderPreempt, aVMDLDataLoaderConfigure.mEnableLoaderPreempt);
        _setIntValue(this.mHandle, KeyIsNextDownloadThreshold, aVMDLDataLoaderConfigure.mNextDownloadThreshold);
        _setIntValue(this.mHandle, KeyIsSetOnlyUseCdn, aVMDLDataLoaderConfigure.mOnlyUseCdn);
        _setIntValue(this.mHandle, KeyIsAccessCheckLevel, aVMDLDataLoaderConfigure.mAccessCheckLevel);
        _setIntValue(this.mHandle, KeyIsEnableSessionReuse, aVMDLDataLoaderConfigure.mEnableSessionReuse);
        _setIntValue(this.mHandle, KeyIsIsMaxTlsVersion, aVMDLDataLoaderConfigure.mMaxTlsVersion);
        _setIntValue(this.mHandle, KeyIsIsCheckPreloadLevel, aVMDLDataLoaderConfigure.mCheckPreloadLevel);
        _setIntValue(this.mHandle, KeyIsLoaderFactoryXYLibValue, aVMDLDataLoaderConfigure.mXYLibValue);
        _setIntValue(this.mHandle, KeyIsEnableP2PPreDown, aVMDLDataLoaderConfigure.mEnableP2PPreDown);
        _setIntValue(this.mHandle, KeyIsEnablePlayLog, aVMDLDataLoaderConfigure.mEnablePlayLog);
        _setIntValue(this.mHandle, KeyIsEnableNetScheduler, aVMDLDataLoaderConfigure.mEnableNetScheduler);
        _setIntValue(this.mHandle, KeyIsEnableCacheReqRange, aVMDLDataLoaderConfigure.mEnableCacheReqRange);
        _setIntValue(this.mHandle, KeyIsNetSchedulerBlockAllNetErr, aVMDLDataLoaderConfigure.mNetSchedulerBlockAllNetErr);
        _setIntValue(this.mHandle, KeyIsNetSchedulerBlockErrCount, aVMDLDataLoaderConfigure.mNetSchedulerBlockErrCount);
        _setIntValue(this.mHandle, KeyIsNetSchedulerBlockDurationMs, aVMDLDataLoaderConfigure.mNetSChedulerBlockDurationMs);
        _setIntValue(this.mHandle, KeyIsFirstRangeLeftThreshold, aVMDLDataLoaderConfigure.mFirstRangeLeftThreshold);
        _setIntValue(this.mHandle, KeyIsSetNetSchedulerBlockHostErrIpCount, aVMDLDataLoaderConfigure.mNetSchedulerBlockHostIpErrCount);
        _setIntValue(this.mHandle, KeyIsMaxFileMemCacheSize, aVMDLDataLoaderConfigure.mMaxFileMemCacheSize);
        _setIntValue(this.mHandle, KeyIsMaxFileMemCacheNum, aVMDLDataLoaderConfigure.mMaxFileMemCacheNum);
        _setIntValue(this.mHandle, 110, aVMDLDataLoaderConfigure.mWriteFileNotifyIntervalMS);
        _setIntValue(this.mHandle, KeyIsP2PPredownPeerCount, aVMDLDataLoaderConfigure.mP2PPreDownPeerCount);
        _setIntValue(this.mHandle, KeyIsP2PFirstRangeLoaderType, aVMDLDataLoaderConfigure.mP2PFirstRangeLoaderType);
        if (aVMDLDataLoaderConfigure.mSocketSendBufferKB > 0) {
            _setIntValue(this.mHandle, KeyIsSocketSendBufferKB, aVMDLDataLoaderConfigure.mSocketSendBufferKB);
        }
        if (aVMDLDataLoaderConfigure.mRingBufferSizeKB > 0) {
            _setIntValue(this.mHandle, KeyIsRingBufferSizeKB, aVMDLDataLoaderConfigure.mRingBufferSizeKB);
        }
        _setIntValue(this.mHandle, KeyIsEnableFileCacheV2, aVMDLDataLoaderConfigure.mEnableFileCacheV2);
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mVdpABTestId)) {
            _setStringValue(this.mHandle, KeyIsVdpABTestId, aVMDLDataLoaderConfigure.mVdpABTestId);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mVdpGroupId)) {
            _setStringValue(this.mHandle, KeyIsVdpGroupId, aVMDLDataLoaderConfigure.mVdpGroupId);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mNetSchedulerConfigStr)) {
            _setStringValue(this.mHandle, KeyIsNetSchedulerConfigStr, aVMDLDataLoaderConfigure.mNetSchedulerConfigStr);
        }
        _setIntValue(this.mHandle, KeyIsAlogEnable, aVMDLDataLoaderConfigure.mAlogEnable);
        _setIntValue(this.mHandle, KeyIsEnableSyncDnsForPcdn, aVMDLDataLoaderConfigure.mEnableSyncDnsForPcdn);
        _setIntValue(this.mHandle, KeyIsEnableFileRingBuffer, aVMDLDataLoaderConfigure.mEnableFileRingBuffer);
        _setIntValue(this.mHandle, KeyIsEnableLazyBufferpool, aVMDLDataLoaderConfigure.mEnableLazyBufferpool);
        _setIntValue(this.mHandle, KeyIsEnableNewBufferpool, aVMDLDataLoaderConfigure.mEnableNewBufferpool);
        _setIntValue(this.mHandle, KeyIsNewBufferpoolBlockSize, aVMDLDataLoaderConfigure.mNewBufferPoolBlockSize);
        _setIntValue(this.mHandle, KeyIsNewBufferpoolResidentSize, aVMDLDataLoaderConfigure.mNewBufferPoolResidentSize);
        _setIntValue(this.mHandle, KeyIsNewBufferPoolGrowBlockCount, aVMDLDataLoaderConfigure.mNewBufferPoolGrowBlockCount);
        _setIntValue(this.mHandle, KeyIsEnableUseFileExtendLoaderBuffer, aVMDLDataLoaderConfigure.mEnableUseFileExtendLoaderBuffer);
        _setIntValue(this.mHandle, KeyIsMAXIPV6Num, aVMDLDataLoaderConfigure.mMaxIPV6Num);
        _setIntValue(this.mHandle, KeyIsMAXIPV4Num, aVMDLDataLoaderConfigure.mMaxIPV4Num);
        _setIntValue(this.mHandle, KeyIsForbidByPassCookie, aVMDLDataLoaderConfigure.mForbidByPassCookie);
        _setIntValue(this.mHandle, KeyIsSessionTimeout, aVMDLDataLoaderConfigure.mSessionTimeout);
        _setIntValue(this.mHandle, KeyIsEnablePlayInfoCache, aVMDLDataLoaderConfigure.mEnablePlayInfoCache);
        _setIntValue(this.mHandle, KeyIsIsEnableDownloaderLog, aVMDLDataLoaderConfigure.mEnableDownloaderLog);
        _setIntValue(this.mHandle, KeyIsIsEnableTTNetLoader, aVMDLDataLoaderConfigure.mEnableTTNetLoader);
        _setIntValue(this.mHandle, KeyIsTTNetLoaderCronetBufSizeKB, aVMDLDataLoaderConfigure.mTTNetLoaderCronetBufSizeKB);
        _setIntValue(this.mHandle, KeyIsAllowTryTheLastUrl, aVMDLDataLoaderConfigure.mIsAllowTryTheLastUrl);
        _setIntValue(this.mHandle, KeyIsSetSpeedSampleInterval, aVMDLDataLoaderConfigure.mSpeedSampleInterval);
        _setIntValue(this.mHandle, KeyIsSetUseNewSingSpeedTest, aVMDLDataLoaderConfigure.mUseNewSpeedTestForSingle);
        _setIntValue(this.mHandle, KeyIsEnableIOManager, aVMDLDataLoaderConfigure.mEnableIOManager);
        _setIntValue(this.mHandle, KeyIsEnableLoaderSeek, aVMDLDataLoaderConfigure.mEnableLoaderSeek);
        _setIntValue(this.mHandle, KeyIsSetGlobalSpeedSampleInterval, aVMDLDataLoaderConfigure.mGlobalSpeedSampleInterval);
        _setIntValue(this.mHandle, KeyIsEnableDynamicSocketTimeout, aVMDLDataLoaderConfigure.mEnableDynamicTimeout);
        _setIntValue(this.mHandle, KeyIsInitialSocketTimeout, aVMDLDataLoaderConfigure.mSocketInitialTimeout);
        _setIntValue(this.mHandle, KeyIsMaxSocketReuseNum, aVMDLDataLoaderConfigure.mMaxSocketReuseCount);
        _setIntValue(this.mHandle, KeyIsSetEnableReportTaskLog, aVMDLDataLoaderConfigure.mEnableReportTaskLog);
        _setInt64Value(this.mHandle, KeyIsLoaderFactoryP2PStragetyLevel, aVMDLDataLoaderConfigure.mP2PStragetyLevel);
        _setInt64Value(this.mHandle, KeyIsConnectPoolStragetyValue, aVMDLDataLoaderConfigure.mConnectPoolStragetyValue);
        _setIntValue(this.mHandle, KeyIsMaxKeepAliveHostNum, aVMDLDataLoaderConfigure.mMaxAliveHostNum);
        _setIntValue(this.mHandle, KeyIsSetFileExtendSize, aVMDLDataLoaderConfigure.mFileExtendSizeKB);
        _setIntValue(this.mHandle, KeyIsSetMinAllowSpeed, aVMDLDataLoaderConfigure.mMinAllowSpeed);
        _setIntValue(this.mHandle, KeyIsSetEnableOwnVdpPreloadNotify, aVMDLDataLoaderConfigure.mEnableOwnVDPPreloadNotify);
        _setIntValue(this.mHandle, KeyIsEnableEarlyData, aVMDLDataLoaderConfigure.mEnableEarlyData);
        _setIntValue(this.mHandle, KeyIsEnableSpeedPredict, aVMDLDataLoaderConfigure.mEnableSpeedPredict);
        _setIntValue(this.mHandle, KeyIsEnableUseOriginalUrl, aVMDLDataLoaderConfigure.mEnableUseOriginalUrl);
        _setIntValue(this.mHandle, KeyIsEnableLoaderLogExtractUrls, aVMDLDataLoaderConfigure.mEnableLoaderLogExtractUrls);
        _setIntValue(this.mHandle, KeyIsMaxLoaderLogNum, aVMDLDataLoaderConfigure.mMaxLoaderLogNum);
        _setIntValue(this.mHandle, KeyIsCheckContentTypeMethod, aVMDLDataLoaderConfigure.mCheckContentTypeMethod);
        _setIntValue(this.mHandle, KeyIsThreadStackSizeLevel, aVMDLDataLoaderConfigure.mThreadStackSizeLevel);
        _setIntValue(this.mHandle, KeyIsEnableThreadPoolCheckIdle, aVMDLDataLoaderConfigure.mEnableThreadPoolCheckIdle);
        _setIntValue(this.mHandle, KeyIsThreadPoolIdleTTLSecond, aVMDLDataLoaderConfigure.mThreadPoolTTLSecond);
        _setIntValue(this.mHandle, KeyIsThreadPoolMinCount, aVMDLDataLoaderConfigure.mThreadPoolMinCount);
        _setInt64Value(this.mHandle, KeyIsLoadMonitorMinAllowLoadSize, aVMDLDataLoaderConfigure.mMonitorMinAllowLoadSize);
        _setInt64Value(this.mHandle, KeyIsLoadMonitorTimeInternal, aVMDLDataLoaderConfigure.mMonitorTimeInternal);
        _setStringValue(this.mHandle, KeyIsSocketTrainingCenterConfigStr, aVMDLDataLoaderConfigure.mSocketTraingCenterConfigStr);
        _setStringValue(this.mHandle, KeyIsCacheDirListsStr, aVMDLDataLoaderConfigure.mCacheDirListsStr);
        _setStringValue(this.mHandle, KeyIsP2PConfigStr, aVMDLDataLoaderConfigure.mP2PConfigStr);
        _setIntValue(this.mHandle, KeyIsSetSocketRecvBuffer, aVMDLDataLoaderConfigure.mSocketRecvBufferSize);
        _setIntValue(this.mHandle, KeyIsEnableByteMediaNetLoader, aVMDLDataLoaderConfigure.mEnableByteMediaNetLoader);
        _setIntValue(this.mHandle, KeyIsByteMediaNetLoaderCronetBufSizeKB, aVMDLDataLoaderConfigure.mByteMediaNetLoaderCronetBufSizeKB);
        _setIntValue(this.mHandle, KeyIsEnableCellularUp, aVMDLDataLoaderConfigure.mEnableCellularUp);
        _setIntValue(this.mHandle, KeyIsCloseThreadPool, aVMDLDataLoaderConfigure.mCloseThreadPool);
        _setIntValue(this.mHandle, KeyIsMaxIpNum, aVMDLDataLoaderConfigure.mMaxIpNum);
        if (aVMDLDataLoaderConfigure.mEnableEventInfo > 0) {
            _setIntValue(this.mHandle, KeyIsEnableEventInfo, aVMDLDataLoaderConfigure.mEnableEventInfo);
        }
        if (aVMDLDataLoaderConfigure.mEnableStorageModule > 0) {
            _setIntValue(this.mHandle, 10000, aVMDLDataLoaderConfigure.mEnableStorageModule);
            if (aVMDLDataLoaderConfigure.mStoPlayDldWinSizeKBNM > 0) {
                _setIntValue(this.mHandle, 10001, aVMDLDataLoaderConfigure.mStoPlayDldWinSizeKBNM);
            }
            if (aVMDLDataLoaderConfigure.mStoPlayDldWinSizeKBLS > 0) {
                _setIntValue(this.mHandle, 10002, aVMDLDataLoaderConfigure.mStoPlayDldWinSizeKBLS);
            }
            if (aVMDLDataLoaderConfigure.mStoRingBufferSizeKB > 0) {
                _setIntValue(this.mHandle, 10003, aVMDLDataLoaderConfigure.mStoRingBufferSizeKB);
            }
            if (aVMDLDataLoaderConfigure.mStoIoWriteLimitKBTh1 > 0) {
                _setIntValue(this.mHandle, 10004, aVMDLDataLoaderConfigure.mStoIoWriteLimitKBTh1);
            }
            if (aVMDLDataLoaderConfigure.mStoMaxIdleTimeSec > 0) {
                _setIntValue(this.mHandle, 10006, aVMDLDataLoaderConfigure.mStoMaxIdleTimeSec);
            }
            if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mStoStrategyConfig)) {
                _setStringValue(this.mHandle, 10007, aVMDLDataLoaderConfigure.mStoStrategyConfig);
            }
        }
        if (aVMDLDataLoaderConfigure.mStoIoWriteLimitKBTh2 > 0) {
            _setIntValue(this.mHandle, 10005, aVMDLDataLoaderConfigure.mStoIoWriteLimitKBTh2);
        }
        _setIntValue(this.mHandle, KeyIsIgnorePlayInfo, aVMDLDataLoaderConfigure.mIgnorePlayInfo);
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mSettingsDomain)) {
            _setStringValue(this.mHandle, KeyIsSetSettingsDomain, aVMDLDataLoaderConfigure.mSettingsDomain);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mDmDomain)) {
            _setStringValue(this.mHandle, KeyIsSetDMDomain, aVMDLDataLoaderConfigure.mDmDomain);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mForesightDomain)) {
            _setStringValue(this.mHandle, KeyIsSetForesightDomain, aVMDLDataLoaderConfigure.mForesightDomain);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mDomains)) {
            _setStringValue(this.mHandle, KeyIsSetDomains, aVMDLDataLoaderConfigure.mDomains);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mKeyDomain)) {
            _setStringValue(this.mHandle, KeyIsSetKeyDomain, aVMDLDataLoaderConfigure.mKeyDomain);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mKeyToken)) {
            _setStringValue(this.mHandle, KeyIsSetKeyToken, aVMDLDataLoaderConfigure.mKeyToken);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mDynamicPreconnectConfigStr)) {
            _setStringValue(this.mHandle, KeyIsDynamicPreconnectConfigStr, aVMDLDataLoaderConfigure.mDynamicPreconnectConfigStr);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mCustomUA)) {
            _setStringValue(this.mHandle, KeyIsCustomUA, aVMDLDataLoaderConfigure.mCustomUA);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mFileKeyRule)) {
            _setStringValue(this.mHandle, KeyIsFileKeyRule, aVMDLDataLoaderConfigure.mFileKeyRule);
        }
        _setIntValue(this.mHandle, 11000, aVMDLDataLoaderConfigure.mEnableP2pUpload);
        _setIntValue(this.mHandle, KeyIsSetDevDiskSizeMB, aVMDLDataLoaderConfigure.mDevDiskSizeMB);
        _setIntValue(this.mHandle, KeyIsSetDevMemorySizeMB, aVMDLDataLoaderConfigure.mDevMemorySizeMB);
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mVdpExtGlobalInfo)) {
            _setStringValue(this.mHandle, 11001, aVMDLDataLoaderConfigure.mVdpExtGlobalInfo);
        }
        _setIntValue(this.mHandle, KeyIsEnableMultiDownloadPath, aVMDLDataLoaderConfigure.mEnableMultiDownloadPath);
        AVMDLDNSParser.setIntValue(0, this.mConfigure.mDNSMainType);
        AVMDLDNSParser.setIntValue(1, this.mConfigure.mDNSBackType);
        AVMDLDNSParser.setIntValue(2, this.mConfigure.mDefaultExpiredTime);
        AVMDLDNSParser.setIntValue(3, this.mConfigure.mMainToBackUpDelayedTime);
    }

    private String createFilePathBaseDir(String str, String str2) {
        String str3;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        if (str.charAt(str.length() - 1) == '/') {
            str3 = str + str2;
        } else {
            str3 = str + "/" + str2;
        }
        if (!TextUtils.isEmpty(str3)) {
            File file = new File(str3);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return str3;
    }

    public void setConfigure(AVMDLDataLoaderConfigure aVMDLDataLoaderConfigure) {
        this.mWriteLock.lock();
        try {
            if (this.mState != 1) {
                this.mConfigure = aVMDLDataLoaderConfigure;
                aVMDLDataLoaderConfigure.ParseJsonConfig();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public static synchronized int init(boolean z) {
        synchronized (AVMDLDataLoader.class) {
            if (mIsLibraryLoaded) {
                return 0;
            }
            mIsLibraryLoaded = z;
            if (!mIsLibraryLoaded) {
                if (!a.a()) {
                    Log.e("ttmn", "load boringssl fail!");
                }
                loadAVMDLBaseLibrary();
                try {
                    System.loadLibrary("avmdl");
                    mIsLibraryLoaded = true;
                } catch (UnsatisfiedLinkError e2) {
                    Log.e("ttmn", "Can't load avmdl library: " + e2);
                } catch (Throwable th) {
                    Log.e("ttmn", "other exception when loading avmdl library: " + th);
                }
                if (!VcnlibloadWrapper.tryLoadVcnverifylib()) {
                    Log.e("ttmn", "Can't load vcnverify lib ");
                }
                tryLoadTTNetLoaderPlugin();
                tryLoadByteMediaNetLoaderPlugin();
            }
            return !mIsLibraryLoaded ? -1 : 0;
        }
    }

    public static synchronized int init(boolean z, boolean z2) {
        synchronized (AVMDLDataLoader.class) {
            if (mIsLibraryLoaded) {
                return 0;
            }
            mIsLibraryLoaded = z;
            if (!mIsLibraryLoaded) {
                if (!a.a()) {
                    Log.e("ttmn", "load boringssl fail!");
                }
                loadAVMDLBaseLibrary();
                try {
                    System.loadLibrary("avmdl");
                    mIsLibraryLoaded = true;
                } catch (UnsatisfiedLinkError e2) {
                    Log.e("ttmn", "Can't load avmdl library: " + e2);
                } catch (Throwable th) {
                    Log.e("ttmn", "other exception when loading avmdl library: " + th);
                }
                if (!VcnlibloadWrapper.tryLoadVcnverifylib()) {
                    Log.e("ttmn", "Can't load vcnverify lib ");
                }
                if (z2) {
                    Log.e("ttmn", "try to load pcdn lib");
                    try {
                        try {
                            System.loadLibrary("avmdlp2p");
                        } catch (Throwable th2) {
                            Log.e("ttmn", "other exception when loading avmdl library: " + th2);
                        }
                    } catch (UnsatisfiedLinkError e3) {
                        Log.e("ttmn", "Can't load avmdlp2p library: " + e3);
                    }
                }
                tryLoadTTNetLoaderPlugin();
                tryLoadByteMediaNetLoaderPlugin();
            }
            return !mIsLibraryLoaded ? -1 : 0;
        }
    }

    public static synchronized int init(boolean z, boolean z2, boolean z3) {
        synchronized (AVMDLDataLoader.class) {
            if (mIsLibraryLoaded) {
                return 0;
            }
            mIsLibraryLoaded = z;
            if (!mIsLibraryLoaded) {
                if (!a.a()) {
                    Log.e("ttmn", "load boringssl fail!");
                }
                if (z3) {
                    try {
                        System.loadLibrary("avmdlv2");
                        mIsLibraryLoaded = true;
                    } catch (UnsatisfiedLinkError e2) {
                        Log.e("ttmn", "load avmdlv2 failed: " + e2);
                    }
                }
                if (!mIsLibraryLoaded) {
                    try {
                        try {
                            System.loadLibrary("avmdl");
                            mIsLibraryLoaded = true;
                        } catch (UnsatisfiedLinkError e3) {
                            Log.e("ttmn", "Can't load avmdl library: " + e3);
                        }
                    } catch (Throwable th) {
                        Log.e("ttmn", "other exception when loading avmdl library: " + th);
                    }
                    if (!VcnlibloadWrapper.tryLoadVcnverifylib()) {
                        Log.e("ttmn", "Can't load vcnverify lib ");
                    }
                    if (z2) {
                        Log.e("ttmn", "try to load pcdn lib");
                        try {
                            try {
                                System.loadLibrary("avmdlp2p");
                            } catch (Throwable th2) {
                                Log.e("ttmn", "other exception when loading avmdl library: " + th2);
                            }
                        } catch (UnsatisfiedLinkError e4) {
                            Log.e("ttmn", "Can't load avmdlp2p library: " + e4);
                        }
                    }
                    tryLoadTTNetLoaderPlugin();
                    tryLoadByteMediaNetLoaderPlugin();
                }
            }
            return !mIsLibraryLoaded ? -1 : 0;
        }
    }

    public static synchronized int initWithLibraryManager() {
        synchronized (AVMDLDataLoader.class) {
            if (mIsLibraryLoaded) {
                return 0;
            }
            if (AVMDLLibraryManager.loadLibraries()) {
                mIsLibraryLoaded = true;
            }
            return mIsLibraryLoaded ? 0 : -1;
        }
    }

    public static synchronized void loadAVMDLBaseLibrary() {
        synchronized (AVMDLDataLoader.class) {
            try {
                System.loadLibrary("avmdlbase");
            } catch (UnsatisfiedLinkError e2) {
                Log.e("ttmn", "Can't load avmdlbase library: " + e2);
            } catch (Throwable th) {
                Log.e("ttmn", "other exception when loading avmdlbase library: " + th);
            }
        }
    }

    public static synchronized boolean tryLoadTTNetLoaderPlugin() {
        boolean z;
        synchronized (AVMDLDataLoader.class) {
            if (!mIsMdlTtnetPluginLoaded) {
                try {
                    System.loadLibrary("avmdlttnet");
                    mIsMdlTtnetPluginLoaded = true;
                } catch (UnsatisfiedLinkError e2) {
                    Log.e("ttmn", "Can't load avmdl ttnet plugin library: " + e2);
                } catch (Throwable th) {
                    Log.e("ttmn", "other exception when loading avmdl ttnet plugin library: " + th);
                }
            }
            z = mIsMdlTtnetPluginLoaded;
        }
        return z;
    }

    public static synchronized boolean tryLoadByteMediaNetLoaderPlugin() {
        boolean z;
        synchronized (AVMDLDataLoader.class) {
            Log.e("ttmdljava", "do load bytemedianet");
            Log.e("ttmdljava", "end do load bytemedianet");
            z = mIsMdlByteMediaNetPluginLoaded;
        }
        return z;
    }

    public int start() {
        if (this.mState == 1) {
            return 0;
        }
        initNativeHandle();
        new Thread(new Runnable() { // from class: com.ss.mediakit.medialoader.AVMDLDataLoader.2
            @Override // java.lang.Runnable
            public void run() {
                AVMDLDataLoader.this.startInternal();
            }
        }).start();
        return 0;
    }

    public int asyncCopyOperation(AVMDLCopyOperation aVMDLCopyOperation) {
        Handler handler;
        if (this.mState != 1 || (handler = this.mLogHandler) == null) {
            return -1;
        }
        Message obtainMessage = handler.obtainMessage();
        obtainMessage.what = 23;
        obtainMessage.obj = aVMDLCopyOperation;
        obtainMessage.sendToTarget();
        return 0;
    }

    public int copyFile(String str, String str2) {
        int i = -1;
        if (this.mState != 1) {
            return -1;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    i = _copyFile(j, str, str2);
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
            return i;
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public int copyFile(String str, String str2, String str3) {
        int i = -1;
        if (this.mState != 1) {
            return -1;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    i = _copyFileWithCustomDir(j, str, str2, str3);
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
            return i;
        } finally {
            this.mWriteLock.unlock();
        }
    }

    private void copyInternal(AVMDLCopyOperation aVMDLCopyOperation) {
        int copyFile;
        if (aVMDLCopyOperation == null || TextUtils.isEmpty(aVMDLCopyOperation.mFileKey) || TextUtils.isEmpty(aVMDLCopyOperation.mDestPath)) {
            AVMDLLog.d(TAG, "copy file invalid filekey or destpath is null");
            if (aVMDLCopyOperation == null || aVMDLCopyOperation.mListener == null) {
                return;
            }
            aVMDLCopyOperation.mListener.onCopyComplete(false, -1, "invalid parameter");
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    int _getIsFileCacheComplete = _getIsFileCacheComplete(j, aVMDLCopyOperation.mFileKey);
                    if (_getIsFileCacheComplete == 1) {
                        if (TextUtils.isEmpty(aVMDLCopyOperation.mCustomDir)) {
                            copyFile = copyFile(aVMDLCopyOperation.mFileKey, aVMDLCopyOperation.mDestPath);
                        } else {
                            copyFile = copyFile(aVMDLCopyOperation.mFileKey, aVMDLCopyOperation.mCustomDir, aVMDLCopyOperation.mDestPath);
                        }
                        AVMDLLog.d(TAG, "copy file result: " + copyFile);
                        if (aVMDLCopyOperation.mListener != null) {
                            if (copyFile == 0) {
                                aVMDLCopyOperation.mListener.onCopyComplete(true, 0, "copy success.");
                            } else {
                                aVMDLCopyOperation.mListener.onCopyComplete(false, -5, "copy failed.copy error code " + copyFile);
                            }
                        }
                    } else if (_getIsFileCacheComplete == -1) {
                        if (aVMDLCopyOperation.mListener != null) {
                            aVMDLCopyOperation.mListener.onCopyComplete(false, -6, "cache file have empty hole.");
                        }
                    } else if (aVMDLCopyOperation.mWaitIfCaching) {
                        int _tryDownloadPlayReqByKey = _tryDownloadPlayReqByKey(this.mHandle, aVMDLCopyOperation.mFileKey);
                        AVMDLLog.d(TAG, "try download play " + aVMDLCopyOperation.mFileKey + " result: " + _tryDownloadPlayReqByKey);
                        if (_tryDownloadPlayReqByKey == 0) {
                            this.mWaitingCopyItem.put(aVMDLCopyOperation.mFileKey, aVMDLCopyOperation);
                        } else if (aVMDLCopyOperation.mListener != null) {
                            aVMDLCopyOperation.mListener.onCopyComplete(false, -4, "file key not playing.");
                        }
                    } else if (aVMDLCopyOperation.mListener != null) {
                        aVMDLCopyOperation.mListener.onCopyComplete(false, -3, "cache not finish.");
                    }
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
                if (aVMDLCopyOperation.mListener != null) {
                    aVMDLCopyOperation.mListener.onCopyComplete(false, -2, "medialoader not running");
                }
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    private void handleCopyMsg(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        if (aVMDLDataLoaderNotifyInfo == null) {
            return;
        }
        if (aVMDLDataLoaderNotifyInfo.what == 3 || aVMDLDataLoaderNotifyInfo.what == 51) {
            String[] split = aVMDLDataLoaderNotifyInfo.logInfo.split(",");
            if (split.length < 4) {
                return;
            }
            long longValue = Long.valueOf(split[0]).longValue();
            long longValue2 = Long.valueOf(split[1]).longValue();
            if (longValue2 > 0 || aVMDLDataLoaderNotifyInfo.what == 4) {
                String str = split[2];
                if (this.mWaitingCopyItem.containsKey(str)) {
                    AVMDLCopyOperation aVMDLCopyOperation = (AVMDLCopyOperation) ZeusTransformUtils.preCheckCast(this.mWaitingCopyItem.get(str), AVMDLCopyOperation.class, "com.byted.broadcast.lite");
                    if (longValue != longValue2) {
                        if (aVMDLDataLoaderNotifyInfo.what != 51 || aVMDLCopyOperation.mListener == null) {
                            return;
                        }
                        aVMDLCopyOperation.mListener.onCopyComplete(false, -3, "copy failed.");
                        return;
                    }
                    if (aVMDLCopyOperation == null) {
                        return;
                    }
                    int copyFile = copyFile(aVMDLCopyOperation.mFileKey, aVMDLCopyOperation.mDestPath);
                    if (aVMDLCopyOperation.mListener != null) {
                        if (copyFile == 0) {
                            aVMDLCopyOperation.mListener.onCopyComplete(true, 0, "copy success.");
                        } else {
                            aVMDLCopyOperation.mListener.onCopyComplete(false, -5, "copy failed.");
                        }
                    }
                }
            }
        }
    }

    public boolean isRunning() {
        return this.mState == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startInternal() {
        this.mWriteLock.lock();
        try {
            if (this.mState != 1) {
                initLogThread(this);
                if (this.mHandle != 0) {
                    tryLoadP2pPluginInternal();
                    setConfigureInternal(this.mConfigure);
                    if (_start(this.mHandle) >= 0) {
                        this.mState = 1;
                    }
                }
            }
            this.mWriteLock.unlock();
            if (this.mConfigure.mEnableBenchMarkIOSpeed > 0) {
                int testFileIOSpeed = testFileIOSpeed();
                AVMDLLog.d("BENCHMARKIO", String.format("test io average speed:%d", Integer.valueOf(testFileIOSpeed)));
                if (testFileIOSpeed > 0) {
                    setIntValue(KeyIsMarkedFileIOSpeed, testFileIOSpeed);
                }
            }
            AVMDLStartCompleteListener aVMDLStartCompleteListener = this.mStartCompleteListener;
            if (aVMDLStartCompleteListener != null) {
                aVMDLStartCompleteListener.onStartComplete();
            }
            if (this.mState != 1 || this.mConfigure.mEnableCellularUp <= 0) {
                return;
            }
            AVMDLLog.d(TAG, "start try up cellular");
            AVMDLMultiNetwork.alwayUpCellular((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            AVMDLLog.d(TAG, "end try up cellular");
        } catch (Throwable th) {
            this.mWriteLock.unlock();
            throw th;
        }
    }

    private void tryLoadP2pPluginInternal() {
        if (this.mPluginLibraryLoader != null) {
            try {
                AVMDLLog.e(TAG, "try to load p2p lib by mdl");
                int i = 1;
                Object[] objArr = new Object[1];
                if (!this.mPluginLibraryLoader.loadLibrary("avmdlp2p")) {
                    i = 0;
                }
                objArr[0] = Integer.valueOf(i);
                AVMDLLog.e(TAG, String.format("load p2p lib by mdl result:%d", objArr));
            } catch (UnsatisfiedLinkError e2) {
                Log.e(TAG, "Can't load p2p library: " + e2);
            } catch (Throwable th) {
                Log.e(TAG, "Can't load p2p library: " + th);
            }
        }
    }

    private int testFileIOSpeed() {
        double d2;
        if (TextUtils.isEmpty(this.mConfigure.mCacheDir)) {
            return -1;
        }
        String format = this.mConfigure.mCacheDir.charAt(this.mConfigure.mCacheDir.length() - 1) == '/' ? String.format("%siospeed", this.mConfigure.mCacheDir) : String.format("%s/iospeed", this.mConfigure.mCacheDir);
        File file = new File(format);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(format, "iospeed.cach");
        if (file2.exists()) {
            file2.delete();
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
            double d3 = 0.0d;
            double d4 = 0.0d;
            for (int i = 0; i < 30; i++) {
                try {
                    d2 = testFileIO(format, i, randomAccessFile);
                    try {
                        AVMDLLog.d("BENCHMARKIO", String.format("num:%d result:%f", Integer.valueOf(i), Double.valueOf(d2)));
                    } catch (Exception e2) {
                        e = e2;
                        AVMDLLog.d("BENCHMARKIO", "test fileio exception:" + e);
                        e.printStackTrace();
                        if (d2 > 0.0d) {
                            try {
                                d4 += d2;
                                d3 += 1.0d;
                            } catch (Exception unused) {
                            }
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    d2 = 0.0d;
                }
                if (d2 > 0.0d && i >= 20) {
                    d4 += d2;
                    d3 += 1.0d;
                }
            }
            randomAccessFile.close();
            file2.delete();
            if (d3 > 0.0d) {
                return (int) (d4 / d3);
            }
            return 0;
        } catch (Exception e4) {
            AVMDLLog.d("BENCHMARKIO", "create accefile exception:" + e4);
            return -1;
        }
    }

    private double testFileIO(String str, int i, RandomAccessFile randomAccessFile) throws Exception {
        if (TextUtils.isEmpty(str)) {
            return -1.0d;
        }
        long currentTimeMillis = System.currentTimeMillis();
        randomAccessFile.seek(i);
        byte[] bArr = new byte[4096];
        for (int i2 = 0; i2 < 200; i2++) {
            Thread.sleep(5);
            randomAccessFile.write(bArr, 0, MainDexIgnore.IGNORE_METHODS_INSTANCE_PARAMETERS_RUNTIME_ANNOTATION);
        }
        long currentTimeMillis2 = ((System.currentTimeMillis() - currentTimeMillis) - 1000) + 0;
        if (currentTimeMillis2 <= 0) {
            return -1.0d;
        }
        AVMDLLog.d("BENCHMARKIO", String.format("size:%d costtime:%d", 819200, Long.valueOf(currentTimeMillis2)));
        return 819200 / currentTimeMillis2;
    }

    public void stop() {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _stop(j);
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void close() {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _close(j);
                    this.mHandle = 0L;
                    this.mState = 5;
                    Handler handler = this.mHandler;
                    if (handler != null) {
                        handler.removeCallbacksAndMessages(null);
                        this.mHandler = null;
                    }
                    Handler handler2 = this.mLogHandler;
                    if (handler2 != null) {
                        handler2.removeCallbacksAndMessages(null);
                        this.mLogHandler.getLooper().quit();
                        this.mLogHandler = null;
                        this.mMsgThread = null;
                    }
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void cancelAll() {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _cancelAll(j);
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void cancelAllPreloadWaitReqs() {
        if (this.mState != 1) {
            return;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _cancelAllPreloadWaitReqs(j);
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    public void cancel(String str) {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _cancel(j, str);
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void clearAllCaches() {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _clearAllCaches(j);
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void forceClearAllCaches() {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _forceClearAllCaches(j);
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void tryToClearCachesByUsedTime(long j) {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            long j2 = this.mHandle;
            if (j2 != 0) {
                _clearCachesByUsedTime(j2, j);
            }
        } catch (UnsatisfiedLinkError unused) {
        } catch (Throwable th) {
            this.mWriteLock.unlock();
            throw th;
        }
        this.mWriteLock.unlock();
    }

    public long tryToClearAndGetCachesByUsedTime(long j, boolean z) {
        int i = 1;
        long j2 = 0;
        if (this.mState != 1) {
            return 0L;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j3 = this.mHandle;
                if (j3 != 0) {
                    if (!z) {
                        i = 0;
                    }
                    j2 = _clearAndGetCachesByUsedTime(j3, j, i);
                }
            } catch (UnsatisfiedLinkError e2) {
                Log.e("testcacheinterface", "call exception" + e2.getMessage());
            }
            return j2;
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void removeFileCache(String str) {
        if (this.mState == 1 && !TextUtils.isEmpty(str)) {
            this.mWriteLock.lock();
            try {
                try {
                    long j = this.mHandle;
                    if (j != 0) {
                        _removeCacheFile(j, str);
                    }
                } catch (UnsatisfiedLinkError e2) {
                    e2.printStackTrace();
                }
            } finally {
                this.mWriteLock.unlock();
            }
        }
    }

    public void forceRemoveFileCache(String str) {
        if (this.mState == 1 && !TextUtils.isEmpty(str)) {
            this.mWriteLock.lock();
            try {
                try {
                    long j = this.mHandle;
                    if (j != 0) {
                        _forceRemoveCacheFile(j, str);
                    }
                } catch (UnsatisfiedLinkError e2) {
                    e2.printStackTrace();
                }
            } finally {
                this.mWriteLock.unlock();
            }
        }
    }

    public void makeFileAutoDeleteFlag(String str, int i) {
        if (this.mState == 1 && !TextUtils.isEmpty(str)) {
            this.mWriteLock.lock();
            try {
                try {
                    long j = this.mHandle;
                    if (j != 0) {
                        _makeFileAutoDeleteFlag(j, str, i);
                    }
                } catch (UnsatisfiedLinkError e2) {
                    e2.printStackTrace();
                }
            } finally {
                this.mWriteLock.unlock();
            }
        }
    }

    public void preloadResource(String str, int i) {
        if (this.mState != 1 || TextUtils.isEmpty(str) || i == 0) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _preloadResource(j, str, i);
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void preloadResource(String str, int i, int i2) {
        if (this.mState != 1 || TextUtils.isEmpty(str) || i2 == 0) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _preloadResourceWithOffset(j, str, i, i2);
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void preloadGroupResource(String str, String str2, int i, int i2) {
        if (this.mState != 1 || TextUtils.isEmpty(str2) || i2 == 0) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _preloadGroupResource(j, str, str2, i, i2);
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void setStringValue(int i, String str) {
        if (!TextUtils.isEmpty(str) && this.mState == 1) {
            this.mWriteLock.lock();
            try {
                try {
                    long j = this.mHandle;
                    if (j != 0) {
                        _setStringValue(j, i, str);
                    }
                } catch (UnsatisfiedLinkError e2) {
                    e2.printStackTrace();
                }
            } finally {
                this.mWriteLock.unlock();
            }
        }
    }

    public void setInt64ValueByStrKey(int i, String str, long j) {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j2 = this.mHandle;
                if (j2 != 0) {
                    _setInt64ValueByStrKey(j2, i, str, j);
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void setLongValue(int i, long j) {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j2 = this.mHandle;
                if (j2 != 0) {
                    _setInt64Value(j2, i, j);
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public long getLongValue(int i) {
        int i2;
        long j;
        long j2 = -1;
        if (i == 7218 || i == 7390 || i == 9407 || i == 7402) {
            long j3 = this.mHandle;
            if (j3 != 0) {
                return _getLongValue(j3, i);
            }
            return -1L;
        }
        if (this.mState != 1) {
            AVMDLLog.d("ttmdljava", "getLongValue key: " + i + " result: -1");
            return -1L;
        }
        if (this.mConfigure == null) {
            AVMDLLog.d("ttmdljava", "getLongValue key: " + i + " result: -998");
            return -998L;
        }
        this.mReadLock.lock();
        try {
            try {
                switch (i) {
                    case KeyIsLiveLoaderEnable /* 8100 */:
                        i2 = this.mConfigure.mLiveLoaderEnable;
                        j = i2;
                        j2 = j;
                        break;
                    case KeyIsLiveLoaderP2pEnable /* 8101 */:
                        i2 = this.mConfigure.mLiveP2pAllow;
                        j = i2;
                        j2 = j;
                        break;
                    case KeyIsLiveEnableMdlProto /* 8102 */:
                        i2 = this.mConfigure.mLiveEnableMdlProto;
                        j = i2;
                        j2 = j;
                        break;
                    case KeyIsLiveGetLoaderType /* 8103 */:
                        i2 = this.mConfigure.mLiveLoaderType;
                        j = i2;
                        j2 = j;
                        break;
                    default:
                        long j4 = this.mHandle;
                        if (j4 != 0) {
                            j = _getLongValue(j4, i);
                            j2 = j;
                            break;
                        }
                        break;
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
            AVMDLLog.d("ttmdljava", "getLongValue key: " + i + " result: " + j2);
            return j2;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public String getStringValue(int i) {
        String str = null;
        if (this.mState != 1) {
            return null;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    str = _getStringValue(j, i);
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
            return str;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public long getCacheSize(String str, String str2) {
        long j = -1;
        if (this.mState != 1 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return -1L;
        }
        this.mReadLock.lock();
        try {
            try {
                long j2 = this.mHandle;
                if (j2 != 0) {
                    j = _getLongValueByStrStr(j2, str, str2, 103);
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
            return j;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public long getCacheSize(String str) {
        long j = -1;
        if (this.mState != 1 || TextUtils.isEmpty(str)) {
            return -1L;
        }
        this.mReadLock.lock();
        try {
            try {
                long j2 = this.mHandle;
                if (j2 != 0) {
                    j = _getLongValueByStr(j2, str, 103);
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
            return j;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public long tryQuickGetCacheSize(String str) {
        long j = -1;
        if (this.mState != 1 || TextUtils.isEmpty(str)) {
            return -1L;
        }
        this.mReadLock.lock();
        try {
            try {
                long j2 = this.mHandle;
                if (j2 != 0) {
                    j = _getLongValueByStr(j2, str, KeyIsQuickGetCacheSize);
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
            return j;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public long getLongValueByStr(String str, int i) {
        long j = -1;
        if (this.mState != 1 || TextUtils.isEmpty(str)) {
            return -1L;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j2 = this.mHandle;
                if (j2 != 0) {
                    j = _getLongValueByStr(j2, str, i);
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
            return j;
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public String getStringValueByStr(String str, int i) {
        String str2 = null;
        if (this.mState != 1) {
            return null;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    str2 = _getStringValueByStr(j, str, i);
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
            return str2;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public String getStringCacheInfo(String str) {
        String str2 = null;
        if (this.mState != 1 || TextUtils.isEmpty(str)) {
            return null;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    str2 = _getStringValueByStr(j, str, 101);
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
            return str2;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public String getStringCacheInfo(String str, String str2) {
        String str3 = null;
        if (this.mState != 1 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    str3 = _getStringValueByStrStr(j, str, str2, 101);
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
            return str3;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public AVMDLFileInfo getCacheInfo(String str) {
        AVMDLFileInfo aVMDLFileInfo = null;
        if (this.mState != 1 || TextUtils.isEmpty(str)) {
            return null;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    String[] split = _getStringValueByStr(j, str, 101).split(",");
                    if (split.length >= 3) {
                        AVMDLFileInfo aVMDLFileInfo2 = new AVMDLFileInfo();
                        try {
                            aVMDLFileInfo2.mFilePath = split[2];
                            if (!TextUtils.isEmpty(split[0])) {
                                aVMDLFileInfo2.mCacheSize = Long.valueOf(split[0]).longValue();
                            }
                            if (!TextUtils.isEmpty(split[1])) {
                                aVMDLFileInfo2.mContentLenght = Long.valueOf(split[1]).longValue();
                            }
                            aVMDLFileInfo = aVMDLFileInfo2;
                        } catch (UnsatisfiedLinkError e2) {
                            e = e2;
                            aVMDLFileInfo = aVMDLFileInfo2;
                            e.printStackTrace();
                            return aVMDLFileInfo;
                        }
                    }
                }
            } finally {
                this.mReadLock.unlock();
            }
        } catch (UnsatisfiedLinkError e3) {
            e = e3;
        }
        return aVMDLFileInfo;
    }

    public String getLocalAddr() {
        String str = null;
        if (this.mState != 1) {
            return null;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    str = _getStringValue(j, 4);
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
            return str;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public long getAllCacheSize() {
        long j = -1;
        if (this.mState != 1) {
            return -1L;
        }
        this.mReadLock.lock();
        try {
            try {
                long j2 = this.mHandle;
                if (j2 != 0) {
                    j = _getLongValue(j2, 100);
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
            return j;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public void setIntValue(int i, int i2) {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _setIntValue(j, i, i2);
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void setListener(AVMDLDataLoaderListener aVMDLDataLoaderListener) {
        AVMDLDataLoaderListener aVMDLDataLoaderListener2 = (AVMDLDataLoaderListener) ZeusTransformUtils.wrapperContextForParams(aVMDLDataLoaderListener, AVMDLDataLoaderListener.class, "com.byted.broadcast.lite");
        this.mWriteLock.lock();
        try {
            this.mVodListener = aVMDLDataLoaderListener2;
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void setListener(int i, AVMDLDataLoaderListener aVMDLDataLoaderListener) {
        AVMDLDataLoaderListener aVMDLDataLoaderListener2 = (AVMDLDataLoaderListener) ZeusTransformUtils.wrapperContextForParams(aVMDLDataLoaderListener, AVMDLDataLoaderListener.class, "com.byted.broadcast.lite");
        this.mWriteLock.lock();
        if (i == 107) {
            try {
                this.mLiveListener = aVMDLDataLoaderListener2;
            } finally {
                this.mWriteLock.unlock();
            }
        }
    }

    public void setEventListener(LoaderListener loaderListener) {
        LoaderListener loaderListener2 = (LoaderListener) ZeusTransformUtils.wrapperContextForParams(loaderListener, LoaderListener.class, "com.byted.broadcast.lite");
        this.mWriteLock.lock();
        try {
            this.mEventListener = loaderListener2;
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void setPluginLibraryLoader(IAVMDLLibraryLoader iAVMDLLibraryLoader) {
        IAVMDLLibraryLoader iAVMDLLibraryLoader2 = (IAVMDLLibraryLoader) ZeusTransformUtils.wrapperContextForParams(iAVMDLLibraryLoader, IAVMDLLibraryLoader.class, "com.byted.broadcast.lite");
        this.mWriteLock.lock();
        try {
            this.mPluginLibraryLoader = iAVMDLLibraryLoader2;
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void clearNetinfoCache() {
        if (this.mState != 1) {
            return;
        }
        IPCache.getInstance().clear();
        this.mWriteLock.lock();
        try {
            try {
                _clearNetinfoCache(this.mHandle);
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void preConnectByHost(String str, int i) {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                _preConnectByHost(this.mHandle, str, i);
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void suspendDownload(String str) {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _suspendedDownload(j, str);
                }
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void downloadResource(String str) {
        if (this.mState == 1 && !TextUtils.isEmpty(str)) {
            this.mWriteLock.lock();
            try {
                try {
                    long j = this.mHandle;
                    if (j != 0) {
                        _downloadResource(j, str);
                    }
                } catch (UnsatisfiedLinkError e2) {
                    e2.printStackTrace();
                }
            } finally {
                this.mWriteLock.unlock();
            }
        }
    }

    public void onNotify(int i, long j, int i2) {
        if (this.mState != 1 || this.mHandler == null) {
            return;
        }
        AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo = new AVMDLDataLoaderNotifyInfo();
        aVMDLDataLoaderNotifyInfo.what = i;
        aVMDLDataLoaderNotifyInfo.parameter = j;
        aVMDLDataLoaderNotifyInfo.code = i2;
        Message obtainMessage = this.mHandler.obtainMessage();
        obtainMessage.obj = aVMDLDataLoaderNotifyInfo;
        obtainMessage.what = i;
        obtainMessage.sendToTarget();
    }

    public void onLogInfo(int i, int i2, String str) {
        onLogInfo(i, i2, -1, str);
    }

    public void onLogInfo(int i, int i2, int i3, String str) {
        if (this.mState != 1 || this.mLogHandler == null) {
            return;
        }
        AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo = new AVMDLDataLoaderNotifyInfo();
        aVMDLDataLoaderNotifyInfo.what = i;
        aVMDLDataLoaderNotifyInfo.code = i2;
        aVMDLDataLoaderNotifyInfo.logInfo = str;
        aVMDLDataLoaderNotifyInfo.parameter = i3;
        AVMDLLog.d("ttmdljava", "onLogInfo what:" + aVMDLDataLoaderNotifyInfo.what);
        if (!isNotifyInfo(i)) {
            AVMDLLog.d("ttmdljava", "onLogInfo what: " + aVMDLDataLoaderNotifyInfo.what + " is not notify");
            if (i != 4 && i != 14) {
                aVMDLDataLoaderNotifyInfo.logToJson();
            }
            boolean z = false;
            if (i != 0) {
                if (i == 1) {
                    aVMDLDataLoaderNotifyInfo.logType = "own_vdp";
                } else if (i == 10) {
                    aVMDLDataLoaderNotifyInfo.logType = "own_live_loader";
                } else if (i == 11) {
                    aVMDLDataLoaderNotifyInfo.logType = "own_live_loader_sample";
                } else if (i == 19) {
                    aVMDLDataLoaderNotifyInfo.logType = "mdl_downloader_log";
                } else if (i == 70) {
                    aVMDLDataLoaderNotifyInfo.logType = "heart_beat";
                    z = true;
                } else if (i == 700) {
                    try {
                        if (!TextUtils.isEmpty(aVMDLDataLoaderNotifyInfo.logInfo)) {
                            String[] split = aVMDLDataLoaderNotifyInfo.logInfo.split(",");
                            if (split.length >= 4) {
                                aVMDLDataLoaderNotifyInfo.logType = "unknown";
                                if (split[0].equals("0")) {
                                    aVMDLDataLoaderNotifyInfo.logType = MediaFormat.KEY_VIDEO;
                                } else if (split[0].equals("1")) {
                                    aVMDLDataLoaderNotifyInfo.logType = MediaFormat.KEY_AUDIO;
                                }
                                aVMDLDataLoaderNotifyInfo.logInfo = split[1];
                                try {
                                    aVMDLDataLoaderNotifyInfo.code = Long.parseLong(split[2]);
                                } catch (NumberFormatException unused) {
                                }
                                try {
                                    aVMDLDataLoaderNotifyInfo.parameter = Integer.parseInt(split[3]);
                                } catch (NumberFormatException unused2) {
                                }
                                String str2 = split.length >= 5 ? split[4] : "-1";
                                String str3 = split.length >= 6 ? split[5] : "-1";
                                String str4 = split.length >= 7 ? split[6] : "unknown";
                                String str5 = split.length >= 8 ? split[7] : "-1";
                                String str6 = split.length >= 9 ? split[8] : "-1";
                                String str7 = split.length >= 10 ? split[9] : "-1";
                                String str8 = split.length >= 11 ? split[10] : "-1";
                                JSONObject jSONObject = new JSONObject();
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("tcpRtt", str2);
                                jSONObject2.put("tcpLastRecvDate", str3);
                                jSONObject.put("tcpInfo", jSONObject2);
                                jSONObject.put("protocol", str4);
                                jSONObject.put("downStart", str5);
                                jSONObject.put("downEnd", str6);
                                jSONObject.put("curBuf", str7);
                                jSONObject.put("fullBuf", str8);
                                aVMDLDataLoaderNotifyInfo.logExtraJsonStr = jSONObject.toString();
                            }
                        }
                    } catch (ArrayIndexOutOfBoundsException | Exception unused3) {
                    }
                } else if (i == 702) {
                    aVMDLDataLoaderNotifyInfo.logType = "speed_info";
                } else if (i == 703) {
                    aVMDLDataLoaderNotifyInfo.logType = "global_speed";
                } else {
                    switch (i) {
                        case 13:
                            aVMDLDataLoaderNotifyInfo.logType = "pcdn_task";
                            break;
                        case 14:
                            aVMDLDataLoaderNotifyInfo.logType = "alog_info";
                            break;
                        case 15:
                            aVMDLDataLoaderNotifyInfo.logInfo = "mdl_dns_log";
                            break;
                        case 16:
                            break;
                        default:
                            switch (i) {
                                case 1000:
                                    aVMDLDataLoaderNotifyInfo.logType = "bb_proxy";
                                    break;
                                case 1001:
                                    aVMDLDataLoaderNotifyInfo.logType = "bb_protocol";
                                    break;
                                case 1002:
                                    aVMDLDataLoaderNotifyInfo.logType = "bb_preload";
                                    break;
                                case 1003:
                                    aVMDLDataLoaderNotifyInfo.logType = "bb_task";
                                    break;
                            }
                    }
                }
                if (z && aVMDLDataLoaderNotifyInfo.jsonLog == null) {
                    return;
                }
            }
            aVMDLDataLoaderNotifyInfo.logType = "media_loader";
            z = true;
            if (z) {
                return;
            }
        }
        Message obtainMessage = this.mLogHandler.obtainMessage();
        obtainMessage.what = i;
        obtainMessage.obj = aVMDLDataLoaderNotifyInfo;
        obtainMessage.sendToTarget();
    }

    public String getStringValueByStrkey(int i, long j, String str) {
        if (this.mState != 1) {
            return null;
        }
        if (i == 1503) {
            if (this.mVodListener == null || TextUtils.isEmpty(str)) {
                return null;
            }
            return this.mVodListener.getCheckSumInfo(str);
        }
        if ((i != 1506 && i != 1509) || this.mVodListener == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.mVodListener.getStringValue(i, j, str);
    }

    public void onEventInfo(Object obj) {
        String str;
        if (this.mState != 1 || this.mLogHandler == null) {
            return;
        }
        LoaderEventInfo loaderEventInfo = new LoaderEventInfo();
        loaderEventInfo.what = 74;
        try {
            HashMap hashMap = (HashMap) ZeusTransformUtils.preCheckCast((HashMap) ZeusTransformUtils.preCheckCast(obj, HashMap.class, "com.byted.broadcast.lite"), HashMap.class, "com.byted.broadcast.lite");
            if (hashMap.containsKey("what")) {
                loaderEventInfo.what = ((Integer) ZeusTransformUtils.preCheckCast(hashMap.get("what"), Integer.class, "com.byted.broadcast.lite")).intValue();
                AVMDLLog.d(TAG, "[debugUI] eventMap contains What" + loaderEventInfo.what);
            }
            if (hashMap.containsKey("taskType")) {
                loaderEventInfo.taskType = ((Integer) ZeusTransformUtils.preCheckCast(hashMap.get("taskType"), Integer.class, "com.byted.broadcast.lite")).intValue();
                AVMDLLog.d(TAG, "[debugUI] eventMap contains taskType" + loaderEventInfo.taskType);
            }
            if (hashMap.containsKey("off")) {
                loaderEventInfo.off = ((Long) ZeusTransformUtils.preCheckCast(hashMap.get("off"), Long.class, "com.byted.broadcast.lite")).longValue();
                AVMDLLog.d(TAG, "[debugUI] eventMap contains off" + loaderEventInfo.off);
            }
            if (hashMap.containsKey("endOff")) {
                loaderEventInfo.endOff = ((Long) ZeusTransformUtils.preCheckCast(hashMap.get("endOff"), Long.class, "com.byted.broadcast.lite")).longValue();
                AVMDLLog.d(TAG, "[debugUI] eventMap contains endOff" + loaderEventInfo.endOff);
            }
            if (hashMap.containsKey("fileHash")) {
                loaderEventInfo.fileHash = String.valueOf(hashMap.get("fileHash"));
                AVMDLLog.d(TAG, "[debugUI] eventMap contains fileHash" + loaderEventInfo.fileHash);
            }
            if (hashMap.containsKey("bytesLoaded")) {
                loaderEventInfo.bytesLoaded = ((Long) ZeusTransformUtils.preCheckCast(hashMap.get("bytesLoaded"), Long.class, "com.byted.broadcast.lite")).longValue();
                AVMDLLog.d(TAG, "[debugUI] eventMap contains bytesLoaded" + loaderEventInfo.bytesLoaded);
            }
            if (hashMap.containsKey("headers")) {
                str = String.valueOf(hashMap.get("headers"));
                AVMDLLog.d(TAG, "[debugUI] eventMap contains headers" + str);
            } else {
                str = "";
            }
            if (str != "") {
                for (String str2 : str.split("\r\n")) {
                    String[] split = str2.split(":");
                    loaderEventInfo.mHeaders.put(split[0], split[1]);
                }
            } else {
                AVMDLLog.d(TAG, "[debugUI] what" + loaderEventInfo.what);
                AVMDLLog.d(TAG, "[debugUI]no headers");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        Message obtainMessage = this.mLogHandler.obtainMessage();
        obtainMessage.what = loaderEventInfo.what;
        obtainMessage.obj = loaderEventInfo;
        obtainMessage.sendToTarget();
    }

    public long getInt64Value(int i, long j) {
        if (i == 8003 || i == 8004) {
            AVMDLDataLoaderListener aVMDLDataLoaderListener = this.mLiveListener;
            if (aVMDLDataLoaderListener != null) {
                return aVMDLDataLoaderListener.getInt64Value(i, j);
            }
            AVMDLLog.e("ttmdljava", "getInt64Value mLiveListener is nullptr, code: " + i);
        }
        AVMDLLog.d("ttmdljava", "getInt64Value code: " + i + " defaultValue: " + j);
        return j;
    }

    public void doParseHosts(String[] strArr) {
        AVMDLDNSParser.getInstance().doParseHosts(strArr);
    }

    private void hijack() {
        AVMDLLog.d("ttmdljava", "----hijack start");
        AVMDLDNSParser.processHijack();
        AVMDLLog.d("ttmdljava", "hijack clear net cache: ");
        clearNetinfoCache();
        AVMDLLog.d("ttmdljava", "****hijack end");
    }

    private boolean postMessage(AVMDLDataLoaderListener aVMDLDataLoaderListener, Message message) {
        AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo;
        AVMDLDataLoaderListener aVMDLDataLoaderListener2 = (AVMDLDataLoaderListener) ZeusTransformUtils.wrapperContextForParams(aVMDLDataLoaderListener, AVMDLDataLoaderListener.class, "com.byted.broadcast.lite");
        if (message.what == 701) {
            AVMDLLog.d("ttmdljava", "receive hijack err: ");
            hijack();
            return true;
        }
        if (aVMDLDataLoaderListener2 != null && message.obj != null && (aVMDLDataLoaderNotifyInfo = (AVMDLDataLoaderNotifyInfo) ZeusTransformUtils.preCheckCast(message.obj, AVMDLDataLoaderNotifyInfo.class, "com.byted.broadcast.lite")) != null) {
            aVMDLDataLoaderListener2.onNotify(aVMDLDataLoaderNotifyInfo);
        }
        return true;
    }

    private boolean postMessage(LoaderListener loaderListener, Message message) {
        LoaderEventInfo loaderEventInfo;
        LoaderListener loaderListener2 = (LoaderListener) ZeusTransformUtils.wrapperContextForParams(loaderListener, LoaderListener.class, "com.byted.broadcast.lite");
        if (loaderListener2 != null && message.obj != null && (loaderEventInfo = (LoaderEventInfo) ZeusTransformUtils.preCheckCast(message.obj, LoaderEventInfo.class, "com.byted.broadcast.lite")) != null) {
            if (message.what == 71) {
                loaderListener2.onLoaderTaskStart(loaderEventInfo);
                AVMDLLog.d("ttmdljava", "receive eventLog KeyIsLoaderEventStart");
            } else if (message.what == 72) {
                loaderListener2.onLoaderTaskCancel(loaderEventInfo);
                AVMDLLog.d("ttmdljava", "receive eventLog KeyIsLoaderEventCancel");
            } else if (message.what == 73) {
                loaderListener2.onLoaderTaskCompleted(loaderEventInfo);
                AVMDLLog.d("ttmdljava", "receive eventLog KeyIsLoaderEventCompleted");
            } else {
                AVMDLLog.d("ttmdljava", "receive eventLog fail");
            }
        }
        return true;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 23) {
            AVMDLCopyOperation aVMDLCopyOperation = (AVMDLCopyOperation) ZeusTransformUtils.preCheckCast(message.obj, AVMDLCopyOperation.class, "com.byted.broadcast.lite");
            if (aVMDLCopyOperation == null) {
                return true;
            }
            copyInternal(aVMDLCopyOperation);
            return true;
        }
        if (i == 3 || i == 51) {
            AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo = (AVMDLDataLoaderNotifyInfo) ZeusTransformUtils.preCheckCast(message.obj, AVMDLDataLoaderNotifyInfo.class, "com.byted.broadcast.lite");
            if (this.mWaitingCopyItem.size() > 0 && aVMDLDataLoaderNotifyInfo != null) {
                handleCopyMsg(aVMDLDataLoaderNotifyInfo);
            }
        }
        if (i == 12 || i == 9) {
            return postMessage(this.mLiveListener, message);
        }
        if (i == 71 || i == 72 || i == 73 || i == 74) {
            return postMessage(this.mEventListener, message);
        }
        return postMessage(this.mVodListener, message);
    }

    public void setBackUpIp(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        IPCache.getInstance().putBackUpIp(str, new AVMDLDNSInfo(11, str, str2, 0L, (String) null));
    }

    public void updateDNSInfo(String str, String str2, long j, String str3, int i) {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                _updateDNSInfo(this.mHandle, str, str2, j, str3, i);
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public String getAuth(String str) {
        String str2 = null;
        if (this.mState != 1 || !this.isSupportGetAuth) {
            return null;
        }
        this.mReadLock.lock();
        try {
            try {
                str2 = _getAuth(this.mHandle, str);
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
                this.isSupportGetAuth = false;
            }
            return str2;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public String getCDNLog(String str) {
        String str2 = null;
        if (this.mState != 1) {
            return null;
        }
        this.mReadLock.lock();
        try {
            try {
                str2 = _getCDNLog(this.mHandle, str);
            } catch (UnsatisfiedLinkError e2) {
                AVMDLLog.d(TAG, "not support get cdnlog," + e2.toString());
            }
            return str2;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public void p2pPredown(String str) {
        if (this.mState != 1) {
            return;
        }
        if (this.mConfigure.mLoaderType <= 0) {
            AVMDLLog.d(TAG, "not enable p2p,not need p2ppredown, configure loader type" + this.mConfigure.mLoaderType);
            return;
        }
        String encodeUrl = encodeUrl(str);
        if (TextUtils.isEmpty(encodeUrl)) {
            AVMDLLog.d(TAG, "encode url null, not need p2p predown");
            return;
        }
        AVMDLLog.d(TAG, "p2p predown start");
        this.mReadLock.lock();
        try {
            try {
                _p2pPredown(this.mHandle, encodeUrl);
            } catch (UnsatisfiedLinkError e2) {
                AVMDLLog.d(TAG, "p2p predown exception" + e2.toString());
            }
            AVMDLLog.d(TAG, "p2p predown end");
        } finally {
            this.mReadLock.unlock();
        }
    }

    private String encodeUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public void addDataSource(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AVMDLLog.d(TAG, "addDataSource: id: " + i + ", queyr: " + str);
        this.mWriteLock.lock();
        try {
            _addDataSource(this.mHandle, i, str);
        } catch (Exception | UnsatisfiedLinkError unused) {
        } catch (Throwable th) {
            this.mWriteLock.unlock();
            throw th;
        }
        this.mWriteLock.unlock();
    }

    public void setStartCompleteListener(AVMDLStartCompleteListener aVMDLStartCompleteListener) {
        this.mStartCompleteListener = (AVMDLStartCompleteListener) ZeusTransformUtils.wrapperContextForParams(aVMDLStartCompleteListener, AVMDLStartCompleteListener.class, "com.byted.broadcast.lite");
    }

    public void resumeFileWriteIO() {
        if (this.mState != 1) {
            return;
        }
        AVMDLLog.d(TAG, "resume file write io: ");
        this.mWriteLock.lock();
        try {
            if (this.mConfigure.mMaxFileMemCacheSize > 0) {
                _resumeFileWriteIO(this.mHandle);
                this.mConfigure.mMaxFileMemCacheSize = 0;
            }
        } catch (Exception | UnsatisfiedLinkError unused) {
        } catch (Throwable th) {
            this.mWriteLock.unlock();
            throw th;
        }
        this.mWriteLock.unlock();
    }

    public int onCellularAlwaysUp(long j) {
        AVMDLLog.d(TAG, "start on cellular netId: " + j);
        this.mWriteLock.lock();
        int i = -1;
        try {
            long j2 = this.mHandle;
            if (j2 != 0) {
                i = _onCellularAlwaysUp(j2, j, Build.VERSION.SDK_INT);
            }
        } catch (Exception | UnsatisfiedLinkError unused) {
        } catch (Throwable th) {
            this.mWriteLock.unlock();
            throw th;
        }
        this.mWriteLock.unlock();
        AVMDLLog.d(TAG, "end on cellular netId: " + j + " ret: " + i);
        return i;
    }

    public int onInitMultiNetworkEnv() {
        AVMDLLog.d(TAG, "start on init multinetwork env");
        this.mWriteLock.lock();
        int i = -1;
        try {
            long j = this.mHandle;
            if (j != 0) {
                i = _onInitMultiNetworkEnv(j, Build.VERSION.SDK_INT);
            }
        } catch (Exception | UnsatisfiedLinkError unused) {
        } catch (Throwable th) {
            this.mWriteLock.unlock();
            throw th;
        }
        this.mWriteLock.unlock();
        AVMDLLog.d(TAG, "end on init multinetwork env");
        return i;
    }

    public static String queryComponentEncode(String str) {
        if (isSupportQueryEncode && !TextUtils.isEmpty(str)) {
            AVMDLLog.d(TAG, "before encode, src: " + str);
            try {
                return _encodeUrl(str, 4);
            } catch (Exception e2) {
                AVMDLLog.d(TAG, "query ComponentEncode:err " + e2.getMessage());
                AVMDLLog.d(TAG, "query ComponentEncode:stacktrace " + e2.getStackTrace());
            } catch (UnsatisfiedLinkError e3) {
                isSupportQueryEncode = false;
                AVMDLLog.d(TAG, "query ComponentEncode:err " + e3.getMessage());
                AVMDLLog.d(TAG, "query ComponentEncode:stacktrace " + e3.getStackTrace());
            }
        }
        return null;
    }

    public static String makeTsFileKey(String str, String str2) {
        try {
            return _makeTsFileKey(str, str2);
        } catch (Exception e2) {
            AVMDLLog.e(TAG, "makeTsFileKey failed, other reason:  " + e2.getMessage());
            return null;
        } catch (UnsatisfiedLinkError e3) {
            AVMDLLog.e(TAG, "makeTsFileKey failed, native not support: " + e3.getMessage());
            return null;
        }
    }

    public synchronized void onTaskEvent(int i, String str, int i2, int i3, String str2) {
        JSONObject jSONObject;
        if (this.mTaskListener == null) {
            return;
        }
        if (AVMDLTaskEventID.taskTypeIsValid(i2)) {
            if (AVMDLTaskEventID.eventTypeIsValid(i3)) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        jSONObject = new JSONObject(str2);
                    } catch (Exception unused) {
                    }
                    this.mTaskListener.onTaskEventNotify(i, str, i2, i3, jSONObject);
                }
                jSONObject = null;
                this.mTaskListener.onTaskEventNotify(i, str, i2, i3, jSONObject);
            }
        }
    }

    public synchronized void setTaskEventListener(AVMDLTaskEventListener aVMDLTaskEventListener) {
        this.mTaskListener = (AVMDLTaskEventListener) ZeusTransformUtils.wrapperContextForParams(aVMDLTaskEventListener, AVMDLTaskEventListener.class, "com.byted.broadcast.lite");
    }

    public void suspendPreconnect() {
        setIntValue(KeyIsSetPreconnectState, 1);
    }

    public void resumePreConnect() {
        setIntValue(KeyIsSetPreconnectState, 0);
    }
}
