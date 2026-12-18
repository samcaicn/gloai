package glide.d_.b.o;

import glide.d_.b.d;
import glide.d_.b.n;
import glide.d_.b.u.i;
import glide.d_.b.u.p;
import glide.d_.b.w.r;
import glide.d_.b.w.t;
import java.io.File;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b {
    public static HashMap<String, String> a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a implements Runnable {
        public boolean a = false;
        public final /* synthetic */ String b;

        public a(String str) {
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            String str2;
            b.h();
            if (b.j(this.b)) {
                return;
            }
            t.d("updateSo", this.b);
            File file = new File(b.b(this.b));
            file.getParentFile().mkdirs();
            if (file.exists()) {
                file.delete();
            }
            p.b("doUnpackLibrary: " + this.b);
            String str3 = null;
            try {
                str3 = c.a(n.x(), this.b, file);
            } catch (Throwable th) {
                t.d("updateSoError", this.b);
                d.a().c("NPTH_CATCH", th);
            }
            if (str3 == null) {
                b.a.put(file.getName(), "1.4.7");
                try {
                    i.k(new File(b.i(this.b)), "1.4.7", false);
                } catch (Throwable unused) {
                }
                str = this.b;
                str2 = "updateSoSuccess";
            } else {
                if (!this.a) {
                    this.a = true;
                    t.d("updateSoPostRetry", this.b);
                    r.b().f(this, 3000L);
                    return;
                }
                str = this.b;
                str2 = "updateSoFailed";
            }
            t.d(str2, str);
        }
    }

    public static String a() {
        return n.x().getFilesDir() + "/apminsight/selflib/";
    }

    public static String b(String str) {
        return n.x().getFilesDir() + "/apminsight/selflib/lib" + str + ".so";
    }

    public static void d(String str) {
        r.b().e(new a(str));
    }

    public static void h() {
        if (a != null) {
            return;
        }
        a = new HashMap<>();
        File file = new File(n.x().getFilesDir(), "/apminsight/selflib/");
        String[] list = file.list();
        if (list == null) {
            return;
        }
        for (String str : list) {
            if (str.endsWith(".ver")) {
                try {
                    a.put(str.substring(0, str.length() - 4), i.A(file.getAbsolutePath() + "/" + str));
                } catch (Throwable th) {
                    d.a().c("NPTH_CATCH", th);
                }
            } else if (!str.endsWith(".so")) {
                i.s(new File(file, str));
            }
        }
    }

    public static String i(String str) {
        return n.x().getFilesDir() + "/apminsight/selflib/" + str + ".ver";
    }

    public static boolean j(String str) {
        return "1.4.7".equals(a.get(str)) && new File(b(str)).exists();
    }
}
