package c.a.encryption;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: MD5.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u0002ø\u0001\u0000¢\u0006\u0002\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0004"}, d2 = {"md5", "Lbytekn/foundation/encryption/Hash;", "", "([B)[B", "kn_common_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class h {
    public static final byte[] a(byte[] bArr) {
        l.d(bArr, "$this$md5");
        return f.a(bArr, (HasherFactory) ZeusTransformUtils.preCheckCast(MD5.f243a, HasherFactory.class, "com.byted.broadcast.lite"));
    }
}
