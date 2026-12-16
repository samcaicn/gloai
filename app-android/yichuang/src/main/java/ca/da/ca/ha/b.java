package ca.da.ca.ha;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: NewUserModeUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public static Account f351a;

    public static boolean a(Context context, String str) {
        try {
            return ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getPackageManager().getPackageInfo(str, 128) != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] a(java.lang.String r4) {
        /*
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r1 = 8192(0x2000, float:1.14794E-41)
            r0.<init>(r1)
            r1 = 0
            boolean r2 = com.apm.applog.a.c()     // Catch: java.lang.Throwable -> L2e
            java.lang.String r3 = "UTF-8"
            if (r2 == 0) goto L21
            java.util.zip.GZIPOutputStream r2 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L2e
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L2e
            byte[] r4 = r4.getBytes(r3)     // Catch: java.lang.Throwable -> L1e
            r2.write(r4)     // Catch: java.lang.Throwable -> L1e
            r1 = r2
            goto L28
        L1e:
            r4 = move-exception
            r1 = r2
            goto L2f
        L21:
            byte[] r4 = r4.getBytes(r3)     // Catch: java.lang.Throwable -> L2e
            r0.write(r4)     // Catch: java.lang.Throwable -> L2e
        L28:
            if (r1 == 0) goto L3c
            r1.close()     // Catch: java.io.IOException -> L38
            goto L3c
        L2e:
            r4 = move-exception
        L2f:
            ca.da.ca.ja.r.a(r4)     // Catch: java.lang.Throwable -> L4c
            if (r1 == 0) goto L3c
            r1.close()     // Catch: java.io.IOException -> L38
            goto L3c
        L38:
            r4 = move-exception
            ca.da.ca.ja.r.a(r4)
        L3c:
            byte[] r4 = r0.toByteArray()
            boolean r0 = com.apm.applog.a.c()
            if (r0 == 0) goto L4b
            int r0 = r4.length
            byte[] r4 = com.bytedance.applog.encryptor.EncryptorUtil.encrypt(r4, r0)
        L4b:
            return r4
        L4c:
            r4 = move-exception
            if (r1 == 0) goto L57
            r1.close()     // Catch: java.io.IOException -> L53
            goto L57
        L53:
            r0 = move-exception
            ca.da.ca.ja.r.a(r0)
        L57:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ca.da.ca.ha.b.a(java.lang.String):byte[]");
    }

    public static Account a(Context context) {
        String str;
        String str2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Account account = f351a;
        if (account != null) {
            return account;
        }
        AccountManager accountManager = AccountManager.get(context2);
        try {
            str = context2.getPackageName();
            try {
                str2 = context2.getString(context2.getApplicationInfo().labelRes);
            } catch (Throwable th) {
                th = th;
                com.bytedance.apm.common.utility.a.a("NewUserModeUtil", "getAccount:" + th);
                str2 = null;
                if (TextUtils.isEmpty(str2)) {
                }
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            str = null;
        }
        if (!TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return null;
        }
        Account[] accountsByType = accountManager.getAccountsByType(str);
        int length = accountsByType.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Account account2 = accountsByType[i];
            if (account2 != null && str2.equals(account2.name)) {
                f351a = account2;
                break;
            }
            i++;
        }
        return f351a;
    }

    public static boolean a(JSONObject jSONObject, Class<?>[] clsArr, Class<?>[] clsArr2) throws JSONException {
        if (jSONObject == null) {
            return false;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            Object obj = jSONObject.get((String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite"));
            if (obj == null) {
                return false;
            }
            if (ZeusTransformUtils.instanceOf(obj, JSONArray.class)) {
                JSONArray jSONArray = (JSONArray) ZeusTransformUtils.preCheckCast(obj, JSONArray.class, "com.byted.broadcast.lite");
                for (int i = 0; i < jSONArray.length(); i++) {
                    Object obj2 = jSONArray.get(i);
                    if (clsArr2 != null && !a(clsArr2, obj2.getClass())) {
                        return false;
                    }
                }
            } else if (clsArr != null && !a(clsArr, obj.getClass())) {
                return false;
            }
        }
        return true;
    }

    public static <T> boolean a(T[] tArr, T t) {
        for (T t2 : tArr) {
            if (t2 == t) {
                return true;
            }
        }
        return false;
    }
}
