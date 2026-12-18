package com.bytedance.applog;

import android.accounts.Account;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.util.Utils;
import com.bytedance.bdinstall.ad;
import com.bytedance.bdinstall.ae;
import com.bytedance.bdinstall.af;
import com.bytedance.bdinstall.ap;
import com.bytedance.bdinstall.i_.b;
import com.bytedance.bdinstall.l_.c;
import com.bytedance.bdinstall.v;
import com.bytedance.d.a_;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class InitConfig {
    private static final String DEFAULT_DB_NAME = "bd_tea_agent.db";
    private b defaultSensitiveInterceptor;
    private c deviceCategory;
    private Account mAccount;
    private final String mAid;
    private boolean mAnonymous;
    private String mAppImei;
    private String mAppName;
    private volatile com.bytedance.bdinstall.e_.b mAppTraitCallback;
    private BDInstallInitHook mBDInstallInitHook;
    private String mChannel;
    private Map<String, Object> mCommonHeader;
    private String mDbName;
    private boolean mEnableListenNetChange;
    private boolean mEnablePlay;
    private a mEncrytor;
    private boolean mEventFilterEnable;
    private String mLanguage;
    private ad mLogger;
    private String mManifestVersion;
    private long mManifestVersionCode;
    private ap mPreInstallCallback;
    private String mRegion;
    private String mReleaseBuild;
    private af mSensitiveInfoProvider;
    private boolean mSilenceInBackground;
    private String mSpName;
    private boolean mTouristMode;
    private String mTweakedChannel;
    private long mUpdateVersionCode;
    private UriConfig mUriConfig;
    private String mVersion;
    private long mVersionCode;
    private String mVersionMinor;
    private ae mWrapperClient;
    private String mZiJieCloudPkg;
    private boolean mAutoStart = true;
    private boolean mLocalTest = false;
    private int mProcess = 0;
    private boolean mAutoActive = true;
    private boolean mAntiCheatingEnable = false;
    private boolean mHandleLifeCycle = false;
    private boolean mCongestionControlEnable = true;
    private boolean mMacEnable = true;
    private boolean mImeiEnable = true;
    private IpcDataChecker mIpcDataChecker = null;
    private v mAbContext = null;
    private boolean monitorEnabled = true;
    private boolean monitorAutoInit = true;
    private boolean mLogEnable = true;
    private boolean flushOnEnterBackgroundEnabled = false;
    private boolean stopOnEnterBackgroundEnabled = false;
    private boolean enableNetCommOpt = false;
    private boolean mOneKeyMigrateDetectEnabled = true;
    private boolean mCollectIpv6Enabled = true;
    private boolean mBDInstallEventTrackEnabled = false;
    private boolean mBDInstallCollectedMediaIdEnabled = false;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface IpcDataChecker {
        boolean checkIpcData(String[] strArr);
    }

    @Deprecated
    public InitConfig setAliyunUdid(String str) {
        return this;
    }

    @Deprecated
    public InitConfig setGoogleAid(String str) {
        return this;
    }

    public InitConfig(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalStateException("App id must not be empty!");
        }
        if (TextUtils.isEmpty(str2)) {
            throw new IllegalStateException("Channel must not be empty!");
        }
        this.mAid = str;
        this.mChannel = str2;
    }

    public InitConfig setLogger(ad adVar) {
        this.mLogger = (ad) ZeusTransformUtils.wrapperContextForParams(adVar, ad.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public ad getLogger() {
        return this.mLogger;
    }

    public boolean autoStart() {
        return this.mAutoStart;
    }

    public InitConfig setAutoStart(boolean z) {
        this.mAutoStart = z;
        return this;
    }

    public InitConfig setPreInstallChannelCallback(ap apVar) {
        this.mPreInstallCallback = (ap) ZeusTransformUtils.wrapperContextForParams(apVar, ap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public void setChannel(String str) {
        this.mChannel = str;
    }

    public InitConfig setReleaseBuild(String str) {
        this.mReleaseBuild = str;
        return this;
    }

    public String getReleaseBuild() {
        return this.mReleaseBuild;
    }

    public InitConfig putCommonHeader(Map<String, Object> map) {
        this.mCommonHeader = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public Map<String, Object> getCommonHeader() {
        return this.mCommonHeader;
    }

    public InitConfig setEnablePlay(boolean z) {
        this.mEnablePlay = z;
        return this;
    }

    public boolean isPlayEnable() {
        return this.mEnablePlay;
    }

    public String getAid() {
        return this.mAid;
    }

    public String getChannel() {
        return this.mChannel;
    }

    public InitConfig setLanguage(String str) {
        this.mLanguage = str;
        return this;
    }

    public String getLanguage() {
        return this.mLanguage;
    }

    public InitConfig setRegion(String str) {
        this.mRegion = str;
        return this;
    }

    public String getRegion() {
        return this.mRegion;
    }

    public InitConfig setProcess(boolean z) {
        this.mProcess = z ? 1 : 2;
        return this;
    }

    public int getProcess() {
        return this.mProcess;
    }

    public void setNeedAntiCheating(boolean z) {
        this.mAntiCheatingEnable = z;
    }

    public boolean isAntiCheatingEnable() {
        return this.mAntiCheatingEnable;
    }

    public InitConfig setUriConfig(int i) {
        this.mUriConfig = UriConfig.createUriConfig(i);
        return this;
    }

    public InitConfig setUriConfig(UriConfig uriConfig) {
        this.mUriConfig = uriConfig;
        return this;
    }

    public UriConfig getUriConfig() {
        return this.mUriConfig;
    }

    public InitConfig setEncryptor(a aVar) {
        this.mEncrytor = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public a getEncryptor() {
        return this.mEncrytor;
    }

    public InitConfig setAnonymous(boolean z) {
        this.mAnonymous = z;
        return this;
    }

    public boolean getAnonymous() {
        return this.mAnonymous;
    }

    public InitConfig setLocalTest(boolean z) {
        this.mLocalTest = z;
        return this;
    }

    public boolean getLocalTest() {
        return this.mLocalTest;
    }

    public InitConfig setAccount(Account account) {
        this.mAccount = account;
        return this;
    }

    public Account getAccount() {
        return this.mAccount;
    }

    public InitConfig setNetworkClient(ae aeVar) {
        this.mWrapperClient = (ae) ZeusTransformUtils.wrapperContextForParams(aeVar, ae.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public ae getNetworkClient() {
        return this.mWrapperClient;
    }

    public InitConfig setAppName(String str) {
        this.mAppName = str;
        return this;
    }

    public String getAppName() {
        return this.mAppName;
    }

    public InitConfig setVersion(String str) {
        this.mVersion = str;
        return this;
    }

    public String getVersion() {
        return this.mVersion;
    }

    public InitConfig setTweakedChannel(String str) {
        this.mTweakedChannel = str;
        return this;
    }

    public String getTweakedChannel() {
        return this.mTweakedChannel;
    }

    public InitConfig setTouristMode(boolean z) {
        this.mTouristMode = z;
        return this;
    }

    public boolean isTouristMode() {
        return this.mTouristMode;
    }

    public InitConfig setVersionCode(long j) {
        this.mVersionCode = j;
        return this;
    }

    public long getVersionCode() {
        return this.mVersionCode;
    }

    public InitConfig setUpdateVersionCode(long j) {
        this.mUpdateVersionCode = j;
        return this;
    }

    public long getUpdateVersionCode() {
        return this.mUpdateVersionCode;
    }

    public InitConfig setManifestVersionCode(long j) {
        this.mManifestVersionCode = j;
        return this;
    }

    public long getManifestVersionCode() {
        return this.mManifestVersionCode;
    }

    public InitConfig setManifestVersion(String str) {
        this.mManifestVersion = str;
        return this;
    }

    public String getManifestVersion() {
        return this.mManifestVersion;
    }

    public InitConfig setVersionMinor(String str) {
        this.mVersionMinor = str;
        return this;
    }

    public String getVersionMinor() {
        return this.mVersionMinor;
    }

    public InitConfig setZiJieCloudPkg(String str) {
        this.mZiJieCloudPkg = str;
        return this;
    }

    public String getZiJieCloudPkg() {
        return this.mZiJieCloudPkg;
    }

    public boolean isSilenceInBackground() {
        return this.mSilenceInBackground;
    }

    public void setSilenceInBackground(boolean z) {
        this.mSilenceInBackground = z;
    }

    public boolean isAutoActive() {
        return this.mAutoActive;
    }

    public void setAutoActive(boolean z) {
        this.mAutoActive = z;
    }

    public boolean isHandleLifeCycle() {
        return this.mHandleLifeCycle;
    }

    public void setHandleLifeCycle(boolean z) {
        this.mHandleLifeCycle = z;
    }

    public boolean isCongestionControlEnable() {
        return this.mCongestionControlEnable;
    }

    public void setCongestionControlEnable(boolean z) {
        this.mCongestionControlEnable = z;
    }

    public String getDbName() {
        if (TextUtils.isEmpty(this.mDbName)) {
            return Utils.toString(this.mAid) + "@" + DEFAULT_DB_NAME;
        }
        return this.mDbName;
    }

    public InitConfig setDbName(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.mDbName = str;
        }
        return this;
    }

    public String getSpName() {
        return this.mSpName;
    }

    public InitConfig setSpName(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.mSpName = str;
        }
        return this;
    }

    public InitConfig setAbContext(v vVar) {
        this.mAbContext = (v) ZeusTransformUtils.wrapperContextForParams(vVar, v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public v getAbContext() {
        return this.mAbContext;
    }

    public ap getPreInstallCallback() {
        return this.mPreInstallCallback;
    }

    public af getSensitiveInfoProvider() {
        return this.mSensitiveInfoProvider;
    }

    public void setSensitiveInfoProvider(af afVar) {
        this.mSensitiveInfoProvider = (af) ZeusTransformUtils.wrapperContextForParams(afVar, af.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public boolean isMacEnable() {
        return this.mMacEnable;
    }

    public void setMacEnable(boolean z) {
        this.mMacEnable = z;
    }

    public boolean isImeiEnable() {
        return this.mImeiEnable;
    }

    public void setImeiEnable(boolean z) {
        this.mImeiEnable = z;
    }

    public String getAppImei() {
        return this.mAppImei;
    }

    public void setAppImei(String str) {
        this.mAppImei = str;
    }

    public boolean isEventFilterEnable() {
        return this.mEventFilterEnable;
    }

    public void setEventFilterEnable(boolean z) {
        this.mEventFilterEnable = z;
    }

    public void setMonitorAutoInit(boolean z) {
        this.monitorAutoInit = z;
    }

    public boolean isMonitorAutoInit() {
        return this.monitorAutoInit;
    }

    public InitConfig setIpcDataChecker(IpcDataChecker ipcDataChecker) {
        this.mIpcDataChecker = (IpcDataChecker) ZeusTransformUtils.wrapperContextForParams(ipcDataChecker, IpcDataChecker.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public IpcDataChecker getIpcDataChecker() {
        return this.mIpcDataChecker;
    }

    public void setAppTraitCallback(com.bytedance.bdinstall.e_.b bVar) {
        this.mAppTraitCallback = (com.bytedance.bdinstall.e_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.bdinstall.e_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public com.bytedance.bdinstall.e_.b getAppTraitCallback() {
        return this.mAppTraitCallback;
    }

    public InitConfig setBDInstallInitHook(BDInstallInitHook bDInstallInitHook) {
        this.mBDInstallInitHook = (BDInstallInitHook) ZeusTransformUtils.wrapperContextForParams(bDInstallInitHook, BDInstallInitHook.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public BDInstallInitHook getBDInstallInitHook() {
        return this.mBDInstallInitHook;
    }

    public boolean isEnableListenNetChange() {
        return this.mEnableListenNetChange;
    }

    public void setEnableListenNetChange(boolean z) {
        this.mEnableListenNetChange = z;
    }

    public InitConfig setLogEnable(boolean z) {
        this.mLogEnable = z;
        return this;
    }

    public boolean isLogEnable() {
        return this.mLogEnable;
    }

    public InitConfig setFlushOnEnterBackgroundEnabled(boolean z) {
        this.flushOnEnterBackgroundEnabled = z;
        return this;
    }

    public boolean isFlushOnEnterBackgroundEnabled() {
        return this.flushOnEnterBackgroundEnabled;
    }

    public InitConfig setStopOnEnterBackgroundEnabled(boolean z) {
        this.stopOnEnterBackgroundEnabled = z;
        return this;
    }

    public boolean isStopOnEnterBackgroundEnabled() {
        return this.stopOnEnterBackgroundEnabled;
    }

    public void setDeviceCategory(c cVar) {
        this.deviceCategory = cVar;
    }

    public c getDeviceCategory() {
        return this.deviceCategory;
    }

    public void setNetCommOptEnabled(boolean z) {
        this.enableNetCommOpt = z;
    }

    public boolean isNetCommOptEnabled() {
        return this.enableNetCommOpt;
    }

    public void setOneKeyMigrateDetectEnabled(boolean z) {
        this.mOneKeyMigrateDetectEnabled = z;
    }

    public boolean isOneKeyMigrateDetectEnabled() {
        return this.mOneKeyMigrateDetectEnabled;
    }

    public void setCollectIpv6Enabled(boolean z) {
        this.mCollectIpv6Enabled = z;
    }

    public boolean isCollectIpv6Enabled() {
        return this.mCollectIpv6Enabled;
    }

    public void setDefaultSensitiveInterceptor(b bVar) {
        this.defaultSensitiveInterceptor = bVar;
    }

    public b getDefaultSensitiveInterceptor() {
        return this.defaultSensitiveInterceptor;
    }

    public void setBDInstallEventTrack(boolean z) {
        this.mBDInstallEventTrackEnabled = z;
    }

    public boolean getBDInstallEventTrack() {
        return this.mBDInstallEventTrackEnabled;
    }

    public void setBDInstallCollectedMediaId(boolean z) {
        this.mBDInstallCollectedMediaIdEnabled = z;
    }

    public boolean isBDInstallCollectMediaId() {
        return this.mBDInstallCollectedMediaIdEnabled;
    }
}
