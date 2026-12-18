package glide.k_.a.q;

import android.text.TextUtils;
import cn.sharesdk.onekeyshare.BuildConfig;
import glide.k_.a.m;

/* compiled from: Md5FileNameGenerator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class f implements c {
    @Override // glide.k_.a.q.c
    public String a(String str) {
        String b = b(str);
        String d2 = m.d(str);
        if (TextUtils.isEmpty(b)) {
            return d2;
        }
        return d2 + "." + b;
    }

    public final String b(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || lastIndexOf <= str.lastIndexOf(47) || (lastIndexOf + 2) + 4 <= str.length()) ? BuildConfig.FLAVOR : str.substring(lastIndexOf + 1, str.length());
    }
}
