package java.nio.file.attribute;

import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface FileOwnerAttributeView extends FileAttributeView {
    UserPrincipal getOwner() throws IOException;

    @Override // java.nio.file.attribute.AttributeView
    String name();

    void setOwner(UserPrincipal userPrincipal) throws IOException;
}
