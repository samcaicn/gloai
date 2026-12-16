package ms.bd.c;

import android.content.Context;
import android.os.Build;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import ms.bd.c.n2;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class j2 {
    private static volatile j2 a;
    private n2 b;
    private String c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    class a implements n2.a {
        a() {
        }

        @Override // ms.bd.c.n2.a
        public void a(String str) {
            j2.this.c = str;
        }
    }

    private j2(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.b = null;
        this.c = null;
        try {
            n2 n2Var = new n2(new a());
            this.b = n2Var;
            if (Build.VERSION.SDK_INT <= 32) {
                n2Var.a(context2);
            }
        } catch (Throwable unused) {
        }
    }

    public static j2 a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (a == null) {
            synchronized (j2.class) {
                if (a == null) {
                    a = new j2(context2);
                }
            }
        }
        return a;
    }

    public String a() {
        return this.c;
    }
}
