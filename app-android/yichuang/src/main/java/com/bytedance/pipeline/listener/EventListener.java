package com.bytedance.pipeline.listener;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.pipeline.Chain;
import com.bytedance.pipeline.Interceptor;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class EventListener {
    public <T> void onChainException(Chain<T> chain, Interceptor interceptor, Throwable th) {
    }

    public <T> void onEnd(Chain<T> chain, Interceptor interceptor) {
    }

    public <T> void onException(Chain<T> chain, Interceptor interceptor, Throwable th) {
    }

    public <T> void onPipelineEnd(Chain<T> chain, Interceptor interceptor) {
    }

    public <T> void onPostException(Chain<T> chain, Interceptor interceptor, Throwable th) {
    }

    public <T> void onStart(Chain<T> chain, Interceptor interceptor) {
    }

    public final void start(Chain chain, Interceptor interceptor) {
        onStart((Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), interceptor);
    }

    public final void end(Chain chain, Interceptor interceptor) {
        onEnd((Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), interceptor);
    }

    public final void pipelineEnd(Chain chain, Interceptor interceptor) {
        onPipelineEnd((Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), interceptor);
    }

    public final void exception(Chain chain, Interceptor interceptor, Throwable th) {
        onException((Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), interceptor, th);
    }

    public final void postException(Chain chain, Interceptor interceptor, Throwable th) {
        onPostException((Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), interceptor, th);
    }

    public final void chainException(Chain chain, Interceptor interceptor, Throwable th) {
        onChainException((Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), interceptor, th);
    }
}
