package com.oplus.obpf;

import com.oplus.obpf.Struct;
import java.math.BigInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class WorkQueueValue extends Struct {

    @Struct.Field(order = 1, type = Struct.Type.U64)
    public final BigInteger mDuration;

    @Struct.Field(arraysize = 80, order = 2, type = Struct.Type.ByteArray)
    public final byte[] mFunctionName;

    @Struct.Field(order = 0, padding = 4, type = Struct.Type.U32)
    public final long mTimes;

    public WorkQueueValue(long times, BigInteger duration, byte[] functionName) {
        this.mTimes = times;
        this.mDuration = duration;
        this.mFunctionName = functionName;
    }

    @Override // com.oplus.obpf.Struct
    public String toString() {
        return "{mTimes=" + this.mTimes + ", mDuration=" + this.mDuration + ", mFunctionName=" + new String(this.mFunctionName) + '}';
    }
}
