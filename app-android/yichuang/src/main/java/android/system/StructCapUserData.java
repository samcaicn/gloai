package android.system;

import android.annotation.SystemApi;
import libcore.util.Objects;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class StructCapUserData {

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public final int effective;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public final int inheritable;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public final int permitted;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public StructCapUserData(int effective, int permitted, int inheritable) {
        this.effective = effective;
        this.permitted = permitted;
        this.inheritable = inheritable;
    }

    public String toString() {
        return Objects.toString(this);
    }
}
