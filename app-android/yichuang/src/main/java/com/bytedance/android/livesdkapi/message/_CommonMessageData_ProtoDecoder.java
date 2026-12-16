package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _CommonMessageData_ProtoDecoder implements b<CommonMessageData> {
    public static CommonMessageData decodeStatic(g gVar) throws Exception {
        CommonMessageData commonMessageData = new CommonMessageData();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        commonMessageData.method = h.d(gVar);
                        break;
                    case 2:
                        commonMessageData.messageId = h.c(gVar);
                        break;
                    case 3:
                        commonMessageData.roomId = h.c(gVar);
                        break;
                    case 4:
                        commonMessageData.createTime = h.c(gVar);
                        break;
                    case 5:
                        commonMessageData.monitor = h.b(gVar);
                        break;
                    case 6:
                        commonMessageData.showMsg = h.a(gVar);
                        break;
                    case 7:
                        commonMessageData.describe = h.d(gVar);
                        break;
                    case 8:
                        commonMessageData.displayText = _Text_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 9:
                        commonMessageData.foldType = h.c(gVar);
                        break;
                    case 10:
                        commonMessageData.anchorFoldType = h.c(gVar);
                        break;
                    case 11:
                        commonMessageData.priorityScore = h.c(gVar);
                        break;
                    case 12:
                        commonMessageData.logId = h.d(gVar);
                        break;
                    case 13:
                        commonMessageData.msgProcessFilterK = h.d(gVar);
                        break;
                    case 14:
                        commonMessageData.msgProcessFilterV = h.d(gVar);
                        break;
                    default:
                        h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return commonMessageData;
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final CommonMessageData decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
