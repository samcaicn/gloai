package c.a.encryption.encoding;

import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: Hex.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\fJ\u001a\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\f2\b\b\u0002\u0010\u0016\u001a\u00020\u0004H\u0002J\u000e\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\fJ\u000e\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\fJ\u0011\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\fH\u0086\u0002J\u0011\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0004H\u0086\u0002J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u0011R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006¨\u0006\u001d"}, d2 = {"Lbytekn/foundation/encryption/encoding/Hex;", "", "()V", "DIGITS", "", "getDIGITS", "()Ljava/lang/String;", "DIGITS_LOWER", "getDIGITS_LOWER", "DIGITS_UPPER", "getDIGITS_UPPER", "decode", "", "str", "decodeHexDigit", "", "c", "", "encode", "src", "encodeBase", "data", "digits", "encodeLower", "encodeUpper", "invoke", "v", "isHexDigit", "", "kn_common_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.c.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class Hex {

    /* renamed from: c, reason: collision with root package name */
    private static final String f236c;
    private static final String d;

    /* renamed from: a, reason: collision with root package name */
    public static final Hex f234a = new Hex();

    /* renamed from: b, reason: collision with root package name */
    private static final String f235b = f235b;

    /* renamed from: b, reason: collision with root package name */
    private static final String f235b = f235b;

    static {
        if (f235b != 0) {
            String upperCase = f235b.toUpperCase();
            l.b(upperCase, "(this as java.lang.String).toUpperCase()");
            f236c = upperCase;
            if (f235b == 0) {
                throw new u("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = f235b.toLowerCase();
            l.b(lowerCase, "(this as java.lang.String).toLowerCase()");
            d = lowerCase;
            return;
        }
        throw new u("null cannot be cast to non-null type java.lang.String");
    }

    private Hex() {
    }

    public final String a(byte[] bArr) {
        l.d(bArr, "src");
        return a(bArr, d);
    }

    private final String a(byte[] bArr, String str) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i : bArr) {
            int i2 = i & 255;
            sb.append(str.charAt((i2 >>> 4) & 15));
            sb.append(str.charAt((i2 >>> 0) & 15));
        }
        String sb2 = sb.toString();
        l.b(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }
}
