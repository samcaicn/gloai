package com.bytedance.pipeline;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.pipeline.RealInterceptorChain;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class RetryInterceptor<IN, OUT> extends Interceptor<IN, OUT> {
    private boolean enableDownloadAutoRetry = true;
    private IN input;

    public abstract boolean retry(Throwable th);

    @Override // com.bytedance.pipeline.Interceptor
    public void initWithArgs(Object... objArr) {
        super.initWithArgs(objArr);
        if (objArr == null || objArr.length <= 0) {
            return;
        }
        this.enableDownloadAutoRetry = ((Boolean) ZeusTransformUtils.preCheckCast(objArr[0], Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
    }

    @Override // com.bytedance.pipeline.Interceptor
    public final Object intercept(Chain<OUT> chain, IN in) throws Throwable {
        Chain chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.input = in;
        try {
            return chain2.proceed(getOutput());
        } catch (RealInterceptorChain.ChainException e) {
            return retryIfNeeded(chain2, in, e.getCause());
        } catch (Throwable th) {
            return retryIfNeeded(chain2, in, th);
        }
    }

    public final IN getInput() {
        return this.input;
    }

    private Object retryIfNeeded(Chain<OUT> chain, IN in, Throwable th) throws Throwable {
        Chain chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        while (retry(th)) {
            if (this.enableDownloadAutoRetry) {
                try {
                    return chain2.proceed(getOutput());
                } catch (RealInterceptorChain.ChainException e) {
                    th = e.getCause();
                } catch (Throwable th2) {
                    th = th2;
                }
            } else {
                throw th;
            }
        }
        throw th;
    }

    public OUT getOutput() {
        return this.input;
    }
}
