package com.bytedance.android.tools.a;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.tools.a.a.b;
import com.bytedance.android.tools.a.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MappedStorage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h implements com.bytedance.android.tools.a.f {
    static int a = 32768;
    static int b = 8192;
    private volatile int c;
    private volatile int d;
    private volatile MappedByteBuffer e;
    private final Map<String, a> f;
    private final FileChannel g;
    private final RandomAccessFile h;
    private final boolean i;
    private final c j;
    private final c k;
    private final f.a l;
    private final com.bytedance.android.tools.a.a.c m;
    private final com.bytedance.android.tools.a.a.a n;
    private final com.bytedance.android.tools.a.a.b o;
    private final com.bytedance.android.tools.a.c p;
    private final ThreadLocal<byte[]> q;
    private b r;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MappedStorage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {
        void a(String str, a aVar);

        void b(String str, a aVar);
    }

    /* compiled from: MappedStorage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private interface c {
        void a();

        void b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(String str, boolean z, f.a aVar) throws IOException {
        f.a aVar2 = (f.a) ZeusTransformUtils.wrapperContextForParams(aVar, f.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = 16;
        this.d = -1;
        this.f = new LinkedHashMap();
        this.m = new com.bytedance.android.tools.a.a.c();
        this.n = new com.bytedance.android.tools.a.a.a();
        this.o = new com.bytedance.android.tools.a.a.b();
        this.p = new com.bytedance.android.tools.a.c();
        this.q = new ThreadLocal<byte[]>() { // from class: com.bytedance.android.tools.a.h.1
            @Override // java.lang.ThreadLocal
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public byte[] initialValue() {
                return new byte[h.b];
            }
        };
        this.r = new b() { // from class: com.bytedance.android.tools.a.h.3
            @Override // com.bytedance.android.tools.a.h.b
            public void a(String str2, a aVar3) {
                h.this.f.put(str2, aVar3);
                h.this.l.d(str2);
            }

            @Override // com.bytedance.android.tools.a.h.b
            public void b(String str2, a aVar3) {
                h.this.f.remove(str2);
                h.this.l.d(str2);
            }
        };
        this.i = z;
        this.l = aVar2;
        File file = new File(str + ".mapped.data");
        if (!file.exists()) {
            file.createNewFile();
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        this.h = randomAccessFile;
        FileChannel channel = randomAccessFile.getChannel();
        this.g = channel;
        this.e = channel.map(FileChannel.MapMode.READ_WRITE, 0L, channel.size() > 0 ? (int) channel.size() : a);
        if (z) {
            this.j = new e(channel);
            this.k = new f(channel);
        } else {
            ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
            this.j = new g(reentrantReadWriteLock);
            this.k = new C0032h(reentrantReadWriteLock);
        }
        this.j.a();
        a(true);
        this.j.b();
    }

    @Override // com.bytedance.android.tools.a.f
    public void a() {
        j.a(this.e);
        try {
            this.g.close();
        } catch (Exception e2) {
            com.bytedance.android.tools.a.b.a("Failed to close dataFileChannel", e2);
        }
        try {
            this.h.close();
        } catch (Exception unused) {
            com.bytedance.android.tools.a.b.b("Failed to close dataRandomAccessFile");
        }
    }

    @Override // com.bytedance.android.tools.a.f
    public int a(String str, String str2) {
        this.k.a();
        try {
            this.o.a();
            this.o.b = str;
            this.o.c = 8;
            this.o.i = str2;
            return a(str, (byte) 1);
        } finally {
            this.k.b();
        }
    }

    @Override // com.bytedance.android.tools.a.f
    public int a(String str, List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.k.a();
        try {
            this.o.a();
            this.o.b = str;
            this.o.c = 10;
            this.o.k = list2;
            return a(str, (byte) 1);
        } finally {
            this.k.b();
        }
    }

    @Override // com.bytedance.android.tools.a.f
    public void b() {
        a(false);
    }

    @Override // com.bytedance.android.tools.a.f
    public com.bytedance.android.tools.a.a.b a(String str) {
        a aVar;
        this.j.a();
        try {
            try {
                if (this.i) {
                    a(false);
                }
                aVar = (a) ZeusTransformUtils.preCheckCast(this.f.get(str), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (Exception e2) {
                com.bytedance.android.tools.a.b.b("Failed to read local data!", e2);
            }
            if (aVar == null) {
                com.bytedance.android.tools.a.b.a("Item does not exist, key: " + str);
                return null;
            }
            return b.a.a(this.m.a(this.p.a(this.e, aVar.a, aVar.b)), this.o);
        } finally {
            this.j.b();
        }
    }

    @Override // com.bytedance.android.tools.a.f
    public void b(String str) {
        this.k.a();
        try {
            if (this.i) {
                a(false);
            }
            if (((a) ZeusTransformUtils.preCheckCast(this.f.remove(str), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                com.bytedance.android.tools.a.b.a("Tried to remove item doesn't exist, key: " + str);
                return;
            }
            this.o.a();
            this.o.b = str;
            this.o.c = 0;
            a(str, (byte) 0);
        } finally {
            this.k.b();
        }
    }

    private boolean a(boolean z, int i) {
        this.f.clear();
        final int[] iArr = new int[1];
        if (a(16, i, new b() { // from class: com.bytedance.android.tools.a.h.2
            @Override // com.bytedance.android.tools.a.h.b
            public void a(String str, a aVar) {
                h.this.f.put(str, aVar);
                int[] iArr2 = iArr;
                iArr2[0] = iArr2[0] + 1;
            }

            @Override // com.bytedance.android.tools.a.h.b
            public void b(String str, a aVar) {
                h.this.f.remove(str);
                int[] iArr2 = iArr;
                iArr2[0] = iArr2[0] + 1;
            }
        })) {
            iArr[0] = -1;
        }
        if ((iArr[0] == this.f.size() || !z) && iArr[0] != -1) {
            return false;
        }
        ByteBuffer allocate = ByteBuffer.allocate(this.e.capacity() - 16);
        this.e.position(16);
        byte[] array = allocate.array();
        Iterator<a> it = this.f.values().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            a aVar = (a) ZeusTransformUtils.preCheckCast(it.next(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.e.position(aVar.a - 16);
            this.e.get(array, i2, aVar.b + 16);
            aVar.a = i2 + 16 + 16;
            i2 += aVar.b + 16;
        }
        this.e.position(16);
        this.e.put(array, 0, allocate.capacity());
        this.c = i2 + 16;
        this.l.a();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0158, code lost:
    
        r5 = true;
        com.bytedance.android.tools.a.b.b("Broken entry info at " + r4 + "! Skipping all the rest...");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean a(int r19, int r20, com.bytedance.android.tools.a.h.b r21) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.tools.a.h.a(int, int, com.bytedance.android.tools.a.h$b):boolean");
    }

    private void a(boolean z) {
        byte[] c2 = c();
        this.e.position(0);
        this.e.get(c2, 0, 16);
        int i = 1;
        int i2 = ((c2[0] & 255) << 24) | ((c2[1] & 255) << 16) | ((c2[2] & 255) << 8) | (c2[3] & 255);
        int i3 = (c2[7] & 255) | ((c2[4] & 255) << 24) | ((c2[5] & 255) << 16) | ((c2[6] & 255) << 8);
        if (i2 <= 0 || i3 <= 0) {
            a(1, 16);
        } else {
            if (this.d < i2) {
                if (a(z, i3)) {
                    i = i2 + 1;
                    a(i, this.c);
                }
            } else if (this.c < i3) {
                a(this.c, i3, this.r);
            }
            i = i2;
        }
        this.d = i;
    }

    private void a(int i, int i2) {
        byte[] c2 = c();
        c2[0] = (byte) (i >>> 24);
        c2[1] = (byte) (i >>> 16);
        c2[2] = (byte) (i >>> 8);
        c2[3] = (byte) i;
        c2[4] = (byte) (i2 >>> 24);
        c2[5] = (byte) (i2 >>> 16);
        c2[6] = (byte) (i2 >>> 8);
        c2[7] = (byte) i2;
        this.e.position(0);
        this.e.put(c2, 0, 16);
    }

    private void a(int i) {
        int capacity = this.e.capacity();
        while (capacity < i) {
            capacity = (int) (capacity * 1.5f);
        }
        try {
            j.a(this.e);
            this.e = this.g.map(FileChannel.MapMode.READ_WRITE, 0L, capacity);
        } catch (Exception e2) {
            com.bytedance.android.tools.a.b.a("Failed to resize mapped buffer", e2);
        }
    }

    private int a(String str, byte b2) {
        byte[] c2 = c();
        if (this.i) {
            a(false);
        }
        a aVar = new a();
        int i = this.c;
        int a2 = b.a.a(this.o);
        aVar.b = a2;
        aVar.a = i + 16;
        int i2 = a2 + 16;
        if (i2 > c2.length) {
            c2 = new byte[i2];
        }
        b.a.a(this.n.a(c2, 16), this.o);
        long a3 = com.bytedance.android.tools.a.a.a(c2, 16, a2);
        c2[0] = (byte) (a2 >>> 24);
        c2[1] = (byte) (a2 >>> 16);
        c2[2] = (byte) (a2 >>> 8);
        c2[3] = (byte) a2;
        c2[4] = b2;
        c2[7] = -1;
        c2[6] = -1;
        c2[5] = -1;
        c2[8] = (byte) (a3 >>> 56);
        c2[9] = (byte) (a3 >>> 48);
        c2[10] = (byte) (a3 >>> 40);
        c2[11] = (byte) (a3 >>> 32);
        c2[12] = (byte) (a3 >>> 24);
        c2[13] = (byte) (a3 >>> 16);
        c2[14] = (byte) (a3 >>> 8);
        c2[15] = (byte) a3;
        if (this.e.capacity() < aVar.a + a2) {
            a(aVar.a + a2);
        }
        this.e.position(i);
        this.e.put(c2, 0, i2);
        this.c = i + i2;
        a(this.d, this.c);
        if (b2 == 1) {
            this.f.put(str, aVar);
        }
        return aVar.b;
    }

    private byte[] c() {
        return this.q.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MappedStorage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        volatile int a;
        volatile int b;

        a() {
        }

        a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    /* compiled from: MappedStorage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static final class g implements c {
        private ReentrantReadWriteLock a;

        private g(ReentrantReadWriteLock reentrantReadWriteLock) {
            this.a = reentrantReadWriteLock;
        }

        @Override // com.bytedance.android.tools.a.h.c
        public void a() {
            this.a.readLock().lock();
        }

        @Override // com.bytedance.android.tools.a.h.c
        public void b() {
            this.a.readLock().unlock();
        }
    }

    /* compiled from: MappedStorage.java */
    /* renamed from: com.bytedance.android.tools.a.h$h, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static final class C0032h implements c {
        private ReentrantReadWriteLock a;

        private C0032h(ReentrantReadWriteLock reentrantReadWriteLock) {
            this.a = reentrantReadWriteLock;
        }

        @Override // com.bytedance.android.tools.a.h.c
        public void a() {
            this.a.writeLock().lock();
        }

        @Override // com.bytedance.android.tools.a.h.c
        public void b() {
            this.a.writeLock().unlock();
        }
    }

    /* compiled from: MappedStorage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static abstract class d implements c {
        final ReentrantLock a = new ReentrantLock();
        final FileChannel b;
        FileLock c;

        abstract void c();

        d(FileChannel fileChannel) {
            this.b = fileChannel;
        }

        @Override // com.bytedance.android.tools.a.h.c
        public final void a() {
            this.a.lock();
            c();
        }

        @Override // com.bytedance.android.tools.a.h.c
        public final void b() {
            try {
                this.c.release();
            } catch (Exception e) {
                com.bytedance.android.tools.a.b.b("Failed to release FileLock", e);
            }
            this.a.unlock();
        }
    }

    /* compiled from: MappedStorage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static final class f extends d {
        f(FileChannel fileChannel) {
            super(fileChannel);
        }

        @Override // com.bytedance.android.tools.a.h.d
        void c() {
            try {
                this.c = this.b.lock();
            } catch (Exception e) {
                com.bytedance.android.tools.a.b.b("Failed to lock FileLock", e);
            }
        }
    }

    /* compiled from: MappedStorage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static final class e extends d {
        e(FileChannel fileChannel) {
            super(fileChannel);
        }

        @Override // com.bytedance.android.tools.a.h.d
        void c() {
            try {
                this.c = this.b.lock(0L, Long.MAX_VALUE, true);
            } catch (Exception e) {
                com.bytedance.android.tools.a.b.b("Failed to lock FileLock", e);
            }
        }
    }
}
