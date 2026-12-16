package com.bytedance.pipeline;

import com.bytedance.pipeline.listener.EventListener;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class Pipe {
    private Object[] args;
    private EventListener mEventListener;
    Class<? extends Interceptor> mInterceptorClz;

    private Pipe(Builder builder) {
        this.mInterceptorClz = builder.mInterceptorClz;
        this.mEventListener = builder.mEventListener;
        this.args = builder.args;
        if (this.mInterceptorClz == null) {
            throw new IllegalArgumentException("Interceptor class == null");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Class<? extends Interceptor> getInterceptorClass() {
        return this.mInterceptorClz;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public EventListener getEventListener() {
        return this.mEventListener;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Object[] getArgs() {
        return this.args;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Builder {
        private Object[] args;
        private EventListener mEventListener;
        private Class<? extends Interceptor> mInterceptorClz;

        private Builder() {
        }

        public static Builder obtain() {
            return new Builder();
        }

        public Builder interceptor(Class<? extends Interceptor> cls) {
            if (cls == null) {
                throw new IllegalArgumentException("interceptor class == null");
            }
            this.mInterceptorClz = cls;
            return this;
        }

        public Builder eventListener(EventListener eventListener) {
            this.mEventListener = eventListener;
            return this;
        }

        public Builder args(Object... objArr) {
            if (objArr == null) {
                throw new IllegalArgumentException("args == null");
            }
            this.args = objArr;
            return this;
        }

        public Pipe build() {
            return new Pipe(this);
        }
    }
}
