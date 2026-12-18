package com.bytedance.android.live.saas.middleware.applog.pangle;

import com.bytedance.sdk.component.b.b_;
import com.bytedance.sdk.component.log.impl.d_.g;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
class NetResponseWrapper implements g {
    private b response;

    public NetResponseWrapper(b bVar) {
        this.response = bVar;
    }

    public boolean isSuccess() {
        return this.response.e();
    }

    public String getBody() {
        return this.response.d();
    }

    public int getCode() {
        return this.response.a();
    }

    public String getMessage() {
        return this.response.b();
    }

    public Map<String, String> getHeaders() {
        return this.response.c();
    }
}
