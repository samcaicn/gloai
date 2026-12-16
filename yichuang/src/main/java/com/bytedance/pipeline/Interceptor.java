package com.bytedance.pipeline;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.pipeline.listener.EventListener;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class Interceptor<IN, OUT> {
    private static AtomicLong sAtomicLong = new AtomicLong();
    private Chain mChain;
    private EventListener mEventListener;
    IN mInput;
    OUT mOutput;
    private long mPipelineId;
    Interceptor mPreInterceptor;

    public void clean(Throwable th) {
    }

    public void initWithArgs(Object... objArr) {
    }

    public abstract Object intercept(Chain<OUT> chain, IN in) throws Throwable;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void attach(Chain chain, Interceptor interceptor, IN in, EventListener eventListener, Object[] objArr) {
        this.mChain = new UnProceedChain((Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.mPreInterceptor = interceptor;
        this.mInput = in;
        this.mEventListener = eventListener;
        init();
        initWithArgs(objArr);
    }

    private void init() {
        Interceptor interceptor = this.mPreInterceptor;
        if (interceptor != null) {
            this.mPipelineId = interceptor.mPipelineId;
            return;
        }
        long andIncrement = sAtomicLong.getAndIncrement();
        this.mPipelineId = andIncrement;
        if (andIncrement < 0) {
            throw new RuntimeException("Pipeline ID use up!");
        }
    }

    public long getPipelineId() {
        return this.mPipelineId;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void notifyStart() {
        EventListener eventListener = this.mEventListener;
        if (eventListener == null) {
            return;
        }
        eventListener.start(this.mChain, this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void notifyPipelineEnd() {
        EventListener eventListener = this.mEventListener;
        if (eventListener == null) {
            return;
        }
        eventListener.pipelineEnd(this.mChain, this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void notifyEnd() {
        EventListener eventListener = this.mEventListener;
        if (eventListener == null) {
            return;
        }
        eventListener.end(this.mChain, this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void notifyException(Throwable th) {
        EventListener eventListener = this.mEventListener;
        if (eventListener == null) {
            return;
        }
        eventListener.exception(this.mChain, this, th);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void notifyChainException(Throwable th) {
        EventListener eventListener = this.mEventListener;
        if (eventListener == null) {
            return;
        }
        eventListener.chainException(this.mChain, this, th);
    }

    public final void postException(Throwable th) {
        EventListener eventListener = this.mEventListener;
        if (eventListener == null) {
            return;
        }
        eventListener.postException(this.mChain, this, th);
    }

    public Chain getChain() {
        return this.mChain;
    }
}
