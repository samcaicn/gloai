package com.tencent.liteav.audio.route;

import com.tencent.liteav.audio.route.b;
import com.tencent.liteav.base.Log;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class l {
    public static final b.a a = b.a.SPEAKERPHONE;
    public final HashMap<b.a, b> b = new HashMap<>();
    public boolean c = false;

    private void b(b.a aVar) {
        int i;
        b bVar = this.b.get(aVar);
        if (bVar == null) {
            Log.e("AudioRouteSupervisor", "error in promoteRoutePriority, route(%s) is not existed", aVar);
            return;
        }
        int i2 = bVar.c;
        if (i2 == this.b.size() - 1) {
            return;
        }
        bVar.c = this.b.size() - 1;
        Iterator<Map.Entry<b.a, b>> it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            b value = it.next().getValue();
            if (aVar != value.a && (i = value.c) >= i2) {
                value.c = i - 1;
            }
        }
    }

    public final boolean a(b.a aVar, boolean z) {
        if (!this.c) {
            Log.e("AudioRouteSupervisor", "error in updateRouteAvailability(), it's not been initialized yet", new Object[0]);
            return false;
        }
        b bVar = this.b.get(aVar);
        if (bVar == null) {
            Log.e("AudioRouteSupervisor", "updateRouteAvailability failed, name: %s", aVar);
            return false;
        }
        bVar.b = z;
        if (z && a(aVar)) {
            b(aVar);
        }
        return true;
    }

    private static boolean a(b.a aVar) {
        return aVar == b.a.WIRED_HEADSET || aVar == b.a.BLUETOOTH_HEADSET;
    }
}
