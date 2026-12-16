package com.apm.insight.i;

import android.content.Context;
import android.text.TextUtils;
import com.apm.insight.runtime.t;
import com.bytedance.android.openbroadcast.plugin.SystemHookUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.UUID;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile UUID f648a = null;

    /* renamed from: b, reason: collision with root package name */
    private static String f649b = "";

    private a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (f648a == null) {
            synchronized (a.class) {
                if (f648a == null) {
                    String str = null;
                    String a2 = t.a().a((String) null);
                    if (a2 != null) {
                        f648a = UUID.fromString(a2);
                    } else {
                        try {
                            str = SystemHookUtils.getSettingsSecureString(context2.getContentResolver(), "android_id", "com.byted.broadcast.lite");
                        } catch (Throwable unused) {
                        }
                        try {
                            f648a = str != null ? UUID.nameUUIDFromBytes(str.getBytes("utf8")) : UUID.randomUUID();
                        } catch (Throwable unused2) {
                        }
                        try {
                            t.a().c(f648a.toString());
                        } catch (Throwable unused3) {
                        }
                    }
                }
            }
        }
    }

    public static synchronized String a(Context context) {
        String str;
        UUID a2;
        synchronized (a.class) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            if (TextUtils.isEmpty(f649b) && (a2 = new a(context2).a()) != null) {
                f649b = a2.toString();
            }
            str = f649b;
        }
        return str;
    }

    public UUID a() {
        return f648a;
    }
}
