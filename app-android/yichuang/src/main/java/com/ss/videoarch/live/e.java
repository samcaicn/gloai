package com.ss.videoarch.live;

import android.text.TextUtils;
import android.util.Log;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LiveIOLibraryLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class e {
    private static final String a = "e";
    private static a b;

    /* compiled from: LiveIOLibraryLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        int a(String str) throws Exception;
    }

    public static void a(a aVar) {
        b = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public static int a(String str) throws Exception {
        int i;
        a aVar = b;
        if (TextUtils.isEmpty(str)) {
            throw new Exception("Invalid library name.");
        }
        try {
            if (aVar != null) {
                Log.d(a, "Loading [" + str + "] with external loader " + aVar);
                i = aVar.a(str);
            } else {
                System.loadLibrary(str);
                i = 0;
            }
            return i;
        } catch (Throwable th) {
            Log.e(a, "load lib failed = " + th.getMessage());
            return -1;
        }
    }
}
