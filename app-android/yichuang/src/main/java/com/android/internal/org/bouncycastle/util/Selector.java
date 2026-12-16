package com.android.internal.org.bouncycastle.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface Selector<T> extends Cloneable {
    Object clone();

    boolean match(T t);
}
