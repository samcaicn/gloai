package com.bytedance.bdinstall.b;

/* compiled from: CallbackWrapper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class c<Event, Listener> {
    private final Listener a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Listener listener) {
        this.a = listener;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Listener a() {
        return this.a;
    }
}
