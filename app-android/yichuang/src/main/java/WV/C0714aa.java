package WV;

import java.io.File;
import java.io.FileOutputStream;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.aa, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0714aa extends AbstractC0663Zo implements InterfaceC0143Fn, XS {
    public final FileOutputStream a;
    public final File b;

    public C0714aa(FileOutputStream fileOutputStream, File file) {
        super(fileOutputStream);
        this.a = fileOutputStream;
        this.b = file;
    }

    @Override // WV.InterfaceC0143Fn
    public final File a() {
        return this.b;
    }
}
