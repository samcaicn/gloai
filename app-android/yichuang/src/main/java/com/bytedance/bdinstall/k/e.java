package com.bytedance.bdinstall.k;

import android.content.Context;
import com.bytedance.bdinstall.ai;
import com.bytedance.bdinstall.r;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CommonDeviceParamProviderCreator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static k a(Context context, r rVar, ai aiVar) {
        String str;
        String a;
        if (rVar.b()) {
            a = com.bytedance.bdinstall.l.j.a("dp", rVar);
        } else {
            if (aiVar.o()) {
                str = "device_parameters";
            } else {
                str = "device_parameters_" + aiVar.a();
            }
            a = com.bytedance.bdinstall.l.j.a(str, rVar);
        }
        if (aiVar.C()) {
            a = a + "_local";
        }
        k kVar = new k();
        kVar.a(a + ".dat");
        kVar.a(rVar.a(aiVar));
        kVar.b(aiVar.F());
        kVar.a(aiVar.C());
        kVar.a(aiVar.H(), com.bytedance.bdinstall.l.j.a("", rVar));
        kVar.c(aiVar.O());
        kVar.a(aiVar);
        return kVar;
    }
}
