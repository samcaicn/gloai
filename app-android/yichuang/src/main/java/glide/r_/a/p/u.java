package glide.r_.a.p;

import android.text.TextUtils;
import com.luxin.yichuang.bean.LrcBean;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: LrcUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class u {
    public static List<LrcBean> a(String str) {
        glide.w_.a.m.a.b("aaat", "standardLrcLine:" + str);
        try {
            if (!((str.indexOf("[") == 0) && str.contains("]") && e(str.substring(1, 2)))) {
                return null;
            }
            int lastIndexOf = str.lastIndexOf("]") + 1;
            String substring = str.substring(lastIndexOf);
            if (TextUtils.isEmpty(substring)) {
                return null;
            }
            String[] split = str.substring(0, lastIndexOf).replace("[", "-").replace("]", "-").split("-");
            ArrayList arrayList = new ArrayList();
            for (String str2 : split) {
                if (str2.trim().length() != 0) {
                    arrayList.add(new LrcBean(substring, str2, h(str2)));
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006b A[Catch: IOException -> 0x0067, TryCatch #0 {IOException -> 0x0067, blocks: (B:45:0x0063, B:36:0x006b, B:38:0x0070), top: B:44:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070 A[Catch: IOException -> 0x0067, TRY_LEAVE, TryCatch #0 {IOException -> 0x0067, blocks: (B:45:0x0063, B:36:0x006b, B:38:0x0070), top: B:44:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0084 A[Catch: IOException -> 0x0080, TryCatch #7 {IOException -> 0x0080, blocks: (B:63:0x007c, B:54:0x0084, B:56:0x0089), top: B:62:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0089 A[Catch: IOException -> 0x0080, TRY_LEAVE, TryCatch #7 {IOException -> 0x0080, blocks: (B:63:0x007c, B:54:0x0084, B:56:0x0089), top: B:62:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.io.Reader, java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.io.InputStreamReader] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String b(java.lang.String r7) {
        /*
            java.lang.String r0 = ""
            r1 = 0
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L59
            r2.<init>(r7)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L59
            java.io.InputStreamReader r7 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L52
            r7.<init>(r2)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L52
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L49
            r3.<init>(r7)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L49
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L78
            r1.<init>()     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L78
        L17:
            java.lang.String r4 = r3.readLine()     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L78
            if (r4 == 0) goto L31
            java.lang.String r5 = r4.trim()     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L78
            boolean r5 = r5.equals(r0)     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L78
            if (r5 == 0) goto L28
            goto L17
        L28:
            r1.append(r4)     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L78
            java.lang.String r4 = "\r\n"
            r1.append(r4)     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L78
            goto L17
        L31:
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L78
            r2.close()     // Catch: java.io.IOException -> L3f
            r7.close()     // Catch: java.io.IOException -> L3f
            r3.close()     // Catch: java.io.IOException -> L3f
            goto L43
        L3f:
            r7 = move-exception
            r7.printStackTrace()
        L43:
            return r0
        L44:
            r1 = move-exception
            goto L5e
        L46:
            r0 = move-exception
            r3 = r1
            goto L79
        L49:
            r3 = move-exception
            r6 = r3
            r3 = r1
            r1 = r6
            goto L5e
        L4e:
            r0 = move-exception
            r7 = r1
            r3 = r7
            goto L79
        L52:
            r7 = move-exception
            r3 = r1
            goto L5c
        L55:
            r0 = move-exception
            r7 = r1
            r3 = r7
            goto L7a
        L59:
            r7 = move-exception
            r2 = r1
            r3 = r2
        L5c:
            r1 = r7
            r7 = r3
        L5e:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L78
            if (r2 == 0) goto L69
            r2.close()     // Catch: java.io.IOException -> L67
            goto L69
        L67:
            r7 = move-exception
            goto L74
        L69:
            if (r7 == 0) goto L6e
            r7.close()     // Catch: java.io.IOException -> L67
        L6e:
            if (r3 == 0) goto L77
            r3.close()     // Catch: java.io.IOException -> L67
            goto L77
        L74:
            r7.printStackTrace()
        L77:
            return r0
        L78:
            r0 = move-exception
        L79:
            r1 = r2
        L7a:
            if (r1 == 0) goto L82
            r1.close()     // Catch: java.io.IOException -> L80
            goto L82
        L80:
            r7 = move-exception
            goto L8d
        L82:
            if (r7 == 0) goto L87
            r7.close()     // Catch: java.io.IOException -> L80
        L87:
            if (r3 == 0) goto L90
            r3.close()     // Catch: java.io.IOException -> L80
            goto L90
        L8d:
            r7.printStackTrace()
        L90:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.r_.a.p.u.b(java.lang.String):java.lang.String");
    }

    public static List<LrcBean> c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        StringReader stringReader = new StringReader(str);
        BufferedReader bufferedReader = new BufferedReader(stringReader);
        ArrayList arrayList = new ArrayList();
        boolean z = true;
        while (z) {
            try {
                try {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            z = false;
                        } else {
                            List<LrcBean> a = a(readLine);
                            if (a != null && a.size() > 0) {
                                arrayList.addAll(a);
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        bufferedReader.close();
                        stringReader.close();
                    }
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                        stringReader.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    throw th;
                }
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        }
        if (arrayList.size() > 0) {
            Collections.sort(arrayList);
        }
        bufferedReader.close();
        stringReader.close();
        return arrayList;
    }

    public static String d(List<LrcBean> list, int i) {
        if (list == null) {
            return "";
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (i2 >= i) {
                LrcBean lrcBean = list.get(i2);
                if (!TextUtils.isEmpty(lrcBean.getContent())) {
                    return lrcBean.getContent();
                }
            }
        }
        return "";
    }

    public static boolean e(String str) {
        return !TextUtils.isEmpty(str) && f(str);
    }

    public static boolean f(String str) {
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }

    public static LrcBean g(List<LrcBean> list, long j) {
        if (list != null && list.size() != 0) {
            int i = 0;
            while (i < list.size()) {
                LrcBean lrcBean = list.get(i);
                LrcBean lrcBean2 = i < list.size() + (-1) ? list.get(i + 1) : null;
                long j2 = lrcBean.time;
                if ((j >= j2 && lrcBean2 != null && j < lrcBean2.time) || (j > j2 && lrcBean2 == null)) {
                    lrcBean.setTimeCurSub(j - j2);
                    lrcBean.setNextContent(d(list, i + 1));
                    return lrcBean;
                }
                i++;
            }
        }
        return null;
    }

    public static long h(String str) {
        int parseInt;
        int parseInt2;
        String[] split = str.replace('.', ':').split(":");
        if (split.length == 3) {
            parseInt = (Integer.parseInt(split[0]) * 60 * 1000) + (Integer.parseInt(split[1]) * 1000);
            parseInt2 = Integer.parseInt(split[2]);
        } else {
            if (split.length != 2) {
                return 0L;
            }
            parseInt = Integer.parseInt(split[0]) * 60 * 1000;
            parseInt2 = Integer.parseInt(split[1]) * 1000;
        }
        return parseInt + parseInt2;
    }
}
