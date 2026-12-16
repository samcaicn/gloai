package com.bytedance.ttnet.f;

import com.bytedance.android.livesdkapi.degrade.IDegradeManager;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    public boolean a = false;
    public boolean b = true;
    public Map<String, Integer> c = null;
    public int d = 10;
    public int e = 3;
    public int f = 3;
    public int g = 10;
    public int h = 3;
    public int i = 3;
    public int j = IDegradeManager.BUSINESS_OTHER_COMMON;
    public int k = 120;
    public String l = null;

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(" localEnable: ");
        sb.append(this.a);
        sb.append(" probeEnable: ");
        sb.append(this.b);
        sb.append(" hostFilter: ");
        Map<String, Integer> map = this.c;
        sb.append(map != null ? map.size() : 0);
        sb.append(" reqTo: ");
        sb.append(this.d);
        sb.append("#");
        sb.append(this.e);
        sb.append("#");
        sb.append(this.f);
        sb.append(" reqErr: ");
        sb.append(this.g);
        sb.append("#");
        sb.append(this.h);
        sb.append("#");
        sb.append(this.i);
        sb.append(" updateInterval: ");
        sb.append(this.j);
        sb.append(" updateRandom: ");
        sb.append(this.k);
        sb.append(" httpBlack: ");
        sb.append(this.l);
        return sb.toString();
    }
}
