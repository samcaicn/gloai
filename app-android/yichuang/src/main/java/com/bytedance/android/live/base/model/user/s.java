package com.bytedance.android.live.base.model.user;

import java.util.HashMap;

/* compiled from: _HostInfo_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class s implements com.bytedance.android.tools.pbadapter.a.b<HostInfo> {
    public static HostInfo a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        HostInfo hostInfo = new HostInfo();
        hostInfo.extra = new HashMap();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return hostInfo;
            }
            if (b2 != 100) {
                switch (b2) {
                    case 1:
                        hostInfo.nickName = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 2:
                        hostInfo.gender = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 3:
                        hostInfo.signature = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 4:
                        hostInfo.avatarThumb = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 5:
                        hostInfo.avatarMedium = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 6:
                        hostInfo.avatarLarge = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 7:
                        hostInfo.followInfo = r.a(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                long a3 = gVar.a();
                String str = null;
                String str2 = null;
                while (true) {
                    int b3 = gVar.b();
                    if (b3 == -1) {
                        gVar.a(a3);
                        if (str == null) {
                            throw new IllegalStateException("Map key must not be null!");
                        }
                        if (str2 == null) {
                            throw new IllegalStateException("Map value must not be null!");
                        }
                        hostInfo.extra.put(str, str2);
                    } else if (b3 == 1) {
                        str = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                    } else if (b3 == 2) {
                        str2 = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                    }
                }
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final HostInfo decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
