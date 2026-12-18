package com.lynx.tasm.behavior.c_;

import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.base.LLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: UIOperation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class m {
    private final a a;

    public abstract void a(m mVar);

    public abstract void a(com.lynx.tasm.behavior.m mVar);

    /* compiled from: UIOperation.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        private final int a;
        private final int b;
        private final boolean c;

        public a(int i, int i2, boolean z) {
            this.a = i;
            this.b = i2;
            this.c = z;
        }

        public boolean equals(Object obj) {
            if (!this.c) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(obj, a.class)) {
                return false;
            }
            a aVar = (a) ZeusTransformUtils.preCheckCast(obj, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this.a == aVar.a && this.b == aVar.b;
        }

        public int hashCode() {
            return (this.b * 31) + this.a;
        }
    }

    public m(int i, int i2, boolean z) {
        this.a = new a(i, i2, z);
    }

    public final a a() {
        return this.a;
    }

    public final void b(com.lynx.tasm.behavior.m mVar) {
        try {
            a(mVar);
        } catch (Exception e) {
            LLog.c("lynx_UIOperation", "UIOperation exception: " + Log.getStackTraceString(e));
            ((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(mVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(e);
        }
    }

    public final int b() {
        return this.a.a;
    }
}
