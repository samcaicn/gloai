package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;
import java.util.HashMap;

/* compiled from: _ToolbarItemMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class iz implements com.bytedance.android.tools.pbadapter.a.b<eo> {
    public static eo a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        eo eoVar = new eo();
        eoVar.c = new HashMap();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        eoVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 2:
                        eoVar.a = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 3:
                        eoVar.b = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 4:
                        eoVar.e = iy.a(gVar);
                        break;
                    case 5:
                        long a2 = gVar.a();
                        String str = null;
                        String str2 = null;
                        while (true) {
                            int b2 = gVar.b();
                            if (b2 == -1) {
                                gVar.a(a2);
                                if (str == null) {
                                    throw new IllegalStateException("Map key must not be null!");
                                }
                                if (str2 == null) {
                                    throw new IllegalStateException("Map value must not be null!");
                                }
                                eoVar.c.put(str, str2);
                                break;
                            } else if (b2 == 1) {
                                str = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                            } else if (b2 == 2) {
                                str2 = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                            }
                        }
                    case 6:
                        eoVar.d = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 7:
                        eoVar.f = jb.a(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return eoVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final eo decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
