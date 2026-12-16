package android.ss.com.vboost.b;

import android.content.Context;
import android.ss.com.vboost.b.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: HardwarePlatformManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static final String f57a = "d";

    /* renamed from: b, reason: collision with root package name */
    private static c f58b;

    public static boolean a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        e.a a2 = e.a();
        if (android.ss.com.vboost.e.a.a()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("vboostPlatform", a2.name());
                android.ss.com.vboost.e.a.a("vboost_event_launch", jSONObject, "behavior");
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        int i = AnonymousClass1.f59a[a2.ordinal()];
        if (i == 1) {
            f58b = new f();
        } else if (i == 2) {
            f58b = new i();
        } else if (i == 3) {
            f58b = new b();
        } else {
            android.ss.com.vboost.e.c.d(f57a, "Platform " + a2 + " not support!");
        }
        c cVar = f58b;
        if (cVar == null || !cVar.a(context2)) {
            return false;
        }
        android.ss.com.vboost.e.c.a(f57a, "platform " + a2 + " is ok.");
        if (android.ss.com.vboost.e.a.a()) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("vboostPlatform", a2.name());
                android.ss.com.vboost.e.a.a("vboost_event_active", jSONObject2, "behavior");
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return true;
    }

    /* compiled from: HardwarePlatformManager.java */
    /* renamed from: android.ss.com.vboost.b.d$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f59a;

        static {
            int[] iArr = new int[e.a.values().length];
            f59a = iArr;
            try {
                iArr[e.a.MTK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f59a[e.a.QCOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f59a[e.a.CHRY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static void a() {
        f58b.a();
    }

    public static void a(long j) {
        f58b.a(j);
    }

    public static void b(long j) {
        f58b.c(j);
    }

    public static void c(long j) {
        f58b.b(j);
    }

    public static void b() {
        f58b.b();
    }
}
