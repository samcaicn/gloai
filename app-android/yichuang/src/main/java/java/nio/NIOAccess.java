package java.nio;

import android.annotation.SystemApi;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class NIOAccess {
    private NIOAccess() {
    }

    public static long getBasePointer(Buffer b) {
        long address = b.address;
        if (address == 0) {
            return 0L;
        }
        return (b.position << b._elementSizeShift) + address;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static Object getBaseArray(Buffer b) {
        if (b.hasArray()) {
            return b.array();
        }
        return null;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static int getBaseArrayOffset(Buffer b) {
        if (b.hasArray()) {
            return (b.arrayOffset() + b.position) << b._elementSizeShift;
        }
        return 0;
    }
}
