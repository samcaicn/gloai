package com.oplus.obpf;

import android.os.Bundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public abstract class OBpfSystemServiceInternal {
    public abstract boolean attachRawTracePointProgram(String str, String str2);

    public abstract boolean attachTpBtfProgram(String str);

    public abstract boolean attachTracePointProgram(String str, String str2, String str3);

    public abstract <K extends Struct, V extends Struct> IBpfMap<K, V> getBpfMap(String str, int i, Class<K> cls, Class<V> cls2, boolean z);

    public abstract boolean transact(int i, Bundle bundle, Bundle bundle2, int i2) throws Exception;
}
