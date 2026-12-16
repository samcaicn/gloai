package com.bytedance.android.live.saas.middleware.npth;

import com.bytedance.android.live.saas.middleware.base.BaseFunction;
import com.bytedance.android.live.saas.middleware.di.FuncType;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.b;
import java.util.Map;
import javax.inject.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NpthProxy_MembersInjector implements b<NpthProxy> {
    private final a<Map<FuncType, BaseFunction<Object, NpthConfig>>> mFunctionMapProvider;

    public /* synthetic */ void injectMembers(Object obj) {
        injectMembers((NpthProxy) ZeusTransformUtils.preCheckCast(obj, NpthProxy.class, "com.byted.broadcast.lite"));
    }

    public NpthProxy_MembersInjector(a<Map<FuncType, BaseFunction<Object, NpthConfig>>> aVar) {
        this.mFunctionMapProvider = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public static b<NpthProxy> create(a<Map<FuncType, BaseFunction<Object, NpthConfig>>> aVar) {
        return new NpthProxy_MembersInjector((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
    }

    public void injectMembers(NpthProxy npthProxy) {
        injectMFunctionMap(npthProxy, (Map) ZeusTransformUtils.preCheckCast(this.mFunctionMapProvider.get(), Map.class, "com.byted.broadcast.lite"));
    }

    public static void injectMFunctionMap(NpthProxy npthProxy, Map<FuncType, BaseFunction<Object, NpthConfig>> map) {
        npthProxy.mFunctionMap = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }
}
