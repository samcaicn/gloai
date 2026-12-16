package com.ss.optimizer.live.sdk.dns;

import android.text.TextUtils;
import java.util.concurrent.Callable;
import java.util.regex.Pattern;

/* compiled from: ResolveTask.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
abstract class l implements Callable<k> {
    private static Pattern b;
    protected final String a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(String str) {
        this.a = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(String str) {
        if (b == null) {
            b = Pattern.compile("^(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)$");
        }
        return !TextUtils.isEmpty(str) && str.length() >= 7 && str.length() <= 15 && b.matcher(str).matches();
    }
}
