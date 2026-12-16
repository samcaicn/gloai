package jdk.internal.access;

import java.io.InvalidClassException;
import java.io.ObjectInputStream;

@FunctionalInterface
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface JavaObjectInputStreamAccess {
    void checkArray(ObjectInputStream objectInputStream, Class<?> cls, int i) throws InvalidClassException;
}
