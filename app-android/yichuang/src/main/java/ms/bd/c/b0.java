package ms.bd.c;

import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class b0 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a<A, B> {
        private final A a;
        private final B b;

        private a(A a, B b) {
            this.a = a;
            this.b = b;
        }

        public static <A, B> a<A, B> a(A a, B b) {
            return new a<>(a, b);
        }

        public A a() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite");
            A a = this.a;
            if (a == null) {
                if (aVar.a != null) {
                    return false;
                }
            } else if (!a.equals(aVar.a)) {
                return false;
            }
            B b = this.b;
            B b2 = aVar.b;
            return b == null ? b2 == null : b.equals(b2);
        }

        public int hashCode() {
            A a = this.a;
            int hashCode = ((a == null ? 0 : a.hashCode()) + 31) * 31;
            B b = this.b;
            return hashCode + (b != null ? b.hashCode() : 0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class b extends Exception {
        public b(String str) {
            super(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0060 A[Catch: all -> 0x00bb, TryCatch #2 {all -> 0x00bb, blocks: (B:11:0x0030, B:13:0x003a, B:14:0x005a, B:16:0x0060, B:19:0x006f, B:22:0x0076), top: B:10:0x0030 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map<java.lang.Integer, java.lang.String> a(java.lang.String r12) {
        /*
            java.lang.String r0 = "com.byted.broadcast.lite"
            boolean r1 = android.text.TextUtils.isEmpty(r12)
            r2 = 0
            if (r1 == 0) goto La
            return r2
        La:
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.io.RandomAccessFile r3 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> Lbd
            r4 = 16777217(0x1000001, float:2.350989E-38)
            r5 = 0
            r6 = 0
            java.lang.String r8 = "d80fc8"
            r9 = 1
            byte[] r9 = new byte[r9]     // Catch: java.lang.Throwable -> Lbd
            r10 = 0
            r11 = 103(0x67, float:1.44E-43)
            r9[r10] = r11     // Catch: java.lang.Throwable -> Lbd
            java.lang.Object r4 = ms.bd.c.l.a(r4, r5, r6, r8, r9)     // Catch: java.lang.Throwable -> Lbd
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r0)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> Lbd
            r3.<init>(r12, r4)     // Catch: java.lang.Throwable -> Lbd
            java.nio.channels.FileChannel r12 = r3.getChannel()     // Catch: java.lang.Throwable -> Lbb
            ms.bd.c.b0$a r12 = a(r12)     // Catch: java.lang.Throwable -> Lbb
            if (r12 == 0) goto Lc1
            java.lang.Object r12 = r12.a()     // Catch: java.lang.Throwable -> Lbb
            java.lang.Class<java.nio.ByteBuffer> r2 = java.nio.ByteBuffer.class
            java.lang.Object r12 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r12, r2, r0)     // Catch: java.lang.Throwable -> Lbb
            java.nio.ByteBuffer r12 = (java.nio.ByteBuffer) r12     // Catch: java.lang.Throwable -> Lbb
            java.util.Map r12 = a(r12)     // Catch: java.lang.Throwable -> Lbb
            java.lang.Class<java.util.LinkedHashMap> r2 = java.util.LinkedHashMap.class
            java.lang.Object r12 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r12, r2, r0)     // Catch: java.lang.Throwable -> Lbb
            java.util.LinkedHashMap r12 = (java.util.LinkedHashMap) r12     // Catch: java.lang.Throwable -> Lbb
            java.util.Set r12 = r12.entrySet()     // Catch: java.lang.Throwable -> Lbb
            java.util.Iterator r12 = r12.iterator()     // Catch: java.lang.Throwable -> Lbb
        L5a:
            boolean r2 = r12.hasNext()     // Catch: java.lang.Throwable -> Lbb
            if (r2 == 0) goto Lc1
            java.lang.Object r2 = r12.next()     // Catch: java.lang.Throwable -> Lbb
            java.lang.Class<java.util.Map$Entry> r4 = java.util.Map.Entry.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r4, r0)     // Catch: java.lang.Throwable -> Lbb
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> Lbb
            if (r2 != 0) goto L6f
            goto L5a
        L6f:
            java.lang.Object r4 = r2.getKey()     // Catch: java.lang.Throwable -> Lbb
            if (r4 != 0) goto L76
            goto L5a
        L76:
            java.lang.Object r4 = r2.getKey()     // Catch: java.lang.Throwable -> Lbb
            java.lang.Class<java.lang.Integer> r5 = java.lang.Integer.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r0)     // Catch: java.lang.Throwable -> Lbb
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Throwable -> Lbb
            int r4 = r4.intValue()     // Catch: java.lang.Throwable -> Lbb
            r5 = 1896449818(0x7109871a, float:6.810044E29)
            if (r4 != r5) goto L8c
            goto L5a
        L8c:
            java.lang.String r4 = new java.lang.String     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r5 = r2.getValue()     // Catch: java.lang.Throwable -> L5a
            java.lang.Class<java.nio.ByteBuffer> r6 = java.nio.ByteBuffer.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r0)     // Catch: java.lang.Throwable -> L5a
            java.nio.ByteBuffer r5 = (java.nio.ByteBuffer) r5     // Catch: java.lang.Throwable -> L5a
            byte[] r6 = r5.array()     // Catch: java.lang.Throwable -> L5a
            int r7 = r5.arrayOffset()     // Catch: java.lang.Throwable -> L5a
            int r8 = r5.position()     // Catch: java.lang.Throwable -> L5a
            int r8 = r8 + r7
            int r5 = r5.limit()     // Catch: java.lang.Throwable -> L5a
            int r7 = r7 + r5
            byte[] r5 = java.util.Arrays.copyOfRange(r6, r8, r7)     // Catch: java.lang.Throwable -> L5a
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r2 = r2.getKey()     // Catch: java.lang.Throwable -> L5a
            r1.put(r2, r4)     // Catch: java.lang.Throwable -> L5a
            goto L5a
        Lbb:
            r2 = r3
            goto Lbe
        Lbd:
        Lbe:
            if (r2 == 0) goto Lc4
            r3 = r2
        Lc1:
            r3.close()     // Catch: java.lang.Throwable -> Lc4
        Lc4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ms.bd.c.b0.a(java.lang.String):java.util.Map");
    }

    public static boolean a() {
        return a((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "bbe63c", new byte[]{112, 111, 27, 12, 14, 109, 117, 70, 48, 103, 125, 99, 19, 12, 24, 96, 111, 70, 32, 40, 71, 84, 56, 71, 24, 93, 111, 74, 32}), String.class, "com.byted.broadcast.lite"));
    }

    private static boolean a(String... strArr) {
        boolean z;
        boolean z2 = true;
        for (String str : strArr) {
            try {
                ZeusTransformUtils.forName(str, "com.byted.broadcast.lite");
                z = true;
            } catch (Throwable unused) {
                z = false;
            }
            z2 &= z;
            if (!z2) {
                break;
            }
        }
        return z2;
    }

    public static boolean b() {
        return a((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "630fa3", new byte[]{36, 62, 78, 92, 92, 61, 33, 23, 101, 55, 41, 50, 70, 92, 88, 54, 52, 31, 118, 57, 53, 58, 13, 17, 81, 54, 48, 92, 114, 50, 44, 60, 76, 28, 87, 48, 58, 0, 47, 5, 3, 26, 110, 29, 80, 45, 33, 29, 115, 3, 51, 56, 79, 1}), String.class, "com.byted.broadcast.lite"));
    }

    public static a<ByteBuffer, Long> a(FileChannel fileChannel) throws IOException, b {
        long size = fileChannel.size();
        if (size < 22) {
            throw new IOException((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "1a2849", new byte[]{113, 50}), String.class, "com.byted.broadcast.lite"));
        }
        long j = size - 22;
        long min = Math.min(j, 65535L);
        int i = 0;
        while (true) {
            long j2 = i;
            if (j2 > min) {
                throw new IOException((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "540a94", new byte[]{117, 102}), String.class, "com.byted.broadcast.lite"));
            }
            long j3 = j - j2;
            ByteBuffer allocate = ByteBuffer.allocate(4);
            fileChannel.position(j3);
            fileChannel.read(allocate);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            allocate.order(byteOrder);
            if (allocate.getInt(0) == 101010256) {
                ByteBuffer allocate2 = ByteBuffer.allocate(2);
                fileChannel.position(j3 + 20);
                fileChannel.read(allocate2);
                allocate2.order(byteOrder);
                short s = allocate2.getShort(0);
                if (s == i) {
                    ByteBuffer allocate3 = ByteBuffer.allocate(4);
                    allocate3.order(byteOrder);
                    fileChannel.position((fileChannel.size() - s) - 6);
                    fileChannel.read(allocate3);
                    long j4 = allocate3.getInt(0);
                    if (j4 < 32) {
                        throw new b((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "de72bf", new byte[]{44}), String.class, "com.byted.broadcast.lite"));
                    }
                    fileChannel.position(j4 - 24);
                    ByteBuffer allocate4 = ByteBuffer.allocate(24);
                    fileChannel.read(allocate4);
                    allocate4.order(byteOrder);
                    if (allocate4.getLong(8) == 2334950737559900225L && allocate4.getLong(16) == 3617552046287187010L) {
                        long j5 = allocate4.getLong(0);
                        if (j5 >= allocate4.capacity() && j5 <= 2147483639) {
                            int i2 = (int) (8 + j5);
                            long j6 = j4 - i2;
                            if (j6 >= 0) {
                                fileChannel.position(j6);
                                ByteBuffer allocate5 = ByteBuffer.allocate(i2);
                                fileChannel.read(allocate5);
                                allocate5.order(byteOrder);
                                if (allocate5.getLong(0) == j5) {
                                    return a.a(allocate5, Long.valueOf(j6));
                                }
                            }
                        }
                    }
                    return null;
                }
            }
            i++;
        }
    }

    public static Map<Integer, ByteBuffer> a(ByteBuffer byteBuffer) throws b {
        if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
            int capacity = byteBuffer.capacity() - 24;
            if (capacity < 8) {
                throw new IllegalArgumentException((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "8c91a7", new byte[]{125}), String.class, "com.byted.broadcast.lite"));
            }
            byteBuffer.capacity();
            if (capacity > byteBuffer.capacity()) {
                throw new IllegalArgumentException((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "6b3b0e", new byte[]{114}), String.class, "com.byted.broadcast.lite"));
            }
            int limit = byteBuffer.limit();
            int position = byteBuffer.position();
            try {
                byteBuffer.position(0);
                byteBuffer.limit(capacity);
                byteBuffer.position(8);
                ByteBuffer slice = byteBuffer.slice();
                slice.order(byteBuffer.order());
                byteBuffer.position(0);
                byteBuffer.limit(limit);
                byteBuffer.position(position);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (slice.hasRemaining()) {
                    if (slice.remaining() < 8) {
                        throw new b((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "cfe145", new byte[]{36}), String.class, "com.byted.broadcast.lite"));
                    }
                    long j = slice.getLong();
                    if (j < 4 || j > 2147483647L) {
                        throw new b((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "7248f3", new byte[]{113}), String.class, "com.byted.broadcast.lite"));
                    }
                    int i = (int) j;
                    int position2 = slice.position() + i;
                    if (i > slice.remaining()) {
                        throw new b((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "fbf2b8", new byte[]{47}), String.class, "com.byted.broadcast.lite"));
                    }
                    Integer valueOf = Integer.valueOf(slice.getInt());
                    int i2 = i - 4;
                    if (i2 < 0) {
                        throw new IllegalArgumentException((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "4eeb08", new byte[]{119}), String.class, "com.byted.broadcast.lite"));
                    }
                    int limit2 = slice.limit();
                    int position3 = slice.position();
                    int i3 = i2 + position3;
                    if (i3 < position3 || i3 > limit2) {
                        throw new BufferUnderflowException();
                    }
                    slice.limit(i3);
                    try {
                        ByteBuffer slice2 = slice.slice();
                        slice2.order(slice.order());
                        slice.position(i3);
                        slice.limit(limit2);
                        linkedHashMap.put(valueOf, slice2);
                        slice.position(position2);
                    } catch (Throwable th) {
                        slice.limit(limit2);
                        throw th;
                    }
                }
                return linkedHashMap;
            } catch (Throwable th2) {
                byteBuffer.position(0);
                byteBuffer.limit(limit);
                byteBuffer.position(position);
                throw th2;
            }
        }
        throw new IllegalArgumentException((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "3c97b5", new byte[]{115}), String.class, "com.byted.broadcast.lite"));
    }
}
