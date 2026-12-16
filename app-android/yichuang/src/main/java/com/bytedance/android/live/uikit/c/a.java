package com.bytedance.android.live.uikit.c;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.Toast;
import com.bytedance.common.util.JellyBeanV16Compat;
import com.bytedance.common.utility.ICustomToast;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: IESUIUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    public static void a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || StringUtils.isEmpty(str)) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(context2, ICustomToast.class)) {
            ((ICustomToast) ZeusTransformUtils.preCheckCast(context2, ICustomToast.class, "com.byted.broadcast.lite")).showCustomToast(str);
            return;
        }
        try {
            Toast makeText = Toast.makeText(context2, str, 0);
            if (makeText != null) {
                makeText.show();
            }
        } catch (Exception e) {
            Logger.throwException(e);
        }
    }

    public static void a(Context context, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return;
        }
        a(context2, context2.getString(i));
    }

    public static void a(View view, Drawable drawable) {
        JellyBeanV16Compat.setViewBackground(view, drawable);
    }

    public static final String a(long j) {
        return a(j, "万");
    }

    public static final String a(long j, String str) {
        if (j > 10000) {
            String format = String.format("%.1f", Double.valueOf((j * 1.0d) / 10000.0d));
            if ('0' == format.charAt(format.length() - 1)) {
                return format.substring(0, format.length() - 2) + str;
            }
            return format + str;
        }
        return String.valueOf(j);
    }
}
