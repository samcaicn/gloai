package com.ss.videoarch.live.ttquic;

import android.text.TextUtils;
import android.util.Log;

/* compiled from: LibraryLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class a {
    private static final String a = "a";
    private static InterfaceC0060a b;

    /* compiled from: LibraryLoader.java */
    /* renamed from: com.ss.videoarch.live.ttquic.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface InterfaceC0060a {
        void a(String str) throws Exception;
    }

    a() {
    }

    public static void a(String str) throws Exception {
        InterfaceC0060a interfaceC0060a = b;
        if (TextUtils.isEmpty(str)) {
            throw new Exception("Invalid library name.");
        }
        if (interfaceC0060a != null) {
            Log.d(a, "Loading [" + str + "] with external loader " + interfaceC0060a);
            interfaceC0060a.a(str);
            return;
        }
        System.loadLibrary(str);
    }
}
