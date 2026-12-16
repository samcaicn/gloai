package com.bytedance.android.live.saas.middleware.fresco;

import com.bytedance.android.live.saas.middleware.base.BaseFunction;
import com.bytedance.android.live.saas.middleware.di.FuncType;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.b;
import java.util.Map;
import javax.inject.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FrescoProxy_MembersInjector implements b<FrescoProxy> {
    private final a<Map<FuncType, BaseFunction<Object, FrescoConfig>>> mFunctionMapProvider;

    public /* synthetic */ void injectMembers(Object obj) {
        injectMembers((FrescoProxy) ZeusTransformUtils.preCheckCast(obj, FrescoProxy.class, "com.byted.broadcast.lite"));
    }

    public FrescoProxy_MembersInjector(a<Map<FuncType, BaseFunction<Object, FrescoConfig>>> aVar) {
        this.mFunctionMapProvider = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public static b<FrescoProxy> create(a<Map<FuncType, BaseFunction<Object, FrescoConfig>>> aVar) {
        return new FrescoProxy_MembersInjector((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
    }

    public void injectMembers(FrescoProxy frescoProxy) {
        injectMFunctionMap(frescoProxy, (Map) ZeusTransformUtils.preCheckCast(this.mFunctionMapProvider.get(), Map.class, "com.byted.broadcast.lite"));
    }

    public static void injectMFunctionMap(FrescoProxy frescoProxy, Map<FuncType, BaseFunction<Object, FrescoConfig>> map) {
        frescoProxy.mFunctionMap = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }
}
