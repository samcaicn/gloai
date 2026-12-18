package glide.d_.b.w.a;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import com.apm.insight.entity.Header;
import glide.d_.b.n;
import glide.d_.b.w.a.c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class f {

    /* renamed from: e, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile f f989e;
    public Context a;
    public Map<CrashType, c> b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public b f990c;

    /* renamed from: d, reason: collision with root package name */
    public d f991d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[CrashType.values().length];
            a = iArr;
            try {
                iArr[CrashType.JAVA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[CrashType.LAUNCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[CrashType.NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[CrashType.ANR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[CrashType.DART.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[CrashType.CUSTOM_JAVA.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[CrashType.BLOCK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[CrashType.ENSURE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public f(@NonNull Context context) {
        this.a = context;
        try {
            this.f990c = b.y();
            this.f991d = new d(this.a);
        } catch (Throwable th) {
            glide.d_.b.d.a().c("NPTH_CATCH", th);
        }
    }

    public static f e() {
        if (f989e == null) {
            Context x = n.x();
            if (x == null) {
                throw new IllegalArgumentException("NpthBus not init");
            }
            f989e = new f(x);
        }
        return f989e;
    }

    public glide.d_.b.k.a a(CrashType crashType, glide.d_.b.k.a aVar) {
        c d2;
        return (crashType == null || (d2 = d(crashType)) == null) ? aVar : d2.c(aVar, null, false);
    }

    public glide.d_.b.k.a b(CrashType crashType, glide.d_.b.k.a aVar, @Nullable c.a aVar2, boolean z) {
        c d2;
        return (crashType == null || (d2 = d(crashType)) == null) ? aVar : d2.c(aVar, aVar2, z);
    }

    public glide.d_.b.k.a c(List<glide.d_.b.k.a> list, JSONArray jSONArray) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        glide.d_.b.k.a aVar = new glide.d_.b.k.a();
        JSONArray jSONArray2 = new JSONArray();
        Iterator<glide.d_.b.k.a> it = list.iterator();
        while (it.hasNext()) {
            jSONArray2.put(it.next().I());
        }
        aVar.l("data", jSONArray2);
        aVar.l("all_data", jSONArray);
        Header a2 = Header.a(this.a);
        Header.c(a2);
        a2.k();
        a2.m();
        a2.o();
        Header.h(a2);
        aVar.e(a2);
        return aVar;
    }

    @Nullable
    public final c d(CrashType crashType) {
        c cVar = this.b.get(crashType);
        if (cVar != null) {
            return cVar;
        }
        switch (a.a[crashType.ordinal()]) {
            case 1:
                cVar = new j(this.a, this.f990c, this.f991d);
                break;
            case 2:
                cVar = new k(this.a, this.f990c, this.f991d);
                break;
            case 3:
                cVar = new l(this.a, this.f990c, this.f991d);
                break;
            case 4:
                cVar = new glide.d_.b.w.a.a(this.a, this.f990c, this.f991d);
                break;
            case 5:
                cVar = new h(this.a, this.f990c, this.f991d);
                break;
            case 6:
                cVar = new g(this.a, this.f990c, this.f991d);
                break;
            case 7:
                cVar = new e(this.a, this.f990c, this.f991d);
                break;
            case 8:
                cVar = new i(this.a, this.f990c, this.f991d);
                break;
        }
        if (cVar != null) {
            this.b.put(crashType, cVar);
        }
        return cVar;
    }
}
