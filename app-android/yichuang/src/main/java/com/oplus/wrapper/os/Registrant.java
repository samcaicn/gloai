package com.oplus.wrapper.os;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class Registrant {
    private final android.os.Registrant mRegistrant;

    public Registrant(android.os.Handler h, int what, Object obj) {
        this.mRegistrant = new android.os.Registrant(h, what, obj);
    }

    public void notifyRegistrant() {
        this.mRegistrant.notifyRegistrant();
    }
}
