package com.mob.commons.b_;

import android.content.Context;
import com.mob.commons.b_.h;
import com.mob.commons.s;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.ReflectHelper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class c extends h {
    public c(Context context) {
        super(context);
    }

    @Override // com.mob.commons.b_.h
    public h.b b() {
        Object invokeInstanceMethodNoThrow;
        h.b bVar = new h.b();
        Object systemServiceSafe = DH.SyncMtd.getSystemServiceSafe(s.a("008KehZf)ecejdg)d2djdc"));
        if (systemServiceSafe != null && (invokeInstanceMethodNoThrow = ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, s.a("010(dkff)id=di+e+ghRd:didc"), null, new Object[0])) != null) {
            bVar.a = invokeInstanceMethodNoThrow.toString();
        }
        return bVar;
    }
}
