package com.umeng.analytics.pro;

import com.umeng.analytics.pro.br;
import com.umeng.analytics.pro.by;
import java.io.Serializable;

/* compiled from: TBase.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface br<T extends br<?, ?>, F extends by> extends Serializable {
    void clear();

    br<T, F> deepCopy();

    F fieldForId(int i);

    void read(cq cqVar);

    void write(cq cqVar);
}
