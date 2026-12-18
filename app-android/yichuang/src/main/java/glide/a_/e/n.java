package glide.a_.e;

import java.io.IOException;

/* compiled from: StreamResetException.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class n extends IOException {
    public final b a;

    public n(b bVar) {
        super("stream was reset: " + bVar);
        this.a = bVar;
    }
}
