package com.bytedance.android.live.saas.middleware.network;

import com.bytedance.android.live.saas.middleware.base.BaseFunction;
import com.bytedance.android.live.saas.middleware.di.FuncType;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.b;
import java.util.Map;
import javax.inject.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NetworkProxy_MembersInjector implements b<NetworkProxy> {
    private final a<Map<FuncType, BaseFunction<Object, NetworkConfig>>> cornetFunctionProvider;

    public /* synthetic */ void injectMembers(Object obj) {
        injectMembers((NetworkProxy) ZeusTransformUtils.preCheckCast(obj, NetworkProxy.class, "com.byted.broadcast.lite"));
    }

    public NetworkProxy_MembersInjector(a<Map<FuncType, BaseFunction<Object, NetworkConfig>>> aVar) {
        this.cornetFunctionProvider = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public static b<NetworkProxy> create(a<Map<FuncType, BaseFunction<Object, NetworkConfig>>> aVar) {
        return new NetworkProxy_MembersInjector((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
    }

    public void injectMembers(NetworkProxy networkProxy) {
        injectCornetFunction(networkProxy, (Map) ZeusTransformUtils.preCheckCast(this.cornetFunctionProvider.get(), Map.class, "com.byted.broadcast.lite"));
    }

    public static void injectCornetFunction(NetworkProxy networkProxy, Map<FuncType, BaseFunction<Object, NetworkConfig>> map) {
        networkProxy.cornetFunction = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }
}
