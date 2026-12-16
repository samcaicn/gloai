package jdk.internal.access;

import java.io.FileDescriptor;
import java.io.ObjectInputStream;
import jdk.internal.misc.Unsafe;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class SharedSecrets {
    private static JavaIOFileDescriptorAccess javaIOFileDescriptorAccess;
    private static JavaObjectInputStreamAccess javaObjectInputStreamAccess;
    private static JavaUtilCollectionAccess javaUtilCollectionAccess;
    private static final Unsafe unsafe = Unsafe.getUnsafe();

    public static void setJavaUtilCollectionAccess(JavaUtilCollectionAccess juca) {
        javaUtilCollectionAccess = juca;
    }

    public static JavaUtilCollectionAccess getJavaUtilCollectionAccess() {
        JavaUtilCollectionAccess access = javaUtilCollectionAccess;
        if (access == null) {
            try {
                Class.forName("java.util.ImmutableCollections$Access", true, null);
                return javaUtilCollectionAccess;
            } catch (ClassNotFoundException e) {
                return access;
            }
        }
        return access;
    }

    public static void setJavaIOFileDescriptorAccess(JavaIOFileDescriptorAccess jiofda) {
        javaIOFileDescriptorAccess = jiofda;
    }

    public static JavaIOFileDescriptorAccess getJavaIOFileDescriptorAccess() {
        JavaIOFileDescriptorAccess access = javaIOFileDescriptorAccess;
        if (access == null) {
            ensureClassInitialized(FileDescriptor.class);
            return javaIOFileDescriptorAccess;
        }
        return access;
    }

    public static JavaObjectInputStreamAccess getJavaObjectInputStreamAccess() {
        JavaObjectInputStreamAccess access = javaObjectInputStreamAccess;
        if (access == null) {
            ensureClassInitialized(ObjectInputStream.class);
            return javaObjectInputStreamAccess;
        }
        return access;
    }

    public static void setJavaObjectInputStreamAccess(JavaObjectInputStreamAccess access) {
        javaObjectInputStreamAccess = access;
    }

    private static void ensureClassInitialized(Class<?> c) {
        unsafe.ensureClassInitialized(c);
    }
}
