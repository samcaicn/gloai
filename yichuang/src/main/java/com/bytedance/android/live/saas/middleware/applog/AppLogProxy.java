package com.bytedance.android.live.saas.middleware.applog;

import android.app.Application;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.base.BaseFunction;
import com.bytedance.android.live.saas.middleware.base.IConfiguration;
import com.bytedance.android.live.saas.middleware.base.ISdkInitTask;
import com.bytedance.android.live.saas.middleware.di.Dagger_BDComponent;
import com.bytedance.android.live.saas.middleware.di.FuncType;
import com.bytedance.android.live.saas.middleware.di._BDComponent;
import com.bytedance.android.live.saas.middleware.login.ILogin;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: AppLogProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\b2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016R6\u0010\u0005\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\b0\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/applog/AppLogProxy;", "Lcom/bytedance/android/live/saas/middleware/base/IConfiguration;", "Lcom/bytedance/android/live/saas/middleware/applog/IAppLog;", "Lcom/bytedance/android/live/saas/middleware/applog/AppLogConfig;", "()V", "mFunctionMap", "", "Lcom/bytedance/android/live/saas/middleware/di/FuncType;", "Lcom/bytedance/android/live/saas/middleware/base/BaseFunction;", "getMFunctionMap", "()Ljava/util/Map;", "setMFunctionMap", "(Ljava/util/Map;)V", "create", "conf", "Companion", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AppLogProxy implements IConfiguration<IAppLog, AppLogConfig> {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final _BDComponent diComponent;

    @Inject
    @Named(AppLogImp2B.TAG)
    public Map<FuncType, BaseFunction<IAppLog, AppLogConfig>> mFunctionMap;

    /* compiled from: AppLogProxy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/applog/AppLogProxy$Companion;", "", "()V", "diComponent", "Lcom/bytedance/android/live/saas/middleware/di/_BDComponent;", "getDiComponent", "()Lcom/bytedance/android/live/saas/middleware/di/_BDComponent;", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final _BDComponent getDiComponent() {
            return AppLogProxy.diComponent;
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.base.IConfiguration
    public /* synthetic */ BaseFunction<IAppLog, AppLogConfig> create(AppLogConfig appLogConfig) {
        return create2((AppLogConfig) ZeusTransformUtils.preCheckCast(appLogConfig, AppLogConfig.class, "com.byted.broadcast.lite"));
    }

    static {
        _BDComponent create = Dagger_BDComponent.create();
        l.b(create, "Dagger_BDComponent.create()");
        diComponent = create;
    }

    public final Map<FuncType, BaseFunction<IAppLog, AppLogConfig>> getMFunctionMap() {
        Map<FuncType, BaseFunction<IAppLog, AppLogConfig>> map = this.mFunctionMap;
        if (map == null) {
            l.c("mFunctionMap");
        }
        return map;
    }

    public final void setMFunctionMap(Map<FuncType, BaseFunction<IAppLog, AppLogConfig>> map) {
        Map<FuncType, BaseFunction<IAppLog, AppLogConfig>> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "<set-?>");
        this.mFunctionMap = map2;
    }

    /* renamed from: create, reason: avoid collision after fix types in other method */
    public BaseFunction<IAppLog, AppLogConfig> create2(final AppLogConfig conf) {
        l.d(conf, "conf");
        if (!conf.getStandalone() && !conf.isToBVersion()) {
            IAppLog impl = conf.getImpl();
            if (impl != null) {
                impl.observeIdChanged((IdChangedCallback) ZeusTransformUtils.preCheckCast(new IdChangedCallback() { // from class: com.bytedance.android.live.saas.middleware.applog.AppLogProxy$create$1
                    /* JADX WARN: Code restructure failed: missing block: B:6:0x0017, code lost:
                    
                        if ((((java.lang.CharSequence) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, java.lang.CharSequence.class, "com.byted.broadcast.lite")).length() > 0) != true) goto L9;
                     */
                    @Override // com.bytedance.android.live.saas.middleware.applog.IdChangedCallback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public void onChange(java.lang.String r5, java.lang.String r6) {
                        /*
                            r4 = this;
                            r0 = 0
                            java.lang.String r1 = "com.byted.broadcast.lite"
                            r2 = 1
                            if (r5 == 0) goto L19
                            java.lang.Class<java.lang.CharSequence> r3 = java.lang.CharSequence.class
                            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r3, r1)
                            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                            int r3 = r3.length()
                            if (r3 <= 0) goto L16
                            r3 = 1
                            goto L17
                        L16:
                            r3 = 0
                        L17:
                            if (r3 == r2) goto L2c
                        L19:
                            if (r6 == 0) goto L3a
                            java.lang.Class<java.lang.CharSequence> r3 = java.lang.CharSequence.class
                            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r3, r1)
                            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                            int r1 = r1.length()
                            if (r1 <= 0) goto L2a
                            r0 = 1
                        L2a:
                            if (r0 != r2) goto L3a
                        L2c:
                            com.bytedance.android.live.saas.middleware.BDLiveSdkSubject r0 = com.bytedance.android.live.saas.middleware.BDLiveSdkSubject.INSTANCE
                            io.reactivex.subjects.PublishSubject r0 = r0.getIdSubject()
                            kotlin.n r1 = new kotlin.n
                            r1.<init>(r5, r6)
                            r0.onNext(r1)
                        L3a:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.saas.middleware.applog.AppLogProxy$create$1.onChange(java.lang.String, java.lang.String):void");
                    }
                }, IdChangedCallback.class, "com.byted.broadcast.lite"));
            }
            return (BaseFunction) ZeusTransformUtils.preCheckCast(new BaseFunction<IAppLog, AppLogConfig>() { // from class: com.bytedance.android.live.saas.middleware.applog.AppLogProxy$create$2
                @Override // com.bytedance.android.live.saas.middleware.base.BaseFunction, com.bytedance.android.live.saas.middleware.base.IFunction
                public IAppLog getImpl() {
                    return AppLogConfig.this.getImpl();
                }

                @Override // com.bytedance.android.live.saas.middleware.base.BaseFunction, com.bytedance.android.live.saas.middleware.base.IFunction
                public ISdkInitTask<AppLogConfig> getTask() {
                    return (ISdkInitTask) ZeusTransformUtils.preCheckCast(new ISdkInitTask<AppLogConfig>() { // from class: com.bytedance.android.live.saas.middleware.applog.AppLogProxy$create$2$getTask$1
                        @Override // com.bytedance.android.live.saas.middleware.base.ISdkInitTask
                        public void unInit() {
                        }

                        @Override // com.bytedance.android.live.saas.middleware.base.ISdkInitTask
                        public /* synthetic */ void init(Application application, AppLogConfig appLogConfig) {
                            init2((Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite"), (AppLogConfig) ZeusTransformUtils.preCheckCast(appLogConfig, AppLogConfig.class, "com.byted.broadcast.lite"));
                        }

                        /* renamed from: init, reason: avoid collision after fix types in other method */
                        public void init2(Application app, final AppLogConfig params) {
                            l.d((Application) ZeusTransformUtils.wrapperContextForParams(app, Application.class, "com.byted.broadcast.lite"), "app");
                            l.d(params, "params");
                            ILogin iLogin = (ILogin) ZeusTransformUtils.preCheckCast(BDLiveSdk.getImp(ILogin.class), ILogin.class, "com.byted.broadcast.lite");
                            if (iLogin != null) {
                                String uid = iLogin.getUid();
                                if (((CharSequence) ZeusTransformUtils.preCheckCast(uid, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                                    IAppLog impl2 = params.getImpl();
                                    if (impl2 != null) {
                                        impl2.addCustomHeader("openid", uid);
                                        return;
                                    }
                                    return;
                                }
                                iLogin.getUidObservable().subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<String>() { // from class: com.bytedance.android.live.saas.middleware.applog.AppLogProxy$create$2$getTask$1$init$$inlined$apply$lambda$1
                                    public /* synthetic */ void accept(Object obj) {
                                        accept((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
                                    }

                                    public final void accept(String str) {
                                        IAppLog impl3;
                                        l.b(str, "it");
                                        if (!(((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) || (impl3 = AppLogConfig.this.getImpl()) == null) {
                                            return;
                                        }
                                        impl3.addCustomHeader("openid", str);
                                    }
                                }, Consumer.class, "com.byted.broadcast.lite"));
                            }
                        }
                    }, ISdkInitTask.class, "com.byted.broadcast.lite");
                }
            }, BaseFunction.class, "com.byted.broadcast.lite");
        }
        diComponent.inject(this);
        if (conf.isToBVersion()) {
            Map<FuncType, BaseFunction<IAppLog, AppLogConfig>> map = this.mFunctionMap;
            if (map == null) {
                l.c("mFunctionMap");
            }
            BaseFunction<IAppLog, AppLogConfig> baseFunction = map.get(FuncType.TYPE_TOB);
            if (baseFunction == null) {
                l.a();
            }
            return (BaseFunction) ZeusTransformUtils.preCheckCast(baseFunction, BaseFunction.class, "com.byted.broadcast.lite");
        }
        Map<FuncType, BaseFunction<IAppLog, AppLogConfig>> map2 = this.mFunctionMap;
        if (map2 == null) {
            l.c("mFunctionMap");
        }
        BaseFunction<IAppLog, AppLogConfig> baseFunction2 = map2.get(FuncType.TYPE_INHOUSE);
        if (baseFunction2 == null) {
            l.a();
        }
        return (BaseFunction) ZeusTransformUtils.preCheckCast(baseFunction2, BaseFunction.class, "com.byted.broadcast.lite");
    }
}
