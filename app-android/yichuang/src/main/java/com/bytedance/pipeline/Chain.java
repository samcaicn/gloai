package com.bytedance.pipeline;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface Chain<IN> {
    <I> I getInputForType(Class<? extends Interceptor<I, ?>> cls);

    <T> T getInterceptorByType(Class<? extends Interceptor> cls);

    <O> O getOutputForType(Class<? extends Interceptor<?, O>> cls);

    Object getPipelineData(String str);

    Object proceed(IN in) throws Exception;

    Object restart() throws Exception;

    Object resume() throws Exception;

    void setPipelineData(String str, Object obj);
}
