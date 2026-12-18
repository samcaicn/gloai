package com.ss.bytertc.engine.c_;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: MuteState.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum f {
    MUTE_STATE_OFF(0),
    MUTE_STATE_ON(1);

    private int c;

    public static f valueOf(String str) {
        return (f) ZeusTransformUtils.preCheckCast(Enum.valueOf(f.class, str), f.class, "com.byted.broadcast.lite");
    }

    f(int i) {
        this.c = 0;
        this.c = i;
    }

    public int a() {
        return this.c;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this == MUTE_STATE_ON ? "kMuteStateOn" : "kMuteStateOff";
    }
}
