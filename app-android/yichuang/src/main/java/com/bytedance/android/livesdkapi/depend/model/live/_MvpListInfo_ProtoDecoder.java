package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _MvpListInfo_ProtoDecoder implements b<MvpListInfo> {
    public static MvpListInfo decodeStatic(g gVar) throws Exception {
        MvpListInfo mvpListInfo = new MvpListInfo();
        mvpListInfo.rankList = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return mvpListInfo;
            }
            if (b == 1) {
                mvpListInfo.anchorId = h.d(gVar);
            } else if (b == 2) {
                mvpListInfo.anchorUnionId = h.d(gVar);
            } else if (b == 3) {
                mvpListInfo.rankList.add(_MvpListInfo_MvpExtra_ProtoDecoder.decodeStatic(gVar));
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final MvpListInfo decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
