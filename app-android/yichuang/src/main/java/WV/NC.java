package WV;

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class NC {
    public final ByteBuffer a;
    public final ArrayList b;
    public CO c;

    public NC(ByteBuffer byteBuffer, ArrayList arrayList) {
        this.a = byteBuffer;
        this.b = arrayList;
    }

    public CO a() {
        if (this.c == null) {
            this.c = new CO(this, new PC(this));
        }
        return this.c;
    }
}
