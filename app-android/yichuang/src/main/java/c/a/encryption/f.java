package c.a.encryption;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: Hasher.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"hash", "Lbytekn/foundation/encryption/Hash;", "", "algo", "Lbytekn/foundation/encryption/HasherFactory;", "([BLbytekn/foundation/encryption/HasherFactory;)[B", "kn_common_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class f {
    public static final byte[] a(byte[] bArr, HasherFactory hasherFactory) {
        l.d(bArr, "$this$hash");
        l.d(hasherFactory, "algo");
        return hasherFactory.a(bArr);
    }
}
