package com.apm.insight;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.runtime.ConfigManager;
import glide.d_.a.d;
import glide.d_.a.e;
import glide.d_.b.l;
import glide.d_.b.n;
import glide.d_.b.s.b;
import glide.d_.b.u.p;
import glide.d_.b.w.f;
import glide.d_.b.w.o;
import glide.d_.b.w.q;
import glide.d_.b.w.r;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class MonitorCrash {
    private static final String TAG = "MonitorCrash";
    private static volatile boolean sAppMonitorCrashInit;
    public static String sDefaultApplogUrl;
    private volatile boolean isAppLogInit;
    public volatile d mApmApplogConfig;
    public Config mConfig;
    private Context mContext;
    public AttachUserData mCustomData;
    public AttachUserData mCustomLongData;
    private boolean mIsApp;
    public HeaderParams mParams;
    private AtomicBoolean mStarted;
    public Map<String, String> mTagMap;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class Config {
        public String a;
        public String b;

        /* renamed from: c, reason: collision with root package name */
        public String f223c;

        /* renamed from: d, reason: collision with root package name */
        public long f224d;

        /* renamed from: e, reason: collision with root package name */
        public String f225e;

        /* renamed from: f, reason: collision with root package name */
        public String[] f226f;
        public String[] g;
        public AttachUserData h;
        public String i;
        public String j;
        public String k;
        public d l;
        public boolean m;
        public String n;
        public IDynamicParams o;
        public Map<String, String> p;
        public boolean q;
        public boolean r;
        public boolean s;
        public boolean t;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
        public static class Builder {
            public Config a;

            public Builder(@NonNull String str) {
                Config config = new Config(null);
                this.a = config;
                config.a = str;
            }

            public /* synthetic */ Builder(String str, a aVar) {
                this(str);
            }

            public final Builder a() {
                this.a.q = false;
                return this;
            }

            public Builder autoStart(boolean z) {
                this.a.t = z;
                return this;
            }

            public Config build() {
                return this.a;
            }

            public Builder channel(@NonNull String str) {
                this.a.f223c = str;
                return this;
            }

            public Builder customData(@NonNull AttachUserData attachUserData) {
                this.a.h = attachUserData;
                return this;
            }

            public Builder customFile(CrashInfoCallback crashInfoCallback) {
                q.e(crashInfoCallback);
                return this;
            }

            public Builder debugMode(boolean z) {
                Npth.getConfigManager().setDebugMode(z);
                return this;
            }

            public Builder dynamicParams(@NonNull IDynamicParams iDynamicParams) {
                this.a.o = iDynamicParams;
                return this;
            }

            public Builder networkClient(glide.d_.a.f.a aVar) {
                if (aVar != null) {
                    n.j(aVar);
                    glide.d_.a.a.x(aVar);
                }
                a();
                return this;
            }

            public Builder pageViewTags(Map<String, String> map) {
                this.a.p = map;
                return this;
            }

            public Builder token(@NonNull String str) {
                this.a.b = str;
                return this;
            }

            public Builder url(@NonNull String str) {
                this.a.n = str;
                a();
                return this;
            }

            public Builder versionCode(long j) {
                this.a.f224d = j;
                return this;
            }

            public Builder versionName(@NonNull String str) {
                this.a.f225e = str;
                return this;
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
        public interface IDynamicParams {
            String getDid();

            String getUserId();
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
        public static class SdkBuilder {
            public Config a;

            public SdkBuilder(@NonNull String str) {
                Config config = new Config(null);
                this.a = config;
                config.a = str;
            }

            public /* synthetic */ SdkBuilder(String str, a aVar) {
                this(str);
            }

            public SdkBuilder acceptWithActivity(boolean z) {
                this.a.m = z;
                return this;
            }

            public SdkBuilder autoStart(boolean z) {
                this.a.t = z;
                return this;
            }

            public Config build() {
                return this.a;
            }

            public SdkBuilder channel(@NonNull String str) {
                this.a.f223c = str;
                return this;
            }

            public SdkBuilder customData(@NonNull AttachUserData attachUserData) {
                this.a.h = attachUserData;
                return this;
            }

            public SdkBuilder customPageView(boolean z) {
                this.a.r = z;
                return this;
            }

            public SdkBuilder debugMode(boolean z) {
                Npth.getConfigManager().setDebugMode(z);
                return this;
            }

            public SdkBuilder disablePageView() {
                this.a.s = false;
                return this;
            }

            public SdkBuilder disableSelfMonitor() {
                this.a.q = false;
                return this;
            }

            public SdkBuilder dynamicParams(@NonNull IDynamicParams iDynamicParams) {
                this.a.o = iDynamicParams;
                return this;
            }

            public SdkBuilder enableAnrMonitor(boolean z) {
                Npth.getConfigManager().setAnrEnable(z);
                return this;
            }

            public SdkBuilder enableJavaCrash(boolean z) {
                Npth.getConfigManager().setJavaCrashEnable(z);
                return this;
            }

            public SdkBuilder enableNativeCrash(boolean z) {
                Npth.getConfigManager().setNativeCrashEnable(z);
                return this;
            }

            public SdkBuilder enableRegisterJavaCrash(boolean z) {
                Npth.getConfigManager().setDebugMode(z);
                return this;
            }

            public SdkBuilder keyWords(String... strArr) {
                this.a.f226f = strArr;
                return this;
            }

            public SdkBuilder pageViewTags(Map<String, String> map) {
                this.a.p = map;
                return this;
            }

            public SdkBuilder soList(String... strArr) {
                this.a.g = strArr;
                return this;
            }

            public SdkBuilder token(@NonNull String str) {
                this.a.b = str;
                return this;
            }

            public SdkBuilder url(@NonNull String str) {
                this.a.n = str;
                return disableSelfMonitor();
            }

            public SdkBuilder versionCode(long j) {
                this.a.f224d = j;
                return this;
            }

            public SdkBuilder versionName(@NonNull String str) {
                this.a.f225e = str;
                return this;
            }
        }

        public Config() {
            this.f224d = -1L;
            this.m = false;
            this.p = null;
            this.q = true;
            this.r = false;
            this.s = true;
            this.t = true;
        }

        public /* synthetic */ Config(a aVar) {
            this();
        }

        public static Builder app(@NonNull String str) {
            return new Builder(str, null);
        }

        public static SdkBuilder sdk(@NonNull String str) {
            return new SdkBuilder(str, null);
        }

        public String getDeviceId() {
            IDynamicParams iDynamicParams = this.o;
            return iDynamicParams == null ? this.i : iDynamicParams.getDid();
        }

        public String getSSID() {
            return this.k;
        }

        public String getUID() {
            IDynamicParams iDynamicParams = this.o;
            return iDynamicParams == null ? this.j : iDynamicParams.getUserId();
        }

        public Config setChannel(String str) {
            this.f223c = str;
            d dVar = this.l;
            if (dVar != null) {
                dVar.P(str);
            }
            b.e();
            return this;
        }

        @Deprecated
        public Config setDeviceId(String str) {
            return setDeviceId(str, true);
        }

        @Deprecated
        public Config setDeviceId(String str, boolean z) {
            this.i = str;
            d dVar = this.l;
            if (dVar != null) {
                dVar.R(str);
            }
            if (z) {
                b.e();
            }
            return this;
        }

        public Config setPackageName(String str) {
            return setPackageName(str);
        }

        public Config setPackageName(String... strArr) {
            this.f226f = strArr;
            b.e();
            return this;
        }

        @Deprecated
        public Config setSSID(String str) {
            this.k = str;
            b.e();
            return this;
        }

        public Config setSoList(String[] strArr) {
            this.g = strArr;
            b.e();
            return this;
        }

        @Deprecated
        public Config setUID(String str) {
            this.j = str;
            b.e();
            return this;
        }
    }

    @Deprecated
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface HeaderParams {
        Map<String, Object> getCommonParams();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements Runnable {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ Context b;

        public a(boolean z, Context context) {
            this.a = z;
            this.b = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MonitorCrash.this.isAppLogInit) {
                return;
            }
            if (!glide.d_.b.t.n.e()) {
                glide.d_.b.t.n.f();
            }
            if (glide.u(MonitorCrash.this.mConfig.a)) {
                MonitorCrash.this.isAppLogInit = true;
                if (MonitorCrash.sDefaultApplogUrl != null) {
                    e.a aVar = new e.a();
                    aVar.f(MonitorCrash.sDefaultApplogUrl + "/apm/device_register");
                    aVar.g(new String[]{MonitorCrash.sDefaultApplogUrl + "/monitor/collect/c/session"});
                    MonitorCrash.this.mApmApplogConfig.V(aVar.a());
                }
                if (this.a) {
                    MonitorCrash.this.mApmApplogConfig.U((int) MonitorCrash.this.mConfig.f224d);
                    MonitorCrash.this.mApmApplogConfig.X((int) MonitorCrash.this.mConfig.f224d);
                    MonitorCrash.this.mApmApplogConfig.Y(MonitorCrash.this.mConfig.f225e);
                    MonitorCrash.this.mApmApplogConfig.S(MonitorCrash.this.mConfig.f225e);
                    MonitorCrash.this.mApmApplogConfig.W(MonitorCrash.this.mConfig.f225e);
                } else {
                    String k = glide.d_.b.k.b.k(l.b());
                    HashMap hashMap = new HashMap();
                    hashMap.put("host_app_id", k);
                    hashMap.put("sdk_version", MonitorCrash.this.mConfig.f225e);
                    MonitorCrash.this.mApmApplogConfig.O(hashMap);
                }
                if (!TextUtils.isEmpty(MonitorCrash.this.mConfig.getDeviceId())) {
                    MonitorCrash.this.mApmApplogConfig.R(MonitorCrash.this.mConfig.getDeviceId());
                }
                if (!TextUtils.isEmpty(MonitorCrash.this.mConfig.f223c)) {
                    MonitorCrash.this.mApmApplogConfig.P(MonitorCrash.this.mConfig.f223c);
                }
                MonitorCrash.this.mApmApplogConfig.Q(MonitorCrash.this.mConfig.r);
                MonitorCrash monitorCrash = MonitorCrash.this;
                if (monitorCrash.mConfig.p == null) {
                    glide.d_.a.a.n(this.b, monitorCrash.mApmApplogConfig);
                } else {
                    glide.d_.a.a.o(this.b, monitorCrash.mApmApplogConfig, MonitorCrash.this.mConfig.p);
                }
            }
        }
    }

    private MonitorCrash(@NonNull Context context, @NonNull Config config) {
        this.mTagMap = new ConcurrentHashMap();
        this.isAppLogInit = false;
        this.mStarted = new AtomicBoolean(false);
        this.mContext = context;
        this.mConfig = config;
        this.mCustomData = config.h;
    }

    private MonitorCrash(Config config, Context context, String str, long j, String str2) {
        this.mTagMap = new ConcurrentHashMap();
        this.isAppLogInit = false;
        this.mStarted = new AtomicBoolean(false);
        config = config == null ? new Config(null) : config;
        this.mConfig = config;
        config.a = str;
        config.f224d = j;
        config.f225e = str2;
        l.j(context, this);
        initAppLog(context, true);
    }

    private MonitorCrash(Config config, String str, long j, String str2, String... strArr) {
        this.mTagMap = new ConcurrentHashMap();
        this.isAppLogInit = false;
        this.mStarted = new AtomicBoolean(false);
        config = config == null ? new Config(null) : config;
        this.mConfig = config;
        config.a = str;
        config.f224d = j;
        config.f225e = str2;
        config.f226f = strArr;
        l.k(this);
        initAppLog(n.x(), false);
    }

    private MonitorCrash(String str, long j, String str2, String... strArr) {
        this((Config) null, str, j, str2, strArr);
    }

    private static void checkInit(String str) {
        if (l.b == null || l.b.mConfig == null || TextUtils.equals(l.b.mConfig.a, str)) {
            return;
        }
        if (n.z().isDebugMode()) {
            throw new RuntimeException("Duplicate init App MonitorCrash with different aids.");
        }
        Log.e(TAG, "Duplicate init App MonitorCrash with different aids.");
    }

    @Nullable
    public static synchronized MonitorCrash init(@NonNull Context context, @NonNull Config config) {
        MonitorCrash monitorCrash;
        synchronized (MonitorCrash.class) {
            if (!sAppMonitorCrashInit) {
                if (TextUtils.isEmpty(config.b)) {
                    Log.e(TAG, "MonitorCrash init without token.");
                }
                MonitorCrash monitorCrash2 = new MonitorCrash(context, config);
                monitorCrash2.mIsApp = true;
                if (TextUtils.isEmpty(config.f225e) || config.f224d == -1) {
                    try {
                        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                        if (config.f224d == -1) {
                            config.f224d = packageInfo.versionCode;
                        }
                        config.f225e = packageInfo.versionName;
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                if (!TextUtils.isEmpty(config.n)) {
                    sDefaultApplogUrl = config.n;
                    monitorCrash2.setReportUrl(config.n);
                }
                if (!config.q) {
                    o.c();
                }
                Map<String, String> map = config.p;
                if (map != null) {
                    monitorCrash2.mTagMap.putAll(map);
                }
                if (config.t) {
                    monitorCrash2.start();
                } else {
                    l.b = monitorCrash2;
                }
                sAppMonitorCrashInit = true;
            }
            checkInit(config.a);
            monitorCrash = l.b;
        }
        return monitorCrash;
    }

    @Nullable
    @Deprecated
    public static MonitorCrash init(Context context, String str, long j, String str2) {
        if (!sAppMonitorCrashInit) {
            synchronized (MonitorCrash.class) {
                if (!sAppMonitorCrashInit) {
                    q.d(context, Npth.getConfigManager().isJavaCrashEnable(), Npth.getConfigManager().isJavaCrashEnable(), Npth.getConfigManager().isNativeCrashEnable(), Npth.getConfigManager().isAnrEnable(), 0L);
                    MonitorCrash monitorCrash = new MonitorCrash((Config) null, context, str, j, str2);
                    sAppMonitorCrashInit = true;
                    return monitorCrash;
                }
            }
        }
        checkInit(str);
        return l.b;
    }

    private void initAppLog(Context context, boolean z) {
        synchronized (this) {
            if (this.mApmApplogConfig == null) {
                Config config = this.mConfig;
                this.mApmApplogConfig = new d(config.a, config.b, "empty");
                this.mConfig.l = this.mApmApplogConfig;
            }
        }
        initAppLogAsync(context, z);
    }

    private void initAppLogAsync(Context context, boolean z) {
        r.b().f(new a(z, context), 5L);
    }

    public static synchronized MonitorCrash initSDK(@NonNull Context context, @NonNull Config config) {
        synchronized (MonitorCrash.class) {
            if (TextUtils.isEmpty(config.b)) {
                Log.e(TAG, config.a + " MonitorCrash init without token.");
            }
            MonitorCrash a2 = l.a(config.a);
            if (a2 != null) {
                Log.e(TAG, "Duplicate init MonitorCrash with same aid.");
                return a2;
            }
            MonitorCrash monitorCrash = new MonitorCrash(context, config);
            monitorCrash.mIsApp = false;
            if (sDefaultApplogUrl == null && !TextUtils.isEmpty(config.n)) {
                sDefaultApplogUrl = config.n;
                monitorCrash.setReportUrl(config.n);
            }
            if (!config.q) {
                o.c();
            }
            Map<String, String> map = config.p;
            if (map != null) {
                monitorCrash.mTagMap.putAll(map);
            }
            if (config.t) {
                monitorCrash.start();
            }
            return monitorCrash;
        }
    }

    @Deprecated
    public static MonitorCrash initSDK(Context context, String str, long j, String str2, String str3) {
        q.d(context, Npth.getConfigManager().isJavaCrashEnable(), Npth.getConfigManager().isJavaCrashEnable(), Npth.getConfigManager().isNativeCrashEnable(), Npth.getConfigManager().isAnrEnable(), 0L);
        MonitorCrash monitorCrash = new MonitorCrash(str, j, str2, str3);
        monitorCrash.config().setPackageName(str3);
        return monitorCrash;
    }

    @Deprecated
    public static MonitorCrash initSDK(Context context, String str, long j, String str2, String str3, String[] strArr) {
        q.d(context, Npth.getConfigManager().isJavaCrashEnable(), Npth.getConfigManager().isJavaCrashEnable(), Npth.getConfigManager().isNativeCrashEnable(), Npth.getConfigManager().isAnrEnable(), 0L);
        MonitorCrash monitorCrash = new MonitorCrash(str, j, str2, str3);
        monitorCrash.config().setPackageName(str3).setSoList(strArr);
        return monitorCrash;
    }

    @Deprecated
    public static MonitorCrash initSDK(Context context, String str, long j, String str2, String... strArr) {
        q.d(context, Npth.getConfigManager().isJavaCrashEnable(), Npth.getConfigManager().isJavaCrashEnable(), Npth.getConfigManager().isNativeCrashEnable(), Npth.getConfigManager().isAnrEnable(), 0L);
        MonitorCrash monitorCrash = new MonitorCrash(str, j, str2, strArr);
        monitorCrash.config().setPackageName(strArr);
        return monitorCrash;
    }

    @Deprecated
    public static MonitorCrash initSDK(Context context, String str, long j, String str2, String[] strArr, String[] strArr2) {
        q.d(context, Npth.getConfigManager().isJavaCrashEnable(), Npth.getConfigManager().isJavaCrashEnable(), Npth.getConfigManager().isNativeCrashEnable(), Npth.getConfigManager().isAnrEnable(), 0L);
        MonitorCrash monitorCrash = new MonitorCrash(str, j, str2, strArr);
        monitorCrash.config().setPackageName(strArr).setSoList(strArr2);
        return monitorCrash;
    }

    @Deprecated
    public static MonitorCrash initSDKWithConfig(Context context, Config config, String str, long j, String str2, String str3, String[] strArr) {
        q.d(context, Npth.getConfigManager().isJavaCrashEnable(), Npth.getConfigManager().isJavaCrashEnable(), Npth.getConfigManager().isNativeCrashEnable(), Npth.getConfigManager().isAnrEnable(), 0L);
        MonitorCrash monitorCrash = new MonitorCrash(config, str, j, str2, str3);
        monitorCrash.config().setPackageName(str3).setSoList(strArr);
        return monitorCrash;
    }

    @Deprecated
    public static MonitorCrash initSDKWithConfig(Context context, Config config, String str, long j, String str2, String... strArr) {
        q.d(context, Npth.getConfigManager().isJavaCrashEnable(), Npth.getConfigManager().isJavaCrashEnable(), Npth.getConfigManager().isNativeCrashEnable(), Npth.getConfigManager().isAnrEnable(), 0L);
        MonitorCrash monitorCrash = new MonitorCrash(config, str, j, str2, strArr);
        monitorCrash.config().setPackageName(strArr);
        return monitorCrash;
    }

    @Deprecated
    public static MonitorCrash initSDKWithConfig(Context context, Config config, String str, long j, String str2, String[] strArr, String[] strArr2) {
        q.d(context, Npth.getConfigManager().isJavaCrashEnable(), Npth.getConfigManager().isJavaCrashEnable(), Npth.getConfigManager().isNativeCrashEnable(), Npth.getConfigManager().isAnrEnable(), 0L);
        MonitorCrash monitorCrash = new MonitorCrash(config, str, j, str2, strArr);
        monitorCrash.config().setPackageName(strArr).setSoList(strArr2);
        return monitorCrash;
    }

    @Nullable
    @Deprecated
    public static MonitorCrash initWithConfig(Context context, Config config, String str, long j, String str2) {
        if (!sAppMonitorCrashInit) {
            synchronized (MonitorCrash.class) {
                if (!sAppMonitorCrashInit) {
                    q.d(context, Npth.getConfigManager().isJavaCrashEnable(), Npth.getConfigManager().isJavaCrashEnable(), Npth.getConfigManager().isNativeCrashEnable(), Npth.getConfigManager().isAnrEnable(), 0L);
                    MonitorCrash monitorCrash = new MonitorCrash(config, context, str, j, str2);
                    sAppMonitorCrashInit = true;
                    return monitorCrash;
                }
            }
        }
        checkInit(str);
        return l.b;
    }

    public static void reInitAppLog(String str) {
        MonitorCrash a2;
        try {
            if (!TextUtils.isEmpty(str) && glide.d_.a.a.i(str) == null) {
                boolean z = false;
                if (l.b == null || !TextUtils.equals(str, l.b.mConfig.a)) {
                    a2 = l.a(str);
                } else {
                    a2 = l.b;
                    z = true;
                }
                if (a2 != null && !a2.isAppLogInit) {
                    Application y = n.y();
                    if (a2.mApmApplogConfig == null) {
                        a2.initAppLog(y, z);
                    } else {
                        a2.initAppLogAsync(y, z);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Deprecated
    public static void setDefaultReportUrlPrefix(String str) {
        n.z().setLaunchCrashUrl(str + ConfigManager.EXCEPTION_URL_SUFFIX);
        n.z().setLaunchCrashUrl2(str + ConfigManager.LAUNCH_URL_SUFFIX);
        n.z().setJavaCrashUploadUrl(str + ConfigManager.JAVA_URL_SUFFIX);
        n.z().setNativeCrashUrl(str + ConfigManager.NATIVE_URL_SUFFIX);
        n.z().setConfigUrl(str + ConfigManager.CONFIG_URL_SUFFIX);
        n.z().setAlogUploadUrl(str + ConfigManager.ALOG_URL_SUFFIX);
        n.z().setFileUploadUrl(str + ConfigManager.FILE_UPLOAD_URL_SUFFIX);
        sDefaultApplogUrl = str;
    }

    public MonitorCrash addTags(String str, String str2) {
        this.mTagMap.put(str, str2);
        return this;
    }

    @NonNull
    public Config config() {
        return this.mConfig;
    }

    public Map<String, String> getPvTags() {
        Config config = this.mConfig;
        if (config == null) {
            return null;
        }
        return config.p;
    }

    public Map<String, String> getTags() {
        return this.mTagMap;
    }

    public void registerCrashCallback(ICrashCallback iCrashCallback, CrashType crashType) {
        q.f(iCrashCallback, crashType);
    }

    public void registerOOMCallback(IOOMCallback iOOMCallback) {
        q.g(iOOMCallback);
    }

    public void reportCustomErr(String str, String str2, @NonNull Throwable th) {
        reportCustomErr(str, str2, th, null);
    }

    public void reportCustomErr(String str, String str2, @NonNull Throwable th, @Nullable Map<String, String> map) {
        if (TextUtils.isEmpty(str2)) {
            str2 = "EnsureNotReachHere";
        }
        l.c.c(this, th, str, true, map, str2, "core_exception_monitor");
    }

    public void reportCustomErr(StackTraceElement[] stackTraceElementArr, int i, @Nullable String str, String str2, @Nullable Map<String, String> map) {
        if (TextUtils.isEmpty(str2)) {
            str2 = "EnsureNotReachHere";
        }
        l.c.i(stackTraceElementArr, i, str, str2, map);
    }

    @Deprecated
    public MonitorCrash setCustomDataCallback(AttachUserData attachUserData) {
        this.mCustomData = attachUserData;
        return this;
    }

    @Deprecated
    public MonitorCrash setReportUrl(String str) {
        int i;
        if (TextUtils.isEmpty(str)) {
            return this;
        }
        int indexOf = str.indexOf("://");
        if (indexOf < 0) {
            i = 8;
            str = "https://" + str;
        } else {
            i = indexOf + 3;
        }
        int indexOf2 = str.indexOf("/", i);
        if (indexOf2 >= 0) {
            str = str.substring(0, indexOf2);
        }
        p.a("set url " + str);
        n.z().setLaunchCrashUrl(str + ConfigManager.EXCEPTION_URL_SUFFIX);
        n.z().setJavaCrashUploadUrl(str + ConfigManager.JAVA_URL_SUFFIX);
        n.z().setNativeCrashUrl(str + ConfigManager.NATIVE_URL_SUFFIX);
        n.z().setConfigUrl(str + ConfigManager.CONFIG_URL_SUFFIX);
        n.z().setAlogUploadUrl(str + ConfigManager.ALOG_URL_SUFFIX);
        n.z().setFileUploadUrl(str + ConfigManager.FILE_UPLOAD_URL_SUFFIX);
        sDefaultApplogUrl = str;
        return this;
    }

    public void start() {
        Context context;
        if (!this.mStarted.compareAndSet(false, true) || this.mConfig == null || (context = this.mContext) == null) {
            return;
        }
        q.d(context, Npth.getConfigManager().isJavaCrashEnable(), Npth.getConfigManager().isJavaCrashEnable(), Npth.getConfigManager().isNativeCrashEnable(), Npth.getConfigManager().isAnrEnable(), 0L);
        if (this.mConfig.s) {
            initAppLog(this.mContext, this.mIsApp);
        }
        if (this.mIsApp) {
            l.j(this.mContext, this);
        } else {
            l.k(this);
        }
    }

    public void unregisterCrashCallback(ICrashCallback iCrashCallback, CrashType crashType) {
        q.u(iCrashCallback, crashType);
    }

    public void unregisterOOMCallback(IOOMCallback iOOMCallback, CrashType crashType) {
        q.h(iOOMCallback, crashType);
    }

    @Deprecated
    public MonitorCrash withOtherHeaders(@Nullable HeaderParams headerParams) {
        this.mParams = headerParams;
        return this;
    }
}
