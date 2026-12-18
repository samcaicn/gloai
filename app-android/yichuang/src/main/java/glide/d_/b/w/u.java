package glide.d_.b.w;

import android.content.Context;
import androidx.annotation.Nullable;
import cn.sharesdk.onekeyshare.BuildConfig;
import com.apm.insight.entity.Header;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class u {

    /* renamed from: f, reason: collision with root package name */
    public static u f1012f;
    public File a;
    public File b;

    /* renamed from: c, reason: collision with root package name */
    public File f1013c;

    /* renamed from: d, reason: collision with root package name */
    public Context f1014d;

    /* renamed from: e, reason: collision with root package name */
    public b f1015e = null;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements FilenameFilter {
        public final /* synthetic */ String a;

        public a(u uVar, String str) {
            this.a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.endsWith(this.a);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class b {
        public long a;
        public long b;

        /* renamed from: c, reason: collision with root package name */
        public File f1016c;

        /* renamed from: d, reason: collision with root package name */
        public JSONObject f1017d;

        public b(File file) {
            long j;
            this.f1017d = null;
            this.f1016c = file;
            String name = file.getName();
            int indexOf = name.indexOf("-");
            if (indexOf > 0) {
                this.a = Long.parseLong(name.substring(0, indexOf));
                j = Long.parseLong(name.substring(indexOf + 1, name.lastIndexOf(".")));
            } else {
                j = 0;
                this.a = 0L;
            }
            this.b = j;
        }

        public /* synthetic */ b(File file, a aVar) {
            this(file);
        }

        public final String a() {
            return this.a + "-" + this.b + ".ctx";
        }

        public final void c(long j) {
            this.b = j;
            this.f1016c.renameTo(new File(this.f1016c.getParent(), a()));
        }

        public final JSONObject f() {
            if (this.f1017d == null) {
                try {
                    this.f1017d = new JSONObject(glide.d_.b.u.i.A(this.f1016c.getAbsolutePath()));
                } catch (Throwable unused) {
                }
                if (this.f1017d == null) {
                    this.f1017d = new JSONObject();
                }
            }
            return this.f1017d;
        }

        public final boolean g(long j) {
            long j2 = this.a;
            if (j2 > j && j2 - j > 604800000) {
                return true;
            }
            long j3 = this.b;
            if (j3 >= j || j - j3 <= 604800000) {
                return this.f1016c.lastModified() < j && j - this.f1016c.lastModified() > 604800000;
            }
            return true;
        }

        public final void j() {
            this.f1016c.delete();
        }
    }

    public u(Context context) {
        File l = glide.d_.b.u.n.l(context);
        if (!l.exists() || (!l.isDirectory() && l.delete())) {
            l.mkdirs();
            glide.d_.b.w.a.b.i();
        }
        this.a = l;
        this.b = new File(l, "did");
        this.f1013c = new File(l, "device_uuid");
        this.f1014d = context;
    }

    public static int a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (Header.l(jSONObject)) {
            return 2;
        }
        if (Header.l(jSONObject2)) {
            return 0;
        }
        return (String.valueOf(jSONObject2.opt("update_version_code")).equals(String.valueOf(jSONObject.opt("update_version_code"))) && Header.n(jSONObject)) ? 1 : 2;
    }

    public static u b() {
        if (f1012f == null) {
            f1012f = new u(glide.d_.b.n.x());
        }
        return f1012f;
    }

    public String c(String str) {
        try {
            return glide.d_.b.u.i.A(this.f1013c.getAbsolutePath());
        } catch (Throwable unused) {
            return str;
        }
    }

    @Nullable
    public JSONObject d(long j) {
        boolean z;
        String str;
        File m = m(j);
        if (m == null) {
            m = p(j);
            z = true;
        } else {
            z = false;
        }
        JSONObject jSONObject = null;
        if (m != null) {
            try {
                str = glide.d_.b.u.i.A(m.getAbsolutePath());
                try {
                    jSONObject = new JSONObject(str);
                } catch (Throwable th) {
                    th = th;
                    glide.d_.b.d.a().c("NPTH_CATCH", new IOException("content :" + str, th));
                    if (jSONObject != null) {
                        try {
                            jSONObject.put("unauthentic_version", 1);
                        } catch (JSONException e2) {
                            glide.d_.b.d.a().c("NPTH_CATCH", e2);
                        }
                    }
                    return jSONObject;
                }
            } catch (Throwable th2) {
                th = th2;
                str = null;
            }
        }
        if (jSONObject != null && z) {
            jSONObject.put("unauthentic_version", 1);
        }
        return jSONObject;
    }

    public final void e(long j, long j2, JSONObject jSONObject, JSONArray jSONArray) {
        File file = new File(this.a, BuildConfig.FLAVOR + j + "-" + j2 + ".ctx");
        File file2 = new File(this.a, BuildConfig.FLAVOR + j + "-" + j2 + ".allData");
        try {
            glide.d_.b.u.i.n(file, jSONObject, false);
            glide.d_.b.u.i.m(file2, jSONArray, false);
            this.f1015e = new b(file, null);
        } catch (Exception e2) {
            glide.d_.b.d.a().c("NPTH_CATCH", e2);
        }
    }

    public void f(Map<String, Object> map, JSONArray jSONArray) {
        JSONObject d2 = Header.a(this.f1014d).d(map);
        if (Header.l(d2)) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        b j = j();
        if (j == null) {
            e(currentTimeMillis, currentTimeMillis, d2, jSONArray);
            return;
        }
        int a2 = a(j.f(), d2);
        if (a2 == 1) {
            e(j.a, currentTimeMillis, d2, jSONArray);
            glide.d_.b.u.i.s(j.f1016c);
        } else if (a2 == 2) {
            e(currentTimeMillis, currentTimeMillis, d2, jSONArray);
        } else if (a2 == 3) {
            j.c(currentTimeMillis);
        }
        k(currentTimeMillis);
    }

    public String g() {
        try {
            return glide.d_.b.u.i.A(this.b.getAbsolutePath());
        } catch (Throwable unused) {
            return "0";
        }
    }

    @Nullable
    public JSONArray h(long j) {
        String str;
        File o = o(j);
        if (o == null) {
            o = q(j);
        }
        if (o == null) {
            return null;
        }
        try {
            str = glide.d_.b.u.i.A(o.getAbsolutePath());
            try {
                return new JSONArray(str);
            } catch (Throwable th) {
                th = th;
                glide.d_.b.d.a().c("NPTH_CATCH", new IOException("content :" + str, th));
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            str = null;
        }
    }

    public void i(String str) {
        try {
            glide.d_.b.u.i.k(this.b, str, false);
        } catch (Throwable unused) {
        }
    }

    public final b j() {
        if (this.f1015e == null) {
            n(".ctx");
        }
        return this.f1015e;
    }

    public final void k(long j) {
        try {
            ArrayList<b> n = n(BuildConfig.FLAVOR);
            if (n.size() <= 6) {
                return;
            }
            Iterator<b> it = n.iterator();
            while (it.hasNext()) {
                b next = it.next();
                if (next.g(j)) {
                    next.j();
                }
            }
        } catch (Throwable th) {
            glide.d_.b.d.a().c("NPTH_CATCH", th);
        }
    }

    public void l(String str) {
        try {
            glide.d_.b.u.i.k(this.f1013c, str, false);
        } catch (Throwable unused) {
        }
    }

    public final File m(long j) {
        Iterator<b> it = n(".ctx").iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (j >= next.a && j <= next.b) {
                return next.f1016c;
            }
        }
        return null;
    }

    public final ArrayList<b> n(String str) {
        File[] listFiles = this.a.listFiles(new a(this, str));
        ArrayList<b> arrayList = new ArrayList<>();
        if (listFiles == null) {
            return arrayList;
        }
        glide.d_.b.u.p.a("foundRuntimeContextFiles " + listFiles.length);
        a aVar = null;
        b bVar = null;
        for (File file : listFiles) {
            try {
                b bVar2 = new b(file, aVar);
                arrayList.add(bVar2);
                if (this.f1015e == null) {
                    if (".ctx".equals(str)) {
                        if (bVar != null && bVar2.b < bVar.b) {
                        }
                        bVar = bVar2;
                    }
                }
            } catch (Throwable th) {
                glide.d_.b.d.a().c("NPTH_CATCH", th);
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
        }
        if (this.f1015e == null && bVar != null) {
            this.f1015e = bVar;
        }
        return arrayList;
    }

    public final File o(long j) {
        Iterator<b> it = n(".allData").iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (j >= next.a && j <= next.b) {
                return next.f1016c;
            }
        }
        return null;
    }

    public final File p(long j) {
        Iterator<b> it = n(".ctx").iterator();
        b bVar = null;
        while (it.hasNext()) {
            b next = it.next();
            if (bVar == null || Math.abs(bVar.b - j) > Math.abs(next.b - j)) {
                bVar = next;
            }
        }
        if (bVar == null) {
            return null;
        }
        return bVar.f1016c;
    }

    public final File q(long j) {
        Iterator<b> it = n(".allData").iterator();
        b bVar = null;
        while (it.hasNext()) {
            b next = it.next();
            if (bVar == null || Math.abs(bVar.b - j) > Math.abs(next.b - j)) {
                bVar = next;
            }
        }
        if (bVar == null) {
            return null;
        }
        return bVar.f1016c;
    }
}
