package glide.c_.b.g;

import android.text.TextUtils;
import cn.sharesdk.onekeyshare.BuildConfig;
import glide.c_.b.i.b;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a {
    public com.alipay.sdk.protocol.a a;
    public String[] b;

    public a(String str, com.alipay.sdk.protocol.a aVar) {
        this.a = aVar;
    }

    public static List<a> a(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null) {
            return arrayList;
        }
        String[] e2 = e(jSONObject.optString("name", BuildConfig.FLAVOR));
        for (int i = 0; i < e2.length; i++) {
            com.alipay.sdk.protocol.a a = com.alipay.sdk.protocol.a.a(e2[i]);
            if (a != com.alipay.sdk.protocol.a.a) {
                a aVar = new a(e2[i], a);
                aVar.b = c(e2[i]);
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    public static void b(a aVar) {
        String[] f2 = aVar.f();
        if (f2.length == 3 && TextUtils.equals("tid", f2[0])) {
            b a = b.a(glide.c_.b.h.b.a().c());
            if (TextUtils.isEmpty(f2[1]) || TextUtils.isEmpty(f2[2])) {
                return;
            }
            a.c(f2[1], f2[2]);
        }
    }

    public static String[] c(String str) {
        ArrayList arrayList = new ArrayList();
        int indexOf = str.indexOf(40);
        int lastIndexOf = str.lastIndexOf(41);
        if (indexOf == -1 || lastIndexOf == -1 || lastIndexOf <= indexOf) {
            return null;
        }
        for (String str2 : str.substring(indexOf + 1, lastIndexOf).split("' *, *'", -1)) {
            arrayList.add(str2.trim().replaceAll("'", BuildConfig.FLAVOR).replaceAll("\"", BuildConfig.FLAVOR));
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static String[] e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.split(";");
    }

    public com.alipay.sdk.protocol.a d() {
        return this.a;
    }

    public String[] f() {
        return this.b;
    }
}
