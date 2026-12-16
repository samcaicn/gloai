package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.live.liveinteract.multianchor.g.n;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LinkerEnterContent_ProtoDecoder implements b<LinkerEnterContent> {
    public static LinkerEnterContent decodeStatic(g gVar) throws Exception {
        LinkerEnterContent linkerEnterContent = new LinkerEnterContent();
        linkerEnterContent.mLinkUsers = new ArrayList();
        linkerEnterContent.preOnlineUsers = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        linkerEnterContent.mLinkUsers.add(n.a(gVar));
                        break;
                    case 2:
                        linkerEnterContent.mUserOpenId = h.d(gVar);
                        break;
                    case 3:
                        linkerEnterContent.mApplyType = h.b(gVar);
                        break;
                    case 4:
                        linkerEnterContent.preOnlineUsers.add(n.a(gVar));
                        break;
                    case 5:
                        linkerEnterContent.mMatchEffect = _MatchEffect_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 6:
                        linkerEnterContent.mCityEffect = _CityEffect_ProtoDecoder.decodeStatic(gVar);
                        break;
                    default:
                        h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return linkerEnterContent;
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LinkerEnterContent decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
