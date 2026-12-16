package com.ss.ugc.effectplatform.cache.disklrucache;

import c.a.d.a.c;
import c.a.d.a.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: StrictLineReader.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u0006\u0010\u0011\u001a\u00020\u0010J\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/ss/ugc/effectplatform/cache/disklrucache/StrictLineReader;", "Lbytekn/foundation/io/file/KnCloseable;", "inputStream", "Lbytekn/foundation/io/file/FileInputStream;", "capacity", "", "contentEncoding", "Lbytekn/foundation/io/file/ContentEncoding;", "(Lbytekn/foundation/io/file/FileInputStream;ILbytekn/foundation/io/file/ContentEncoding;)V", "buf", "", "end", "pos", "close", "", "fillBuf", "", "hasUnterminatedLine", "readLine", "", "Companion", "effect_base_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.b.a.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class StrictLineReader implements k {
    public static final a a = new a(null);

    /* renamed from: g, reason: collision with root package name */
    private static final byte f1105g = (byte) 13;
    private static final byte h = (byte) 10;
    private byte[] b;
    private int c;

    /* renamed from: d, reason: collision with root package name */
    private int f1106d;

    /* renamed from: e, reason: collision with root package name */
    private final c f1107e;

    /* renamed from: f, reason: collision with root package name */
    private final c.a.d.a.b f1108f;

    public StrictLineReader(c inputStream, int i, c.a.d.a.b contentEncoding) {
        l.d(inputStream, "inputStream");
        l.d(contentEncoding, "contentEncoding");
        this.f1107e = inputStream;
        this.f1108f = contentEncoding;
        if (i <= 0) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("capacity <= 0"), Throwable.class, "com.byted.broadcast.lite"));
        }
        if (contentEncoding != c.a.d.a.b.b) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("Unsupported encoding!"), Throwable.class, "com.byted.broadcast.lite"));
        }
        this.b = new byte[i];
    }

    public /* synthetic */ StrictLineReader(c cVar, int i, c.a.d.a.b bVar, int i2, g gVar) {
        this(cVar, (i2 & 2) != 0 ? 8192 : i, bVar);
    }

    /* compiled from: StrictLineReader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/ss/ugc/effectplatform/cache/disklrucache/StrictLineReader$Companion;", "", "()V", "CR", "", "LF", "TAG", "", "effect_base_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.b.a.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public void b() {
        this.f1107e.b();
        this.b = (byte[]) null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x002b, code lost:
    
        if (r0[r3] == com.ss.ugc.effectplatform.cache.disklrucache.StrictLineReader.f1105g) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String a() {
        /*
            r7 = this;
            byte[] r0 = r7.b
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            if (r0 == 0) goto L7d
            int r2 = r7.c
            int r3 = r7.f1106d
            if (r2 < r3) goto L15
            boolean r2 = r7.e()
            if (r2 != 0) goto L15
            return r1
        L15:
            int r2 = r7.c
            int r3 = r7.f1106d
        L19:
            if (r2 >= r3) goto L3e
            r4 = r0[r2]
            byte r5 = com.ss.ugc.effectplatform.cache.disklrucache.StrictLineReader.h
            if (r4 != r5) goto L3b
            int r1 = r7.c
            if (r2 == r1) goto L2e
            int r3 = r2 + (-1)
            r4 = r0[r3]
            byte r5 = com.ss.ugc.effectplatform.cache.disklrucache.StrictLineReader.f1105g
            if (r4 != r5) goto L2e
            goto L2f
        L2e:
            r3 = r2
        L2f:
            int r3 = r3 - r1
            c.a.d.a.b r4 = r7.f1108f
            java.lang.String r0 = com.ss.ugc.effectplatform.f.a.a(r0, r1, r3, r4)
            int r2 = r2 + 1
            r7.c = r2
            return r0
        L3b:
            int r2 = r2 + 1
            goto L19
        L3e:
            com.ss.ugc.effectplatform.b.a.e$b r2 = new com.ss.ugc.effectplatform.b.a.e$b
            int r3 = r7.f1106d
            int r4 = r7.c
            int r3 = r3 - r4
            int r3 = r3 + 80
            r2.<init>(r3, r7)
        L4a:
            int r3 = r7.c
            int r4 = r7.f1106d
            int r4 = r4 - r3
            r2.a(r0, r3, r4)
            r3 = -1
            r7.f1106d = r3
            boolean r3 = r7.e()
            if (r3 != 0) goto L5c
            return r1
        L5c:
            int r3 = r7.c
            int r4 = r7.f1106d
        L60:
            if (r3 >= r4) goto L4a
            r5 = r0[r3]
            byte r6 = com.ss.ugc.effectplatform.cache.disklrucache.StrictLineReader.h
            if (r5 != r6) goto L7a
            int r1 = r7.c
            if (r3 == r1) goto L71
            int r4 = r3 - r1
            r2.a(r0, r1, r4)
        L71:
            int r3 = r3 + 1
            r7.c = r3
            java.lang.String r0 = r2.toString()
            return r0
        L7a:
            int r3 = r3 + 1
            goto L60
        L7d:
            java.lang.String r0 = ""
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.effectplatform.cache.disklrucache.StrictLineReader.a():java.lang.String");
    }

    /* compiled from: StrictLineReader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004¸\u0006\u0000"}, d2 = {"com/ss/ugc/effectplatform/cache/disklrucache/StrictLineReader$readLine$1$out$1", "Lbytekn/foundation/io/file/ByteArrayOutputStream;", "toString", "", "effect_base_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.b.a.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b extends c.a.d.a.a {
        final /* synthetic */ StrictLineReader b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i, StrictLineReader strictLineReader) {
            super(i);
            this.b = strictLineReader;
        }

        public String toString() {
            try {
                return com.ss.ugc.effectplatform.f.a.a(a(), 0, (b() <= 0 || a()[b() + (-1)] != StrictLineReader.f1105g) ? b() : b() - 1, this.b.f1108f);
            } catch (Exception e2) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new AssertionError(e2), Throwable.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public final boolean c() {
        return this.f1106d == -1;
    }

    private final boolean e() {
        byte[] bArr = this.b;
        if (bArr == null) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new Exception("buf is null!"), Throwable.class, "com.byted.broadcast.lite"));
        }
        if (bArr != null) {
            int a2 = this.f1107e.a(bArr, 0, bArr.length);
            if (a2 <= 0) {
                return false;
            }
            this.c = 0;
            this.f1106d = a2;
        }
        return true;
    }
}
