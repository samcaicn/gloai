package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.m;
import com.bytedance.android.livesdkapi.depend.model.live.MvpListInfo;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _MvpListInfo_MvpExtra_ProtoDecoder implements b<MvpListInfo.MvpExtra> {
    public static MvpListInfo.MvpExtra decodeStatic(g gVar) throws Exception {
        MvpListInfo.MvpExtra mvpExtra = new MvpListInfo.MvpExtra();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return mvpExtra;
            }
            if (b == 1) {
                mvpExtra.userId = h.d(gVar);
            } else if (b == 2) {
                mvpExtra.unionId = h.d(gVar);
            } else if (b == 3) {
                mvpExtra.nickname = h.d(gVar);
            } else if (b == 4) {
                mvpExtra.avatar = m.a(gVar);
            } else if (b == 5) {
                mvpExtra.score = (int) h.c(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final MvpListInfo.MvpExtra decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
