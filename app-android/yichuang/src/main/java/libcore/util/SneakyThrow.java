package libcore.util;

import android.annotation.SystemApi;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public class SneakyThrow {
    private SneakyThrow() {
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void sneakyThrow(Throwable t) {
        sneakyThrow_(t);
    }

    private static <T extends Throwable> void sneakyThrow_(Throwable t) throws Throwable {
        throw t;
    }
}
