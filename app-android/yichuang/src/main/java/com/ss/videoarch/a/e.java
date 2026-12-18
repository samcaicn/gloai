package com.ss.videoarch.a;

import android.text.TextUtils;

/* compiled from: LibraryLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class e {
    private static final String a = "e";
    private static a b;

    /* compiled from: LibraryLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        void a(String str) throws Exception;

        boolean a(String str, String str2) throws Exception;
    }

    public static void a(String str) throws Exception {
        a aVar = b;
        if (TextUtils.isEmpty(str)) {
            throw new Exception("Invalid library name.");
        }
        if (aVar != null) {
            com.ss.videoarch.a.a_.d.a(a, "Loading [" + str + "] with external loader " + aVar);
            aVar.a(str);
            return;
        }
        System.loadLibrary(str);
    }

    public static boolean a(String str, String str2) throws Exception {
        a aVar = b;
        if (TextUtils.isEmpty(str)) {
            throw new Exception("Invalid library name.");
        }
        if (aVar != null) {
            com.ss.videoarch.a.a_.d.a(a, "Loading [" + str + "] with external loader " + aVar);
            return aVar.a(str, str2);
        }
        System.loadLibrary(str);
        return true;
    }
}
