package com.android.ttcjpaysdk.base.network.okhttp;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.aa;
import glide.e_;
import glide.f_;
import glide.u_;
import glide.x_;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayHSHttpProvider implements CJPayHSINetProvider {
    private f emptyCallBack;
    private x okHttpClient;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class SingleTonHolder {
        private static CJPayHSHttpProvider INSTANCE = new CJPayHSHttpProvider();

        private SingleTonHolder() {
        }
    }

    public static CJPayHSHttpProvider getInstance() {
        return SingleTonHolder.INSTANCE;
    }

    public x getOkHttpClient() {
        return this.okHttpClient;
    }

    private CJPayHSHttpProvider() {
        this.emptyCallBack = new CJPayHSEmptyCallBack();
        x.a aVar = new x.a();
        aVar.a(10L, TimeUnit.SECONDS);
        if (CJPayHSInterceptorManager.getOKHttpInterceptors() != null) {
            Iterator<u> it = CJPayHSInterceptorManager.getOKHttpInterceptors().iterator();
            while (it.hasNext()) {
                aVar.a((u) ZeusTransformUtils.preCheckCast(it.next(), u.class, "com.byted.broadcast.lite"));
            }
        }
        this.okHttpClient = aVar.a();
    }

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetProvider
    public void addRequest(CJPayHSINetRequest cJPayHSINetRequest, boolean z) {
        addRequest((CJPayHSINetRequest) ZeusTransformUtils.wrapperContextForParams(cJPayHSINetRequest, CJPayHSINetRequest.class, "com.byted.broadcast.lite"), z, false);
    }

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetProvider
    public void addRequest(CJPayHSINetRequest cJPayHSINetRequest, boolean z, boolean z2) {
        aa request;
        CJPayHSINetRequest cJPayHSINetRequest2 = (CJPayHSINetRequest) ZeusTransformUtils.wrapperContextForParams(cJPayHSINetRequest, CJPayHSINetRequest.class, "com.byted.broadcast.lite");
        f response = cJPayHSINetRequest2.getResponse();
        if (response == null) {
            response = this.emptyCallBack;
        }
        if (z2) {
            request = cJPayHSINetRequest2.getJSONRequest();
        } else {
            request = cJPayHSINetRequest2.getRequest();
        }
        e a2 = this.okHttpClient.a(request);
        if (z) {
            try {
                response.onResponse(a2, a2.b());
                return;
            } catch (IOException e) {
                e.printStackTrace();
                response.onFailure(a2, e);
                return;
            }
        }
        a2.a(response);
    }

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetProvider
    public void addRequest(CJPayHSINetRequest cJPayHSINetRequest) {
        addRequest((CJPayHSINetRequest) ZeusTransformUtils.wrapperContextForParams(cJPayHSINetRequest, CJPayHSINetRequest.class, "com.byted.broadcast.lite"), false);
    }

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetProvider
    public void addGetRequest(CJPayHSINetRequest cJPayHSINetRequest) {
        CJPayHSINetRequest cJPayHSINetRequest2 = (CJPayHSINetRequest) ZeusTransformUtils.wrapperContextForParams(cJPayHSINetRequest, CJPayHSINetRequest.class, "com.byted.broadcast.lite");
        f response = cJPayHSINetRequest2.getResponse();
        if (response == null) {
            response = this.emptyCallBack;
        }
        this.okHttpClient.a(cJPayHSINetRequest2.requestForGet()).a(response);
    }

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetProvider
    public void cancel(Object obj) {
        try {
            Iterator it = this.okHttpClient.t().c().iterator();
            while (it.hasNext()) {
                e eVar = (e) ZeusTransformUtils.preCheckCast(it.next(), e.class, "com.byted.broadcast.lite");
                if (eVar.a().e().toString().contains(obj.toString())) {
                    eVar.c();
                }
            }
            Iterator it2 = this.okHttpClient.t().d().iterator();
            while (it2.hasNext()) {
                e eVar2 = (e) ZeusTransformUtils.preCheckCast(it2.next(), e.class, "com.byted.broadcast.lite");
                if (eVar2.a().e().toString().contains(obj.toString())) {
                    eVar2.c();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetProvider
    public void stopAll() {
        x xVar = this.okHttpClient;
        if (xVar == null || xVar.t() == null) {
            return;
        }
        this.okHttpClient.t().b();
    }
}
