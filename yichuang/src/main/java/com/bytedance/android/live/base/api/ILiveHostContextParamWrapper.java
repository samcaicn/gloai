package com.bytedance.android.live.base.api;

import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.bytedance.android.live.base.api.ILiveHostContextParamWrapper;
import com.bytedance.android.live.base.api.param.IUserIdGetterWrapper;
import com.bytedance.android.live.base.api.utils.Reflector;
import com.bytedance.android.live.base.api.utils.WrapperUtils;
import com.bytedance.android.livehostapi.platform.IHostTokenInjectionAuthWrapper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ILiveHostContextParamWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.ILiveHostContextParam";

    int getAid();

    int getAppIcon();

    String getAppName();

    String getCJAppId();

    String getCJMerchantId();

    String getChannel();

    String getClientKey();

    Application getContext();

    boolean getDebug();

    String getECHostAppId();

    Map<String, String> getFEParamsExtra();

    String getGameId();

    String getGameName();

    String getGeneralAppId();

    ILiveHostActionParamWrapper getHostAction();

    Map<String, String> getHostInitExtra();

    IHostPermissionWrapper getHostPermission();

    String getNativeLibraryDir();

    JSONObject getParamsExtraSettings();

    String getPartner();

    String getPartnerSecret();

    boolean getRunInLiveProcess();

    String getTtSDKAppId();

    String getTtSDKCertAssetsPath();

    String getVersion();

    int getVersionCode();

    IHostTokenInjectionAuthWrapper injectAccount();

    boolean isBoe();

    MethodChannelServiceWrapper provideMethodChannel();

    IUserIdGetterWrapper provideUserIdGetter();

    BuilderWrapper toBuilder();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class BuilderWrapper {
        public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.ILiveHostContextParam$Builder";
        private int aid;
        private int appIcon;
        private String appName;
        public boolean authSkipUseBase;
        private String channel;
        private String cjAppId;
        private String cjMerchantId;
        private String clientKey;
        private Application context;
        private String ecHostAppId;
        private Map<String, String> feParamsExtra;
        private String gameId;
        private String gameName;
        private String generalAppId;
        private ILiveHostActionParamWrapper hostActionParam;
        private HashMap<String, String> hostInitExtra;
        private IHostPermissionWrapper hostPermission;
        private IHostTokenInjectionAuthWrapper injectionAuth;
        private boolean isBoe;
        private boolean isDebug;
        private Object mBase;
        private MethodChannelServiceWrapper methodChannelService;
        private String nativeLibraryDir;
        private JSONObject paramsExtraSettings;
        private String partner;
        private String partnerSecret;
        private boolean runInLiveProcess;
        private String ttSDKAppId;
        private String ttSDKCertAssetsPath;
        private IUserIdGetterWrapper userIdGetter;
        private String version;
        private int versionCode;

        static /* synthetic */ PackageInfo access$600(BuilderWrapper builderWrapper, Application application) {
            return builderWrapper.getPackageInfo((Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite"));
        }

        public BuilderWrapper() {
            this.cjAppId = "";
            this.cjMerchantId = "";
            this.nativeLibraryDir = "";
            this.feParamsExtra = null;
            this.ecHostAppId = null;
            this.clientKey = "";
            this.paramsExtraSettings = null;
            this.authSkipUseBase = false;
            this.hostInitExtra = null;
            this.injectionAuth = null;
            this.userIdGetter = new IUserIdGetterWrapper() { // from class: com.bytedance.android.live.base.api.ILiveHostContextParamWrapper.BuilderWrapper.1
                @Override // com.bytedance.android.live.base.api.param.IUserIdGetterWrapper
                public String getUserId() {
                    return "";
                }
            };
            this.hostPermission = new DefaultHostPermissionWrapper();
        }

        public BuilderWrapper(Object obj) {
            this.cjAppId = "";
            this.cjMerchantId = "";
            this.nativeLibraryDir = "";
            this.feParamsExtra = null;
            this.ecHostAppId = null;
            this.clientKey = "";
            this.paramsExtraSettings = null;
            this.authSkipUseBase = false;
            this.hostInitExtra = null;
            this.mBase = obj;
        }

        public Object convertToBase() {
            Object obj = this.mBase;
            if (obj == null) {
                try {
                    obj = Reflector.on(BASE_CLASS_NAME).constructor(new Class[0]).newInstance(new Object[0]);
                    WrapperUtils.setField(obj, "aid", Integer.valueOf(this.aid));
                    WrapperUtils.setField(obj, CJOuterPayManager.KEY_APP_NAME, this.appName);
                    WrapperUtils.setField(obj, CJOuterPayManager.KEY_VERSION, this.version);
                    WrapperUtils.setField(obj, "versionCode", Integer.valueOf(this.versionCode));
                    WrapperUtils.setField(obj, "channel", this.channel);
                    WrapperUtils.setField(obj, "context", this.context);
                    WrapperUtils.setField(obj, "appIcon", Integer.valueOf(this.appIcon));
                    WrapperUtils.setField(obj, "isDebug", Boolean.valueOf(this.isDebug));
                    WrapperUtils.setField(obj, "isBoe", Boolean.valueOf(this.isBoe));
                    WrapperUtils.setField(obj, "generalAppId", this.generalAppId);
                    WrapperUtils.setField(obj, "ttSDKAppId", this.ttSDKAppId);
                    WrapperUtils.setField(obj, "gameId", this.gameId);
                    WrapperUtils.setField(obj, "gameName", this.gameName);
                    WrapperUtils.setField(obj, "ttSDKCertAssetsPath", this.ttSDKCertAssetsPath);
                    WrapperUtils.setField(obj, "cjAppId", this.cjAppId);
                    WrapperUtils.setField(obj, "cjMerchantId", this.cjMerchantId);
                    WrapperUtils.setField(obj, "nativeLibraryDir", this.nativeLibraryDir);
                    WrapperUtils.setField(obj, "partner", this.partner);
                    WrapperUtils.setField(obj, "partnerSecret", this.partnerSecret);
                    WrapperUtils.setField(obj, "feParamsExtra", this.feParamsExtra);
                    WrapperUtils.setField(obj, "ecHostAppId", this.ecHostAppId);
                    WrapperUtils.setField(obj, "clientKey", this.clientKey);
                    WrapperUtils.setField(obj, "runInLiveProcess", Boolean.valueOf(this.runInLiveProcess));
                    WrapperUtils.setField(obj, "paramsExtraSettings", this.paramsExtraSettings);
                    WrapperUtils.invokeMethod(obj, "addHostInitExtra", this.hostInitExtra);
                    try {
                        WrapperUtils.setField(obj, "injectionAuth", WrapperUtils.createBaseInterface(this.injectionAuth, ZeusTransformUtils.forName("com.bytedance.android.livehostapi.platform.IHostTokenInjectionAuth", "com.byted.broadcast.lite")));
                    } catch (ClassNotFoundException e) {
                        e.printStackTrace();
                    }
                    try {
                        WrapperUtils.setField(obj, "hostActionParam", WrapperUtils.createBaseInterface(this.hostActionParam, ZeusTransformUtils.forName(ILiveHostActionParamWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite")));
                    } catch (ClassNotFoundException e2) {
                        e2.printStackTrace();
                    }
                    try {
                        WrapperUtils.setField(obj, "methodChannelService", WrapperUtils.createBaseInterface(this.methodChannelService, ZeusTransformUtils.forName(MethodChannelServiceWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite")));
                    } catch (ClassNotFoundException e3) {
                        e3.printStackTrace();
                    }
                    try {
                        WrapperUtils.setField(obj, "userIdGetter", WrapperUtils.createBaseInterface(this.userIdGetter, ZeusTransformUtils.forName(IUserIdGetterWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite")));
                    } catch (ClassNotFoundException e4) {
                        e4.printStackTrace();
                    }
                    try {
                        WrapperUtils.setField(obj, "hostPermission", WrapperUtils.createBaseInterface(this.hostPermission, ZeusTransformUtils.forName(IHostPermissionWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite")));
                    } catch (ClassNotFoundException e5) {
                        e5.printStackTrace();
                    }
                } catch (Reflector.ReflectedException e6) {
                    e6.printStackTrace();
                }
            }
            return obj;
        }

        public BuilderWrapper setAid(int i) {
            Object obj = this.mBase;
            if (obj == null) {
                this.aid = i;
            } else {
                WrapperUtils.setField(obj, "aid", Integer.valueOf(i));
            }
            return this;
        }

        public BuilderWrapper setAppName(String str) {
            Object obj = this.mBase;
            if (obj == null) {
                this.appName = str;
            } else {
                WrapperUtils.setField(obj, CJOuterPayManager.KEY_APP_NAME, str);
            }
            return this;
        }

        public BuilderWrapper setVersion(String str) {
            Object obj = this.mBase;
            if (obj == null) {
                this.version = str;
            } else {
                WrapperUtils.setField(obj, CJOuterPayManager.KEY_VERSION, str);
            }
            return this;
        }

        public BuilderWrapper setClientKey(String str) {
            Object obj = this.mBase;
            if (obj == null) {
                this.clientKey = str;
            } else {
                WrapperUtils.setField(obj, "clientKey", str);
            }
            return this;
        }

        public BuilderWrapper setRunInLiveProcess(boolean z) {
            Object obj = this.mBase;
            if (obj == null) {
                this.runInLiveProcess = z;
            } else {
                WrapperUtils.setField(obj, "runInLiveProcess", Boolean.valueOf(z));
            }
            return this;
        }

        public BuilderWrapper setParamsExtraSettings(JSONObject jSONObject) {
            Object obj = this.mBase;
            if (obj == null) {
                this.paramsExtraSettings = jSONObject;
            } else {
                WrapperUtils.setField(obj, "paramsExtraSettings", jSONObject);
            }
            return this;
        }

        public BuilderWrapper setPartner(String str) {
            Object obj = this.mBase;
            if (obj == null) {
                this.partner = str;
            } else {
                WrapperUtils.setField(obj, "partner", str);
            }
            return this;
        }

        public BuilderWrapper setPartnerSecret(String str) {
            Object obj = this.mBase;
            if (obj == null) {
                this.partnerSecret = str;
            } else {
                WrapperUtils.setField(obj, "partnerSecret", str);
            }
            return this;
        }

        public BuilderWrapper setVersionCode(int i) {
            Object obj = this.mBase;
            if (obj == null) {
                this.versionCode = i;
            } else {
                WrapperUtils.setField(obj, "versionCode", Integer.valueOf(i));
            }
            return this;
        }

        public BuilderWrapper setChannel(String str) {
            Object obj = this.mBase;
            if (obj == null) {
                this.channel = str;
            } else {
                WrapperUtils.setField(obj, "channel", str);
            }
            return this;
        }

        public BuilderWrapper setContext(Application application) {
            Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite");
            Object obj = this.mBase;
            if (obj == null) {
                this.context = application2;
            } else {
                WrapperUtils.setField(obj, "context", application2);
            }
            return this;
        }

        public BuilderWrapper setAppIcon(int i) {
            Object obj = this.mBase;
            if (obj == null) {
                this.appIcon = i;
            } else {
                WrapperUtils.setField(obj, "appIcon", Integer.valueOf(i));
            }
            return this;
        }

        public BuilderWrapper setIsDebug(boolean z) {
            Object obj = this.mBase;
            if (obj == null) {
                this.isDebug = z;
            } else {
                WrapperUtils.setField(obj, "isDebug", Boolean.valueOf(z));
            }
            return this;
        }

        public BuilderWrapper setIsBoe(boolean z) {
            Object obj = this.mBase;
            if (obj == null) {
                this.isBoe = z;
            } else {
                WrapperUtils.setField(obj, "isBoe", Boolean.valueOf(z));
            }
            return this;
        }

        public BuilderWrapper setGeneralAppId(String str) {
            Object obj = this.mBase;
            if (obj == null) {
                this.generalAppId = str;
            } else {
                WrapperUtils.setField(obj, "generalAppId", str);
            }
            return this;
        }

        public BuilderWrapper setTtSDKAppId(String str) {
            Object obj = this.mBase;
            if (obj == null) {
                this.ttSDKAppId = str;
            } else {
                WrapperUtils.setField(obj, "ttSDKAppId", str);
            }
            return this;
        }

        public BuilderWrapper setGameId(String str) {
            Object obj = this.mBase;
            if (obj == null) {
                this.gameId = str;
            } else {
                WrapperUtils.setField(obj, "gameId", str);
            }
            return this;
        }

        public BuilderWrapper setGameName(String str) {
            Object obj = this.mBase;
            if (obj == null) {
                this.gameName = str;
            } else {
                WrapperUtils.setField(obj, "gameName", str);
            }
            return this;
        }

        public BuilderWrapper setTtSDKCertAssetsPath(String str) {
            Object obj = this.mBase;
            if (obj == null) {
                this.ttSDKCertAssetsPath = str;
            } else {
                WrapperUtils.setField(obj, "ttSDKCertAssetsPath", str);
            }
            return this;
        }

        public BuilderWrapper setCjAppId(String str) {
            Object obj = this.mBase;
            if (obj == null) {
                this.cjAppId = str;
            } else {
                WrapperUtils.setField(obj, "cjAppId", str);
            }
            return this;
        }

        public BuilderWrapper setCjMerchantId(String str) {
            Object obj = this.mBase;
            if (obj == null) {
                this.cjMerchantId = str;
            } else {
                WrapperUtils.setField(obj, "cjMerchantId", str);
            }
            return this;
        }

        public BuilderWrapper setNativeLibraryDir(String str) {
            Object obj = this.mBase;
            if (obj == null) {
                this.nativeLibraryDir = str;
            } else {
                WrapperUtils.setField(obj, "nativeLibraryDir", str);
            }
            return this;
        }

        public BuilderWrapper setInjectionAuth(IHostTokenInjectionAuthWrapper iHostTokenInjectionAuthWrapper) {
            IHostTokenInjectionAuthWrapper iHostTokenInjectionAuthWrapper2 = (IHostTokenInjectionAuthWrapper) ZeusTransformUtils.wrapperContextForParams(iHostTokenInjectionAuthWrapper, IHostTokenInjectionAuthWrapper.class, "com.byted.broadcast.lite");
            Object obj = this.mBase;
            if (obj == null || this.authSkipUseBase) {
                this.injectionAuth = iHostTokenInjectionAuthWrapper2;
            } else {
                try {
                    WrapperUtils.setField(obj, "injectionAuth", WrapperUtils.createBaseInterface(iHostTokenInjectionAuthWrapper2, ZeusTransformUtils.forName("com.bytedance.android.livehostapi.platform.IHostTokenInjectionAuth", "com.byted.broadcast.lite")));
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException(e);
                }
            }
            return this;
        }

        public BuilderWrapper setHostActionParam(ILiveHostActionParamWrapper iLiveHostActionParamWrapper) {
            ILiveHostActionParamWrapper iLiveHostActionParamWrapper2 = (ILiveHostActionParamWrapper) ZeusTransformUtils.wrapperContextForParams(iLiveHostActionParamWrapper, ILiveHostActionParamWrapper.class, "com.byted.broadcast.lite");
            Object obj = this.mBase;
            if (obj == null) {
                this.hostActionParam = iLiveHostActionParamWrapper2;
            } else {
                try {
                    WrapperUtils.setField(obj, "hostActionParam", WrapperUtils.createBaseInterface(iLiveHostActionParamWrapper2, ZeusTransformUtils.forName(ILiveHostActionParamWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite")));
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException(e);
                }
            }
            return this;
        }

        public BuilderWrapper setUserIdGetter(IUserIdGetterWrapper iUserIdGetterWrapper) {
            IUserIdGetterWrapper iUserIdGetterWrapper2 = (IUserIdGetterWrapper) ZeusTransformUtils.wrapperContextForParams(iUserIdGetterWrapper, IUserIdGetterWrapper.class, "com.byted.broadcast.lite");
            Object obj = this.mBase;
            if (obj == null) {
                this.userIdGetter = iUserIdGetterWrapper2;
            } else {
                try {
                    WrapperUtils.setField(obj, "userIdGetter", WrapperUtils.createBaseInterface(iUserIdGetterWrapper2, ZeusTransformUtils.forName(IUserIdGetterWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite")));
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException(e);
                }
            }
            return this;
        }

        public BuilderWrapper setFeParamsExtra(Map<String, String> map) {
            Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            Object obj = this.mBase;
            if (obj == null) {
                this.feParamsExtra = map2;
            } else {
                WrapperUtils.setField(obj, "feParamsExtra", map2);
            }
            return this;
        }

        public BuilderWrapper setECHostAppId(String str) {
            Object obj = this.mBase;
            if (obj == null) {
                this.ecHostAppId = str;
            } else {
                WrapperUtils.setField(obj, "ecHostAppId", str);
            }
            return this;
        }

        public BuilderWrapper provideMethodChannel(MethodChannelServiceWrapper methodChannelServiceWrapper) {
            MethodChannelServiceWrapper methodChannelServiceWrapper2 = (MethodChannelServiceWrapper) ZeusTransformUtils.wrapperContextForParams(methodChannelServiceWrapper, MethodChannelServiceWrapper.class, "com.byted.broadcast.lite");
            Object obj = this.mBase;
            if (obj == null) {
                this.methodChannelService = methodChannelServiceWrapper2;
            } else {
                try {
                    WrapperUtils.setField(obj, "methodChannelService", WrapperUtils.createBaseInterface(methodChannelServiceWrapper2, ZeusTransformUtils.forName(MethodChannelServiceWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite")));
                } catch (ClassNotFoundException e) {
                    e.printStackTrace();
                }
            }
            return this;
        }

        public BuilderWrapper addHostInitExtra(Map<String, String> map) {
            Map<? extends String, ? extends String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            Object obj = this.mBase;
            if (obj != null) {
                WrapperUtils.invokeMethod(obj, "addHostInitExtra", map2);
            } else if (map2 != null) {
                if (this.hostInitExtra == null) {
                    this.hostInitExtra = new HashMap<>();
                }
                this.hostInitExtra.putAll(map2);
            }
            return this;
        }

        public BuilderWrapper setHostPermission(IHostPermissionWrapper iHostPermissionWrapper) {
            IHostPermissionWrapper iHostPermissionWrapper2 = (IHostPermissionWrapper) ZeusTransformUtils.wrapperContextForParams(iHostPermissionWrapper, IHostPermissionWrapper.class, "com.byted.broadcast.lite");
            Object obj = this.mBase;
            if (obj == null) {
                if (iHostPermissionWrapper2 != null) {
                    this.hostPermission = iHostPermissionWrapper2;
                }
            } else if (iHostPermissionWrapper2 != null) {
                try {
                    WrapperUtils.setField(obj, "hostPermission", WrapperUtils.createBaseInterface(iHostPermissionWrapper2, ZeusTransformUtils.forName(IHostPermissionWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite")));
                } catch (ClassNotFoundException e) {
                    e.printStackTrace();
                }
            }
            return this;
        }

        /* renamed from: com.bytedance.android.live.base.api.ILiveHostContextParamWrapper$BuilderWrapper$2, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        class AnonymousClass2 implements ILiveHostContextParamWrapper {
            final /* synthetic */ BuilderWrapper val$selfBuilder;

            /* JADX INFO: Access modifiers changed from: package-private */
            public static /* synthetic */ String lambda$provideUserIdGetter$0() {
                return "";
            }

            AnonymousClass2(BuilderWrapper builderWrapper) {
                this.val$selfBuilder = builderWrapper;
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public BuilderWrapper toBuilder() {
                try {
                    return BuilderWrapper.this.copy(this.val$selfBuilder);
                } catch (Exception unused) {
                    return this.val$selfBuilder;
                }
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public MethodChannelServiceWrapper provideMethodChannel() {
                if (BuilderWrapper.this.mBase == null) {
                    return BuilderWrapper.this.methodChannelService;
                }
                Object field = WrapperUtils.getField(BuilderWrapper.this.mBase, "methodChannelService");
                if (field == null) {
                    return null;
                }
                return (MethodChannelServiceWrapper) ZeusTransformUtils.preCheckCast(WrapperUtils.createWrapperInterface(field, MethodChannelServiceWrapper.class), MethodChannelServiceWrapper.class, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public Map<String, String> getHostInitExtra() {
                return BuilderWrapper.this.mBase == null ? BuilderWrapper.this.hostInitExtra : (Map) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(BuilderWrapper.this.mBase, "hostInitExtra"), Map.class, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public int getAid() {
                return BuilderWrapper.this.mBase == null ? BuilderWrapper.this.aid : ((Integer) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(BuilderWrapper.this.mBase, "aid", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public String getAppName() {
                PackageInfo access$600;
                if (BuilderWrapper.this.appName != null || (access$600 = BuilderWrapper.access$600(BuilderWrapper.this, (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"))) == null || access$600.applicationInfo == null) {
                    if (BuilderWrapper.this.appName == null) {
                        BuilderWrapper.this.appName = "";
                    }
                    return BuilderWrapper.this.appName;
                }
                return access$600.applicationInfo.name;
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public String getChannel() {
                return BuilderWrapper.this.mBase == null ? BuilderWrapper.this.channel : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(BuilderWrapper.this.mBase, "channel", ""), String.class, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public Application getContext() {
                return (Application) ZeusTransformUtils.preCheckCast(BuilderWrapper.this.mBase == null ? ZeusTransformUtils.wrapperContext(BuilderWrapper.this.context, "com.byted.broadcast.lite") : WrapperUtils.getField(BuilderWrapper.this.mBase, "context", null), Application.class, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public String getVersion() {
                if (BuilderWrapper.this.version != null) {
                    return BuilderWrapper.this.version;
                }
                PackageInfo access$600 = BuilderWrapper.access$600(BuilderWrapper.this, (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"));
                return (access$600 == null || access$600.versionName == null) ? "1.0.0-default" : access$600.versionName;
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public int getVersionCode() {
                if (BuilderWrapper.this.versionCode != 0) {
                    return BuilderWrapper.this.versionCode;
                }
                PackageInfo access$600 = BuilderWrapper.access$600(BuilderWrapper.this, (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"));
                if (access$600 != null) {
                    return access$600.versionCode;
                }
                return 1;
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public IHostTokenInjectionAuthWrapper injectAccount() {
                if (BuilderWrapper.this.mBase == null || BuilderWrapper.this.authSkipUseBase) {
                    return BuilderWrapper.this.injectionAuth;
                }
                Object field = WrapperUtils.getField(BuilderWrapper.this.mBase, "injectionAuth");
                if (field == null) {
                    BuilderWrapper.this.authSkipUseBase = true;
                    return null;
                }
                return (IHostTokenInjectionAuthWrapper) ZeusTransformUtils.preCheckCast(WrapperUtils.createWrapperInterface(field, IHostTokenInjectionAuthWrapper.class), IHostTokenInjectionAuthWrapper.class, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public int getAppIcon() {
                PackageInfo access$600;
                if (BuilderWrapper.this.appIcon != 0 || (access$600 = BuilderWrapper.access$600(BuilderWrapper.this, (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"))) == null || access$600.applicationInfo == null) {
                    return BuilderWrapper.this.appIcon;
                }
                return access$600.applicationInfo.icon;
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public boolean getDebug() {
                return BuilderWrapper.this.mBase == null ? BuilderWrapper.this.isDebug : ((Boolean) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(BuilderWrapper.this.mBase, "isDebug", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public boolean isBoe() {
                return BuilderWrapper.this.mBase == null ? BuilderWrapper.this.isBoe : ((Boolean) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(BuilderWrapper.this.mBase, "isBoe", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public String getGeneralAppId() {
                return BuilderWrapper.this.mBase == null ? BuilderWrapper.this.generalAppId : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(BuilderWrapper.this.mBase, "generalAppId"), String.class, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public String getTtSDKAppId() {
                return BuilderWrapper.this.mBase == null ? BuilderWrapper.this.ttSDKAppId : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(BuilderWrapper.this.mBase, "ttSDKAppId"), String.class, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public String getGameId() {
                return BuilderWrapper.this.mBase == null ? BuilderWrapper.this.gameId : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(BuilderWrapper.this.mBase, "gameId"), String.class, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public String getGameName() {
                return BuilderWrapper.this.mBase == null ? BuilderWrapper.this.gameName : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(BuilderWrapper.this.mBase, "gameName"), String.class, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public String getTtSDKCertAssetsPath() {
                return BuilderWrapper.this.mBase == null ? BuilderWrapper.this.ttSDKCertAssetsPath : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(BuilderWrapper.this.mBase, "ttSDKCertAssetsPath"), String.class, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public ILiveHostActionParamWrapper getHostAction() {
                if (BuilderWrapper.this.mBase == null) {
                    return BuilderWrapper.this.hostActionParam;
                }
                Object field = WrapperUtils.getField(BuilderWrapper.this.mBase, "hostActionParam");
                if (field == null) {
                    return null;
                }
                return (ILiveHostActionParamWrapper) ZeusTransformUtils.preCheckCast(WrapperUtils.createWrapperInterface(field, ILiveHostActionParamWrapper.class), ILiveHostActionParamWrapper.class, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public String getCJAppId() {
                return BuilderWrapper.this.mBase == null ? BuilderWrapper.this.cjAppId : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(BuilderWrapper.this.mBase, "cjAppId"), String.class, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public String getCJMerchantId() {
                return BuilderWrapper.this.mBase == null ? BuilderWrapper.this.cjMerchantId : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(BuilderWrapper.this.mBase, "cjMerchantId"), String.class, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public String getNativeLibraryDir() {
                return BuilderWrapper.this.mBase == null ? BuilderWrapper.this.nativeLibraryDir : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(BuilderWrapper.this.mBase, "nativeLibraryDir"), String.class, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public IUserIdGetterWrapper provideUserIdGetter() {
                if (BuilderWrapper.this.mBase == null) {
                    return BuilderWrapper.this.userIdGetter;
                }
                IUserIdGetterWrapper iUserIdGetterWrapper = (IUserIdGetterWrapper) ZeusTransformUtils.preCheckCast(WrapperUtils.createWrapperInterface(WrapperUtils.getField(BuilderWrapper.this.mBase, "userIdGetter"), IUserIdGetterWrapper.class), IUserIdGetterWrapper.class, "com.byted.broadcast.lite");
                return iUserIdGetterWrapper == null ? new IUserIdGetterWrapper() { // from class: com.bytedance.android.live.base.api.-$$Lambda$ILiveHostContextParamWrapper$BuilderWrapper$2$pEqsMQaLJ1Lh_G4C9l3rhPkJSpY
                    @Override // com.bytedance.android.live.base.api.param.IUserIdGetterWrapper
                    public final String getUserId() {
                        return ILiveHostContextParamWrapper.BuilderWrapper.AnonymousClass2.lambda$provideUserIdGetter$0();
                    }
                } : iUserIdGetterWrapper;
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public String getPartner() {
                return BuilderWrapper.this.mBase == null ? BuilderWrapper.this.partner : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(BuilderWrapper.this.mBase, "partner"), String.class, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public String getPartnerSecret() {
                return BuilderWrapper.this.mBase == null ? BuilderWrapper.this.partnerSecret : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(BuilderWrapper.this.mBase, "partnerSecret"), String.class, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public Map<String, String> getFEParamsExtra() {
                return BuilderWrapper.this.mBase == null ? BuilderWrapper.this.feParamsExtra : (Map) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(BuilderWrapper.this.mBase, "feParamsExtra"), Map.class, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public String getECHostAppId() {
                return BuilderWrapper.this.mBase == null ? BuilderWrapper.this.ecHostAppId : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(BuilderWrapper.this.mBase, "ecHostAppId"), String.class, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public String getClientKey() {
                return BuilderWrapper.this.mBase == null ? BuilderWrapper.this.clientKey : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(BuilderWrapper.this.mBase, "clientKey"), String.class, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public boolean getRunInLiveProcess() {
                return BuilderWrapper.this.mBase == null ? BuilderWrapper.this.runInLiveProcess : ((Boolean) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(BuilderWrapper.this.mBase, "runInLiveProcess", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public JSONObject getParamsExtraSettings() {
                return BuilderWrapper.this.mBase == null ? BuilderWrapper.this.paramsExtraSettings : (JSONObject) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(BuilderWrapper.this.mBase, "paramsExtraSettings"), JSONObject.class, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.live.base.api.ILiveHostContextParamWrapper
            public IHostPermissionWrapper getHostPermission() {
                if (BuilderWrapper.this.mBase == null) {
                    return BuilderWrapper.this.hostPermission;
                }
                Object field = WrapperUtils.getField(BuilderWrapper.this.mBase, "hostPermission");
                if (field == null) {
                    return null;
                }
                return (IHostPermissionWrapper) ZeusTransformUtils.preCheckCast(WrapperUtils.createWrapperInterface(field, IHostPermissionWrapper.class), IHostPermissionWrapper.class, "com.byted.broadcast.lite");
            }
        }

        public ILiveHostContextParamWrapper build() {
            return new AnonymousClass2(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public BuilderWrapper copy(BuilderWrapper builderWrapper) throws Exception {
            BuilderWrapper builderWrapper2 = new BuilderWrapper();
            for (Field field : BuilderWrapper.class.getDeclaredFields()) {
                boolean isAccessible = field.isAccessible();
                if (!isAccessible) {
                    field.setAccessible(true);
                }
                field.set(builderWrapper2, field.get(builderWrapper));
                field.setAccessible(isAccessible);
            }
            return builderWrapper2;
        }

        private PackageInfo getPackageInfo(Application application) {
            Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite");
            try {
                return application2.getPackageManager().getPackageInfo(application2.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                return null;
            }
        }
    }
}
