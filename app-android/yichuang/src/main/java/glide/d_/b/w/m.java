package glide.d_.b.w;

import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import org.json.JSONArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class m {
    public static l a;

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x004b: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:31:0x004b */
    public static JSONArray a(String str) {
        Closeable closeable;
        BufferedReader bufferedReader;
        Closeable closeable2 = null;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONArray jSONArray = new JSONArray();
                bufferedReader = new BufferedReader(new FileReader(str));
                try {
                    File file = new File(str);
                    if (file.length() > 512000) {
                        bufferedReader.skip(file.length() - 512000);
                    }
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            glide.d_.b.u.k.a(bufferedReader);
                            return jSONArray;
                        }
                        jSONArray.put(readLine);
                    }
                } catch (IOException e2) {
                    e = e2;
                    e.printStackTrace();
                    glide.d_.b.u.k.a(bufferedReader);
                    return null;
                }
            } catch (IOException e3) {
                e = e3;
                bufferedReader = null;
            } catch (Throwable th) {
                th = th;
                glide.d_.b.u.k.a(closeable2);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            closeable2 = closeable;
        }
    }

    public static void b(l lVar) {
        a = lVar;
    }

    public static JSONArray c(String str) {
        if (a != null && glide.d_.b.n.w().equals(str)) {
            try {
                return a(a.a());
            } catch (Throwable th) {
                glide.d_.b.d.a().c("NPTH_CATCH", th);
            }
        }
        try {
            return a(glide.d_.b.u.f.a(str, glide.d_.b.n.z().getLogcatDumpCount(), glide.d_.b.n.z().getLogcatLevel()).getAbsolutePath());
        } catch (Throwable th2) {
            glide.d_.b.d.a().c("NPTH_CATCH", th2);
            return null;
        }
    }
}
