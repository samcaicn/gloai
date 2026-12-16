package android.net.connectivity.android.net;

import android.net.connectivity.com.android.net.module.util.Struct;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class UidOwnerValue extends Struct {

    @Struct.Field(order = 0, type = Struct.Type.S32)
    public final int iif;

    @Struct.Field(order = 1, type = Struct.Type.U32)
    public final long rule;

    public UidOwnerValue(int iif, long rule) {
        this.iif = iif;
        this.rule = rule;
    }
}
