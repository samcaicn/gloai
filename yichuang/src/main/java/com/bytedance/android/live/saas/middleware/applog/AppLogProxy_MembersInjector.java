package com.bytedance.android.live.saas.middleware.applog;

import com.bytedance.android.live.saas.middleware.base.BaseFunction;
import com.bytedance.android.live.saas.middleware.di.FuncType;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.b;
import java.util.Map;
import javax.inject.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AppLogProxy_MembersInjector implements b<AppLogProxy> {
    private final a<Map<FuncType, BaseFunction<IAppLog, AppLogConfig>>> mFunctionMapProvider;

    public /* synthetic */ void injectMembers(Object obj) {
        injectMembers((AppLogProxy) ZeusTransformUtils.preCheckCast(obj, AppLogProxy.class, "com.byted.broadcast.lite"));
    }

    public AppLogProxy_MembersInjector(a<Map<FuncType, BaseFunction<IAppLog, AppLogConfig>>> aVar) {
        this.mFunctionMapProvider = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public static b<AppLogProxy> create(a<Map<FuncType, BaseFunction<IAppLog, AppLogConfig>>> aVar) {
        return new AppLogProxy_MembersInjector((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
    }

    public void injectMembers(AppLogProxy appLogProxy) {
        injectMFunctionMap(appLogProxy, (Map) ZeusTransformUtils.preCheckCast(this.mFunctionMapProvider.get(), Map.class, "com.byted.broadcast.lite"));
    }

    public static void injectMFunctionMap(AppLogProxy appLogProxy, Map<FuncType, BaseFunction<IAppLog, AppLogConfig>> map) {
        appLogProxy.mFunctionMap = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }
}
