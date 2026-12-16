package com.apm.insight.log.a;

import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.regex.Pattern;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class b {

    /* renamed from: a, reason: collision with root package name */
    private static final int f775a = 9;

    /* renamed from: b, reason: collision with root package name */
    private static long f776b;

    /* renamed from: c, reason: collision with root package name */
    private static long f777c;
    private static ArrayList<String> d;
    private static String e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        public File f778a;

        /* renamed from: b, reason: collision with root package name */
        public long f779b;

        public a(File file, long j) {
            this.f778a = file;
            this.f779b = j;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static File[] a(String str, String str2, String str3, long j, long j2, int i) {
        f776b = j;
        f777c = j2;
        e = null;
        d = null;
        if (j > j2) {
            e = "time interval is invalid";
            return new File[0];
        }
        File file = new File(str);
        if (!file.exists() || !file.isDirectory()) {
            e = "log dir not exists";
            return new File[0];
        }
        String replace = !TextUtils.isEmpty(str2) ? str2.replace(':', '-') : str2;
        StringBuilder sb = new StringBuilder("^\\d{4}_\\d{2}_\\d{2}_(\\d+)__");
        sb.append(TextUtils.isEmpty(replace) ? "\\S+" : Pattern.quote(replace));
        sb.append("__");
        sb.append(TextUtils.isEmpty(str3) ? "\\S+" : Pattern.quote(str3));
        sb.append("\\.vlog$");
        Pattern compile = Pattern.compile(sb.toString());
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList arrayList2 = i > 0 ? new ArrayList() : null;
        File[] listFiles = file.listFiles(new c(arrayList, compile, j2, j, arrayList2));
        if (listFiles == null || listFiles.length == 0) {
            e = "log file not found";
            d = arrayList;
        }
        if (i <= 0) {
            return listFiles == null ? new File[0] : listFiles;
        }
        Collections.sort(arrayList2, new d());
        int min = Math.min(i, arrayList2.size());
        File[] fileArr = new File[min];
        for (int i2 = 0; i2 < min; i2++) {
            fileArr[i2] = ((a) ZeusTransformUtils.preCheckCast(arrayList2.get(i2), a.class, "com.byted.broadcast.lite")).f778a;
        }
        return fileArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static HashMap<String, String> a() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("start", Long.toString(f776b));
        hashMap.put("end", Long.toString(f777c));
        hashMap.put("reason", e);
        if (d != null) {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = d.iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                if (str.endsWith(".alog.hot")) {
                    str = str.substring(0, str.length() - f775a);
                }
                sb.append(str);
                sb.append(";");
            }
            hashMap.put("file", sb.toString());
        }
        e = null;
        d = null;
        return hashMap;
    }
}
