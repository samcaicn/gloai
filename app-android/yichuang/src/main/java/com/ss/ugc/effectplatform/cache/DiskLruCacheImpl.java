package com.ss.ugc.effectplatform.cache;

import c.a.b.b;
import c.a.b.c;
import c.a.b.c.g;
import c.a.d.a.d;
import c.a.d.a.k;
import c.a.d.a.n;
import com.ss.ugc.effectplatform.cache.disklrucache.DiskLruCache;
import com.ss.ugc.effectplatform.cache.disklrucache.IAllowListKeyRule;
import com.ss.ugc.effectplatform.exception.CurrentEditingException;
import com.ss.ugc.effectplatform.exception.MD5Exception;
import com.ss.ugc.effectplatform.util.FileUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ab;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;
import kotlin.p;

/* compiled from: DiskLruCacheImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 32\u00020\u0001:\u00013B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0016\u0010\u001a\u001a\b\u0018\u00010\u001bR\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u0003H\u0002J\u0010\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0003H\u0016J\b\u0010\u001e\u001a\u00020\u0019H\u0014J\u0012\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010\u001c\u001a\u00020\u0003H\u0016J\u0012\u0010!\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001c\u001a\u00020\u0003H\u0016J\u0010\u0010\"\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0003H\u0016J\u0012\u0010#\u001a\u00020\u00192\b\u0010$\u001a\u0004\u0018\u00010\u0003H\u0016J\u0018\u0010%\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010&\u001a\u00020 H\u0016J\u0018\u0010%\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u0003H\u0016Jv\u0010(\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00170)2\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010*\u001a\u00020 2\b\u0010+\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010,\u001a\u00020\b2:\b\u0002\u0010-\u001a4\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0013\u0012\u00110\b¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u0019\u0018\u00010.H\u0004Jv\u00102\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00170)2\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010&\u001a\u00020 2\b\u0010+\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010,\u001a\u00020\b2:\b\u0002\u0010-\u001a4\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0013\u0012\u00110\b¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u0019\u0018\u00010.H\u0004R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00118DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/ss/ugc/effectplatform/cache/DiskLruCacheImpl;", "Lcom/ss/ugc/effectplatform/cache/ICache;", "cacheDir", "", "appVersion", "", "valueCount", "maxSize", "", "allowListRule", "Lcom/ss/ugc/effectplatform/cache/disklrucache/IAllowListKeyRule;", "(Ljava/lang/String;IIJLcom/ss/ugc/effectplatform/cache/disklrucache/IAllowListKeyRule;)V", "getCacheDir", "()Ljava/lang/String;", "classLock", "Lbytekn/foundation/concurrent/lock/Lock;", "diskLruCache", "Lcom/ss/ugc/effectplatform/cache/disklrucache/DiskLruCache;", "getDiskLruCache", "()Lcom/ss/ugc/effectplatform/cache/disklrucache/DiskLruCache;", "diskLruCacheInternal", "Lbytekn/foundation/concurrent/SharedReference;", "checkDiskLruCache", "", "clear", "", "getSnapshot", "Lcom/ss/ugc/effectplatform/cache/disklrucache/DiskLruCache$Snapshot;", "key", "has", "onLruCacheCreate", "queryToStream", "Lbytekn/foundation/io/file/FileInputStream;", "queryToValue", "remove", "removePattern", "patternString", "save", "inputStream", "value", "writeInputStreamAsZipToDisk", "Lkotlin/Pair;", "modelStream", "expectMD5", "contentLength", "onProgressCallback", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "progress", "writeInputStreamToDisk", "Companion", "effect_base_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.b.c */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class DiskLruCacheImpl implements ICache {
    public static final a a = new a(null);
    private b<DiskLruCache> b;
    private final g c;

    /* renamed from: d */
    private final String f1109d;

    /* renamed from: e */
    private final int f1110e;

    /* renamed from: f */
    private final int f1111f;

    /* renamed from: g */
    private final long f1112g;
    private final IAllowListKeyRule h;

    public DiskLruCacheImpl(String cacheDir, int i, int i2, long j, IAllowListKeyRule iAllowListKeyRule) {
        IAllowListKeyRule iAllowListKeyRule2 = (IAllowListKeyRule) ZeusTransformUtils.wrapperContextForParams(iAllowListKeyRule, IAllowListKeyRule.class, "com.byted.broadcast.lite");
        l.d(cacheDir, "cacheDir");
        this.f1109d = cacheDir;
        this.f1110e = i;
        this.f1111f = i2;
        this.f1112g = j;
        this.h = iAllowListKeyRule2;
        this.b = new b<>((Object) null);
        this.c = new g();
    }

    /* renamed from: e, reason: from getter */
    public final String getF1109d() {
        return this.f1109d;
    }

    public /* synthetic */ DiskLruCacheImpl(String str, int i, int i2, long j, IAllowListKeyRule iAllowListKeyRule, int i3, kotlin.jvm.internal.g gVar) {
        this(str, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 1 : i2, j, (i3 & 16) != 0 ? (IAllowListKeyRule) ZeusTransformUtils.preCheckCast(null, IAllowListKeyRule.class, "com.byted.broadcast.lite") : (IAllowListKeyRule) ZeusTransformUtils.wrapperContextForParams(iAllowListKeyRule, IAllowListKeyRule.class, "com.byted.broadcast.lite"));
    }

    public final DiskLruCache c() {
        Object f2;
        DiskLruCache diskLruCache;
        g gVar = this.c;
        gVar.a();
        try {
            if (this.b.a() == null || (diskLruCache = (DiskLruCache) ZeusTransformUtils.preCheckCast(this.b.a(), DiskLruCache.class, "com.byted.broadcast.lite")) == null || !diskLruCache.b()) {
                a();
                try {
                    Result.a aVar = Result.a;
                    f2 = Result.f(DiskLruCache.a.a(this.f1109d, this.f1110e, this.f1111f, this.f1112g, this.h));
                } catch (Throwable th) {
                    Result.a aVar2 = Result.a;
                    f2 = Result.f(p.a(th));
                }
                Throwable c = Result.c(f2);
                if (c != null) {
                    c.a.e.b.a(c.a.e.b.a, "DiskLruCacheImpl", "DiskLruCache.open fails, ex: " + c, (Throwable) null, 4, (Object) null);
                }
                b<DiskLruCache> bVar = this.b;
                if (Result.b(f2)) {
                    f2 = null;
                }
                c.a(bVar, f2);
            }
            return (DiskLruCache) ZeusTransformUtils.preCheckCast(this.b.a(), DiskLruCache.class, "com.byted.broadcast.lite");
        } finally {
            gVar.b();
        }
    }

    @Override // com.ss.ugc.effectplatform.cache.ICache
    public long a(String key, String value) {
        n nVar;
        l.d(key, "key");
        l.d(value, "value");
        String a2 = DiskLruCache.a.a(key);
        DiskLruCache.b bVar = (DiskLruCache.b) ZeusTransformUtils.preCheckCast(null, DiskLruCache.b.class, "com.byted.broadcast.lite");
        n nVar2 = (n) ZeusTransformUtils.preCheckCast(null, n.class, "com.byted.broadcast.lite");
        try {
            try {
                DiskLruCache c = c();
                DiskLruCache.b e2 = c != null ? c.e(a2) : null;
                if (e2 != null) {
                    try {
                        nVar = new n(e2.a(0));
                    } catch (Exception e3) {
                        e = e3;
                    }
                    try {
                        byte[] a3 = com.ss.ugc.effectplatform.f.a.a(value);
                        nVar.a(a3, 0, a3.length);
                        nVar.c();
                        nVar.b();
                        e2.b();
                        nVar2 = nVar;
                    } catch (Exception e4) {
                        nVar2 = nVar;
                        e = e4;
                        bVar = e2;
                        c.a.e.b.a(c.a.e.b.a, "DiskLruCacheImpl", "save :" + e, (Throwable) null, 4, (Object) null);
                        if (bVar != null) {
                            try {
                                bVar.c();
                            } catch (Exception e5) {
                                c.a.e.b.a(c.a.e.b.a, "DiskLruCacheImpl", "abort :" + e5, (Throwable) null, 4, (Object) null);
                            }
                        }
                        if (nVar2 != null) {
                            try {
                                nVar2.b();
                            } catch (Exception unused) {
                            }
                        }
                        return 0L;
                    } catch (Throwable th) {
                        nVar2 = nVar;
                        th = th;
                        if (nVar2 != null) {
                            try {
                                nVar2.b();
                            } catch (Exception unused2) {
                            }
                        }
                        throw th;
                    }
                }
                long d2 = nVar2 != null ? nVar2.d() : 0L;
                if (nVar2 != null) {
                    try {
                        nVar2.b();
                    } catch (Exception unused3) {
                    }
                }
                return d2;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e6) {
            e = e6;
        }
    }

    public final boolean d() {
        return c() != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00c0, code lost:
    
        if (r5 == null) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00c3, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006e, code lost:
    
        r5.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006c, code lost:
    
        if (r5 != null) goto L98;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.ss.ugc.effectplatform.cache.ICache
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long a(java.lang.String r20, c.a.d.a.c r21) {
        /*
            r19 = this;
            r1 = r20
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.d(r1, r0)
            java.lang.String r0 = "inputStream"
            r3 = r21
            kotlin.jvm.internal.l.d(r3, r0)
            com.ss.ugc.effectplatform.b.a.a$a r0 = com.ss.ugc.effectplatform.cache.disklrucache.DiskLruCache.a
            java.lang.String r0 = r0.a(r1)
            java.lang.Class<com.ss.ugc.effectplatform.b.a.a$b> r2 = com.ss.ugc.effectplatform.cache.disklrucache.DiskLruCache.b.class
            r4 = 0
            java.lang.String r10 = "com.byted.broadcast.lite"
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r2, r10)
            com.ss.ugc.effectplatform.b.a.a$b r2 = (com.ss.ugc.effectplatform.cache.disklrucache.DiskLruCache.b) r2
            java.lang.Class<c.a.d.a.n> r5 = c.a.d.a.n.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r10)
            c.a.d.a.n r5 = (c.a.d.a.n) r5
            r11 = 0
            com.ss.ugc.effectplatform.b.a.a r6 = r19.c()     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L74
            if (r6 == 0) goto L33
            com.ss.ugc.effectplatform.b.a.a$b r4 = r6.e(r0)     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L74
        L33:
            r13 = r4
            if (r13 == 0) goto L66
            c.a.d.a.n r14 = new c.a.d.a.n     // Catch: java.lang.Exception -> L63 java.lang.Throwable -> L72
            r0 = 0
            c.a.d.a.g r0 = r13.a(r0)     // Catch: java.lang.Exception -> L63 java.lang.Throwable -> L72
            r14.<init>(r0)     // Catch: java.lang.Exception -> L63 java.lang.Throwable -> L72
            com.ss.ugc.effectplatform.util.k r2 = com.ss.ugc.effectplatform.util.FileUtils.a     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5f
            java.lang.Class<c.a.d.a.g> r0 = c.a.d.a.g.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r14, r0, r10)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5f
            r4 = r0
            c.a.d.a.g r4 = (c.a.d.a.g) r4     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5f
            r5 = 0
            r7 = 0
            r8 = 12
            r9 = 0
            r3 = r21
            com.ss.ugc.effectplatform.util.FileUtils.a(r2, r3, r4, r5, r7, r8, r9)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5f
            r13.b()     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5f
            r5 = r14
            goto L66
        L5b:
            r0 = move-exception
            r5 = r14
            goto Lc4
        L5f:
            r0 = move-exception
            r2 = r13
            r5 = r14
            goto L75
        L63:
            r0 = move-exception
            r2 = r13
            goto L75
        L66:
            if (r5 == 0) goto L6c
            long r11 = r5.d()     // Catch: java.lang.Exception -> L63 java.lang.Throwable -> L72
        L6c:
            if (r5 == 0) goto Lc3
        L6e:
            r5.b()     // Catch: java.lang.Exception -> Lc3
            goto Lc3
        L72:
            r0 = move-exception
            goto Lc4
        L74:
            r0 = move-exception
        L75:
            c.a.e.b r3 = c.a.e.b.a     // Catch: java.lang.Throwable -> L72
            java.lang.String r4 = "DiskLruCacheImpl"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L72
            r6.<init>()     // Catch: java.lang.Throwable -> L72
            java.lang.String r7 = "save key:"
            r6.append(r7)     // Catch: java.lang.Throwable -> L72
            r6.append(r1)     // Catch: java.lang.Throwable -> L72
            java.lang.String r1 = " exception"
            r6.append(r1)     // Catch: java.lang.Throwable -> L72
            java.lang.String r1 = r6.toString()     // Catch: java.lang.Throwable -> L72
            java.lang.Class<java.lang.Throwable> r6 = java.lang.Throwable.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r6, r10)     // Catch: java.lang.Throwable -> L72
            java.lang.Throwable r0 = (java.lang.Throwable) r0     // Catch: java.lang.Throwable -> L72
            r3.a(r4, r1, r0)     // Catch: java.lang.Throwable -> L72
            if (r2 == 0) goto Lc0
            r2.c()     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> La0
            goto Lc0
        La0:
            r0 = move-exception
            r1 = r0
            c.a.e.b r13 = c.a.e.b.a     // Catch: java.lang.Throwable -> L72
            java.lang.String r14 = "DiskLruCacheImpl"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L72
            r0.<init>()     // Catch: java.lang.Throwable -> L72
            java.lang.String r2 = "abort :"
            r0.append(r2)     // Catch: java.lang.Throwable -> L72
            r0.append(r1)     // Catch: java.lang.Throwable -> L72
            java.lang.String r15 = r0.toString()     // Catch: java.lang.Throwable -> L72
            r16 = 0
            r17 = 4
            r18 = 0
            c.a.e.b.a(r13, r14, r15, r16, r17, r18)     // Catch: java.lang.Throwable -> L72
        Lc0:
            if (r5 == 0) goto Lc3
            goto L6e
        Lc3:
            return r11
        Lc4:
            if (r5 == 0) goto Lc9
            r5.b()     // Catch: java.lang.Exception -> Lc9
        Lc9:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.effectplatform.cache.DiskLruCacheImpl.a(java.lang.String, c.a.d.a.c):long");
    }

    private final DiskLruCache.d a(String str) {
        String a2 = DiskLruCache.a.a(str);
        try {
            DiskLruCache c = c();
            if (c != null) {
                return c.d(a2);
            }
            return null;
        } catch (Exception e2) {
            c.a.e.b.a.a("DiskLruCacheImpl", "get key:" + str + " exception", (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
            return (DiskLruCache.d) ZeusTransformUtils.preCheckCast(null, DiskLruCache.d.class, "com.byted.broadcast.lite");
        }
    }

    @Override // com.ss.ugc.effectplatform.cache.ICache
    public String b(String key) {
        l.d(key, "key");
        c.a.d.a.c c = c(key);
        if (c != null) {
            return d.a(d.a, c, (c.a.d.a.b) null, 2, (Object) null);
        }
        return null;
    }

    public static /* synthetic */ Pair a(DiskLruCacheImpl diskLruCacheImpl, String str, c.a.d.a.c cVar, String str2, long j, Function2 function2, int i, Object obj) {
        Function2<? super Integer, ? super Long, ab> function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: writeInputStreamToDisk");
        }
        long j2 = (i & 8) != 0 ? 0L : j;
        if ((i & 16) != 0) {
            function22 = (Function2) ZeusTransformUtils.preCheckCast(null, Function2.class, "com.byted.broadcast.lite");
        }
        return diskLruCacheImpl.a(str, cVar, str2, j2, function22);
    }

    public final Pair<String, Boolean> a(String key, c.a.d.a.c inputStream, String str, long j, Function2<? super Integer, ? super Long, ab> function2) {
        Function2<? super Integer, ? super Long, ab> function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        l.d(key, "key");
        l.d(inputStream, "inputStream");
        DiskLruCache.b bVar = (DiskLruCache.b) ZeusTransformUtils.preCheckCast(null, DiskLruCache.b.class, "com.byted.broadcast.lite");
        n nVar = (n) ZeusTransformUtils.preCheckCast(null, n.class, "com.byted.broadcast.lite");
        try {
            try {
                DiskLruCache c = c();
                bVar = c != null ? c.e(key) : null;
                if (bVar != null) {
                    n nVar2 = new n(bVar.a(0));
                    try {
                        String b = FileUtils.a.b(inputStream, (c.a.d.a.g) ZeusTransformUtils.preCheckCast(nVar2, c.a.d.a.g.class, "com.byted.broadcast.lite"), j, function22);
                        if (l.a((Object) b, (Object) str)) {
                            bVar.b();
                            Pair<String, Boolean> pair = new Pair<>(this.f1109d + d.a.a() + key, true);
                            d.a.a((k) ZeusTransformUtils.preCheckCast(nVar2, k.class, "com.byted.broadcast.lite"));
                            return pair;
                        }
                        c.a.e.b.a(c.a.e.b.a, "DiskLruCacheImpl", "write: " + key + " md5 not match! expected md: " + str + ", actual md5: " + b, (Throwable) null, 4, (Object) null);
                        throw ((Throwable) ZeusTransformUtils.preCheckCast(new MD5Exception("write: " + key + " md5 not match! expected md: " + str + ", actual md5: " + b), Throwable.class, "com.byted.broadcast.lite"));
                    } catch (Exception e2) {
                        e = e2;
                        c.a.e.b.a.a("DiskLruCacheImpl", "write: " + key + " ioException", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
                        if (bVar != null) {
                            try {
                                bVar.c();
                            } catch (Exception unused) {
                            }
                        }
                        throw ((Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
                    } catch (Throwable th) {
                        th = th;
                        nVar = nVar2;
                        if (nVar != null) {
                            d.a.a((k) ZeusTransformUtils.preCheckCast(nVar, k.class, "com.byted.broadcast.lite"));
                        }
                        throw th;
                    }
                }
                c.a.e.b.a(c.a.e.b.a, "DiskLruCacheImpl", "editor in currently editing!, key: " + key, (Throwable) null, 4, (Object) null);
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new CurrentEditingException("editor in currently editing!, key: " + key), Throwable.class, "com.byted.broadcast.lite"));
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public static /* synthetic */ Pair b(DiskLruCacheImpl diskLruCacheImpl, String str, c.a.d.a.c cVar, String str2, long j, Function2 function2, int i, Object obj) {
        Function2<? super Integer, ? super Long, ab> function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: writeInputStreamAsZipToDisk");
        }
        long j2 = (i & 8) != 0 ? 0L : j;
        if ((i & 16) != 0) {
            function22 = (Function2) ZeusTransformUtils.preCheckCast(null, Function2.class, "com.byted.broadcast.lite");
        }
        return diskLruCacheImpl.b(str, cVar, str2, j2, function22);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x01de, code lost:
    
        if (r9 != null) goto L194;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x024d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.String, java.lang.Boolean> b(java.lang.String r25, c.a.d.a.c r26, java.lang.String r27, long r28, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Long, kotlin.ab> r30) {
        /*
            Method dump skipped, instructions count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.effectplatform.cache.DiskLruCacheImpl.b(java.lang.String, c.a.d.a.c, java.lang.String, long, kotlin.jvm.functions.Function2):kotlin.n");
    }

    @Override // com.ss.ugc.effectplatform.cache.ICache
    public c.a.d.a.c c(String key) {
        l.d(key, "key");
        DiskLruCache.d a2 = a(key);
        if (a2 != null) {
            return a2.a(0);
        }
        return null;
    }

    @Override // com.ss.ugc.effectplatform.cache.ICache
    public boolean d(String key) {
        l.d(key, "key");
        String a2 = DiskLruCache.a.a(key);
        try {
            DiskLruCache c = c();
            if (c != null) {
                return c.c(a2);
            }
            return false;
        } catch (Exception e2) {
            c.a.e.b.a.a("DiskLruCacheImpl", "remove key:" + key + " exception", (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
            return false;
        }
    }

    @Override // com.ss.ugc.effectplatform.cache.ICache
    public boolean e(String key) {
        l.d(key, "key");
        String a2 = DiskLruCache.a.a(key);
        DiskLruCache c = c();
        if (c != null) {
            return c.b(a2);
        }
        return false;
    }

    public void a() {
        c.a.e.b.a.a("DiskLruCacheImpl", this.f1109d + " is creating");
    }

    /* compiled from: DiskLruCacheImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/ss/ugc/effectplatform/cache/DiskLruCacheImpl$Companion;", "", "()V", "BUFFER_SIZE", "", "TAG", "", "effect_base_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.b.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
