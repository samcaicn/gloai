package android.system;

import android.annotation.SystemApi;
import libcore.util.Objects;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class StructRlimit {

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public final long rlim_cur;
    public final long rlim_max;

    public StructRlimit(long rlim_cur, long rlim_max) {
        this.rlim_cur = rlim_cur;
        this.rlim_max = rlim_max;
    }

    public String toString() {
        return Objects.toString(this);
    }
}
