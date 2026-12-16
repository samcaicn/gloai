package e.b.a.m;

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;

/* compiled from: DeprecatedFileCleaner.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class e {
    public final ArrayList<String> a = new ArrayList<>();

    public final void a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        StringBuilder b = e.a.a.a.a.b(str);
        b.append(File.separator);
        b.append(str2);
        b.append(".dat");
        File file = new File(b.toString());
        if (file.exists()) {
            file.delete();
        }
    }
}
