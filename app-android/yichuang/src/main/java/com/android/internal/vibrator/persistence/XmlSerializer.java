package com.android.internal.vibrator.persistence;

@FunctionalInterface
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface XmlSerializer<T> {
    XmlSerializedVibration<T> serialize(T t) throws XmlSerializerException;
}
