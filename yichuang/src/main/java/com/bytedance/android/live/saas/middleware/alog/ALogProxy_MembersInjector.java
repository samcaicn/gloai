package com.bytedance.android.live.saas.middleware.alog;

import com.bytedance.android.live.saas.middleware.base.BaseFunction;
import com.bytedance.android.live.saas.middleware.di.FuncType;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.b;
import java.util.Map;
import javax.inject.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ALogProxy_MembersInjector implements b<ALogProxy> {
    private final a<Map<FuncType, BaseFunction<ILogProtocol, ALogConfig>>> mFunctionMapProvider;

    public /* synthetic */ void injectMembers(Object obj) {
        injectMembers((ALogProxy) ZeusTransformUtils.preCheckCast(obj, ALogProxy.class, "com.byted.broadcast.lite"));
    }

    public ALogProxy_MembersInjector(a<Map<FuncType, BaseFunction<ILogProtocol, ALogConfig>>> aVar) {
        this.mFunctionMapProvider = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public static b<ALogProxy> create(a<Map<FuncType, BaseFunction<ILogProtocol, ALogConfig>>> aVar) {
        return new ALogProxy_MembersInjector((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
    }

    public void injectMembers(ALogProxy aLogProxy) {
        injectMFunctionMap(aLogProxy, (Map) ZeusTransformUtils.preCheckCast(this.mFunctionMapProvider.get(), Map.class, "com.byted.broadcast.lite"));
    }

    public static void injectMFunctionMap(ALogProxy aLogProxy, Map<FuncType, BaseFunction<ILogProtocol, ALogConfig>> map) {
        aLogProxy.mFunctionMap = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }
}
