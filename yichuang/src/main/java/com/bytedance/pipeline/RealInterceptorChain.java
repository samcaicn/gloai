package com.bytedance.pipeline;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.bytedance.pipeline.listener.EventListener;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RealInterceptorChain implements Chain, Serializable {
    private Map<String, Object> mBundleData;
    private int mIndex;
    protected InterceptorFactory mInterceptorFactory;
    private List<Pipe> mPipes;
    private Interceptor mPreInterceptor;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RealInterceptorChain(List<Pipe> list, int i, InterceptorFactory interceptorFactory, Interceptor interceptor) {
        List<Pipe> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        InterceptorFactory interceptorFactory2 = (InterceptorFactory) ZeusTransformUtils.wrapperContextForParams(interceptorFactory, InterceptorFactory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        HashMap hashMap = new HashMap();
        this.mBundleData = hashMap;
        this.mPipes = list2;
        this.mIndex = i;
        this.mInterceptorFactory = interceptorFactory2;
        this.mPreInterceptor = interceptor;
        hashMap.put(Constants.PipelineBundleKey.REQ_TYPE, 1);
        this.mBundleData.put(Constants.PipelineBundleKey.SYNC_TASK_ID, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.pipeline.Chain
    public Object proceed(Object obj) throws Exception {
        Interceptor interceptor = this.mPreInterceptor;
        if (interceptor != null) {
            interceptor.mOutput = obj;
            this.mPreInterceptor.notifyEnd();
        }
        if (this.mIndex >= this.mPipes.size()) {
            return obj;
        }
        Pipe pipe = (Pipe) ZeusTransformUtils.preCheckCast(this.mPipes.get(this.mIndex), Pipe.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Class<? extends Interceptor> interceptorClass = pipe.getInterceptorClass();
        Interceptor interceptor2 = (Interceptor) ZeusTransformUtils.preCheckCast(this.mInterceptorFactory.instance(interceptorClass), Interceptor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (interceptor2 == null) {
            throw new IllegalArgumentException("interceptor == null , index = " + obj + " , class: " + interceptorClass);
        }
        EventListener eventListener = pipe.getEventListener();
        RealInterceptorChain realInterceptorChain = new RealInterceptorChain(this.mPipes, this.mIndex + 1, this.mInterceptorFactory, interceptor2);
        realInterceptorChain.setBundleData(this.mBundleData);
        interceptor2.attach(realInterceptorChain, this.mPreInterceptor, obj, eventListener, pipe.getArgs());
        interceptor2.notifyStart();
        try {
            Object intercept = interceptor2.intercept(realInterceptorChain, obj);
            interceptor2.notifyPipelineEnd();
            return intercept;
        } catch (ChainException e) {
            interceptor2.notifyChainException(e.getCause());
            throw e;
        } catch (Throwable th) {
            interceptor2.notifyException(th);
            throw new ChainException(th);
        }
    }

    @Override // com.bytedance.pipeline.Chain
    public Object resume() throws Exception {
        if (this.mPreInterceptor == null) {
            return null;
        }
        try {
            Pipe pipe = (Pipe) ZeusTransformUtils.preCheckCast(this.mPipes.get(this.mIndex - 1), Pipe.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            EventListener eventListener = pipe.getEventListener();
            RealInterceptorChain realInterceptorChain = new RealInterceptorChain(this.mPipes, this.mIndex, this.mInterceptorFactory, this.mPreInterceptor);
            realInterceptorChain.setBundleData(this.mBundleData);
            IN in = this.mPreInterceptor.mInput;
            Interceptor interceptor = this.mPreInterceptor;
            interceptor.attach(realInterceptorChain, interceptor.mPreInterceptor, this.mPreInterceptor.mOutput, eventListener, pipe.getArgs());
            Interceptor interceptor2 = this.mPreInterceptor;
            Object intercept = interceptor2.intercept(interceptor2.getChain(), in);
            this.mPreInterceptor.notifyPipelineEnd();
            return intercept;
        } catch (ChainException e) {
            this.mPreInterceptor.notifyChainException(e.getCause());
            throw e;
        } catch (Throwable th) {
            this.mPreInterceptor.notifyException(th);
            throw new ChainException(th);
        }
    }

    @Override // com.bytedance.pipeline.Chain
    public Object restart() throws Exception {
        this.mIndex = 0;
        this.mPreInterceptor = null;
        return proceed(null);
    }

    @Override // com.bytedance.pipeline.Chain
    public void setPipelineData(String str, Object obj) {
        this.mBundleData.put(str, obj);
    }

    @Override // com.bytedance.pipeline.Chain
    public Object getPipelineData(String str) {
        return this.mBundleData.get(str);
    }

    public void setBundleData(Map<String, Object> map) {
        this.mBundleData = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public Map<String, Object> getBundleData() {
        return this.mBundleData;
    }

    @Override // com.bytedance.pipeline.Chain
    public Object getInputForType(Class cls) {
        Interceptor findInterceptorByType = findInterceptorByType(cls);
        if (findInterceptorByType == null) {
            throw new IllegalArgumentException("can not find pre Interceptor , class:" + cls);
        }
        return findInterceptorByType.mInput;
    }

    @Override // com.bytedance.pipeline.Chain
    public Object getOutputForType(Class cls) {
        Interceptor findInterceptorByType = findInterceptorByType(cls);
        if (findInterceptorByType == null) {
            throw new IllegalArgumentException("can not find pre Interceptor , class:" + cls);
        }
        return findInterceptorByType.mOutput;
    }

    @Override // com.bytedance.pipeline.Chain
    public Object getInterceptorByType(Class cls) {
        Interceptor findInterceptorByType = findInterceptorByType(cls);
        if (findInterceptorByType != null) {
            return findInterceptorByType;
        }
        throw new IllegalArgumentException("can not find pre Interceptor , class:" + cls);
    }

    private Interceptor findInterceptorByType(Class cls) {
        Interceptor interceptor = this.mPreInterceptor;
        while (interceptor != null && interceptor.getClass() != cls) {
            interceptor = interceptor.mPreInterceptor;
        }
        return interceptor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class ChainException extends Exception {
        ChainException(Throwable th) {
            super(th);
        }
    }
}
