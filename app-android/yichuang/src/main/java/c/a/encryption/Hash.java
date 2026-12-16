package c.a.encryption;

import c.a.encryption.encoding.Hex;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: Hasher.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086@\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\tø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, d2 = {"Lbytekn/foundation/encryption/Hash;", "", "bytes", "", "constructor-impl", "([B)[B", "base64", "", "getBase64-impl", "([B)Ljava/lang/String;", "getBytes", "()[B", "hex", "getHex-impl", "hexLower", "getHexLower-impl", "hexUpper", "getHexUpper-impl", "equals", "", "other", "hashCode", "", "toString", "Companion", "kn_common_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.c.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class Hash {

    /* renamed from: a, reason: collision with root package name */
    public static final a f237a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f238b;

    public static boolean a(byte[] bArr, Object obj) {
        return ZeusTransformUtils.instanceOf(obj, Hash.class) && l.a(bArr, ((Hash) ZeusTransformUtils.preCheckCast(obj, Hash.class, "com.byted.broadcast.lite")).getF238b());
    }

    public static byte[] b(byte[] bArr) {
        l.d(bArr, "bytes");
        return bArr;
    }

    public static String c(byte[] bArr) {
        return "Hash(bytes=" + Arrays.toString(bArr) + ")";
    }

    public static int d(byte[] bArr) {
        if (bArr != null) {
            return Arrays.hashCode(bArr);
        }
        return 0;
    }

    /* renamed from: a, reason: from getter */
    public final /* synthetic */ byte[] getF238b() {
        return this.f238b;
    }

    public boolean equals(Object other) {
        return a(this.f238b, other);
    }

    public int hashCode() {
        return d(this.f238b);
    }

    public String toString() {
        return c(this.f238b);
    }

    /* compiled from: Hasher.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0016\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lbytekn/foundation/encryption/Hash$Companion;", "", "()V", "fromBase64", "Lbytekn/foundation/encryption/Hash;", "base64", "", "(Ljava/lang/String;)[B", "fromHex", "hex", "kn_common_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: c.a.c.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public static final String a(byte[] bArr) {
        return Hex.f234a.a(bArr);
    }
}
