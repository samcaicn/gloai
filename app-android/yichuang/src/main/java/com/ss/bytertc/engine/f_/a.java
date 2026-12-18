package com.ss.bytertc.engine.f_;

/* compiled from: RTCNativeLibraryListenerImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a implements e {
    @Override // com.ss.bytertc.engine.f_.e
    public void a(String str) {
        com.ss.bytertc.engine.utils.c.b("RtcNativeLibraryLoaderListener", "onLoadSuccess : " + str);
    }

    @Override // com.ss.bytertc.engine.f_.e
    public void b(String str) {
        com.ss.bytertc.engine.utils.c.b("RtcNativeLibraryLoaderListener", "onLoadError : " + str);
    }

    @Override // com.ss.bytertc.engine.f_.e
    public void c(String str) {
        com.ss.bytertc.engine.utils.c.b("RtcNativeLibraryLoaderListener", "onLoadAlready : " + str);
    }
}
