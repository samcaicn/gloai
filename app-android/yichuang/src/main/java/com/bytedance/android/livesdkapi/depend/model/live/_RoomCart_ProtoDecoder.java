package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _RoomCart_ProtoDecoder implements b<RoomCart> {
    public static RoomCart decodeStatic(g gVar) throws Exception {
        RoomCart roomCart = new RoomCart();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return roomCart;
            }
            if (b == 1) {
                roomCart.containCart = h.a(gVar);
            } else if (b == 2) {
                roomCart.total = (int) h.c(gVar);
            } else if (b == 3) {
                roomCart.flashTotal = (int) h.c(gVar);
            } else if (b == 4) {
                roomCart.cartIcon = h.d(gVar);
            } else if (b == 5) {
                roomCart.showCart = h.b(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final RoomCart decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
