package com.bytedance.android.livesdk.chatroom.event;

/* compiled from: FastGiftUpdateEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class m {
    private com.bytedance.android.livesdk.gift.model.c a;
    private int b;
    private boolean c;

    public m(com.bytedance.android.livesdk.gift.model.c cVar) {
        this.a = cVar;
    }

    public com.bytedance.android.livesdk.gift.model.c a() {
        return this.a;
    }

    public m(com.bytedance.android.livesdk.gift.model.c cVar, int i) {
        this(cVar, i, false);
    }

    public m(com.bytedance.android.livesdk.gift.model.c cVar, int i, boolean z) {
        this.a = cVar;
        this.b = i;
        this.c = z;
    }

    public int getType() {
        return this.b;
    }

    public boolean b() {
        return this.c;
    }
}
