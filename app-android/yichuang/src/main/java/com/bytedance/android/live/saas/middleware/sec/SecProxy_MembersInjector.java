package com.bytedance.android.live.saas.middleware.sec;

import com.bytedance.android.live.saas.middleware.base.BaseFunction;
import com.bytedance.android.live.saas.middleware.di.FuncType;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.b;
import java.util.Map;
import javax.inject.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class SecProxy_MembersInjector implements b<SecProxy> {
    private final a<Map<FuncType, BaseFunction<ISecSdk, SecConfig>>> taskMapProvider;

    public /* synthetic */ void injectMembers(Object obj) {
        injectMembers((SecProxy) ZeusTransformUtils.preCheckCast(obj, SecProxy.class, "com.byted.broadcast.lite"));
    }

    public SecProxy_MembersInjector(a<Map<FuncType, BaseFunction<ISecSdk, SecConfig>>> aVar) {
        this.taskMapProvider = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public static b<SecProxy> create(a<Map<FuncType, BaseFunction<ISecSdk, SecConfig>>> aVar) {
        return new SecProxy_MembersInjector((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
    }

    public void injectMembers(SecProxy secProxy) {
        injectTaskMap(secProxy, (Map) ZeusTransformUtils.preCheckCast(this.taskMapProvider.get(), Map.class, "com.byted.broadcast.lite"));
    }

    public static void injectTaskMap(SecProxy secProxy, Map<FuncType, BaseFunction<ISecSdk, SecConfig>> map) {
        secProxy.taskMap = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }
}
