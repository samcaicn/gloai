package c.a.encryption;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: MD5.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0014J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\bH\u0014J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\nH\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lbytekn/foundation/encryption/MD5;", "Lbytekn/foundation/encryption/Hasher;", "()V", "b", "", "o", "r", "coreDigest", "", "out", "", "corePadding", "totalWritten", "", "coreReset", "coreUpdate", "chunk", "Companion", "kn_common_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.c.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class MD5 extends Hasher {

    /* renamed from: a, reason: collision with root package name */
    public static final a f243a = new a(null);
    private static final int[] e = {7, 12, 17, 22, 5, 9, 14, 20, 4, 11, 16, 23, 6, 10, 15, 21};
    private static final int[] f;
    private final int[] b;

    /* renamed from: c, reason: collision with root package name */
    private final int[] f245c;
    private final int[] d;

    /* compiled from: MD5.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lbytekn/foundation/encryption/MD5$Companion;", "Lbytekn/foundation/encryption/HasherFactory;", "()V", "S", "", "T", "kn_common_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: c.a.c.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends HasherFactory {

        /* compiled from: MD5.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lbytekn/foundation/encryption/MD5;", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: c.a.c.g$a$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class AnonymousClass1 extends m implements Function0<MD5> {

            /* renamed from: a, reason: collision with root package name */
            public static final AnonymousClass1 f246a = new AnonymousClass1();

            AnonymousClass1() {
                super(0);
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final MD5 invoke() {
                return new MD5();
            }
        }

        private a() {
            super((Function0) ZeusTransformUtils.preCheckCast(AnonymousClass1.f246a, Function0.class, "com.byted.broadcast.lite"));
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public MD5() {
        super(64, 16);
        this.b = new int[4];
        this.f245c = new int[4];
        this.d = new int[16];
        a();
    }

    static {
        int[] iArr = new int[64];
        for (int i = 0; i < 64; i++) {
            iArr[i] = (int) (4294967296L * Math.abs(Math.sin(i + 1.0d)));
        }
        f = iArr;
    }

    @Override // c.a.encryption.Hasher
    public void a() {
        int[] iArr = this.b;
        iArr[0] = 1732584193;
        iArr[1] = (int) 4023233417L;
        iArr[2] = (int) 2562383102L;
        iArr[3] = 271733878;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0087  */
    @Override // c.a.encryption.Hasher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(byte[] r12) {
        /*
            Method dump skipped, instructions count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.a.encryption.MD5.b(byte[]):void");
    }

    @Override // c.a.encryption.Hasher
    public byte[] a(long j) {
        long j2 = 8;
        long c2 = ((j + j2) / getD()) + 1;
        long j3 = j2 * j;
        int c3 = (int) ((c2 * getD()) - j);
        byte[] bArr = new byte[c3];
        bArr[0] = (byte) 128;
        for (int i = 0; i < 8; i++) {
            bArr[(c3 - 8) + i] = (byte) (j3 >>> (i * 8));
        }
        return bArr;
    }

    @Override // c.a.encryption.Hasher
    public void c(byte[] bArr) {
        l.d(bArr, "out");
        for (int i = 0; i < 16; i++) {
            bArr[i] = (byte) (this.b[i / 4] >>> ((i % 4) * 8));
        }
    }
}
