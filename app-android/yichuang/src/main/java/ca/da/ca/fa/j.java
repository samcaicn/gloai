package ca.da.ca.fa;

import android.accounts.Account;
import android.content.Context;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: DeviceRegisterParameterFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class j {

    /* renamed from: c, reason: collision with root package name */
    public static volatile ConcurrentHashMap<g, j> f341c = new ConcurrentHashMap<>();
    public static Account d;

    /* renamed from: a, reason: collision with root package name */
    public volatile ca.da.ca.ja.k f342a;

    /* renamed from: b, reason: collision with root package name */
    public ca.da.ca.ia.a f343b;

    public static ca.da.ca.ja.k a(Context context, g gVar) throws IllegalArgumentException {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        j jVar = (j) ZeusTransformUtils.preCheckCast(f341c.get(gVar), j.class, "com.byted.broadcast.lite");
        if (jVar == null) {
            synchronized (j.class) {
                jVar = (j) ZeusTransformUtils.preCheckCast(f341c.get(gVar), j.class, "com.byted.broadcast.lite");
                if (jVar == null) {
                    if (context2 != null) {
                        jVar = new j();
                        jVar.f343b = new ca.da.ca.ia.a(context2);
                        if (jVar.f342a == null) {
                            jVar.f342a = new ca.da.ca.ja.f(context2, gVar, jVar.f343b);
                            if (d != null) {
                                ((ca.da.ca.ja.f) ZeusTransformUtils.preCheckCast(jVar.f342a, ca.da.ca.ja.f.class, "com.byted.broadcast.lite")).a(d);
                            }
                        }
                    } else {
                        throw new IllegalArgumentException("context == null");
                    }
                }
            }
        }
        return jVar.f342a;
    }

    public static void a(Context context, boolean z) {
    }

    public static boolean a() {
        return false;
    }

    public static boolean a(Context context) {
        ca.da.ca.ja.r.a("DeviceRegisterParameterFactory isNewUserMode false. context=" + ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")) + " isDebugChannel()=false");
        return false;
    }
}
