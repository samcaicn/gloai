package com.bytedance.bdinstall.d;

import android.os.Bundle;
import android.os.RemoteException;
import com.bytedance.bdinstall.h.a.e;
import com.bytedance.bdinstall.q;

/* compiled from: HonorOAIDCallback.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends e.a {
    private volatile String a = "";

    @Override // com.bytedance.bdinstall.h.a.e
    public void a(int i, long j, boolean z, float f, double d, String str) throws RemoteException {
    }

    @Override // com.bytedance.bdinstall.h.a.e
    public void a(int i, Bundle bundle) throws RemoteException {
        q.a("honor# OAIDCallBack handleResult retCode= " + i + " retInfo= " + bundle);
        if (i != 0 || bundle == null) {
            return;
        }
        this.a = bundle.getString("oa_id_flag");
        q.a("honor# OAIDCallBack handleResult success " + this.a);
    }

    public String a() {
        return this.a;
    }
}
