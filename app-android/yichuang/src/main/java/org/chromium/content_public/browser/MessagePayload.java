package org.chromium.content_public.browser;

import WV.AbstractC0657Zi;
import java.util.Objects;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class MessagePayload {
    public final int a;
    public final String b;
    public final byte[] c;

    public MessagePayload(String str) {
        this.a = 0;
        this.b = str;
        this.c = null;
    }

    public static String b(int i) {
        if (i != -1) {
            if (i != 0) {
                if (i == 1) {
                    return "ArrayBuffer";
                }
                throw new IllegalArgumentException(AbstractC0657Zi.a(i, "Unknown type: "));
            }
            return "String";
        }
        return "Invalid";
    }

    public final void a(int i) {
        int i2 = this.a;
        if (i2 == i) {
            return;
        }
        throw new IllegalStateException("Expected " + b(i) + ", but type is " + b(i2));
    }

    public MessagePayload(byte[] bArr) {
        Objects.requireNonNull(bArr, "arrayBuffer cannot be null.");
        this.a = 1;
        this.c = bArr;
        this.b = null;
    }
}
