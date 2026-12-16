package com.bytedance.android.live.saas.middleware.monitor;

import com.bytedance.android.live.saas.middleware.base.BaseFunction;
import com.bytedance.android.live.saas.middleware.di.FuncType;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.b;
import java.util.Map;
import javax.inject.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MonitorProxy_MembersInjector implements b<MonitorProxy> {
    private final a<Map<FuncType, BaseFunction<IMonitorReport, MonitorConfig>>> mFunctionMapProvider;

    public /* synthetic */ void injectMembers(Object obj) {
        injectMembers((MonitorProxy) ZeusTransformUtils.preCheckCast(obj, MonitorProxy.class, "com.byted.broadcast.lite"));
    }

    public MonitorProxy_MembersInjector(a<Map<FuncType, BaseFunction<IMonitorReport, MonitorConfig>>> aVar) {
        this.mFunctionMapProvider = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public static b<MonitorProxy> create(a<Map<FuncType, BaseFunction<IMonitorReport, MonitorConfig>>> aVar) {
        return new MonitorProxy_MembersInjector((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
    }

    public void injectMembers(MonitorProxy monitorProxy) {
        injectMFunctionMap(monitorProxy, (Map) ZeusTransformUtils.preCheckCast(this.mFunctionMapProvider.get(), Map.class, "com.byted.broadcast.lite"));
    }

    public static void injectMFunctionMap(MonitorProxy monitorProxy, Map<FuncType, BaseFunction<IMonitorReport, MonitorConfig>> map) {
        monitorProxy.mFunctionMap = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }
}
