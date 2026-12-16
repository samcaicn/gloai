package com.bytedance.pipeline;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class UnProceedChain<IN> implements Chain<IN>, Serializable {
    private Chain<IN> mChain;

    public UnProceedChain(Chain<IN> chain) {
        this.mChain = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.pipeline.Chain
    public Object proceed(IN in) throws Exception {
        return this.mChain.proceed(in);
    }

    @Override // com.bytedance.pipeline.Chain
    public Object resume() throws Exception {
        throw new UnsupportedOperationException();
    }

    @Override // com.bytedance.pipeline.Chain
    public Object restart() throws Exception {
        return this.mChain.restart();
    }

    @Override // com.bytedance.pipeline.Chain
    public <I> I getInputForType(Class<? extends Interceptor<I, ?>> cls) {
        return (I) this.mChain.getInputForType(cls);
    }

    @Override // com.bytedance.pipeline.Chain
    public <O> O getOutputForType(Class<? extends Interceptor<?, O>> cls) {
        return (O) this.mChain.getOutputForType(cls);
    }

    @Override // com.bytedance.pipeline.Chain
    public <T> T getInterceptorByType(Class<? extends Interceptor> cls) {
        return (T) this.mChain.getInterceptorByType(cls);
    }

    @Override // com.bytedance.pipeline.Chain
    public void setPipelineData(String str, Object obj) {
        this.mChain.setPipelineData(str, obj);
    }

    @Override // com.bytedance.pipeline.Chain
    public Object getPipelineData(String str) {
        return this.mChain.getPipelineData(str);
    }
}
