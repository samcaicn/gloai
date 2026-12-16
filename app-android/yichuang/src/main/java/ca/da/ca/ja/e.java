package ca.da.ca.ja;

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;

/* compiled from: DeprecatedFileCleaner.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList<String> f377a = new ArrayList<>();

    public final void a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        StringBuilder a2 = ca.ca.ca.ca.a.a(str);
        a2.append(File.separator);
        a2.append(str2);
        a2.append(".dat");
        File file = new File(a2.toString());
        if (file.exists()) {
            file.delete();
        }
    }
}
