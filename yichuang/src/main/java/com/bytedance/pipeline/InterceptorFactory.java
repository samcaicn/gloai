package com.bytedance.pipeline;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface InterceptorFactory {
    <T> T instance(Class<T> cls);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class DefaultInterceptorFactory implements InterceptorFactory {
        @Override // com.bytedance.pipeline.InterceptorFactory
        public <T> T instance(Class<T> cls) {
            try {
                return cls.newInstance();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }
}
