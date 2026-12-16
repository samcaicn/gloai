package com.bytedance.android.livesdk.chatroom.event;

import com.bytedance.android.livesdkapi.depend.model.ChargeDeal;

/* compiled from: ShowPayDialogEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class au {
    private ChargeDeal a;
    private String b;
    private String c;
    private int d;

    public au(ChargeDeal chargeDeal, String str, String str2, int i) {
        this.a = chargeDeal;
        this.b = str;
        this.c = str2;
        this.d = i;
    }

    public ChargeDeal a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public int c() {
        return this.d;
    }
}
