package com.ss.avframework.utils;

import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LibraryLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d {
    private static a a;

    /* compiled from: LibraryLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        boolean a(String str) throws Exception;
    }

    public static void a(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        a = aVar2;
        b.a(5, "setupLibraryLoader", "loader " + aVar2, null);
    }

    public static boolean a(String str) throws Exception {
        a aVar = a;
        if (TextUtils.isEmpty(str)) {
            throw new Exception("Invalid library name.");
        }
        if (aVar != null) {
            b.a(5, "LibraryLoader", "Loading [" + str + "] with external loader " + aVar, null);
            return aVar.a(str);
        }
        System.loadLibrary(str);
        return true;
    }
}
