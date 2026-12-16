package f.d.b.v;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import f.d.b.u.i;
import f.d.b.u.k;
import f.d.b.u.n;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a extends C0039c {
        public a(File file) {
            super(file);
            this.b = "Total FD Count:";
            this.f975c = ":";
            this.f976d = -2;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class b extends C0039c {
        public b(File file) {
            super(file);
            this.b = "VmSize:";
            this.f975c = "\\s+";
            this.f976d = -1;
        }
    }

    /* renamed from: f.d.b.v.c$c, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class C0039c {
        public File a;
        public String b;

        /* renamed from: c, reason: collision with root package name */
        public String f975c;

        /* renamed from: d, reason: collision with root package name */
        public int f976d;

        public C0039c(File file) {
            this.a = file;
        }

        public int a() {
            Throwable th;
            int i;
            if (!this.a.exists() || !this.a.isFile()) {
                return -1;
            }
            BufferedReader bufferedReader = null;
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(this.a));
                int i2 = -1;
                do {
                    try {
                        String readLine = bufferedReader2.readLine();
                        if (readLine == null) {
                            break;
                        }
                        i2 = b(readLine);
                    } catch (Throwable th2) {
                        th = th2;
                        i = i2;
                        bufferedReader = bufferedReader2;
                        try {
                            f.d.b.d.a().c("NPTH_CATCH", th);
                            return i;
                        } finally {
                            if (bufferedReader != null) {
                                k.a(bufferedReader);
                            }
                        }
                    }
                } while (i2 == -1);
                k.a(bufferedReader2);
                return i2;
            } catch (Throwable th3) {
                th = th3;
                i = -1;
            }
        }

        public int b(String str) {
            int i = this.f976d;
            if (!str.startsWith(this.b)) {
                return i;
            }
            try {
                i = Integer.parseInt(str.split(this.f975c)[1].trim());
            } catch (NumberFormatException e2) {
                f.d.b.d.a().c("NPTH_CATCH", e2);
            }
            if (i < 0) {
                return -2;
            }
            return i;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class d extends C0039c {
        public d(File file) {
            super(file);
        }

        @NonNull
        public HashMap<String, List<String>> c() {
            JSONArray v;
            HashMap<String, List<String>> hashMap = new HashMap<>();
            try {
                v = i.v(this.a.getAbsolutePath());
            } catch (IOException unused) {
            } catch (Throwable th) {
                f.d.b.d.a().c("NPTH_CATCH", th);
            }
            if (v == null) {
                return hashMap;
            }
            for (int i = 0; i < v.length(); i++) {
                String optString = v.optString(i);
                if (!TextUtils.isEmpty(optString) && optString.startsWith("[tid:0") && optString.endsWith("sigstack:0x0]")) {
                    int indexOf = optString.indexOf("[routine:0x");
                    int i2 = indexOf + 11;
                    String substring = indexOf > 0 ? optString.substring(i2, optString.indexOf(93, i2)) : "unknown addr";
                    List<String> list = hashMap.get(substring);
                    if (list == null) {
                        list = new ArrayList<>();
                        hashMap.put(substring, list);
                    }
                    list.add(optString);
                }
            }
            return hashMap;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class e extends C0039c {
        public e(File file) {
            super(file);
        }

        @NonNull
        public JSONArray c(HashMap<String, List<String>> hashMap) {
            JSONArray v;
            int indexOf;
            List<String> list;
            JSONArray jSONArray = new JSONArray();
            if (hashMap.isEmpty()) {
                return jSONArray;
            }
            try {
                v = i.v(this.a.getAbsolutePath());
            } catch (IOException unused) {
            } catch (Throwable th) {
                f.d.b.d.a().c("NPTH_CATCH", th);
            }
            if (v == null) {
                return jSONArray;
            }
            for (int i = 0; i < v.length(); i++) {
                String optString = v.optString(i);
                if (!TextUtils.isEmpty(optString) && (indexOf = optString.indexOf(":")) > 2) {
                    String substring = optString.substring(2, indexOf);
                    if (hashMap.containsKey(substring) && (list = hashMap.get(substring)) != null) {
                        Iterator<String> it = list.iterator();
                        while (it.hasNext()) {
                            jSONArray.put(it.next() + " " + optString);
                        }
                        hashMap.remove(substring);
                    }
                }
            }
            Iterator<List<String>> it2 = hashMap.values().iterator();
            while (it2.hasNext()) {
                Iterator<String> it3 = it2.next().iterator();
                while (it3.hasNext()) {
                    jSONArray.put(it3.next() + "  0x000000:unknown");
                }
            }
            return jSONArray;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class f extends C0039c {
        public f(File file) {
            super(file);
            this.b = "Total Threads Count:";
            this.f975c = ":";
            this.f976d = -2;
        }
    }

    public static int a(String str) {
        return new a(n.j(str)).a();
    }

    @NonNull
    public static JSONArray b(File file, File file2) {
        return new e(file2).c(new d(file).c());
    }

    public static int c(String str) {
        return new f(n.n(str)).a();
    }

    public static int d(String str) {
        return new b(n.r(str)).a();
    }
}
