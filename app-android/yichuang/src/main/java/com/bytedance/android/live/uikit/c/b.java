package com.bytedance.android.live.uikit.c;

import android.content.Context;
import android.os.Build;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: RTLUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {
    public static boolean a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 != null && Build.VERSION.SDK_INT > 16) {
            return ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getConfiguration().locale.getLanguage().equals("ar") || ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getConfiguration().getLayoutDirection() == 1;
        }
        return false;
    }
}
