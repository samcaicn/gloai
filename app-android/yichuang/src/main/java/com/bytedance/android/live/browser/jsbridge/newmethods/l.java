package com.bytedance.android.live.browser.jsbridge.newmethods;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: CancelLoadingMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class l extends com.bytedance.ies.web.jsbridge2.e<Object, Object> {

    /* renamed from: a, reason: collision with root package name */
    private a f3008a;

    /* compiled from: CancelLoadingMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void b();
    }

    public void onTerminate() {
    }

    public l(a aVar) {
        this.f3008a = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        a aVar = this.f3008a;
        if (aVar != null) {
            aVar.b();
        }
    }
}
