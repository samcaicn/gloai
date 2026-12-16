package com.tencent.liteav.audio.route;

import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class b {
    public final a a;
    public boolean b;
    public int c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public enum a {
        NONE,
        EARPHONE,
        SPEAKERPHONE,
        WIRED_HEADSET,
        BLUETOOTH_HEADSET;

        private static final HashMap<String, a> f = new HashMap<String, a>() { // from class: com.tencent.liteav.audio.route.b.a.1
            {
                put("NONE", a.NONE);
                put("EARPHONE", a.EARPHONE);
                put("SPEAKERPHONE", a.SPEAKERPHONE);
                put("WIRED_HEADSET", a.WIRED_HEADSET);
                put("BLUETOOTH_HEADSET", a.BLUETOOTH_HEADSET);
            }
        };

        public static a a(String str) {
            a aVar = f.get(str);
            return aVar == null ? NONE : aVar;
        }
    }

    public b(a aVar, int i, boolean z) {
        this.b = false;
        this.a = aVar;
        this.c = i;
        this.b = z;
    }
}
