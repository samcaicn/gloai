package com.ss.videoarch.strategy.utils;

import android.text.TextUtils;
import android.util.Log;

/* compiled from: LibraryLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    private static InterfaceC0066a a;

    /* compiled from: LibraryLoader.java */
    /* renamed from: com.ss.videoarch.strategy.utils.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface InterfaceC0066a {
        void a(String str) throws Exception;
    }

    public static void a(String str) throws Exception {
        InterfaceC0066a interfaceC0066a = a;
        if (TextUtils.isEmpty(str)) {
            throw new Exception("Invalid library name.");
        }
        if (interfaceC0066a != null) {
            Log.w("LibraryLoader", "Loading [" + str + "] with external loader " + interfaceC0066a, null);
            interfaceC0066a.a(str);
            return;
        }
        System.loadLibrary(str);
    }
}
