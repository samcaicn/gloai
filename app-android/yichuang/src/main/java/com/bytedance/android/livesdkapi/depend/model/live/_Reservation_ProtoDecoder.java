package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _Reservation_ProtoDecoder implements b<Reservation> {
    public static Reservation decodeStatic(g gVar) throws Exception {
        Reservation reservation = new Reservation();
        reservation.buttonRect = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return reservation;
            }
            if (b == 1) {
                reservation.appointmentId = h.c(gVar);
            } else if (b == 2) {
                reservation.buttonRect.add(Long.valueOf(h.c(gVar)));
            } else if (b == 3) {
                reservation.buttonColor = h.d(gVar);
            } else if (b == 4) {
                reservation.isReserved = h.a(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final Reservation decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
