package com.bytedance.android.live.saas.middleware;

import android.util.Log;
import com.bytedance.android.dy.saas.utuid.IUtUidStore;
import com.bytedance.android.dy.saas.utuid.UtUidConfig;
import com.bytedance.android.live.base.api.IHostPermissionWrapper;
import com.bytedance.android.live.saas.middleware.alog.ALogConfig;
import com.bytedance.android.live.saas.middleware.alog.ALogProxy;
import com.bytedance.android.live.saas.middleware.alog.ILogProtocol;
import com.bytedance.android.live.saas.middleware.applog.AppLogConfig;
import com.bytedance.android.live.saas.middleware.applog.AppLogProxy;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.live.saas.middleware.base.BaseFunction;
import com.bytedance.android.live.saas.middleware.base.FunctionFactory;
import com.bytedance.android.live.saas.middleware.base.IConfiguration;
import com.bytedance.android.live.saas.middleware.fresco.FrescoConfig;
import com.bytedance.android.live.saas.middleware.fresco.FrescoProxy;
import com.bytedance.android.live.saas.middleware.login.ILogin;
import com.bytedance.android.live.saas.middleware.login.LoginConfig;
import com.bytedance.android.live.saas.middleware.login.LoginProxy;
import com.bytedance.android.live.saas.middleware.monitor.IMonitorReport;
import com.bytedance.android.live.saas.middleware.monitor.MonitorConfig;
import com.bytedance.android.live.saas.middleware.monitor.MonitorProxy;
import com.bytedance.android.live.saas.middleware.network.NetworkConfig;
import com.bytedance.android.live.saas.middleware.network.NetworkProxy;
import com.bytedance.android.live.saas.middleware.npth.NpthConfig;
import com.bytedance.android.live.saas.middleware.npth.NpthProxy;
import com.bytedance.android.live.saas.middleware.sec.ISecSdk;
import com.bytedance.android.live.saas.middleware.sec.SecConfig;
import com.bytedance.android.live.saas.middleware.sec.SecProxy;
import com.bytedance.android.live.saas.middleware.utuid.UtUidProxy;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: BDLiveSdkConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\t\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001e\u001fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J!\u0010\u001a\u001a\u0004\u0018\u0001H\u001b\"\u0004\b\u0000\u0010\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u001b0\u0011¢\u0006\u0002\u0010\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eRM\u0010\u000f\u001a>\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0011\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0006\b\u0001\u0012\u00020\u00010\u00120\u0010j\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0011\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0006\b\u0001\u0012\u00020\u00010\u0012`\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R#\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0006\b\u0001\u0012\u00020\u00010\u00120\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006 "}, d2 = {"Lcom/bytedance/android/live/saas/middleware/BDLiveSdkConfig;", "", "()V", "hostPermission", "Lcom/bytedance/android/live/base/api/IHostPermissionWrapper;", "getHostPermission", "()Lcom/bytedance/android/live/base/api/IHostPermissionWrapper;", "setHostPermission", "(Lcom/bytedance/android/live/base/api/IHostPermissionWrapper;)V", "mApplog", "Lcom/bytedance/android/live/saas/middleware/applog/AppLogProxy;", "getMApplog", "()Lcom/bytedance/android/live/saas/middleware/applog/AppLogProxy;", "setMApplog", "(Lcom/bytedance/android/live/saas/middleware/applog/AppLogProxy;)V", "mFunctionMap", "Ljava/util/HashMap;", "Ljava/lang/Class;", "Lcom/bytedance/android/live/saas/middleware/base/BaseFunction;", "Lkotlin/collections/HashMap;", "getMFunctionMap", "()Ljava/util/HashMap;", "mTaskList", "", "getMTaskList", "()Ljava/util/List;", "getFunctionImp", "T", "cls", "(Ljava/lang/Class;)Ljava/lang/Object;", "Builder", "Companion", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BDLiveSdkConfig {
    private IHostPermissionWrapper hostPermission;
    public AppLogProxy mApplog;
    private final HashMap<Class<?>, BaseFunction<?, ? extends Object>> mFunctionMap;
    private final List<BaseFunction<?, ? extends Object>> mTaskList;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = TAG;
    private static final String TAG = TAG;
    private static final BDLiveSdkConfig STUB = new BDLiveSdkConfig();
    private static String generalAppId = "";

    /* compiled from: BDLiveSdkConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR$\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/BDLiveSdkConfig$Companion;", "", "()V", "STUB", "Lcom/bytedance/android/live/saas/middleware/BDLiveSdkConfig;", "getSTUB", "()Lcom/bytedance/android/live/saas/middleware/BDLiveSdkConfig;", "TAG", "", "getTAG", "()Ljava/lang/String;", "<set-?>", "generalAppId", "getGeneralAppId", "setGeneralAppId", "(Ljava/lang/String;)V", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final String getTAG() {
            return BDLiveSdkConfig.TAG;
        }

        public final BDLiveSdkConfig getSTUB() {
            return BDLiveSdkConfig.STUB;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setGeneralAppId(String str) {
            BDLiveSdkConfig.generalAppId = str;
        }

        public final String getGeneralAppId() {
            return BDLiveSdkConfig.generalAppId;
        }
    }

    private BDLiveSdkConfig() {
        this.mFunctionMap = new HashMap<>();
        this.mTaskList = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ BDLiveSdkConfig(g gVar) {
        this();
    }

    public final HashMap<Class<?>, BaseFunction<?, ? extends Object>> getMFunctionMap() {
        return this.mFunctionMap;
    }

    public final List<BaseFunction<?, ? extends Object>> getMTaskList() {
        return this.mTaskList;
    }

    public final AppLogProxy getMApplog() {
        AppLogProxy appLogProxy = this.mApplog;
        if (appLogProxy == null) {
            l.c("mApplog");
        }
        return appLogProxy;
    }

    public final void setMApplog(AppLogProxy appLogProxy) {
        l.d(appLogProxy, "<set-?>");
        this.mApplog = appLogProxy;
    }

    public final IHostPermissionWrapper getHostPermission() {
        return this.hostPermission;
    }

    public final void setHostPermission(IHostPermissionWrapper iHostPermissionWrapper) {
        this.hostPermission = (IHostPermissionWrapper) ZeusTransformUtils.wrapperContextForParams(iHostPermissionWrapper, IHostPermissionWrapper.class, "com.byted.broadcast.lite");
    }

    /* compiled from: BDLiveSdkConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\fJ\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0006J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0010\u0010\u001d\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\bJ\u0010\u0010\u001e\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u001f\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u0010J\u0010\u0010 \u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010\u0012J\u0010\u0010!\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\u0014J\u0010\u0010\"\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\nJ\u0010\u0010$\u001a\u00020\u00002\b\u0010$\u001a\u0004\u0018\u00010\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/BDLiveSdkConfig$Builder;", "", "()V", "mALogConfig", "Lcom/bytedance/android/live/saas/middleware/alog/ALogConfig;", "mAppLogConfig", "Lcom/bytedance/android/live/saas/middleware/applog/AppLogConfig;", "mFrescoConfig", "Lcom/bytedance/android/live/saas/middleware/fresco/FrescoConfig;", "mHostPermission", "Lcom/bytedance/android/live/base/api/IHostPermissionWrapper;", "mLoginConfig", "Lcom/bytedance/android/live/saas/middleware/login/LoginConfig;", "mMonitorConfig", "Lcom/bytedance/android/live/saas/middleware/monitor/MonitorConfig;", "mNetworkConfig", "Lcom/bytedance/android/live/saas/middleware/network/NetworkConfig;", "mNpthConfig", "Lcom/bytedance/android/live/saas/middleware/npth/NpthConfig;", "mSecConfig", "Lcom/bytedance/android/live/saas/middleware/sec/SecConfig;", "mUtUidConfig", "Lcom/bytedance/android/dy/saas/utuid/UtUidConfig;", "aLogConfig", "accountConfig", "config", "appLogConfig", "build", "Lcom/bytedance/android/live/saas/middleware/BDLiveSdkConfig;", "frescoConfig", "monitorConfig", "networkConfig", "npthConfig", "secConfig", "setHostPermission", "hostPermission", "utUidConfig", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Builder {
        private ALogConfig mALogConfig;
        private AppLogConfig mAppLogConfig;
        private FrescoConfig mFrescoConfig;
        private IHostPermissionWrapper mHostPermission;
        private LoginConfig mLoginConfig;
        private MonitorConfig mMonitorConfig;
        private NetworkConfig mNetworkConfig;
        private NpthConfig mNpthConfig;
        private SecConfig mSecConfig;
        private e mUtUidConfig;

        public final Builder setHostPermission(IHostPermissionWrapper hostPermission) {
            this.mHostPermission = (IHostPermissionWrapper) ZeusTransformUtils.wrapperContextForParams(hostPermission, IHostPermissionWrapper.class, "com.byted.broadcast.lite");
            return this;
        }

        public final Builder accountConfig(LoginConfig config) {
            l.d(config, "config");
            this.mLoginConfig = config;
            return this;
        }

        public final Builder appLogConfig(AppLogConfig config) {
            l.d(config, "config");
            this.mAppLogConfig = config;
            return this;
        }

        public final Builder aLogConfig(ALogConfig aLogConfig) {
            this.mALogConfig = aLogConfig;
            return this;
        }

        public final Builder networkConfig(NetworkConfig networkConfig) {
            this.mNetworkConfig = networkConfig;
            return this;
        }

        public final Builder monitorConfig(MonitorConfig monitorConfig) {
            this.mMonitorConfig = monitorConfig;
            return this;
        }

        public final Builder npthConfig(NpthConfig npthConfig) {
            this.mNpthConfig = npthConfig;
            return this;
        }

        public final Builder utUidConfig(e eVar) {
            String c;
            this.mUtUidConfig = eVar;
            if (eVar != null && (c = eVar.c()) != null) {
                BDLiveSdkConfig.INSTANCE.setGeneralAppId(c);
            }
            return this;
        }

        public final Builder frescoConfig(FrescoConfig frescoConfig) {
            this.mFrescoConfig = frescoConfig;
            return this;
        }

        public final Builder secConfig(SecConfig secConfig) {
            this.mSecConfig = secConfig;
            return this;
        }

        public final BDLiveSdkConfig build() {
            BDLiveSdkConfig bDLiveSdkConfig = new BDLiveSdkConfig(null);
            if (this.mNetworkConfig == null) {
                Log.i(BDLiveSdkConfig.INSTANCE.getTAG(), "build: mNetworkConfig default");
                this.mNetworkConfig = new NetworkConfig(null, false, false, false, false, 28, null);
            }
            FunctionFactory functionFactory = FunctionFactory.INSTANCE;
            NetworkConfig networkConfig = this.mNetworkConfig;
            if (networkConfig == null) {
                l.a();
            }
            bDLiveSdkConfig.getMTaskList().add(functionFactory.provide(networkConfig, (IConfiguration) ZeusTransformUtils.preCheckCast(new NetworkProxy(), IConfiguration.class, "com.byted.broadcast.lite")));
            if (this.mLoginConfig == null) {
                Log.i(BDLiveSdkConfig.INSTANCE.getTAG(), "build: mLoginConfig default");
                this.mLoginConfig = new LoginConfig(null);
            }
            FunctionFactory functionFactory2 = FunctionFactory.INSTANCE;
            LoginConfig loginConfig = this.mLoginConfig;
            if (loginConfig == null) {
                l.a();
            }
            BaseFunction<?, ? extends Object> provide = functionFactory2.provide(loginConfig, (IConfiguration) ZeusTransformUtils.preCheckCast(new LoginProxy(), IConfiguration.class, "com.byted.broadcast.lite"));
            ((Map) ZeusTransformUtils.preCheckCast(bDLiveSdkConfig.getMFunctionMap(), Map.class, "com.byted.broadcast.lite")).put(ILogin.class, provide);
            bDLiveSdkConfig.getMTaskList().add(provide);
            if (this.mAppLogConfig == null) {
                Log.i(BDLiveSdkConfig.INSTANCE.getTAG(), "build: mAppLogConfig default");
                this.mAppLogConfig = new AppLogConfig(null, false);
            }
            FunctionFactory functionFactory3 = FunctionFactory.INSTANCE;
            AppLogConfig appLogConfig = this.mAppLogConfig;
            if (appLogConfig == null) {
                l.a();
            }
            BaseFunction<?, ? extends Object> provide2 = functionFactory3.provide(appLogConfig, (IConfiguration) ZeusTransformUtils.preCheckCast(new AppLogProxy(), IConfiguration.class, "com.byted.broadcast.lite"));
            ((Map) ZeusTransformUtils.preCheckCast(bDLiveSdkConfig.getMFunctionMap(), Map.class, "com.byted.broadcast.lite")).put(IAppLog.class, provide2);
            bDLiveSdkConfig.getMTaskList().add(provide2);
            if (this.mALogConfig == null) {
                Log.i(BDLiveSdkConfig.INSTANCE.getTAG(), "build: mALogConfig default");
                this.mALogConfig = new ALogConfig(null, false);
            }
            FunctionFactory functionFactory4 = FunctionFactory.INSTANCE;
            ALogConfig aLogConfig = this.mALogConfig;
            if (aLogConfig == null) {
                l.a();
            }
            BaseFunction<?, ? extends Object> provide3 = functionFactory4.provide(aLogConfig, (IConfiguration) ZeusTransformUtils.preCheckCast(new ALogProxy(), IConfiguration.class, "com.byted.broadcast.lite"));
            ((Map) ZeusTransformUtils.preCheckCast(bDLiveSdkConfig.getMFunctionMap(), Map.class, "com.byted.broadcast.lite")).put(ILogProtocol.class, provide3);
            bDLiveSdkConfig.getMTaskList().add(provide3);
            if (this.mMonitorConfig == null) {
                Log.i(BDLiveSdkConfig.INSTANCE.getTAG(), "build: mSlardarConfig default");
                this.mMonitorConfig = new MonitorConfig(null, false, false, null, false, 28, null);
            }
            FunctionFactory functionFactory5 = FunctionFactory.INSTANCE;
            MonitorConfig monitorConfig = this.mMonitorConfig;
            if (monitorConfig == null) {
                l.a();
            }
            BaseFunction<?, ? extends Object> provide4 = functionFactory5.provide(monitorConfig, (IConfiguration) ZeusTransformUtils.preCheckCast(new MonitorProxy(), IConfiguration.class, "com.byted.broadcast.lite"));
            ((Map) ZeusTransformUtils.preCheckCast(bDLiveSdkConfig.getMFunctionMap(), Map.class, "com.byted.broadcast.lite")).put(IMonitorReport.class, provide4);
            bDLiveSdkConfig.getMTaskList().add(provide4);
            if (this.mNpthConfig == null) {
                Log.i(BDLiveSdkConfig.INSTANCE.getTAG(), "build: mNpthConfig default");
                this.mNpthConfig = new NpthConfig(false, false, null, null, false, 28, null);
            }
            FunctionFactory functionFactory6 = FunctionFactory.INSTANCE;
            NpthConfig npthConfig = this.mNpthConfig;
            if (npthConfig == null) {
                l.a();
            }
            bDLiveSdkConfig.getMTaskList().add(functionFactory6.provide(npthConfig, (IConfiguration) ZeusTransformUtils.preCheckCast(new NpthProxy(), IConfiguration.class, "com.byted.broadcast.lite")));
            if (this.mUtUidConfig == null) {
                Log.i(BDLiveSdkConfig.INSTANCE.getTAG(), "build: mUtUidConfig default");
                this.mUtUidConfig = new e(false, (String) null, (String) null, "", "", (String) null, (String) null, 102, (g) null);
            }
            FunctionFactory functionFactory7 = FunctionFactory.INSTANCE;
            e eVar = this.mUtUidConfig;
            if (eVar == null) {
                l.a();
            }
            BaseFunction<?, ? extends Object> provide5 = functionFactory7.provide(eVar, (IConfiguration) ZeusTransformUtils.preCheckCast(new UtUidProxy(), IConfiguration.class, "com.byted.broadcast.lite"));
            ((Map) ZeusTransformUtils.preCheckCast(bDLiveSdkConfig.getMFunctionMap(), Map.class, "com.byted.broadcast.lite")).put(d.class, provide5);
            bDLiveSdkConfig.getMTaskList().add(provide5);
            if (this.mFrescoConfig == null) {
                Log.i(BDLiveSdkConfig.INSTANCE.getTAG(), "build: mFrescoConfig default");
                this.mFrescoConfig = new FrescoConfig(false, false, null, 4, null);
            }
            FunctionFactory functionFactory8 = FunctionFactory.INSTANCE;
            FrescoConfig frescoConfig = this.mFrescoConfig;
            if (frescoConfig == null) {
                l.a();
            }
            bDLiveSdkConfig.getMTaskList().add(functionFactory8.provide(frescoConfig, (IConfiguration) ZeusTransformUtils.preCheckCast(new FrescoProxy(), IConfiguration.class, "com.byted.broadcast.lite")));
            if (this.mSecConfig == null) {
                Log.i(BDLiveSdkConfig.INSTANCE.getTAG(), "build: mSecConfig default");
                this.mSecConfig = new SecConfig(null, false, false, null, null, 24, null);
            }
            SecConfig secConfig = this.mSecConfig;
            if (secConfig != null && !secConfig.isToBVersion() && secConfig.getStandalone()) {
                Log.e("LIVE_SAAS_WARNING_BDSdk", "build: mSecConfig let live sdk init sec sdk,should not use this in prod");
            }
            FunctionFactory functionFactory9 = FunctionFactory.INSTANCE;
            SecConfig secConfig2 = this.mSecConfig;
            if (secConfig2 == null) {
                l.a();
            }
            BaseFunction<?, ? extends Object> provide6 = functionFactory9.provide(secConfig2, (IConfiguration) ZeusTransformUtils.preCheckCast(new SecProxy(), IConfiguration.class, "com.byted.broadcast.lite"));
            ((Map) ZeusTransformUtils.preCheckCast(bDLiveSdkConfig.getMFunctionMap(), Map.class, "com.byted.broadcast.lite")).put(ISecSdk.class, provide6);
            bDLiveSdkConfig.getMTaskList().add(provide6);
            bDLiveSdkConfig.setHostPermission(this.mHostPermission);
            return bDLiveSdkConfig;
        }
    }

    public final <T> T getFunctionImp(Class<T> cls) {
        l.d(cls, "cls");
        BaseFunction baseFunction = (BaseFunction) ZeusTransformUtils.preCheckCast(this.mFunctionMap.get(cls), BaseFunction.class, "com.byted.broadcast.lite");
        Object impl = baseFunction != null ? baseFunction.getImpl() : null;
        if (ZeusTransformUtils.instanceOf(impl, Object.class)) {
            return (T) impl;
        }
        return null;
    }
}
