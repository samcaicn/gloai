package com.ss.bytertc.engine.f_;

import android.util.Log;

/* compiled from: RTCNativeLibraryLoaderImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c implements b {
    @Override // com.ss.bytertc.engine.f_.b
    public boolean a(String str) {
        Log.i("RtcNativeLibraryLoaderImpl", "Loading library: " + str);
        try {
            System.loadLibrary(str);
            return true;
        } catch (UnsatisfiedLinkError e2) {
            Log.e("RtcNativeLibraryLoaderImpl", "Failed to load native library: " + str, e2);
            return false;
        }
    }
}
