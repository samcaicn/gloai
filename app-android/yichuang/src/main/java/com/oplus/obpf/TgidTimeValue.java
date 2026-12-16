package com.oplus.obpf;

import com.oplus.obpf.Struct;
import java.math.BigInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class TgidTimeValue extends Struct {

    @Struct.Field(order = 3, type = Struct.Type.U64)
    public final BigInteger mCycles;

    @Struct.Field(order = 1, type = Struct.Type.U64)
    public final BigInteger mDuration;

    @Struct.Field(arraysize = 16, order = 2, type = Struct.Type.ByteArray)
    public final byte[] mProcessName;

    @Struct.Field(order = 0, padding = 4, type = Struct.Type.U32)
    public final long mUid;

    public TgidTimeValue(long uid, BigInteger duration, byte[] processName, BigInteger cycles) {
        this.mUid = uid;
        this.mDuration = duration;
        this.mProcessName = processName;
        this.mCycles = cycles;
    }

    @Override // com.oplus.obpf.Struct
    public String toString() {
        return "{ mProcessName=" + new String(this.mProcessName).trim() + ", mUid=" + this.mUid + ", mDuration=" + this.mDuration + ", mCycles=" + this.mCycles + '}';
    }
}
