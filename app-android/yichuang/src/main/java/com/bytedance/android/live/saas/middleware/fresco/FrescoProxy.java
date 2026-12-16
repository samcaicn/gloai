package com.bytedance.android.live.saas.middleware.fresco;

import com.bytedance.android.live.saas.middleware.base.BaseFunction;
import com.bytedance.android.live.saas.middleware.base.IConfiguration;
import com.bytedance.android.live.saas.middleware.base.ISdkInitTask;
import com.bytedance.android.live.saas.middleware.di.Dagger_BDComponent;
import com.bytedance.android.live.saas.middleware.di.FuncType;
import com.bytedance.android.live.saas.middleware.di._BDComponent;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: FrescoProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\b2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016R6\u0010\u0005\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\b0\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/fresco/FrescoProxy;", "Lcom/bytedance/android/live/saas/middleware/base/IConfiguration;", "", "Lcom/bytedance/android/live/saas/middleware/fresco/FrescoConfig;", "()V", "mFunctionMap", "", "Lcom/bytedance/android/live/saas/middleware/di/FuncType;", "Lcom/bytedance/android/live/saas/middleware/base/BaseFunction;", "getMFunctionMap", "()Ljava/util/Map;", "setMFunctionMap", "(Ljava/util/Map;)V", "create", "conf", "Companion", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FrescoProxy implements IConfiguration<Object, FrescoConfig> {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final _BDComponent diComponent;

    @Inject
    @Named("fresco")
    public Map<FuncType, BaseFunction<Object, FrescoConfig>> mFunctionMap;

    @Override // com.bytedance.android.live.saas.middleware.base.IConfiguration
    public /* synthetic */ BaseFunction<Object, FrescoConfig> create(FrescoConfig frescoConfig) {
        return create2((FrescoConfig) ZeusTransformUtils.preCheckCast(frescoConfig, FrescoConfig.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: FrescoProxy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/fresco/FrescoProxy$Companion;", "", "()V", "diComponent", "Lcom/bytedance/android/live/saas/middleware/di/_BDComponent;", "getDiComponent", "()Lcom/bytedance/android/live/saas/middleware/di/_BDComponent;", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final _BDComponent getDiComponent() {
            return FrescoProxy.diComponent;
        }
    }

    static {
        _BDComponent create = Dagger_BDComponent.create();
        l.b(create, "Dagger_BDComponent.create()");
        diComponent = create;
    }

    public final Map<FuncType, BaseFunction<Object, FrescoConfig>> getMFunctionMap() {
        Map<FuncType, BaseFunction<Object, FrescoConfig>> map = this.mFunctionMap;
        if (map == null) {
            l.c("mFunctionMap");
        }
        return map;
    }

    public final void setMFunctionMap(Map<FuncType, BaseFunction<Object, FrescoConfig>> map) {
        Map<FuncType, BaseFunction<Object, FrescoConfig>> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "<set-?>");
        this.mFunctionMap = map2;
    }

    /* renamed from: create, reason: avoid collision after fix types in other method */
    public BaseFunction<Object, FrescoConfig> create2(FrescoConfig conf) {
        l.d(conf, "conf");
        if (!conf.getStandalone() && !conf.isToBVersion()) {
            return (BaseFunction) ZeusTransformUtils.preCheckCast(new BaseFunction<Object, FrescoConfig>() { // from class: com.bytedance.android.live.saas.middleware.fresco.FrescoProxy$create$1
                @Override // com.bytedance.android.live.saas.middleware.base.BaseFunction, com.bytedance.android.live.saas.middleware.base.IFunction
                public Object getImpl() {
                    return null;
                }

                @Override // com.bytedance.android.live.saas.middleware.base.BaseFunction, com.bytedance.android.live.saas.middleware.base.IFunction
                public ISdkInitTask<FrescoConfig> getTask() {
                    return null;
                }
            }, BaseFunction.class, "com.byted.broadcast.lite");
        }
        diComponent.inject(this);
        if (conf.isToBVersion()) {
            Map<FuncType, BaseFunction<Object, FrescoConfig>> map = this.mFunctionMap;
            if (map == null) {
                l.c("mFunctionMap");
            }
            BaseFunction<Object, FrescoConfig> baseFunction = map.get(FuncType.TYPE_TOB);
            if (baseFunction == null) {
                l.a();
            }
            return (BaseFunction) ZeusTransformUtils.preCheckCast(baseFunction, BaseFunction.class, "com.byted.broadcast.lite");
        }
        Map<FuncType, BaseFunction<Object, FrescoConfig>> map2 = this.mFunctionMap;
        if (map2 == null) {
            l.c("mFunctionMap");
        }
        BaseFunction<Object, FrescoConfig> baseFunction2 = map2.get(FuncType.TYPE_INHOUSE);
        if (baseFunction2 == null) {
            l.a();
        }
        return (BaseFunction) ZeusTransformUtils.preCheckCast(baseFunction2, BaseFunction.class, "com.byted.broadcast.lite");
    }
}
