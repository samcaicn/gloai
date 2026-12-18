package glide.d_.b.w;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import cn.sharesdk.onekeyshare.BuildConfig;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class t {
    public static File a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            t.c();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class b {
        public String a;

        public b(String str) {
            String[] split = str.split("\\s+");
            if (split.length != 3) {
                glide.d_.b.d.a().c("NPTH_CATCH", new RuntimeException("err ProcessTrack line:" + str));
                return;
            }
            String str2 = split[0];
            this.a = split[1];
            try {
                Long.parseLong(split[2]);
            } catch (Throwable th) {
                glide.d_.b.d.a().c("NPTH_CATCH", new RuntimeException("err ProcessTrack line:" + str, th));
            }
        }
    }

    public static File a(long j) {
        return new File(glide.d_.b.u.n.H(glide.d_.b.n.x()), "apminsight/ProcessTrack/" + ((j - (j % 86400000)) / 86400000));
    }

    @NonNull
    public static HashMap<String, b> b(long j, String str) {
        File file = new File(glide.d_.b.u.n.H(glide.d_.b.n.x()), "apminsight/ProcessTrack/" + ((j - (j % 86400000)) / 86400000));
        String[] list = file.list();
        HashMap<String, b> hashMap = new HashMap<>();
        if (list != null) {
            for (String str2 : list) {
                File file2 = new File(file, str2);
                long length = file2.length();
                try {
                    JSONArray i = glide.d_.b.u.i.i(file2, length > 1048576 ? length - 524288 : 0L);
                    int length2 = i.length() - 1;
                    while (true) {
                        if (length2 >= 0) {
                            String optString = i.optString(length2);
                            if (!TextUtils.isEmpty(optString) && optString.startsWith(str)) {
                                hashMap.put(str2.replace('_', ':').replace(".txt", BuildConfig.FLAVOR), new b(optString));
                                break;
                            }
                            length2--;
                        }
                    }
                } catch (IOException unused) {
                }
            }
        }
        return hashMap;
    }

    public static void c() {
        File file;
        String[] list;
        if (glide.d_.b.u.a.i(glide.d_.b.n.x()) && (list = (file = new File(glide.d_.b.u.n.H(glide.d_.b.n.x()), "apminsight/ProcessTrack/")).list()) != null && list.length > 25) {
            Arrays.sort(list);
            for (int i = 0; i < list.length - 25; i++) {
                glide.d_.b.u.i.s(new File(file, list[i]));
            }
        }
    }

    public static void d(String str, String str2) {
        try {
            File e2 = e();
            if (e2 != null) {
                glide.d_.b.u.i.k(e2, str + ' ' + str2 + ' ' + System.currentTimeMillis() + '\n', true);
            }
        } catch (Throwable unused) {
        }
    }

    @Nullable
    public static File e() {
        if (a == null) {
            String j = glide.d_.b.u.a.j(glide.d_.b.n.x());
            if (j == null) {
                return null;
            }
            long currentTimeMillis = System.currentTimeMillis();
            a = new File(glide.d_.b.u.n.H(glide.d_.b.n.x()), "apminsight/ProcessTrack/" + ((currentTimeMillis - (currentTimeMillis % 86400000)) / 86400000) + '/' + j.replace(':', '_') + ".txt");
            r.b().f(new a(), 15000L);
        }
        return a;
    }
}
