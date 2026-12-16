package com.apmplus.sdk.cloudmessage;

import android.os.Handler;
import com.apmplus.sdk.cloudmessage.a.c;
import com.bytedance.android.live.base.api.push.model.PushUIConfigWrapper;
import com.monitor.cloudmessage.a;
import com.monitor.cloudmessage.config.SDKCloudInitConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class SDKCloud {

    /* renamed from: a, reason: collision with root package name */
    private SDKCloudInitConfig f895a;

    /* renamed from: b, reason: collision with root package name */
    private a f896b;

    public SDKCloud(SDKCloudInitConfig sDKCloudInitConfig) {
        this.f895a = sDKCloudInitConfig;
        this.f896b = new a(sDKCloudInitConfig);
        new Handler().postDelayed(new Runnable() { // from class: com.apmplus.sdk.cloudmessage.SDKCloud.1
            @Override // java.lang.Runnable
            public final void run() {
                SDKCloud.this.fetchCloud();
            }
        }, PushUIConfigWrapper.dismissTime);
    }

    public a getCloudMessageManager() {
        return this.f896b;
    }

    public void fetchCloud() {
        a aVar = this.f896b;
        aVar.b.execute(new a.3(aVar));
    }

    public void uploadVlog(long j, long j2) {
        com.apmplus.sdk.cloudmessage.a.a.a(j, j2, null, this.f895a.getAid());
    }

    public void uploadVlog(long j, long j2, c cVar) {
        com.apmplus.sdk.cloudmessage.a.a.a(j, j2, (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite"), this.f895a.getAid());
    }
}
