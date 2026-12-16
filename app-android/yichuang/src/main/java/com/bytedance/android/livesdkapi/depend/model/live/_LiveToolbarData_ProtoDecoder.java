package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LiveToolbarData_ProtoDecoder implements b<LiveToolbarData> {
    public static LiveToolbarData decodeStatic(g gVar) throws Exception {
        LiveToolbarData liveToolbarData = new LiveToolbarData();
        liveToolbarData.landscapeUpRight = new ArrayList();
        liveToolbarData.morePanelDataList = new ArrayList();
        liveToolbarData.toolbarDataList = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return liveToolbarData;
            }
            if (b == 1) {
                liveToolbarData.toolbarDataList.add(_ToolbarComponentData_ProtoDecoder.decodeStatic(gVar));
            } else if (b == 2) {
                liveToolbarData.morePanelDataList.add(_ToolbarComponentData_ProtoDecoder.decodeStatic(gVar));
            } else if (b == 3) {
                liveToolbarData.maxCount = h.b(gVar);
            } else if (b == 4) {
                liveToolbarData.landscapeUpRight.add(_ToolbarComponentData_ProtoDecoder.decodeStatic(gVar));
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LiveToolbarData decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
