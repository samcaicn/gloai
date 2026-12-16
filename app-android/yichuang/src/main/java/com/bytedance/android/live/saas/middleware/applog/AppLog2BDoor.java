package com.bytedance.android.live.saas.middleware.applog;

import android.content.Context;
import android.content.Intent;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class AppLog2BDoor {
    public static void startSimulateLaunchActivity(Context context, Intent intent) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || intent == null) {
            return;
        }
        ZeusTransformUtils.startActivity(context2, intent, "com.byted.broadcast.lite");
    }
}
