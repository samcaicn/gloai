package com.lynx.tasm.utils;

import android.content.Context;
import android.content.ContextWrapper;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ContextUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b {
    public static com.lynx.tasm.behavior.j a(Context context) {
        Object wrapperContextForParams = ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        while (true) {
            Context context2 = (Context) wrapperContextForParams;
            if (!ZeusTransformUtils.instanceOf(context2, ContextWrapper.class)) {
                return null;
            }
            if (ZeusTransformUtils.instanceOf(context2, com.lynx.tasm.behavior.j.class)) {
                return (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(context2, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
            }
            wrapperContextForParams = ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((ContextWrapper) ZeusTransformUtils.preCheckCast(context2, ContextWrapper.class, "com.byted.broadcast.lite")).getBaseContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        }
    }
}
