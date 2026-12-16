package java.net;

import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: URLConnection.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class UnknownContentHandler extends ContentHandler {
    static final ContentHandler INSTANCE = new UnknownContentHandler();

    UnknownContentHandler() {
    }

    @Override // java.net.ContentHandler
    public Object getContent(URLConnection uc) throws IOException {
        return uc.getInputStream();
    }
}
