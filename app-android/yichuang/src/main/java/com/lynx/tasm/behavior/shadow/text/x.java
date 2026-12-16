package com.lynx.tasm.behavior.shadow.text;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: TextRendererKey.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class x {
    final a a;
    final com.lynx.tasm.behavior.shadow.i b;
    final com.lynx.tasm.behavior.shadow.i c;
    public final float d;
    public final float e;
    final int f;
    final boolean g;
    final boolean h;

    /* compiled from: TextRendererKey.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        CharSequence a;
        final r b;

        a(CharSequence charSequence, r rVar) {
            this.a = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.b = rVar;
        }

        public boolean equals(Object obj) {
            if (!ZeusTransformUtils.instanceOf(obj, a.class)) {
                return false;
            }
            a aVar = (a) ZeusTransformUtils.preCheckCast(obj, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            CharSequence charSequence = this.a;
            if (charSequence == null && aVar.a != null) {
                return false;
            }
            if (charSequence != null && !charSequence.equals(aVar.a)) {
                return false;
            }
            r rVar = this.b;
            if (rVar != null || aVar.b == null) {
                return rVar == null || rVar.equals(aVar.b);
            }
            return false;
        }

        public int hashCode() {
            CharSequence charSequence = this.a;
            int hashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
            r rVar = this.b;
            return hashCode + (rVar != null ? rVar.hashCode() : 0);
        }
    }

    public x(CharSequence charSequence, r rVar, com.lynx.tasm.behavior.shadow.i iVar, com.lynx.tasm.behavior.shadow.i iVar2, float f, float f2, int i, boolean z, boolean z2) {
        this.a = new a((CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), rVar);
        this.d = f;
        this.e = f2;
        this.b = iVar;
        this.c = iVar2;
        this.f = i;
        this.g = z;
        this.h = z2;
    }

    public r a() {
        return this.a.b;
    }

    public CharSequence b() {
        return this.a.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(CharSequence charSequence) {
        this.a.a = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public String toString() {
        return ((Object) this.a.a) + " " + this.d + " " + this.e;
    }

    public boolean equals(Object obj) {
        if (!ZeusTransformUtils.instanceOf(obj, x.class)) {
            return false;
        }
        x xVar = (x) ZeusTransformUtils.preCheckCast(obj, x.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this.a.equals(xVar.a) && this.b == xVar.b && this.c == xVar.c && this.d == xVar.d && this.e == xVar.e && this.f == xVar.f && this.g == xVar.g && this.h == xVar.h;
    }

    public int hashCode() {
        return (((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + Float.floatToIntBits(this.d)) * 31) + Float.floatToIntBits(this.e)) * 31) + this.f) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
    }
}
