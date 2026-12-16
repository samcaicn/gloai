package com.android.ttcjpaysdk.base.h5.utils;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: CJPayPreFetchDataManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/android/ttcjpaysdk/base/h5/utils/GetDataRunnable;", "Ljava/lang/Runnable;", "key", "", "callback", "Lcom/android/ttcjpaysdk/base/h5/utils/IGetDataCallback;", "(Ljava/lang/String;Lcom/android/ttcjpaysdk/base/h5/utils/IGetDataCallback;)V", "getCallback", "()Lcom/android/ttcjpaysdk/base/h5/utils/IGetDataCallback;", "setCallback", "(Lcom/android/ttcjpaysdk/base/h5/utils/IGetDataCallback;)V", "isFinish", "", "getKey", "()Ljava/lang/String;", "setKey", "(Ljava/lang/String;)V", "run", "", "base-h5_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class GetDataRunnable implements Runnable {
    private IGetDataCallback callback;
    private boolean isFinish;
    private String key;

    public GetDataRunnable(String str, IGetDataCallback iGetDataCallback) {
        IGetDataCallback iGetDataCallback2 = (IGetDataCallback) ZeusTransformUtils.wrapperContextForParams(iGetDataCallback, IGetDataCallback.class, "com.byted.broadcast.lite");
        l.d(str, "key");
        this.key = str;
        this.callback = iGetDataCallback2;
    }

    public final IGetDataCallback getCallback() {
        return this.callback;
    }

    public final String getKey() {
        return this.key;
    }

    public final void setCallback(IGetDataCallback iGetDataCallback) {
        this.callback = (IGetDataCallback) ZeusTransformUtils.wrapperContextForParams(iGetDataCallback, IGetDataCallback.class, "com.byted.broadcast.lite");
    }

    public final void setKey(String str) {
        l.d(str, "<set-?>");
        this.key = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        while (!this.isFinish) {
            if (l.a((Boolean) ZeusTransformUtils.preCheckCast(CJPayPreFetchDataManager.INSTANCE.getRequestTagMap().get(this.key), Boolean.class, "com.byted.broadcast.lite"), true)) {
                IGetDataCallback iGetDataCallback = this.callback;
                if (iGetDataCallback != null) {
                    iGetDataCallback.onGetData((JSONObject) ZeusTransformUtils.preCheckCast(CJPayPreFetchDataManager.INSTANCE.getCacheDataMap().get(this.key), JSONObject.class, "com.byted.broadcast.lite"));
                }
                this.isFinish = true;
                return;
            }
            Thread.sleep(50L);
        }
    }
}
