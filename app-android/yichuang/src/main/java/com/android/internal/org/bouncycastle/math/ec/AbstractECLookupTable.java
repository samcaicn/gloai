package com.android.internal.org.bouncycastle.math.ec;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public abstract class AbstractECLookupTable implements ECLookupTable {
    @Override // com.android.internal.org.bouncycastle.math.ec.ECLookupTable
    public ECPoint lookupVar(int index) {
        return lookup(index);
    }
}
