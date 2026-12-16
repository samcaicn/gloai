package java.nio.file;

import java.io.Closeable;
import java.io.IOException;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface DirectoryStream<T> extends Closeable, Iterable<T> {

    @FunctionalInterface
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public interface Filter<T> {
        boolean accept(T t) throws IOException;
    }

    @Override // java.lang.Iterable, java.util.Set
    Iterator<T> iterator();
}
