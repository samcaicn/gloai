package android.system;

import android.annotation.SystemApi;
import libcore.util.Objects;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class StructCapUserHeader {
    public final int pid;
    public int version;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public StructCapUserHeader(int version, int pid) {
        this.version = version;
        this.pid = pid;
    }

    public String toString() {
        return Objects.toString(this);
    }
}
