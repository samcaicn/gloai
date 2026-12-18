package glide.d_.b.c;

import android.content.Context;
import androidx.annotation.NonNull;
import glide.d_.b.n;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class g {
    public static volatile g b;

    /* renamed from: c, reason: collision with root package name */
    public static h f865c;
    public final b a;

    public g(@NonNull Context context) {
        this.a = new b(context);
        if (n.J()) {
            h hVar = new h(0);
            f865c = hVar;
            hVar.n();
        }
    }

    public static g a(Context context) {
        if (b == null) {
            synchronized (g.class) {
                if (b == null) {
                    b = new g(context);
                }
            }
        }
        return b;
    }

    public static JSONObject b(long j) {
        h hVar = f865c;
        if (hVar == null) {
            return null;
        }
        return hVar.c(j).a();
    }

    public static JSONArray e() {
        h hVar = f865c;
        if (hVar == null) {
            return null;
        }
        return hVar.o();
    }

    public static void f() {
        if (b == null || b.a == null) {
            return;
        }
        b.a.s();
    }

    public static void g() {
        if (b == null || b.a == null) {
            return;
        }
        b.a.v();
    }

    public static void h() {
        if (b == null || b.a == null) {
            return;
        }
        b.a.u();
    }

    public void c() {
        this.a.d();
    }

    public void d() {
        this.a.m();
    }
}
