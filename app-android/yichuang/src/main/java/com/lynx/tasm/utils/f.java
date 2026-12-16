package com.lynx.tasm.utils;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.Log;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;

/* compiled from: HuaWeiTextLayoutCompat.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class f {
    private static Field a;
    private static Field b;

    static {
        try {
            Field declaredField = StaticLayout.class.getDeclaredField("mLines");
            a = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = StaticLayout.class.getDeclaredField("mColumns");
            b = declaredField2;
            declaredField2.setAccessible(true);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void a(Layout layout, CharSequence charSequence) {
        int lineCount;
        int i;
        int ellipsisStart;
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
        if (layout == null || TextUtils.isEmpty(charSequence2) || (lineCount = layout.getLineCount()) == 0 || (ellipsisStart = layout.getEllipsisStart(lineCount - 1)) < 0 || !Character.isLowSurrogate(charSequence2.charAt(ellipsisStart))) {
            return;
        }
        int i2 = ellipsisStart + 1;
        if (ZeusTransformUtils.instanceOf(layout, StaticLayout.class)) {
            try {
                ((int[]) a.get(layout))[(((Integer) ZeusTransformUtils.preCheckCast(b.get(layout), Integer.class, "com.byted.broadcast.lite")).intValue() * i) + 5] = i2;
            } catch (Exception e2) {
                Log.e("Lynx", "HuaWei emoji err", e2);
                e2.printStackTrace();
            }
        }
    }
}
