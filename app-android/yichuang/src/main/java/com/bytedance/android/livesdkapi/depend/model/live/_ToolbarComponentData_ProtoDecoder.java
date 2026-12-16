package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.m;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _ToolbarComponentData_ProtoDecoder implements b<ToolbarComponentData> {
    public static ToolbarComponentData decodeStatic(g gVar) throws Exception {
        ToolbarComponentData toolbarComponentData = new ToolbarComponentData();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return toolbarComponentData;
            }
            if (b != 99) {
                switch (b) {
                    case 1:
                        toolbarComponentData.groupId = h.b(gVar);
                        break;
                    case 2:
                        toolbarComponentData.id = h.b(gVar);
                        break;
                    case 3:
                        toolbarComponentData.operate = h.b(gVar);
                        break;
                    case 4:
                        toolbarComponentData.name = h.d(gVar);
                        break;
                    case 5:
                        toolbarComponentData.scheme = h.d(gVar);
                        break;
                    case 6:
                        toolbarComponentData.icon = m.a(gVar);
                        break;
                    case 7:
                        toolbarComponentData.showType = (int) h.c(gVar);
                        break;
                    case 8:
                        toolbarComponentData.dataStatus = h.c(gVar);
                        break;
                    default:
                        h.f(gVar);
                        break;
                }
            } else {
                toolbarComponentData.extraData = h.d(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final ToolbarComponentData decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
