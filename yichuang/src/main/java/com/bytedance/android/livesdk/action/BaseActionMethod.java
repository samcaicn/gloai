package com.bytedance.android.livesdk.action;

import android.net.Uri;
import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class BaseActionMethod<R> {
    private boolean isValid = true;
    private Callback mCallback;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface Callback<R> {
        void onFail(Throwable th);

        void onSuccess(R r);
    }

    public abstract void invoke(Map<String, Object> map) throws Exception;

    public abstract void onTerminate();

    private void setCallback(Callback callback) {
        this.mCallback = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
    }

    public void invokeWithCallback(String str, Callback callback) throws Exception {
        setCallback((Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite"));
        Uri parse = Uri.parse(str);
        if (parse == null) {
            return;
        }
        Map<String, Object> hashMap = new HashMap<>();
        Iterator<String> it = parse.getQueryParameterNames().iterator();
        while (it.hasNext()) {
            String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            String queryParameter = parse.getQueryParameter(str2);
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(queryParameter)) {
                hashMap.put(str2, queryParameter);
            }
        }
        invoke(hashMap);
    }

    public final void finishWithResult(R r) {
        Callback callback;
        if (this.isValid && (callback = this.mCallback) != null) {
            callback.onSuccess(r);
        }
        onDestroy();
    }

    public final void finishWithError(Throwable th) {
        Callback callback;
        if (this.isValid && (callback = this.mCallback) != null) {
            callback.onFail(th);
        }
        onDestroy();
    }

    public void onDestroy() {
        this.isValid = false;
    }

    public void terminate() {
        onTerminate();
        onDestroy();
    }
}
