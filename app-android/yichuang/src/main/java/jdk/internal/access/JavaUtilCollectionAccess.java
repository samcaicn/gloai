package jdk.internal.access;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface JavaUtilCollectionAccess {
    <E> List<E> listFromTrustedArray(Object[] objArr);

    <E> List<E> listFromTrustedArrayNullsAllowed(Object[] objArr);
}
