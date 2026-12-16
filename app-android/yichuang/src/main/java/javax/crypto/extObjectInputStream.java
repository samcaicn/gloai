package javax.crypto;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.io.StreamCorruptedException;

/* compiled from: SealedObject.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
final class extObjectInputStream extends ObjectInputStream {
    private static ClassLoader systemClassLoader = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public extObjectInputStream(InputStream in) throws IOException, StreamCorruptedException {
        super(in);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.io.ObjectInputStream
    public Class<?> resolveClass(ObjectStreamClass v) throws IOException, ClassNotFoundException {
        try {
            return super.resolveClass(v);
        } catch (ClassNotFoundException e) {
            ClassLoader loader = Thread.currentThread().getContextClassLoader();
            if (loader == null) {
                if (systemClassLoader == null) {
                    systemClassLoader = ClassLoader.getSystemClassLoader();
                }
                loader = systemClassLoader;
                if (loader == null) {
                    throw new ClassNotFoundException(v.getName());
                }
            }
            return Class.forName(v.getName(), false, loader);
        }
    }
}
