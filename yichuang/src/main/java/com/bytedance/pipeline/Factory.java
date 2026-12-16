package com.bytedance.pipeline;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.pipeline.InterceptorFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Factory {
    static <IN> Chain<IN> assemble(List<Pipe> list, InterceptorFactory interceptorFactory, Interceptor interceptor) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        InterceptorFactory interceptorFactory2 = (InterceptorFactory) ZeusTransformUtils.wrapperContextForParams(interceptorFactory, InterceptorFactory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null) {
            throw new IllegalArgumentException("interceptors == null !");
        }
        if (interceptorFactory2 == null) {
            interceptorFactory2 = new InterceptorFactory.DefaultInterceptorFactory();
        }
        return new RealInterceptorChain(Collections.unmodifiableList(new ArrayList(list2)), 0, interceptorFactory2, interceptor);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <IN> Chain<IN> assemble(List<Pipe> list, Chain chain, Interceptor interceptor) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Chain chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null) {
            throw new IllegalArgumentException("interceptors == null !");
        }
        InterceptorFactory interceptorFactory = ((RealInterceptorChain) ZeusTransformUtils.preCheckCast(chain2, RealInterceptorChain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).mInterceptorFactory;
        if (interceptorFactory == null) {
            interceptorFactory = new InterceptorFactory.DefaultInterceptorFactory();
        }
        RealInterceptorChain realInterceptorChain = new RealInterceptorChain(Collections.unmodifiableList(new ArrayList(list2)), 0, interceptorFactory, interceptor);
        realInterceptorChain.setBundleData(((RealInterceptorChain) ZeusTransformUtils.preCheckCast(chain2, RealInterceptorChain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getBundleData());
        return realInterceptorChain;
    }

    public static <IN> Chain<IN> assemble(List<Pipe> list, InterceptorFactory interceptorFactory) {
        return assemble((List<Pipe>) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (InterceptorFactory) ZeusTransformUtils.wrapperContextForParams(interceptorFactory, InterceptorFactory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Interceptor) null);
    }
}
