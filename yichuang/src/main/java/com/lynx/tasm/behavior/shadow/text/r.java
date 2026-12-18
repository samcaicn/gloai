package com.lynx.tasm.behavior.shadow.text;

import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: TextAttributes.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class r {
    public com.lynx.tasm.behavior.ui.e t;
    public int u;
    public int a = -1;
    public int b = -1;
    public Integer c = null;
    public int d = 3;
    public int e = 0;
    public int f = -1;
    public int g = 0;
    public int h = 0;
    public int i = 0;
    public int j = 0;
    public float k = 1.0E21f;
    public float l = 1.0E21f;
    public float m = 0.0f;
    public float n = Math.round(com.lynx.tasm.utils.h.a(14.0f));
    public t o = null;
    public float p = 0.0f;
    public boolean q = false;
    public boolean r = false;
    public String s = null;
    public com.lynx.tasm.behavior.ui.a_.a v = null;

    public int a() {
        int i = this.g;
        if (i == 1 && this.h == 2) {
            return 3;
        }
        if (i == 1) {
            return i;
        }
        int i2 = this.h;
        if (i2 == 2) {
            return i2;
        }
        return 0;
    }

    public r b() {
        r rVar = new r();
        rVar.a = this.a;
        rVar.b = this.b;
        rVar.c = this.c;
        rVar.d = this.d;
        rVar.f = this.f;
        rVar.g = this.g;
        rVar.h = this.h;
        rVar.i = this.i;
        rVar.j = this.j;
        rVar.k = this.k;
        rVar.l = this.l;
        rVar.m = this.m;
        rVar.n = this.n;
        rVar.q = this.q;
        rVar.r = this.r;
        rVar.s = this.s;
        rVar.t = this.t;
        rVar.u = this.u;
        rVar.e = this.e;
        return rVar;
    }

    public boolean equals(Object obj) {
        if (!ZeusTransformUtils.instanceOf(obj, r.class)) {
            return false;
        }
        r rVar = (r) ZeusTransformUtils.preCheckCast(obj, r.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this.a == rVar.a && this.b == rVar.b && a(rVar.c) && this.d == rVar.d && this.f == rVar.f && this.g == rVar.g && this.h == rVar.h && this.i == rVar.i && this.j == rVar.j && this.k == rVar.k && this.l == rVar.l && this.m == rVar.m && this.n == rVar.n && this.q == rVar.q && this.r == rVar.r && TextUtils.equals(this.s, rVar.s) && this.t == rVar.t && this.u == rVar.u && this.e == rVar.e;
    }

    public int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        Integer num = this.c;
        int intValue = (((((((((((((((((((((((i + (num != null ? num.intValue() : -16777216)) * 31) + this.d) * 31) + this.f) * 31) + this.g) * 31) + this.i) * 31) + this.j) * 31) + Float.floatToIntBits(this.k)) * 31) + Float.floatToIntBits(this.l)) * 31) + Float.floatToIntBits(this.m)) * 31) + Float.floatToIntBits(this.n)) * 31) + (this.q ? 1 : 0)) * 31) + (this.r ? 1 : 0)) * 31;
        String str = this.s;
        int hashCode = (intValue + (str == null ? 0 : str.hashCode())) * 31;
        com.lynx.tasm.behavior.ui.e eVar = this.t;
        int hashCode2 = (((((hashCode + (eVar == null ? 0 : eVar.hashCode())) * 31) + this.u) * 31) + this.e) * 31;
        com.lynx.tasm.behavior.ui.a_.a aVar = this.v;
        return hashCode2 + (aVar != null ? aVar.hashCode() : 0);
    }

    public int c() {
        return this.a;
    }

    public Layout.Alignment d() {
        int i = this.d;
        if (i == 0) {
            int i2 = this.e;
            return (i2 == 3 || i2 == 0) ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
        }
        if (i == 2) {
            int i3 = this.e;
            return (i3 == 3 || i3 == 0) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        if (i == 1) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        return Layout.Alignment.ALIGN_NORMAL;
    }

    public int e() {
        return this.h;
    }

    public float f() {
        return this.k;
    }

    public float g() {
        return this.m;
    }

    public boolean h() {
        return this.r;
    }

    public void a(boolean z) {
        this.r = z;
    }

    public String i() {
        return this.s;
    }

    public void a(String str) {
        this.s = str;
    }

    public TextDirectionHeuristic j() {
        int i = this.e;
        if (i == 0) {
            return TextDirectionHeuristics.FIRSTSTRONG_LTR;
        }
        if (i == 3) {
            return TextDirectionHeuristics.LTR;
        }
        return TextDirectionHeuristics.RTL;
    }

    private boolean a(Integer num) {
        Integer num2 = this.c;
        if (num2 == null || num == null) {
            return num2 == null && num == null;
        }
        return num2.equals(num);
    }
}
