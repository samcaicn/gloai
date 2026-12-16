package com.bytedance.ugc.glue.http;

import com.bytedance.ugc.glue.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UGCHttpService {
    private static UGCHttpService instance = new UGCHttpService();

    private static UGCHttpService getInstance() {
        a.a(0);
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> void send(UGCRequest<T> uGCRequest) {
        getInstance().sendImpl(uGCRequest);
    }

    public final void register() {
        instance = this;
    }

    public <T> void sendImpl(UGCRequest<T> uGCRequest) {
        UGCCallback<T> callback = uGCRequest.getCallback();
        if (callback != null) {
            callback.onResponse(0, null);
        }
    }
}
