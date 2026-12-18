package glide.r_.a.p;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: ZSLayerUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class g0 {
    public static boolean a(String str) {
        return !TextUtils.isEmpty(str) && b(str);
    }

    public static boolean b(String str) {
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }

    public static int c(int i, int i2) {
        if (i == 0) {
            return (int) ((i2 - 20) * 1.875f);
        }
        if (i == 1) {
            return ((int) ((i2 - 20) * 0.375f)) + 170;
        }
        if (i != 2) {
            return 0;
        }
        int i3 = ((int) ((i2 - 20) * 1.625f)) + 230;
        glide.w_.a.m.a.b("aaat", "抠红最小阈值:" + i3);
        return i3;
    }

    public static int d(int i, int i2) {
        if (i != 0) {
            return 0;
        }
        int i3 = (int) ((i2 - 20) * 1.875f);
        return i3 > i2 ? i2 : i3;
    }

    public static int e(int i, int i2) {
        if (i == 0) {
            return (int) (i2 * 1.5f);
        }
        if (i == 1) {
            return ((int) (i2 * 0.3f)) + 170;
        }
        if (i != 2) {
            return 0;
        }
        int i3 = ((int) (i2 * 1.3f)) + 230;
        glide.w_.a.m.a.b("aaat", "抠红最小阈值:" + i3);
        return i3;
    }
}
