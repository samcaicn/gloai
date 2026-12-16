package com.bytedance.geckox.policy.request;

import com.bytedance.geckox.Constants;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.statistic.model.CheckUpdateData;
import com.bytedance.pipeline.exception.RequestInterceptException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ExceptionRequestPolicy implements RequestPolicy {
    private static int requestFailCount;
    private static long requestFailCountTime;
    private static long requestFailInterceptTime;
    private boolean isInterceptRequest = false;
    private CheckUpdateData mMonitorData;
    private int mRequestType;

    @Override // com.bytedance.geckox.policy.request.RequestPolicy
    public boolean isInterceptRequest() {
        return false;
    }

    public ExceptionRequestPolicy(int i, CheckUpdateData checkUpdateData) {
        this.mRequestType = i;
        this.mMonitorData = checkUpdateData;
    }

    @Override // com.bytedance.geckox.policy.request.RequestPolicy
    public synchronized void prepareRequest() throws Exception {
        if (System.currentTimeMillis() - requestFailCountTime > 60000) {
            requestFailCount = 0;
        }
        if (requestFailCount == 3 && this.mRequestType == 1) {
            this.isInterceptRequest = true;
            requestFailInterceptTime = System.currentTimeMillis();
        } else {
            this.isInterceptRequest = false;
        }
        if (this.isInterceptRequest && System.currentTimeMillis() - requestFailInterceptTime <= 60000) {
            GeckoLogger.d(GeckoClient.TAG, "gecko update request exception hit");
            this.mMonitorData.isIntercept = 1;
            this.mMonitorData.errCode = Constants.CheckUpdateRequestError.REQUEST_FAIL_INTERCEPT;
            throw new RequestInterceptException(Constants.CheckUpdateRequestError.REQUEST_FAIL_INTERCEPT, "gecko update request is intercepted", new Throwable("gecko update request failed more than 3 times"));
        }
        this.isInterceptRequest = false;
    }

    @Override // com.bytedance.geckox.policy.request.RequestPolicy
    public synchronized void requestSuccess() {
        requestFailCount = 0;
    }

    @Override // com.bytedance.geckox.policy.request.RequestPolicy
    public synchronized void requestFail() {
        requestFailCount++;
        requestFailCountTime = System.currentTimeMillis();
    }
}
