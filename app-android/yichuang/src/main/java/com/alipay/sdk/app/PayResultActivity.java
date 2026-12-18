package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import glide.c_.b.a.f;
import glide.c_.b.a.j;
import glide.c_.b.j.d;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public final class PayResultActivity extends Activity {
    public static final HashMap<String, Object> a = new HashMap<>();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public static final class a {
        public static volatile String a;
        public static volatile String b;
    }

    public static void a(Activity activity, int i) {
        new Handler().postDelayed(new f(activity), i);
    }

    public static void b(Activity activity, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        Intent intent = new Intent();
        try {
            intent.setPackage("hk.alipay.wallet");
            intent.setData(Uri.parse("alipayhk://platformapi/startApp?appId=20000125&schemePaySession=" + URLEncoder.encode(str, "UTF-8") + "&orderSuffix=" + URLEncoder.encode(str2, "UTF-8") + "&packageName=" + URLEncoder.encode(str3, "UTF-8") + "&externalPkgName=" + URLEncoder.encode(str3, "UTF-8")));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            d.c("msp", "PayTask:payReuslt: UnsupportedEncodingException:" + e);
        }
        if (activity != null) {
            try {
                activity.startActivity(intent);
            } catch (Throwable unused) {
                activity.finish();
            }
        }
    }

    public static void c(String str) {
        a.b = j.f();
        e(a, str);
    }

    public static void d(String str, String str2) {
        a.b = str;
        e(a, str2);
    }

    public static boolean e(HashMap<String, Object> hashMap, String str) {
        Object obj;
        if (hashMap == null || str == null || (obj = hashMap.get(str)) == null) {
            return false;
        }
        synchronized (obj) {
            obj.notifyAll();
        }
        return true;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            Intent intent = getIntent();
            if (!TextUtils.isEmpty(intent.getStringExtra("orderSuffix"))) {
                a.a = intent.getStringExtra("phonecashier.pay.hash");
                b(this, a.a, intent.getStringExtra("orderSuffix"), intent.getStringExtra("externalPkgName"));
                a(this, 300);
                return;
            }
            String stringExtra = intent.getStringExtra("phonecashier.pay.result");
            int intExtra = intent.getIntExtra("phonecashier.pay.resultOrderHash", 0);
            if (intExtra != 0 && TextUtils.equals(a.a, String.valueOf(intExtra))) {
                if (!TextUtils.isEmpty(stringExtra)) {
                    d(stringExtra, a.a);
                } else {
                    c(a.a);
                }
                a.a = "";
                a(this, 300);
                return;
            }
            glide.c_.b.a.k.a.c("biz", "SchemePayWrongHashEx", "Expected " + a.a + ", got " + intExtra);
            c(a.a);
            a(this, 300);
        } catch (Throwable unused) {
            finish();
        }
    }
}
