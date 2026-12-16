package com.bytedance.android.live.core.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ViewUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ba {
    public static Activity a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return null;
        }
        while (ZeusTransformUtils.instanceOf(context2, ContextWrapper.class)) {
            if (ZeusTransformUtils.instanceOf(context2, Activity.class)) {
                return (Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite");
            }
            context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((ContextWrapper) ZeusTransformUtils.preCheckCast(context2, ContextWrapper.class, "com.byted.broadcast.lite")).getBaseContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        }
        return null;
    }
}
