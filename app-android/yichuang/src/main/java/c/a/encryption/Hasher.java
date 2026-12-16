package c.a.encryption;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: Hasher.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0007H$J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH$J\b\u0010\u0012\u001a\u00020\u000fH$J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0007H$J\u000e\u0010\u0014\u001a\u00020\u0015ø\u0001\u0000¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0007J\u0006\u0010\u0018\u001a\u00020\u0000J\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0007J\u001e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0003R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, d2 = {"Lbytekn/foundation/encryption/Hasher;", "", "chunkSize", "", "digestSize", "(II)V", "chunk", "", "getChunkSize", "()I", "getDigestSize", "totalWritten", "", "writtenInChunk", "coreDigest", "", "out", "corePadding", "coreReset", "coreUpdate", "digest", "Lbytekn/foundation/encryption/Hash;", "()[B", "digestOut", "reset", "update", "data", "offset", "count", "kn_common_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.c.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class Hasher {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f239a;

    /* renamed from: b, reason: collision with root package name */
    private int f240b;

    /* renamed from: c, reason: collision with root package name */
    private long f241c;
    private final int d;
    private final int e;

    public abstract void a();

    public abstract byte[] a(long j);

    public abstract void b(byte[] bArr);

    public abstract void c(byte[] bArr);

    public Hasher(int i, int i2) {
        this.d = i;
        this.e = i2;
        this.f239a = new byte[i];
    }

    /* renamed from: c, reason: from getter */
    public final int getD() {
        return this.d;
    }

    public final Hasher update(byte[] bArr, int i, int i2) {
        l.d(bArr, "data");
        int i3 = i2;
        while (i3 > 0) {
            int min = Math.min(this.d - this.f240b, i3);
            b.a(bArr, i, this.f239a, this.f240b, min);
            i3 -= min;
            i += min;
            int i4 = this.f240b + min;
            this.f240b = i4;
            int i5 = this.d;
            if (i4 >= i5) {
                this.f240b = i4 - i5;
                b(this.f239a);
            }
        }
        this.f241c += i2;
        return this;
    }

    public final void a(byte[] bArr) {
        l.d(bArr, "out");
        byte[] a2 = a(this.f241c);
        int i = 0;
        while (i < a2.length) {
            int i2 = this.d;
            int i3 = this.f240b;
            int i4 = i2 - i3;
            b.a(a2, i, this.f239a, i3, i4);
            b(this.f239a);
            this.f240b = 0;
            i += i4;
        }
        c(bArr);
        a();
    }

    public final Hasher update(byte[] bArr) {
        l.d(bArr, "data");
        return update(bArr, 0, bArr.length);
    }

    public final byte[] b() {
        byte[] bArr = new byte[this.e];
        a(bArr);
        return Hash.b(bArr);
    }
}
