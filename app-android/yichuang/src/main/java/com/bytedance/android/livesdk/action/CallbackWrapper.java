package com.bytedance.android.livesdk.action;

import com.bytedance.android.livesdk.action.BaseActionMethod;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
abstract class CallbackWrapper implements BaseActionMethod.Callback {
    private BaseActionMethod.Callback mCallback;

    abstract void onFinish();

    public CallbackWrapper(BaseActionMethod.Callback callback) {
        this.mCallback = (BaseActionMethod.Callback) ZeusTransformUtils.wrapperContextForParams(callback, BaseActionMethod.Callback.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.action.BaseActionMethod.Callback
    public void onSuccess(Object obj) {
        this.mCallback.onSuccess(obj);
    }

    @Override // com.bytedance.android.livesdk.action.BaseActionMethod.Callback
    public void onFail(Throwable th) {
        this.mCallback.onFail(th);
    }
}
