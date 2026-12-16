package ca.da.da;

import android.content.Context;
import ca.da.da.n;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;

/* compiled from: XiaomiOppoImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class w implements n {

    /* renamed from: a, reason: collision with root package name */
    public static Object f435a;

    /* renamed from: b, reason: collision with root package name */
    public static Class<?> f436b;

    /* renamed from: c, reason: collision with root package name */
    public static Method f437c;

    static {
        try {
            Class<?> forName = ZeusTransformUtils.forName("com.android.id.impl.IdProviderImpl", "com.byted.broadcast.lite");
            f436b = forName;
            f435a = forName.newInstance();
            f437c = f436b.getMethod("getOAID", Context.class);
        } catch (Exception e) {
            String str = m.j;
            StringBuilder a2 = ca.ca.ca.ca.a.a("Api#static reflect exception! ");
            a2.append(e.getMessage());
            a2.toString();
        }
    }

    public static boolean a() {
        return (f436b == null || f435a == null || f437c == null) ? false : true;
    }

    @Override // ca.da.da.n
    public boolean b(Context context) {
        return a();
    }

    @Override // ca.da.da.n
    public n.a a(Context context) {
        String str;
        Object invoke;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            n.a aVar = new n.a();
            Method method = f437c;
            Object obj = f435a;
            if (obj != null && method != null) {
                try {
                    invoke = method.invoke(obj, context2);
                } catch (Exception unused) {
                }
                if (invoke != null) {
                    str = (String) ZeusTransformUtils.preCheckCast(invoke, String.class, "com.byted.broadcast.lite");
                    aVar.f417a = str;
                    return aVar;
                }
            }
            str = null;
            aVar.f417a = str;
            return aVar;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
