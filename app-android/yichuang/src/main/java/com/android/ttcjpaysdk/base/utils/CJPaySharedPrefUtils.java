package com.android.ttcjpaysdk.base.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Base64;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPaySharedPrefUtils {
    public static void singlePutStr(String str, String str2) {
        Context context = CJPayHostInfo.applicationContext;
        if (context == null) {
            return;
        }
        PreferenceManager.getDefaultSharedPreferences(context).edit().putString(str, str2).apply();
    }

    public static String getStr(String str) {
        if (CJPayHostInfo.applicationContext == null) {
            return null;
        }
        return getStr(str, null);
    }

    public static String getStr(String str, String str2) {
        Context context = CJPayHostInfo.applicationContext;
        return context == null ? str2 : PreferenceManager.getDefaultSharedPreferences(context).getString(str, str2);
    }

    public static void singlePutInt(String str, int i) {
        Context context = CJPayHostInfo.applicationContext;
        if (context != null) {
            PreferenceManager.getDefaultSharedPreferences(context).edit().putInt(str, i).apply();
        }
    }

    public static int getInt(String str, int i) {
        Context context = CJPayHostInfo.applicationContext;
        return context == null ? i : PreferenceManager.getDefaultSharedPreferences(context).getInt(str, i);
    }

    public static void singlePutMap(String str, Map<String, String> map) {
        ByteArrayOutputStream byteArrayOutputStream;
        ObjectOutputStream objectOutputStream;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Context context = CJPayHostInfo.applicationContext;
        if (context == null || map2 == null || map2.size() <= 0) {
            return;
        }
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        ObjectOutputStream objectOutputStream2 = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                return;
            }
        } catch (Exception e3) {
            e = e3;
            byteArrayOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream = null;
        }
        try {
            objectOutputStream.writeObject(map2);
            edit.putString(str, new String(Base64.encode(byteArrayOutputStream.toByteArray(), 2)));
            edit.apply();
            objectOutputStream.close();
            byteArrayOutputStream.close();
        } catch (Exception e4) {
            e = e4;
            objectOutputStream2 = objectOutputStream;
            e.printStackTrace();
            if (objectOutputStream2 != null) {
                objectOutputStream2.close();
            }
            if (byteArrayOutputStream != null) {
                byteArrayOutputStream.close();
            }
        } catch (Throwable th3) {
            th = th3;
            objectOutputStream2 = objectOutputStream;
            if (objectOutputStream2 != null) {
                try {
                    objectOutputStream2.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                    throw th;
                }
            }
            if (byteArrayOutputStream != null) {
                byteArrayOutputStream.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0079 A[Catch: IOException -> 0x0075, TRY_LEAVE, TryCatch #1 {IOException -> 0x0075, blocks: (B:53:0x0071, B:46:0x0079), top: B:52:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map<java.lang.String, java.lang.String> getMap(java.lang.String r5) {
        /*
            java.lang.String r0 = "NO"
            android.content.Context r1 = com.android.ttcjpaysdk.base.CJPayHostInfo.applicationContext
            r2 = 0
            if (r1 != 0) goto L8
            return r2
        L8:
            android.content.SharedPreferences r1 = android.preference.PreferenceManager.getDefaultSharedPreferences(r1)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L55
            java.lang.String r5 = r1.getString(r5, r0)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L55
            boolean r0 = r0.equals(r5)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L55
            if (r0 != 0) goto L3d
            r0 = 2
            byte[] r5 = android.util.Base64.decode(r5, r0)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L55
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L55
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L55
            java.io.ObjectInputStream r5 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            java.lang.Object r1 = r5.readObject()     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L6d
            java.lang.Class<java.util.Map> r3 = java.util.Map.class
            java.lang.String r4 = "com.byted.broadcast.lite"
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r3, r4)     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L6d
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L6d
            r2 = r0
            goto L3f
        L35:
            r1 = move-exception
            goto L58
        L37:
            r1 = move-exception
            r5 = r2
            goto L6e
        L3a:
            r1 = move-exception
            r5 = r2
            goto L58
        L3d:
            r5 = r2
            r1 = r5
        L3f:
            if (r2 == 0) goto L47
            r2.close()     // Catch: java.io.IOException -> L45
            goto L47
        L45:
            r5 = move-exception
            goto L4d
        L47:
            if (r5 == 0) goto L50
            r5.close()     // Catch: java.io.IOException -> L45
            goto L50
        L4d:
            r5.printStackTrace()
        L50:
            r2 = r1
            goto L6c
        L52:
            r1 = move-exception
            r5 = r2
            goto L6f
        L55:
            r1 = move-exception
            r5 = r2
            r0 = r5
        L58:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L63
            r0.close()     // Catch: java.io.IOException -> L61
            goto L63
        L61:
            r5 = move-exception
            goto L69
        L63:
            if (r5 == 0) goto L6c
            r5.close()     // Catch: java.io.IOException -> L61
            goto L6c
        L69:
            r5.printStackTrace()
        L6c:
            return r2
        L6d:
            r1 = move-exception
        L6e:
            r2 = r0
        L6f:
            if (r2 == 0) goto L77
            r2.close()     // Catch: java.io.IOException -> L75
            goto L77
        L75:
            r5 = move-exception
            goto L7d
        L77:
            if (r5 == 0) goto L80
            r5.close()     // Catch: java.io.IOException -> L75
            goto L80
        L7d:
            r5.printStackTrace()
        L80:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.utils.CJPaySharedPrefUtils.getMap(java.lang.String):java.util.Map");
    }

    public static void clearMap(String str) {
        Context context = CJPayHostInfo.applicationContext;
        if (context == null) {
            return;
        }
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        edit.remove(str);
        edit.apply();
    }
}
