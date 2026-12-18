package com.bytedance.android.live.saas.middleware.applog.pangle;

import com.bytedance.sdk.component.b.b_.a;
import com.bytedance.sdk.component.log.impl.d_.d;
import com.bytedance.sdk.component.log.impl.d_.g;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
class GetExecutorWrapper implements d {
    private final a executor = TTNetClient.get().getNetClient().b();

    public void setUrl(String str) {
        this.executor.a(str);
    }

    public void addHeader(String str, String str2) {
        this.executor.b(str, str2);
    }

    public g execute() {
        return new NetResponseWrapper(this.executor.a());
    }
}
