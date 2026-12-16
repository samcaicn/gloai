package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.m;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _BaseUserInfo_ProtoDecoder implements b<BaseUserInfo> {
    public static BaseUserInfo decodeStatic(g gVar) throws Exception {
        BaseUserInfo baseUserInfo = new BaseUserInfo();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return baseUserInfo;
            }
            if (b == 1) {
                baseUserInfo.userId = h.d(gVar);
            } else if (b == 3) {
                baseUserInfo.nickName = h.d(gVar);
            } else if (b == 4) {
                baseUserInfo.avatarThumb = m.a(gVar);
            } else if (b == 5) {
                baseUserInfo.gender = h.b(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final BaseUserInfo decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
