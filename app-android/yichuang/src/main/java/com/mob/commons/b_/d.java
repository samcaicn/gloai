package com.mob.commons.b_;

import android.content.Context;
import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.commons.ab;
import com.mob.commons.s;
import com.mob.tools.utils.ResHelper;
import java.io.File;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class d {
    private static final String a = s.a("005HdldffiYd3fi");

    public static synchronized HashMap<String, Object> a(Context context) {
        synchronized (d.class) {
            HashMap<String, Object> hashMap = new HashMap<>();
            HashMap<String, Object> a2 = a();
            boolean z = a2 != null && a2.size() > 0;
            if (z) {
                HashMap hashMap2 = new HashMap();
                if (a2.containsKey(s.a("004$dgdcdidc"))) {
                    a2.put(s.a("005d*dgdcdidc"), a2.remove(s.a("004Gdgdcdidc")));
                }
                hashMap2.putAll(a2);
                hashMap.put(s.a("009AefdidcfiedKdchf"), hashMap2);
            }
            String ah = com.mob.tools.b_.c.a(context).d().ah();
            if (!z && TextUtils.isEmpty(ah)) {
                return null;
            }
            hashMap.put(s.a("004Jdk6d@didc"), ah);
            a(ah);
            return hashMap;
        }
    }

    public static String b(Context context) {
        return e.b(context);
    }

    private static HashMap<String, Object> a() {
        HashMap<String, Object> hashMap;
        File file = new File(MobSDK.getContext().getFilesDir().getAbsolutePath() + s.a("005lUhcdkff)l"), a);
        if (file.exists()) {
            hashMap = (HashMap) ResHelper.readObjectFromFile(file.getAbsolutePath());
            ab.a().b("all_ds", hashMap);
            file.delete();
        } else {
            hashMap = null;
        }
        return (hashMap == null || hashMap.isEmpty()) ? (HashMap) ab.a().c("all_ds", null) : hashMap;
    }

    private static void a(String str) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            hashMap.put(s.a("004MdkJd*didc"), str);
        }
        ab.a().b("all_ds", hashMap);
    }
}
