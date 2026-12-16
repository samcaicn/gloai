package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.livesdkapi.message.ProtoMessageFetchResult;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _ProtoMessageFetchResult_BaseProtoMessage_ProtoDecoder implements b<ProtoMessageFetchResult.BaseProtoMessage> {
    public static ProtoMessageFetchResult.BaseProtoMessage decodeStatic(g gVar) throws Exception {
        ProtoMessageFetchResult.BaseProtoMessage baseProtoMessage = new ProtoMessageFetchResult.BaseProtoMessage();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return baseProtoMessage;
            }
            if (b == 1) {
                baseProtoMessage.method = h.d(gVar);
            } else if (b == 2) {
                baseProtoMessage.payload = h.e(gVar);
            } else if (b == 3) {
                baseProtoMessage.msgId = h.c(gVar);
            } else if (b == 4) {
                baseProtoMessage.msgType = h.b(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final ProtoMessageFetchResult.BaseProtoMessage decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
