package com.bytedance.bdinstall.d;

import android.os.Bundle;
import android.os.RemoteException;
import com.bytedance.bdinstall.h.a.e;
import com.bytedance.bdinstall.q;

/* compiled from: HonorOAIDLimitCallback.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b extends e.a {
    private volatile boolean a = false;

    @Override // com.bytedance.bdinstall.h.a.e
    public void a(int i, long j, boolean z, float f, double d, String str) throws RemoteException {
    }

    @Override // com.bytedance.bdinstall.h.a.e
    public void a(int i, Bundle bundle) throws RemoteException {
        q.a("honor# OAIDLimitCallback handleResult retCode= " + i + " retInfo= " + bundle);
        if (i != 0 || bundle == null) {
            return;
        }
        this.a = bundle.getBoolean("oa_id_limit_state");
        q.a("honor# OAIDLimitCallback handleResult success isLimit? " + this.a);
    }

    public boolean a() {
        return this.a;
    }
}
