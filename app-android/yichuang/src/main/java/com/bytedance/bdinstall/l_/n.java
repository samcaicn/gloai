package com.bytedance.bdinstall.l_;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.ai;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: OptionsForCommonParamProxy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class n {
    private com.bytedance.bdinstall.g a;
    private ai b;

    public n(ai aiVar) {
        this.b = aiVar;
    }

    public n(com.bytedance.bdinstall.g gVar) {
        this.a = (com.bytedance.bdinstall.g) ZeusTransformUtils.wrapperContextForParams(gVar, com.bytedance.bdinstall.g_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public String a() {
        ai aiVar = this.b;
        if (aiVar != null) {
            String l = aiVar.l();
            return TextUtils.isEmpty(l) ? this.b.k() : l;
        }
        com.bytedance.bdinstall.g gVar = this.a;
        if (gVar == null) {
            return null;
        }
        String d = gVar.d();
        return TextUtils.isEmpty(d) ? this.a.c() : d;
    }

    public long b() {
        int h;
        ai aiVar = this.b;
        if (aiVar != null) {
            h = aiVar.a();
        } else {
            com.bytedance.bdinstall.g gVar = this.a;
            if (gVar == null) {
                return 0L;
            }
            h = gVar.h();
        }
        return h;
    }

    public String c() {
        ai aiVar = this.b;
        if (aiVar != null) {
            return aiVar.j();
        }
        com.bytedance.bdinstall.g gVar = this.a;
        if (gVar != null) {
            return gVar.a();
        }
        return null;
    }

    public long d() {
        ai aiVar = this.b;
        if (aiVar != null) {
            return aiVar.g();
        }
        com.bytedance.bdinstall.g gVar = this.a;
        if (gVar != null) {
            return gVar.e();
        }
        return 0L;
    }

    public String e() {
        ai aiVar = this.b;
        if (aiVar != null) {
            return aiVar.e();
        }
        com.bytedance.bdinstall.g gVar = this.a;
        if (gVar != null) {
            return gVar.b();
        }
        return null;
    }

    public long f() {
        ai aiVar = this.b;
        if (aiVar != null) {
            return aiVar.i();
        }
        com.bytedance.bdinstall.g gVar = this.a;
        if (gVar != null) {
            return gVar.g();
        }
        return 0L;
    }

    public long g() {
        ai aiVar = this.b;
        if (aiVar != null) {
            return aiVar.h();
        }
        com.bytedance.bdinstall.g gVar = this.a;
        if (gVar != null) {
            return gVar.f();
        }
        return 0L;
    }
}
