package com.bytedance.android.live.browser.jsbridge;

import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ApiHookImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {
    public static String a(String str) {
        return str + (str.indexOf("?") > 0 ? "&" : "?") + "live_sdk_version=" + ((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).getVersionCode();
    }
}
