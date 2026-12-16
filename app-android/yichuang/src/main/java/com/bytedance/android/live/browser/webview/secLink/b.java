package com.bytedance.android.live.browser.webview.secLink;

import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SecLinkCnConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b extends c {
    @Override // com.bytedance.android.live.browser.webview.secLink.c
    public String b() {
        return "cn";
    }

    @Override // com.bytedance.android.live.browser.webview.secLink.c
    public String c() {
        return "https://link.wtturl.cn";
    }

    @Override // com.bytedance.android.live.browser.webview.secLink.c
    public String a() {
        IHostContext iHostContext = (IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite");
        return iHostContext != null ? String.valueOf(iHostContext.appId()) : "";
    }
}
