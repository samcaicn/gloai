package android.system;

import android.annotation.SystemApi;
import libcore.util.Objects;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class StructLinger {

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public final int l_linger;
    public final int l_onoff;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public StructLinger(int l_onoff, int l_linger) {
        this.l_onoff = l_onoff;
        this.l_linger = l_linger;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public boolean isOn() {
        return this.l_onoff != 0;
    }

    public String toString() {
        return Objects.toString(this);
    }
}
