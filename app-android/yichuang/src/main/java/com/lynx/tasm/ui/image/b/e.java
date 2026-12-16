package com.lynx.tasm.ui.image.b;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.collection.ArrayMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: ResourceDrawableIdHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class e {
    private static volatile e b;
    private Map<String, Integer> a = new ArrayMap();

    private e() {
    }

    public static e a() {
        if (b == null) {
            synchronized (e.class) {
                if (b == null) {
                    b = new e();
                }
            }
        }
        return b;
    }

    public int a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (str == null || str.isEmpty()) {
            return 0;
        }
        String replace = str.toLowerCase().replace("-", "_");
        try {
            return Integer.parseInt(replace);
        } catch (NumberFormatException unused) {
            synchronized (this) {
                if (this.a.containsKey(replace)) {
                    return ((Integer) ZeusTransformUtils.preCheckCast(this.a.get(replace), Integer.class, "com.byted.broadcast.lite")).intValue();
                }
                int identifier = ZeusTransformUtils.getIdentifier(ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite"), replace, "drawable", context2.getPackageName(), "com.byted.broadcast.lite");
                this.a.put(replace, Integer.valueOf(identifier));
                return identifier;
            }
        }
    }

    public Drawable b(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        int a = a(context2, str);
        if (a > 0) {
            return ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getDrawable(a);
        }
        return null;
    }

    public Uri c(Context context, String str) {
        int a = a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str);
        return a > 0 ? new Uri.Builder().scheme("res").path(String.valueOf(a)).build() : Uri.EMPTY;
    }
}
