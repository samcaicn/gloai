package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _ChannelInfo_ProtoDecoder implements b<ChannelInfo> {
    public static ChannelInfo decodeStatic(g gVar) throws Exception {
        ChannelInfo channelInfo = new ChannelInfo();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return channelInfo;
            }
            if (b == 1) {
                channelInfo.vendor = h.b(gVar);
            } else if (b == 2) {
                channelInfo.layout = h.b(gVar);
            } else if (b == 3) {
                channelInfo.dimension = h.b(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final ChannelInfo decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
