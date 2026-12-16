package java.nio.file.attribute;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface UserDefinedFileAttributeView extends FileAttributeView {
    void delete(String str) throws IOException;

    List<String> list() throws IOException;

    @Override // java.nio.file.attribute.AttributeView
    String name();

    int read(String str, ByteBuffer byteBuffer) throws IOException;

    int size(String str) throws IOException;

    int write(String str, ByteBuffer byteBuffer) throws IOException;
}
