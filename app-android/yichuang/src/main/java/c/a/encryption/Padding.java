package c.a.encryption;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: Padding.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lbytekn/foundation/encryption/Padding;", "", "(Ljava/lang/String;I)V", "NoPadding", "PKCS7Padding", "ANSIX923Padding", "ISO10126Padding", "ZeroPadding", "Companion", "kn_common_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.c.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public enum Padding {
    NoPadding,
    PKCS7Padding,
    ANSIX923Padding,
    ISO10126Padding,
    ZeroPadding;

    public static final a f = new a(null);

    public static Padding valueOf(String str) {
        return (Padding) ZeusTransformUtils.preCheckCast(Enum.valueOf(Padding.class, str), Padding.class, "com.byted.broadcast.lite");
    }

    /* compiled from: Padding.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\b¨\u0006\n"}, d2 = {"Lbytekn/foundation/encryption/Padding$Companion;", "", "()V", "padding", "", "data", "blockSize", "", "Lbytekn/foundation/encryption/Padding;", "removePadding", "kn_common_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: c.a.c.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final byte[] a(byte[] bArr, Padding padding) {
            l.d(bArr, "data");
            l.d(padding, "padding");
            int i = j.f251b[padding.ordinal()];
            if (i == 1) {
                return bArr;
            }
            if (i == 2 || i == 3 || i == 4) {
                int length = bArr.length - (bArr[bArr.length - 1] & 255);
                byte[] bArr2 = new byte[length];
                b.a(bArr, 0, bArr2, 0, length);
                return bArr2;
            }
            if (i == 5) {
                int i2 = 0;
                for (int length2 = bArr.length - 1; length2 >= 0 && bArr[length2] == 0; length2--) {
                    i2++;
                }
                int length3 = bArr.length - i2;
                byte[] bArr3 = new byte[length3];
                b.a(bArr, 0, bArr3, 0, length3);
                return bArr3;
            }
            throw new kotlin.l();
        }
    }
}
