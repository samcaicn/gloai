package java.net;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class CacheRequest {
    public abstract void abort();

    public abstract OutputStream getBody() throws IOException;
}
