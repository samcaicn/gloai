package com.facebook.common.internal;

import java.util.ArrayList;
import java.util.Collections;

/* compiled from: ImmutableList.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d<E> extends ArrayList<E> {
    private d(int i) {
        super(i);
    }

    public static <E> d<E> a(E... eArr) {
        d<E> dVar = new d<>(eArr.length);
        Collections.addAll(dVar, eArr);
        return dVar;
    }
}
