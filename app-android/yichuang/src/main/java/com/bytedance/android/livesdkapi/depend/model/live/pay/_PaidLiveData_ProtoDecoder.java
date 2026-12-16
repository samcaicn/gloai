package com.bytedance.android.livesdkapi.depend.model.live.pay;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _PaidLiveData_ProtoDecoder implements b<PaidLiveData> {
    public static PaidLiveData decodeStatic(g gVar) throws Exception {
        PaidLiveData paidLiveData = new PaidLiveData();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return paidLiveData;
            }
            if (b == 1) {
                paidLiveData.paidType = h.b(gVar);
            } else if (b == 2) {
                paidLiveData.viewRight = h.b(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final PaidLiveData decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
