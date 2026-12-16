package com.ss.ugc.effectplatform.cache.disklrucache;

import c.a.b.c.g;
import c.a.d.a.f;
import c.a.d.a.h;
import c.a.d.a.i;
import c.a.d.a.j;
import c.a.d.a.k;
import c.a.d.a.m;
import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.ss.ugc.effectplatform.util.FileUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import kotlin.text.Regex;
import kotlin.text.n;

/* compiled from: DiskLruCache.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 E2\u00020\u0001:\u0004EFGHB3\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u000e\u0010'\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u0003J\b\u0010)\u001a\u00020*H\u0002J\u0006\u0010+\u001a\u00020*J\u001c\u0010,\u001a\u00020*2\n\u0010-\u001a\u00060.R\u00020\u00002\u0006\u0010/\u001a\u00020\u0013H\u0002J\u0006\u00100\u001a\u00020*J\u001e\u00101\u001a\b\u0018\u00010.R\u00020\u00002\u0006\u0010(\u001a\u00020\u00032\u0006\u00102\u001a\u00020\bH\u0002J\u0016\u00101\u001a\b\u0018\u00010.R\u00020\u00002\b\u0010(\u001a\u0004\u0018\u00010\u0003J\u0019\u00103\u001a\b\u0018\u000104R\u00020\u00002\b\u0010(\u001a\u0004\u0018\u00010\u0003H\u0086\u0002J\u0006\u00105\u001a\u00020\bJ\u0010\u00106\u001a\u00020\u00132\b\u0010(\u001a\u0004\u0018\u00010\u0003J\b\u00107\u001a\u00020*H\u0002J\b\u00108\u001a\u00020\u0013H\u0002J\u0006\u00109\u001a\u00020\u0013J\b\u0010:\u001a\u00020\u0013H\u0002J\b\u0010;\u001a\u00020*H\u0002J\u0006\u0010<\u001a\u00020*J\b\u0010=\u001a\u00020*H\u0002J\u0010\u0010>\u001a\u00020\u00132\u0006\u0010?\u001a\u00020\u0003H\u0002J\b\u0010@\u001a\u00020*H\u0002J\u0010\u0010A\u001a\u00020\u00132\b\u0010(\u001a\u0004\u0018\u00010\u0003J\u000e\u0010B\u001a\u00020*2\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010C\u001a\u00020*H\u0002J\u0010\u0010D\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u0003H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u00060\u000fj\u0002`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u00060\u001fR\u00020\u00000\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020\b0\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/ss/ugc/effectplatform/cache/disklrucache/DiskLruCache;", "", "directory", "", "appVersion", "", "valueCount", "maxSize", "", "iAllowListKeyRule", "Lcom/ss/ugc/effectplatform/cache/disklrucache/IAllowListKeyRule;", "(Ljava/lang/String;IIJLcom/ss/ugc/effectplatform/cache/disklrucache/IAllowListKeyRule;)V", "classLock", "Lbytekn/foundation/concurrent/lock/Lock;", "cleanUpRunnable", "Ljava/lang/Runnable;", "Lbytekn/foundation/concurrent/Runnable;", "closed", "Lbytekn/foundation/concurrent/SharedReference;", "", "executorService", "Lbytekn/foundation/concurrent/executor/AsyncExecutor;", "initialized", "journalBackupComponent", "Lbytekn/foundation/io/file/FilePathComponent;", "journalComponent", "journalTmpComponent", "journalWriter", "Lbytekn/foundation/io/file/KnFileWriter;", "lruEntries", "Lbytekn/foundation/collections/SharedMutableMap;", "Lcom/ss/ugc/effectplatform/cache/disklrucache/DiskLruCache$Entry;", "lruEntryKeys", "", "getLruEntryKeys", "()Ljava/util/Set;", "nextSequenceNumber", "redundantOpCount", "size", "addEntryToCache", "key", "checkNotClosed", "", "close", "completeEdit", "editor", "Lcom/ss/ugc/effectplatform/cache/disklrucache/DiskLruCache$Editor;", "success", "delete", "edit", "expectedSequenceNumber", MonitorConstants.CONNECT_TYPE_GET, "Lcom/ss/ugc/effectplatform/cache/disklrucache/DiskLruCache$Snapshot;", "getMaxSize", "has", "initialize", "isClosed", "isValid", "journalRebuildRequired", "processJournal", "reOpen", "readJournal", "readJournalLine", "line", "rebuildJournal", "remove", "setMaxSize", "trimToSize", "validateKey", "Companion", "Editor", "Entry", "Snapshot", "effect_base_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.b.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class DiskLruCache {
    public static final a a = new a(null);
    private static final Regex t = new Regex("[a-z0-9_-]{1,120}");
    private final h b;
    private final h c;

    /* renamed from: d, reason: collision with root package name */
    private final h f1093d;

    /* renamed from: e, reason: collision with root package name */
    private c.a.b.b<Long> f1094e;

    /* renamed from: f, reason: collision with root package name */
    private c.a.b.b<Integer> f1095f;

    /* renamed from: g, reason: collision with root package name */
    private c.a.b.b<m> f1096g;
    private final g h;
    private c.a.b.b<Boolean> i;
    private c.a.b.b<Boolean> j;
    private c.a.b.b<Long> k;
    private final c.a.a.b<String, c> l;
    private final c.a.b.b.a m;
    private final Runnable n;
    private final String o;
    private final int p;
    private final int q;
    private long r;
    private final IAllowListKeyRule s;

    private DiskLruCache(String str, int i, int i2, long j, IAllowListKeyRule iAllowListKeyRule) {
        IAllowListKeyRule iAllowListKeyRule2 = (IAllowListKeyRule) ZeusTransformUtils.wrapperContextForParams(iAllowListKeyRule, IAllowListKeyRule.class, "com.byted.broadcast.lite");
        this.o = str;
        this.p = i;
        this.q = i2;
        this.r = j;
        this.s = iAllowListKeyRule2;
        this.f1094e = new c.a.b.b<>(0L);
        this.f1095f = new c.a.b.b<>(0);
        this.f1096g = new c.a.b.b<>((Object) null);
        this.h = new g();
        this.i = new c.a.b.b<>(false);
        this.j = new c.a.b.b<>(false);
        this.k = new c.a.b.b<>(0L);
        this.l = new c.a.a.b<>(false, 1, (kotlin.jvm.internal.g) null);
        this.m = new c.a.b.b.a();
        this.n = (Runnable) ZeusTransformUtils.preCheckCast(new e(), Runnable.class, "com.byted.broadcast.lite");
        h a2 = new h(str).a("journal");
        if (a2 == null) {
            l.a();
        }
        this.b = a2;
        h a3 = new h(str).a("journal.tmp");
        if (a3 == null) {
            l.a();
        }
        this.c = a3;
        h a4 = new h(str).a("journal.bkp");
        if (a4 == null) {
            l.a();
        }
        this.f1093d = a4;
    }

    public /* synthetic */ DiskLruCache(String str, int i, int i2, long j, IAllowListKeyRule iAllowListKeyRule, kotlin.jvm.internal.g gVar) {
        this(str, i, i2, j, (IAllowListKeyRule) ZeusTransformUtils.wrapperContextForParams(iAllowListKeyRule, IAllowListKeyRule.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: DiskLruCache.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J2\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00042\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ \u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020$H\u0002J\u000e\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006J\u000e\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/ss/ugc/effectplatform/cache/disklrucache/DiskLruCache$Companion;", "", "()V", "ANY_SEQUENCE_NUMBER", "", "CLEAN", "", "DIRTY", "JOURNAL_FILE", "JOURNAL_FILE_BACKUP", "JOURNAL_FILE_TEMP", "LEGAL_KEY_PATTERN", "Lkotlin/text/Regex;", "MAGIC", "READ", "REMOVE", "STRING_KEY_PATTERN", "TAG", "VERSION_1", "deleteIfExists", "", "file", "Lbytekn/foundation/io/file/FilePathComponent;", "open", "Lcom/ss/ugc/effectplatform/cache/disklrucache/DiskLruCache;", "directory", "appVersion", "", "valueCount", "maxSize", "iAllowListKeyRule", "Lcom/ss/ugc/effectplatform/cache/disklrucache/IAllowListKeyRule;", "renameTo", "from", "to", "deleteDestination", "", "toDiskLruCacheKey", "fileName", "toDiskLruCacheKeyPattern", "pattern", "effect_base_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.b.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final DiskLruCache a(String directory, int i, int i2, long j, IAllowListKeyRule iAllowListKeyRule) {
            h a;
            IAllowListKeyRule iAllowListKeyRule2 = (IAllowListKeyRule) ZeusTransformUtils.wrapperContextForParams(iAllowListKeyRule, IAllowListKeyRule.class, "com.byted.broadcast.lite");
            l.d(directory, "directory");
            if (j <= 0) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("maxSize <= 0"), Throwable.class, "com.byted.broadcast.lite"));
            }
            if (i2 <= 0) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("valueCount <= 0"), Throwable.class, "com.byted.broadcast.lite"));
            }
            if (!c.a.d.a.d.a.f(directory)) {
                c.a.d.a.d.a.a(directory, true);
            }
            h a2 = new h(directory).a("journal.bkp");
            if (a2 != null && c.a.d.a.d.a.c(a2) && (a = new h(directory).a("journal")) != null && c.a.d.a.d.a.c(a)) {
                if (c.a.d.a.d.a.c(a)) {
                    c.a.d.a.d.a.d(a2);
                } else {
                    DiskLruCache.a.a(a2, a, false);
                }
            }
            DiskLruCache diskLruCache = new DiskLruCache(directory, i, i2, j, iAllowListKeyRule2, null);
            if (c.a.d.a.d.a.c(diskLruCache.b)) {
                try {
                    diskLruCache.e();
                    diskLruCache.f();
                    diskLruCache.i.a(true);
                    return diskLruCache;
                } catch (Exception e2) {
                    c.a.e.b.a(c.a.e.b.a, "DiskLruCache", "DiskLruCache " + directory + " is corrupt: " + e2.getMessage() + ", removing", (Throwable) null, 4, (Object) null);
                    diskLruCache.delete();
                }
            }
            c.a.d.a.d.a.a(directory, true);
            DiskLruCache diskLruCache2 = new DiskLruCache(directory, i, i2, j, iAllowListKeyRule2, null);
            diskLruCache2.g();
            return diskLruCache2;
        }

        public final String a(String fileName) {
            l.d(fileName, "fileName");
            char[] cArr = new char[fileName.length()];
            int length = ((CharSequence) ZeusTransformUtils.preCheckCast(fileName, CharSequence.class, "com.byted.broadcast.lite")).length();
            for (int i = 0; i < length; i++) {
                cArr[i] = fileName.charAt(i);
                char c = cArr[i];
                if (c != '_' && c != '-' && ((c < 'a' || c > 'z') && (c < '0' || c > '9'))) {
                    cArr[i] = '_';
                }
            }
            return new String(cArr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(h hVar, h hVar2, boolean z) {
            if (z) {
                ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a(hVar2);
            }
            if (c.a.d.a.d.a.a(hVar, hVar2)) {
                return;
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new j("rename file exception occur, from = " + hVar + ",to = " + hVar2), Throwable.class, "com.byted.broadcast.lite"));
        }

        private final void a(h hVar) {
            if (!c.a.d.a.d.a.c(hVar) || c.a.d.a.d.a.d(hVar)) {
                return;
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new j("delete file exception occur,file = " + hVar), Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: DiskLruCache.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00060\u0001j\u0002`\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"com/ss/ugc/effectplatform/cache/disklrucache/DiskLruCache$cleanUpRunnable$1", "Ljava/lang/Runnable;", "Lbytekn/foundation/concurrent/Runnable;", "run", "", "effect_base_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.b.a.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g gVar = DiskLruCache.this.h;
            gVar.a();
            try {
                if (((Boolean) ZeusTransformUtils.preCheckCast(DiskLruCache.this.j.a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || (!((Boolean) ZeusTransformUtils.preCheckCast(DiskLruCache.this.i.a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue())) {
                    return;
                }
                DiskLruCache.this.h();
                if (DiskLruCache.this.i()) {
                    DiskLruCache.this.g();
                    DiskLruCache.this.f1095f.a(0);
                }
                ab abVar = ab.a;
            } finally {
                gVar.b();
            }
        }
    }

    public final Set<String> a() {
        g gVar = this.h;
        gVar.a();
        try {
            return s.n((Iterable) ZeusTransformUtils.preCheckCast(new LinkedHashSet((Collection) ZeusTransformUtils.preCheckCast(this.l.keySet(), Collection.class, "com.byted.broadcast.lite")), Iterable.class, "com.byted.broadcast.lite"));
        } finally {
            gVar.b();
        }
    }

    public final boolean b() {
        return c.a.d.a.d.a.f(this.o) && c.a.d.a.d.a.c(this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        c.a.d.a.c e2 = c.a.d.a.d.a.e(this.b);
        if (e2 != null) {
            StrictLineReader strictLineReader = new StrictLineReader(e2, 0, c.a.d.a.b.b, 2, null);
            try {
                try {
                    String a2 = strictLineReader.a();
                    String a3 = strictLineReader.a();
                    String a4 = strictLineReader.a();
                    String a5 = strictLineReader.a();
                    String a6 = strictLineReader.a();
                    if ((!l.a((Object) "libcore.io.DiskLruCache", (Object) a2)) || (!l.a((Object) "1", (Object) a3)) || (!l.a((Object) String.valueOf(this.p), (Object) a4)) || (!l.a((Object) String.valueOf(this.q), (Object) a5)) || (!l.a((Object) a6, (Object) ""))) {
                        throw ((Throwable) ZeusTransformUtils.preCheckCast(new j("unexpected journal header: [" + a2 + ", " + a3 + ", " + a5 + ", " + a6 + "]"), Throwable.class, "com.byted.broadcast.lite"));
                    }
                    int i = 0;
                    while (true) {
                        try {
                            String a7 = strictLineReader.a();
                            if (a7 == null || !f(a7)) {
                                break;
                            } else {
                                i++;
                            }
                        } catch (Exception unused) {
                        }
                    }
                    this.f1095f.a(Integer.valueOf(i - this.l.size()));
                    if (strictLineReader.c()) {
                        g();
                    } else {
                        c.a.b.b<m> bVar = this.f1096g;
                        c.a.d.a.g a8 = c.a.d.a.d.a.a(this.b, true);
                        if (a8 == null) {
                            l.a();
                        }
                        c.a.b.c.a(bVar, new c.a.d.a.l(a8, c.a.d.a.b.b));
                    }
                } catch (Exception e3) {
                    throw ((Throwable) ZeusTransformUtils.preCheckCast(e3, Throwable.class, "com.byted.broadcast.lite"));
                }
            } finally {
                c.a.d.a.d.a.a((k) ZeusTransformUtils.preCheckCast(strictLineReader, k.class, "com.byted.broadcast.lite"));
            }
        }
    }

    private final boolean f(String str) {
        String substring;
        int a2 = n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), ' ', 0, false, 6, (Object) null);
        if (a2 == -1) {
            return false;
        }
        int i = a2 + 1;
        int a3 = n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), ' ', i, false, 4, (Object) null);
        if (a3 == -1) {
            if (str != null) {
                substring = str.substring(i);
                l.b(substring, "(this as java.lang.String).substring(startIndex)");
                if (a2 == 6 && n.b(str, "REMOVE", false, 2, (Object) null)) {
                    this.l.remove(substring);
                    return true;
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
        } else if (str != null) {
            substring = str.substring(i, a3);
            l.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        } else {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        c cVar = (c) ZeusTransformUtils.preCheckCast(this.l.get(substring), c.class, "com.byted.broadcast.lite");
        if (cVar == null) {
            cVar = new c(this, substring);
            ((Map) ZeusTransformUtils.preCheckCast(this.l, Map.class, "com.byted.broadcast.lite")).put(substring, cVar);
        }
        if (a3 != -1 && a2 == 5 && n.b(str, "CLEAN", false, 2, (Object) null)) {
            int i2 = a3 + 1;
            if (str != null) {
                String substring2 = str.substring(i2);
                l.b(substring2, "(this as java.lang.String).substring(startIndex)");
                Object[] array = ((Collection) ZeusTransformUtils.preCheckCast(n.b((CharSequence) ZeusTransformUtils.preCheckCast(substring2, CharSequence.class, "com.byted.broadcast.lite"), new String[]{" "}, false, 0, 6, (Object) null), Collection.class, "com.byted.broadcast.lite")).toArray(new String[0]);
                if (array != null) {
                    cVar.b().a(true);
                    cVar.c().a((Object) null);
                    cVar.a((String[]) array);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
        } else if (a3 == -1 && a2 == 5 && n.b(str, "DIRTY", false, 2, (Object) null)) {
            cVar.c().a(new b(this, cVar));
        } else if (a3 != -1 || a2 != 4 || !n.b(str, "READ", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        c.a.d.a.d.a.d(this.c);
        Iterator it = this.l.values().iterator();
        while (it.hasNext()) {
            c cVar = (c) ZeusTransformUtils.preCheckCast(it.next(), c.class, "com.byted.broadcast.lite");
            int i = 0;
            if (cVar.c().a() == null) {
                int i2 = this.q;
                while (i < i2) {
                    c.a.b.b<Long> bVar = this.f1094e;
                    bVar.a(Long.valueOf(((Number) ZeusTransformUtils.preCheckCast(bVar.a(), Number.class, "com.byted.broadcast.lite")).longValue() + ((Number) ZeusTransformUtils.preCheckCast(cVar.a().get(i), Number.class, "com.byted.broadcast.lite")).longValue()));
                    i++;
                }
            } else {
                cVar.c().a((Object) null);
                int i3 = this.q;
                while (i < i3) {
                    FileUtils.a.delete(cVar.a(i));
                    FileUtils.a.delete(cVar.b(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        c.a.d.a.g a2;
        g gVar = this.h;
        gVar.a();
        try {
            if (((m) ZeusTransformUtils.preCheckCast(this.f1096g.a(), m.class, "com.byted.broadcast.lite")) != null) {
            }
            try {
                a2 = c.a.d.a.d.a(c.a.d.a.d.a, this.c, false, 2, (Object) null);
            } catch (Exception unused) {
                c.a.d.a.d.a.b(this.c);
                a2 = c.a.d.a.d.a(c.a.d.a.d.a, this.c, false, 2, (Object) null);
            }
            if (a2 != null) {
                m mVar = (m) ZeusTransformUtils.preCheckCast(new c.a.d.a.l(a2, c.a.d.a.b.b), m.class, "com.byted.broadcast.lite");
                try {
                    mVar.a("libcore.io.DiskLruCache");
                    mVar.a("\n");
                    mVar.a("1");
                    mVar.a("\n");
                    mVar.a(String.valueOf(this.p));
                    mVar.a("\n");
                    mVar.a(String.valueOf(this.q));
                    mVar.a("\n");
                    mVar.a("\n");
                    Iterator it = this.l.values().iterator();
                    while (it.hasNext()) {
                        c cVar = (c) ZeusTransformUtils.preCheckCast(it.next(), c.class, "com.byted.broadcast.lite");
                        if (cVar.c().a() != null) {
                            mVar.a("DIRTY " + cVar.getF1101f() + '\n');
                        } else {
                            mVar.a("CLEAN " + cVar.getF1101f() + cVar.e() + '\n');
                        }
                    }
                    mVar.b();
                    if (c.a.d.a.d.a.c(this.b)) {
                        a.a(this.b, this.f1093d, true);
                    }
                    a.a(this.c, this.b, false);
                    c.a.d.a.d.a.d(this.f1093d);
                    c.a.b.b<m> bVar = this.f1096g;
                    c.a.d.a.g a3 = c.a.d.a.d.a.a(this.b, true);
                    if (a3 == null) {
                        l.a();
                    }
                    c.a.b.c.a(bVar, new c.a.d.a.l(a3, c.a.d.a.b.b));
                    ab abVar = ab.a;
                } finally {
                    mVar.b();
                }
            }
        } finally {
            gVar.b();
        }
    }

    public final void delete() {
        c();
        if (FileUtils.a.delete(this.o)) {
            c.a.d.a.d.a.a(this.o, true);
        }
    }

    private final boolean g(String str) {
        return t.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
    }

    public final void c() {
        g gVar = this.h;
        gVar.a();
        try {
            if (((Boolean) ZeusTransformUtils.preCheckCast(this.i.a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !((Boolean) ZeusTransformUtils.preCheckCast(this.j.a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                Iterator it = new ArrayList(this.l.values()).iterator();
                while (it.hasNext()) {
                    b bVar = (b) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(it.next(), c.class, "com.byted.broadcast.lite")).c().a(), b.class, "com.byted.broadcast.lite");
                    if (bVar != null) {
                        bVar.c();
                    }
                }
                h();
                m mVar = (m) ZeusTransformUtils.preCheckCast(this.f1096g.a(), m.class, "com.byted.broadcast.lite");
                if (mVar != null) {
                    mVar.b();
                }
                c.a.b.c.a(this.f1096g, (Object) null);
                this.j.a(true);
                ab abVar = ab.a;
                return;
            }
            this.j.a(true);
        } finally {
            gVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        while (((Number) ZeusTransformUtils.preCheckCast(this.f1094e.a(), Number.class, "com.byted.broadcast.lite")).longValue() > this.r) {
            int size = this.l.size();
            int i = 0;
            Iterator it = this.l.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                IAllowListKeyRule iAllowListKeyRule = this.s;
                if (iAllowListKeyRule == null || !iAllowListKeyRule.a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"))) {
                    if (size - i < 10) {
                        a(d() * 2);
                    }
                    c((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"));
                } else {
                    i++;
                }
            }
        }
    }

    public final long d() {
        g gVar = this.h;
        gVar.a();
        try {
            return this.r;
        } finally {
            gVar.b();
        }
    }

    public final void a(long j) {
        g gVar = this.h;
        gVar.a();
        try {
            this.r = j;
            if (((Boolean) ZeusTransformUtils.preCheckCast(this.i.a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                this.m.execute(this.n);
            }
            ab abVar = ab.a;
        } finally {
            gVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(b bVar, boolean z) {
        Long b2;
        g gVar = this.h;
        gVar.a();
        try {
            c f1098e = bVar.getF1098e();
            if (!l.a((b) ZeusTransformUtils.preCheckCast(f1098e.c().a(), b.class, "com.byted.broadcast.lite"), bVar)) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(), Throwable.class, "com.byted.broadcast.lite"));
            }
            if (z && !((Boolean) ZeusTransformUtils.preCheckCast(f1098e.b().a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                int i = this.q;
                for (int i2 = 0; i2 < i; i2++) {
                    if (!((boolean[]) bVar.a().a())[i2]) {
                        bVar.c();
                        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Newly created entry didn't create value for index " + i2), Throwable.class, "com.byted.broadcast.lite"));
                    }
                    if (f1098e.b(i2) != null && !c.a.d.a.d.a.c(f1098e.b(i2))) {
                        bVar.c();
                        return;
                    }
                }
            }
            int i3 = this.q;
            for (int i4 = 0; i4 < i3; i4++) {
                h b3 = f1098e.b(i4);
                if (b3 != null) {
                    if (z) {
                        if (c.a.d.a.d.a.c(b3)) {
                            h a2 = f1098e.a(i4);
                            c.a.d.a.d.a.a(b3, a2);
                            long longValue = ((Number) ZeusTransformUtils.preCheckCast(f1098e.a().get(i4), Number.class, "com.byted.broadcast.lite")).longValue();
                            f a3 = c.a.d.a.d.a.a(a2);
                            long longValue2 = (a3 == null || (b2 = a3.b()) == null) ? 0L : b2.longValue();
                            f1098e.a().set(i4, Long.valueOf(longValue2));
                            c.a.b.b<Long> bVar2 = this.f1094e;
                            bVar2.a(Long.valueOf((((Number) ZeusTransformUtils.preCheckCast(bVar2.a(), Number.class, "com.byted.broadcast.lite")).longValue() - longValue) + longValue2));
                        }
                    } else {
                        FileUtils.a.delete(b3);
                    }
                }
            }
            c.a.b.b<Integer> bVar3 = this.f1095f;
            bVar3.a(Integer.valueOf(((Number) ZeusTransformUtils.preCheckCast(bVar3.a(), Number.class, "com.byted.broadcast.lite")).intValue() + 1));
            f1098e.c().a((Object) null);
            if (((Boolean) ZeusTransformUtils.preCheckCast(f1098e.b().a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() | z) {
                f1098e.b().a(true);
                m mVar = (m) ZeusTransformUtils.preCheckCast(this.f1096g.a(), m.class, "com.byted.broadcast.lite");
                if (mVar != null) {
                    mVar.a("CLEAN " + f1098e.getF1101f() + f1098e.e() + '\n');
                }
                if (z) {
                    c.a.b.b<Long> bVar4 = this.k;
                    bVar4.a(Long.valueOf(((Number) ZeusTransformUtils.preCheckCast(bVar4.a(), Number.class, "com.byted.broadcast.lite")).longValue() + 1));
                    f1098e.d().a(this.k.a());
                }
            } else {
                this.l.remove(f1098e.getF1101f());
                m mVar2 = (m) ZeusTransformUtils.preCheckCast(this.f1096g.a(), m.class, "com.byted.broadcast.lite");
                if (mVar2 != null) {
                    mVar2.a("REMOVE " + f1098e.getF1101f() + '\n');
                }
            }
            m mVar3 = (m) ZeusTransformUtils.preCheckCast(this.f1096g.a(), m.class, "com.byted.broadcast.lite");
            if (mVar3 != null) {
                mVar3.a();
            }
            if (((Number) ZeusTransformUtils.preCheckCast(this.f1094e.a(), Number.class, "com.byted.broadcast.lite")).longValue() > this.r || i()) {
                this.m.execute(this.n);
            }
            ab abVar = ab.a;
        } finally {
            gVar.b();
        }
    }

    public final boolean a(String key) {
        Long b2;
        l.d(key, "key");
        g gVar = this.h;
        gVar.a();
        try {
            l();
            if (!g(key)) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + key + "\""), Throwable.class, "com.byted.broadcast.lite"));
            }
            c cVar = (c) ZeusTransformUtils.preCheckCast(this.l.get(key), c.class, "com.byted.broadcast.lite");
            boolean z = false;
            if (cVar == null) {
                cVar = new c(this, key);
                ((Map) ZeusTransformUtils.preCheckCast(this.l, Map.class, "com.byted.broadcast.lite")).put(key, cVar);
            } else if (cVar.c().a() != null) {
                return false;
            }
            h a2 = cVar.a(0);
            if (c.a.d.a.d.a.c(a2)) {
                long longValue = ((Number) ZeusTransformUtils.preCheckCast(cVar.a().get(0), Number.class, "com.byted.broadcast.lite")).longValue();
                f a3 = c.a.d.a.d.a.a(a2);
                long longValue2 = (a3 == null || (b2 = a3.b()) == null) ? 0L : b2.longValue();
                if (a3 != null && a3.getType() == i.b) {
                    longValue2 = FileUtils.a.a(a2 != null ? a2.a() : null);
                }
                cVar.a().set(0, Long.valueOf(longValue2));
                c.a.b.b<Long> bVar = this.f1094e;
                bVar.a(Long.valueOf((((Number) ZeusTransformUtils.preCheckCast(bVar.a(), Number.class, "com.byted.broadcast.lite")).longValue() - longValue) + longValue2));
                c.a.b.b<Integer> bVar2 = this.f1095f;
                bVar2.a(Integer.valueOf(((Number) ZeusTransformUtils.preCheckCast(bVar2.a(), Number.class, "com.byted.broadcast.lite")).intValue() + 1));
                cVar.c().a((Object) null);
                cVar.b().a(true);
                m mVar = (m) ZeusTransformUtils.preCheckCast(this.f1096g.a(), m.class, "com.byted.broadcast.lite");
                if (mVar != null) {
                    mVar.a("CLEAN " + cVar.getF1101f() + cVar.e() + '\n');
                }
                c.a.b.b<Long> bVar3 = this.k;
                bVar3.a(Long.valueOf(((Number) ZeusTransformUtils.preCheckCast(bVar3.a(), Number.class, "com.byted.broadcast.lite")).longValue() + 1));
                cVar.d().a(this.k.a());
                m mVar2 = (m) ZeusTransformUtils.preCheckCast(this.f1096g.a(), m.class, "com.byted.broadcast.lite");
                if (mVar2 != null) {
                    mVar2.a();
                }
                if (((Number) ZeusTransformUtils.preCheckCast(this.f1094e.a(), Number.class, "com.byted.broadcast.lite")).longValue() > this.r || i()) {
                    this.m.execute(this.n);
                }
                z = true;
            } else {
                this.l.remove(cVar.getF1101f());
                m mVar3 = (m) ZeusTransformUtils.preCheckCast(this.f1096g.a(), m.class, "com.byted.broadcast.lite");
                if (mVar3 != null) {
                    mVar3.a("REMOVE " + cVar.getF1101f() + '\n');
                }
            }
            return z;
        } finally {
            gVar.b();
        }
    }

    public final boolean b(String str) {
        if (str == null) {
            return false;
        }
        g gVar = this.h;
        gVar.a();
        try {
            l();
            if (!g(str)) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\""), Throwable.class, "com.byted.broadcast.lite"));
            }
            c cVar = (c) ZeusTransformUtils.preCheckCast(this.l.get(str), c.class, "com.byted.broadcast.lite");
            if (cVar == null) {
                return false;
            }
            if (!((Boolean) ZeusTransformUtils.preCheckCast(cVar.b().a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                return false;
            }
            try {
                c.a.b.b<Integer> bVar = this.f1095f;
                bVar.a(Integer.valueOf(((Number) ZeusTransformUtils.preCheckCast(bVar.a(), Number.class, "com.byted.broadcast.lite")).intValue() + 1));
                m mVar = (m) ZeusTransformUtils.preCheckCast(this.f1096g.a(), m.class, "com.byted.broadcast.lite");
                if (mVar != null) {
                    mVar.a("READ " + str + '\n');
                }
                m mVar2 = (m) ZeusTransformUtils.preCheckCast(this.f1096g.a(), m.class, "com.byted.broadcast.lite");
                if (mVar2 != null) {
                    mVar2.a();
                }
                if (i()) {
                    this.m.execute(this.n);
                }
            } catch (Exception unused) {
            }
            return true;
        } finally {
            gVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean i() {
        return ((Number) ZeusTransformUtils.preCheckCast(this.f1095f.a(), Number.class, "com.byted.broadcast.lite")).intValue() >= 2000 && ((Number) ZeusTransformUtils.preCheckCast(this.f1095f.a(), Number.class, "com.byted.broadcast.lite")).intValue() >= this.l.size();
    }

    public final boolean c(String str) {
        if (str == null) {
            return false;
        }
        g gVar = this.h;
        gVar.a();
        try {
            j();
            l();
            if (!g(str)) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\""), Throwable.class, "com.byted.broadcast.lite"));
            }
            c cVar = (c) ZeusTransformUtils.preCheckCast(this.l.get(str), c.class, "com.byted.broadcast.lite");
            if (cVar != null && cVar.c().a() == null) {
                c.a.b.b<Integer> bVar = this.f1095f;
                bVar.a(Integer.valueOf(((Number) ZeusTransformUtils.preCheckCast(bVar.a(), Number.class, "com.byted.broadcast.lite")).intValue() + 1));
                m mVar = (m) ZeusTransformUtils.preCheckCast(this.f1096g.a(), m.class, "com.byted.broadcast.lite");
                if (mVar != null) {
                    mVar.a((CharSequence) ZeusTransformUtils.preCheckCast("REMOVE " + str + '\n', CharSequence.class, "com.byted.broadcast.lite"));
                }
                m mVar2 = (m) ZeusTransformUtils.preCheckCast(this.f1096g.a(), m.class, "com.byted.broadcast.lite");
                if (mVar2 != null) {
                    mVar2.a();
                }
                this.l.remove(str);
                int i = this.q;
                for (int i2 = 0; i2 < i; i2++) {
                    h a2 = cVar.a(i2);
                    try {
                        FileUtils.a.delete(a2);
                        c.a.b.b<Long> bVar2 = this.f1094e;
                        bVar2.a(Long.valueOf(((Number) ZeusTransformUtils.preCheckCast(bVar2.a(), Number.class, "com.byted.broadcast.lite")).longValue() - ((Number) ZeusTransformUtils.preCheckCast(cVar.a().get(i2), Number.class, "com.byted.broadcast.lite")).longValue()));
                        cVar.a().set(i2, 0L);
                    } catch (Exception unused) {
                        throw ((Throwable) ZeusTransformUtils.preCheckCast(new Exception("failed to delete " + a2), Throwable.class, "com.byted.broadcast.lite"));
                    }
                }
                if (i()) {
                    this.m.execute(this.n);
                }
                return true;
            }
            return false;
        } finally {
            gVar.b();
        }
    }

    private final void j() {
        if (((Boolean) ZeusTransformUtils.preCheckCast(this.i.a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return;
        }
        g gVar = this.h;
        gVar.a();
        try {
            if (c.a.d.a.d.a.c(this.f1093d)) {
                if (!c.a.d.a.d.a.c(this.b)) {
                    a.a(this.f1093d, this.b, false);
                } else if (c.a.d.a.d.a.d(this.f1093d) && c.a.d.a.d.a.c(this.f1093d)) {
                    throw ((Throwable) ZeusTransformUtils.preCheckCast(new j("failed to delete " + this.f1093d), Throwable.class, "com.byted.broadcast.lite"));
                }
            }
            if (c.a.d.a.d.a.c(this.b)) {
                try {
                    e();
                    f();
                    this.i.a(true);
                    return;
                } catch (j e2) {
                    c.a.e.b.a(c.a.e.b.a, "DiskLruCache", "DiskLruCache " + this.o + " is corrupt: " + e2.getMessage() + ", removing", (Throwable) null, 4, (Object) null);
                    try {
                        delete();
                        this.j.a(false);
                    } catch (Throwable th) {
                        this.j.a(false);
                        throw th;
                    }
                }
            }
            g();
            this.i.a(true);
            ab abVar = ab.a;
        } finally {
            gVar.b();
        }
    }

    private final boolean k() {
        return ((Boolean) ZeusTransformUtils.preCheckCast(this.j.a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    private final void l() {
        if (k()) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("cache is closed"), Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    public final d d(String str) {
        c.a.d.a.c cVar;
        if (str == null) {
            return null;
        }
        g gVar = this.h;
        gVar.a();
        try {
            j();
            l();
            if (!g(str)) {
                c(str);
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\""), Throwable.class, "com.byted.broadcast.lite"));
            }
            c cVar2 = (c) ZeusTransformUtils.preCheckCast(this.l.get(str), c.class, "com.byted.broadcast.lite");
            if (cVar2 == null) {
                return null;
            }
            if (!((Boolean) ZeusTransformUtils.preCheckCast(cVar2.b().a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                return null;
            }
            int i = this.q;
            c.a.d.a.c[] cVarArr = new c.a.d.a.c[i];
            h[] hVarArr = new h[i];
            for (int i2 = 0; i2 < i; i2++) {
                try {
                    hVarArr[i2] = cVar2.a(i2);
                    h hVar = hVarArr[i2];
                    if (hVar != null) {
                        cVarArr[i2] = c.a.d.a.d.a.e(hVar);
                    }
                } catch (Exception unused) {
                    for (int i3 = 0; i3 < this.q && (cVar = cVarArr[i3]) != null; i3++) {
                        c.a.d.a.d.a.a((k) ZeusTransformUtils.preCheckCast(cVar, k.class, "com.byted.broadcast.lite"));
                        if (cVar == null) {
                            break;
                        }
                    }
                    return null;
                }
            }
            c.a.b.b<Integer> bVar = this.f1095f;
            bVar.a(Integer.valueOf(((Number) ZeusTransformUtils.preCheckCast(bVar.a(), Number.class, "com.byted.broadcast.lite")).intValue() + 1));
            m mVar = (m) ZeusTransformUtils.preCheckCast(this.f1096g.a(), m.class, "com.byted.broadcast.lite");
            if (mVar != null) {
                mVar.a((CharSequence) ZeusTransformUtils.preCheckCast("READ " + str + '\n', CharSequence.class, "com.byted.broadcast.lite"));
            }
            if (i()) {
                this.m.execute(this.n);
            }
            return new d(this, str, ((Number) ZeusTransformUtils.preCheckCast(cVar2.d().a(), Number.class, "com.byted.broadcast.lite")).longValue(), hVarArr, cVarArr, s.c((Collection<Long>) ZeusTransformUtils.preCheckCast(cVar2.a(), Collection.class, "com.byted.broadcast.lite")));
        } finally {
            gVar.b();
        }
    }

    public final b e(String str) {
        if (str != null) {
            return a(str, -1L);
        }
        return null;
    }

    private final b a(String str, long j) {
        g gVar = this.h;
        gVar.a();
        try {
            j();
            l();
            if (!g(str)) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\""), Throwable.class, "com.byted.broadcast.lite"));
            }
            c cVar = (c) ZeusTransformUtils.preCheckCast(this.l.get(str), c.class, "com.byted.broadcast.lite");
            if (j != -1 && (cVar == null || ((Number) ZeusTransformUtils.preCheckCast(cVar.d().a(), Number.class, "com.byted.broadcast.lite")).longValue() != j)) {
                return null;
            }
            if (cVar == null) {
                cVar = new c(this, str);
                ((Map) ZeusTransformUtils.preCheckCast(this.l, Map.class, "com.byted.broadcast.lite")).put(str, cVar);
            } else if (cVar.c().a() != null) {
                c.a.e.b.a.a("DiskLruCache", "key: " + str + " is now in editing, return null!");
                return null;
            }
            b bVar = new b(this, cVar);
            cVar.c().a(bVar);
            m mVar = (m) ZeusTransformUtils.preCheckCast(this.f1096g.a(), m.class, "com.byted.broadcast.lite");
            if (mVar != null) {
                mVar.a("DIRTY " + str + '\n');
            }
            m mVar2 = (m) ZeusTransformUtils.preCheckCast(this.f1096g.a(), m.class, "com.byted.broadcast.lite");
            if (mVar2 != null) {
                mVar2.a();
            }
            return bVar;
        } finally {
            gVar.b();
        }
    }

    /* compiled from: DiskLruCache.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\f\u0010\u0012\u001a\b\u0018\u00010\u0013R\u00020\u0014J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020\u0017R\u0018\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u0018\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/ss/ugc/effectplatform/cache/disklrucache/DiskLruCache$Snapshot;", "Lbytekn/foundation/io/file/KnCloseable;", "key", "", "sequenceNumber", "", "cleanFiles", "", "Lbytekn/foundation/io/file/FilePathComponent;", "ins", "Lbytekn/foundation/io/file/FileInputStream;", "lengths", "", "(Lcom/ss/ugc/effectplatform/cache/disklrucache/DiskLruCache;Ljava/lang/String;J[Lbytekn/foundation/io/file/FilePathComponent;[Lbytekn/foundation/io/file/FileInputStream;[J)V", "[Lbytekn/foundation/io/file/FilePathComponent;", "[Lbytekn/foundation/io/file/FileInputStream;", "close", "", "edit", "Lcom/ss/ugc/effectplatform/cache/disklrucache/DiskLruCache$Editor;", "Lcom/ss/ugc/effectplatform/cache/disklrucache/DiskLruCache;", "getCleanFile", "index", "", "getInputStream", "getLength", "getString", "effect_base_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.b.a.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public final class d implements k {
        final /* synthetic */ DiskLruCache a;
        private final h[] b;
        private final c.a.d.a.c[] c;

        /* renamed from: d, reason: collision with root package name */
        private final long[] f1102d;

        /* renamed from: e, reason: collision with root package name */
        private final String f1103e;

        /* renamed from: f, reason: collision with root package name */
        private final long f1104f;

        public d(DiskLruCache diskLruCache, String key, long j, h[] cleanFiles, c.a.d.a.c[] ins, long[] lengths) {
            l.d(key, "key");
            l.d(cleanFiles, "cleanFiles");
            l.d(ins, "ins");
            l.d(lengths, "lengths");
            this.a = diskLruCache;
            this.f1103e = key;
            this.f1104f = j;
            this.b = cleanFiles;
            this.c = ins;
            this.f1102d = lengths;
        }

        public final c.a.d.a.c a(int i) {
            return this.c[i];
        }

        public final h b(int i) {
            return this.b[i];
        }

        public void b() {
            for (c.a.d.a.c cVar : this.c) {
                if (cVar != null) {
                    c.a.d.a.d.a.a((k) ZeusTransformUtils.preCheckCast(cVar, k.class, "com.byted.broadcast.lite"));
                }
            }
        }
    }

    /* compiled from: DiskLruCache.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u0012\u001a\u00020\u0003J\u001b\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030#H\u0002¢\u0006\u0002\u0010$J\u0019\u0010%\u001a\u00020&2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030#¢\u0006\u0002\u0010'R&\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0018\u00010\u0007R\u00020\b0\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\n\"\u0004\b\u0017\u0010\fR \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\f¨\u0006("}, d2 = {"Lcom/ss/ugc/effectplatform/cache/disklrucache/DiskLruCache$Entry;", "", "key", "", "(Lcom/ss/ugc/effectplatform/cache/disklrucache/DiskLruCache;Ljava/lang/String;)V", "currentEditor", "Lbytekn/foundation/concurrent/SharedReference;", "Lcom/ss/ugc/effectplatform/cache/disklrucache/DiskLruCache$Editor;", "Lcom/ss/ugc/effectplatform/cache/disklrucache/DiskLruCache;", "getCurrentEditor", "()Lbytekn/foundation/concurrent/SharedReference;", "setCurrentEditor", "(Lbytekn/foundation/concurrent/SharedReference;)V", "getKey", "()Ljava/lang/String;", "lengths", "Lbytekn/foundation/collections/SharedMutableList;", "", "getLengths", "()Lbytekn/foundation/collections/SharedMutableList;", "readable", "", "getReadable", "setReadable", "sequenceNumber", "getSequenceNumber", "setSequenceNumber", "getCleanFile", "Lbytekn/foundation/io/file/FilePathComponent;", "i", "", "getDirtyFile", "invalidLengths", "Lbytekn/foundation/io/file/IOException;", "strings", "", "([Ljava/lang/String;)Lbytekn/foundation/io/file/IOException;", "setLengths", "", "([Ljava/lang/String;)V", "effect_base_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.b.a.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public final class c {
        final /* synthetic */ DiskLruCache a;
        private final c.a.a.a<Long> b;
        private c.a.b.b<Boolean> c;

        /* renamed from: d, reason: collision with root package name */
        private c.a.b.b<b> f1099d;

        /* renamed from: e, reason: collision with root package name */
        private c.a.b.b<Long> f1100e;

        /* renamed from: f, reason: collision with root package name */
        private final String f1101f;

        public c(DiskLruCache diskLruCache, String key) {
            l.d(key, "key");
            this.a = diskLruCache;
            this.f1101f = key;
            this.b = new c.a.a.a<>(false, 1, (kotlin.jvm.internal.g) null);
            this.c = new c.a.b.b<>(false);
            this.f1099d = new c.a.b.b<>((Object) null);
            this.f1100e = new c.a.b.b<>(0L);
            int i = diskLruCache.q;
            for (int i2 = 0; i2 < i; i2++) {
                this.b.add(0L);
            }
        }

        /* renamed from: f, reason: from getter */
        public final String getF1101f() {
            return this.f1101f;
        }

        public final c.a.a.a<Long> a() {
            return this.b;
        }

        public final c.a.b.b<Boolean> b() {
            return this.c;
        }

        public final c.a.b.b<b> c() {
            return this.f1099d;
        }

        public final c.a.b.b<Long> d() {
            return this.f1100e;
        }

        public final String e() {
            StringBuilder sb = new StringBuilder();
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                long longValue = ((Number) ZeusTransformUtils.preCheckCast(it.next(), Number.class, "com.byted.broadcast.lite")).longValue();
                sb.append(' ');
                sb.append(longValue);
            }
            String sb2 = sb.toString();
            l.b(sb2, "result.toString()");
            return sb2;
        }

        public final void a(String[] strings) {
            l.d(strings, "strings");
            if (strings.length != this.a.q) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(b(strings), Throwable.class, "com.byted.broadcast.lite"));
            }
            try {
                int length = strings.length;
                for (int i = 0; i < length; i++) {
                    this.b.set(i, Long.valueOf(Long.parseLong(strings[i])));
                }
            } catch (NumberFormatException unused) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(b(strings), Throwable.class, "com.byted.broadcast.lite"));
            }
        }

        private final j b(String[] strArr) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new Exception("unexpected journal line: " + strArr), Throwable.class, "com.byted.broadcast.lite"));
        }

        public final h a(int i) {
            if (i == 0) {
                return new h(this.a.o).a(this.f1101f);
            }
            return new h(this.a.o).a(this.f1101f + '.' + i);
        }

        public final h b(int i) {
            if (i == 0) {
                return new h(this.a.o).a(this.f1101f + ".tmp");
            }
            return new h(this.a.o).a(this.f1101f + '.' + i + ".tmp");
        }
    }

    /* compiled from: DiskLruCache.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0018\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003R\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0011J\u0006\u0010\u0013\u001a\u00020\u0011J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u0017J\u0019\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u0015H\u0086\u0002R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0015\u0010\u0002\u001a\u00060\u0003R\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/ss/ugc/effectplatform/cache/disklrucache/DiskLruCache$Editor;", "", "entry", "Lcom/ss/ugc/effectplatform/cache/disklrucache/DiskLruCache$Entry;", "Lcom/ss/ugc/effectplatform/cache/disklrucache/DiskLruCache;", "(Lcom/ss/ugc/effectplatform/cache/disklrucache/DiskLruCache;Lcom/ss/ugc/effectplatform/cache/disklrucache/DiskLruCache$Entry;)V", "committed", "Lbytekn/foundation/concurrent/SharedReference;", "", "getEntry", "()Lcom/ss/ugc/effectplatform/cache/disklrucache/DiskLruCache$Entry;", "hasErrors", "written", "", "getWritten", "()Lbytekn/foundation/concurrent/SharedReference;", "abort", "", "abortUnlessCommitted", "commit", "getString", "", "index", "", "newInputStream", "Lbytekn/foundation/io/file/FileInputStream;", "newOutputStream", "Lbytekn/foundation/io/file/FileOutputStream;", "set", "value", "effect_base_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.b.a.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public final class b {
        final /* synthetic */ DiskLruCache a;
        private final c.a.b.b<boolean[]> b;
        private c.a.b.b<Boolean> c;

        /* renamed from: d, reason: collision with root package name */
        private c.a.b.b<Boolean> f1097d;

        /* renamed from: e, reason: collision with root package name */
        private final c f1098e;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiskLruCache.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "invoke", "com/ss/ugc/effectplatform/cache/disklrucache/DiskLruCache$Editor$newOutputStream$2$1"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.ss.ugc.effectplatform.b.a.a$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
        public static final class a extends Lambda implements Function0<ab> {
            final /* synthetic */ int b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(int i) {
                super(0);
                this.b = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* synthetic */ ab invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                b.this.c.a(true);
            }
        }

        public b(DiskLruCache diskLruCache, c entry) {
            l.d(entry, "entry");
            this.a = diskLruCache;
            this.f1098e = entry;
            this.b = new c.a.b.b<>(new boolean[diskLruCache.q]);
            this.c = new c.a.b.b<>(false);
            this.f1097d = new c.a.b.b<>(false);
        }

        /* renamed from: d, reason: from getter */
        public final c getF1098e() {
            return this.f1098e;
        }

        public final c.a.b.b<boolean[]> a() {
            return this.b;
        }

        public final c.a.d.a.g a(int i) {
            c.a.d.a.g a2;
            if (i >= 0 && i < this.a.q) {
                g gVar = this.a.h;
                gVar.a();
                try {
                    if (!l.a((b) ZeusTransformUtils.preCheckCast(this.f1098e.c().a(), b.class, "com.byted.broadcast.lite"), (b) ZeusTransformUtils.preCheckCast(this, b.class, "com.byted.broadcast.lite"))) {
                        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Check failed.".toString()), Throwable.class, "com.byted.broadcast.lite"));
                    }
                    if (!((Boolean) ZeusTransformUtils.preCheckCast(this.f1098e.b().a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                        boolean[] zArr = new boolean[this.a.q];
                        zArr[i] = true;
                        this.b.a(zArr);
                    }
                    h b = this.f1098e.b(i);
                    try {
                        a2 = c.a.d.a.d.a(c.a.d.a.d.a, b, false, 2, (Object) null);
                    } catch (Exception unused) {
                        c.a.d.a.d.a.a(this.a.o, true);
                        try {
                            a2 = c.a.d.a.d.a(c.a.d.a.d.a, b, false, 2, (Object) null);
                        } catch (Exception unused2) {
                            c.a.d.a.g gVar2 = (c.a.d.a.g) ZeusTransformUtils.preCheckCast(new EmptyFileOutputStream(), c.a.d.a.g.class, "com.byted.broadcast.lite");
                            gVar.b();
                            return gVar2;
                        }
                    }
                    if (a2 == null) {
                        l.a();
                    }
                    c.a.d.a.g gVar3 = (c.a.d.a.g) ZeusTransformUtils.preCheckCast(new FaultHidingOutputStream(a2, (Function0) ZeusTransformUtils.preCheckCast(new a(i), Function0.class, "com.byted.broadcast.lite")), c.a.d.a.g.class, "com.byted.broadcast.lite");
                    gVar.b();
                    return gVar3;
                } catch (Throwable th) {
                    gVar.b();
                    throw th;
                }
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException(("Expected index " + i + " to be greater than 0 and less than the maximum value count of " + this.a.q).toString()), Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void b() {
            if (((Boolean) ZeusTransformUtils.preCheckCast(this.c.a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                this.a.a(this, false);
                this.a.c(this.f1098e.getF1101f());
            } else {
                this.a.a(this, true);
            }
            this.f1097d.a(true);
        }

        public final void c() {
            this.a.a(this, false);
        }
    }
}
