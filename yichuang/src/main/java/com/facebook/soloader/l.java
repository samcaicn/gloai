package com.facebook.soloader;

import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ClosedByInterruptException;

/* compiled from: MinElf.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class l {

    /* compiled from: MinElf.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum b {
        NOT_SO("not_so"),
        X86("x86"),
        ARM("armeabi-v7a"),
        X86_64("x86_64"),
        AARCH64("arm64-v8a"),
        OTHERS("others");

        private final String g;

        public static b valueOf(String str) {
            return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        b(String str) {
            this.g = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.g;
        }
    }

    private static String[] a(f fVar) throws IOException {
        int i = 0;
        while (true) {
            try {
                return b(fVar);
            } catch (ClosedByInterruptException e) {
                i++;
                if (i > 4) {
                    throw e;
                }
                Thread.interrupted();
                Log.e("MinElf", "retrying extract_DT_NEEDED due to ClosedByInterruptException", e);
                fVar.a();
            }
        }
    }

    public static String[] a(e eVar) throws IOException {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(eVar2, f.class)) {
            return a((f) ZeusTransformUtils.preCheckCast(eVar2, f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        return b(eVar2);
    }

    private static String[] b(e eVar) throws IOException {
        long j;
        String str;
        long j2;
        String str2;
        long c;
        long j3;
        long b2;
        long b3;
        long b4;
        long c2;
        long c3;
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        long c4 = c(eVar2, allocate, 0L);
        if (c4 != 1179403647) {
            throw new a("file is not ELF: 0x" + Long.toHexString(c4));
        }
        boolean z = e(eVar2, allocate, 4L) == 1;
        if (e(eVar2, allocate, 5L) == 2) {
            allocate.order(ByteOrder.BIG_ENDIAN);
        }
        long c5 = z ? c(eVar2, allocate, 28L) : b(eVar2, allocate, 32L);
        long d = z ? d(eVar2, allocate, 44L) : d(eVar2, allocate, 56L);
        int d2 = d(eVar2, allocate, z ? 42L : 54L);
        if (d == 65535) {
            long c6 = z ? c(eVar2, allocate, 32L) : b(eVar2, allocate, 40L);
            if (z) {
                c3 = c(eVar2, allocate, c6 + 28);
            } else {
                c3 = c(eVar2, allocate, c6 + 44);
            }
            d = c3;
        }
        long j4 = c5;
        long j5 = 0;
        while (true) {
            if (j5 >= d) {
                j = 0;
                break;
            }
            if (z) {
                c2 = c(eVar2, allocate, j4 + 0);
            } else {
                c2 = c(eVar2, allocate, j4 + 0);
            }
            if (c2 != 2) {
                j4 += d2;
                j5++;
            } else if (z) {
                j = c(eVar2, allocate, j4 + 4);
            } else {
                j = b(eVar2, allocate, j4 + 8);
            }
        }
        long j6 = 0;
        if (j == 0) {
            throw new a("ELF file does not contain dynamic linking information");
        }
        long j7 = j;
        long j8 = 0;
        int i = 0;
        while (true) {
            boolean z2 = z;
            long c7 = z ? c(eVar2, allocate, j7 + j6) : b(eVar2, allocate, j7 + j6);
            long j9 = j;
            if (c7 == 1) {
                if (i == Integer.MAX_VALUE) {
                    throw new a("malformed DT_NEEDED section");
                }
                i++;
                str = "malformed DT_NEEDED section";
            } else if (c7 == 5) {
                str = "malformed DT_NEEDED section";
                j8 = z2 ? c(eVar2, allocate, j7 + 4) : b(eVar2, allocate, j7 + 8);
            } else {
                str = "malformed DT_NEEDED section";
            }
            long j10 = 16;
            j7 += z2 ? 8L : 16L;
            j6 = 0;
            if (c7 != 0) {
                z = z2;
                j = j9;
            } else {
                if (j8 == 0) {
                    throw new a("Dynamic section string-table not found");
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= d) {
                        j2 = 0;
                        break;
                    }
                    if (z2) {
                        c = c(eVar2, allocate, c5 + j6);
                    } else {
                        c = c(eVar2, allocate, c5 + j6);
                    }
                    if (c == 1) {
                        if (z2) {
                            b2 = c(eVar2, allocate, c5 + 8);
                        } else {
                            b2 = b(eVar2, allocate, c5 + j10);
                        }
                        if (z2) {
                            j3 = d;
                            b3 = c(eVar2, allocate, c5 + 20);
                        } else {
                            j3 = d;
                            b3 = b(eVar2, allocate, c5 + 40);
                        }
                        if (b2 <= j8 && j8 < b3 + b2) {
                            if (z2) {
                                b4 = c(eVar2, allocate, c5 + 4);
                            } else {
                                b4 = b(eVar2, allocate, c5 + 8);
                            }
                            j2 = b4 + (j8 - b2);
                        }
                    } else {
                        j3 = d;
                    }
                    c5 += d2;
                    i2++;
                    d = j3;
                    j10 = 16;
                    j6 = 0;
                }
                long j11 = 0;
                if (j2 == 0) {
                    throw new a("did not find file offset of DT_STRTAB table");
                }
                String[] strArr = new String[i];
                int i3 = 0;
                while (true) {
                    long j12 = j9 + j11;
                    long c8 = z2 ? c(eVar2, allocate, j12) : b(eVar2, allocate, j12);
                    if (c8 == 1) {
                        strArr[i3] = a(eVar2, allocate, (z2 ? c(eVar2, allocate, j9 + 4) : b(eVar2, allocate, j9 + 8)) + j2);
                        if (i3 == Integer.MAX_VALUE) {
                            throw new a(str);
                        }
                        i3++;
                        str2 = str;
                    } else {
                        str2 = str;
                    }
                    j9 += z2 ? 8L : 16L;
                    if (c8 == 0) {
                        if (i3 == i) {
                            return strArr;
                        }
                        throw new a(str2);
                    }
                    str = str2;
                    j11 = 0;
                }
            }
        }
    }

    private static String a(e eVar, ByteBuffer byteBuffer, long j) throws IOException {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        StringBuilder sb = new StringBuilder();
        while (true) {
            long j2 = 1 + j;
            short e = e(eVar2, byteBuffer, j);
            if (e != 0) {
                sb.append((char) e);
                j = j2;
            } else {
                return sb.toString();
            }
        }
    }

    private static void a(e eVar, ByteBuffer byteBuffer, int i, long j) throws IOException {
        int a2;
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        byteBuffer.position(0);
        byteBuffer.limit(i);
        while (byteBuffer.remaining() > 0 && (a2 = eVar2.a(byteBuffer, j)) != -1) {
            j += a2;
        }
        if (byteBuffer.remaining() > 0) {
            throw new a("ELF file truncated");
        }
        byteBuffer.position(0);
    }

    private static long b(e eVar, ByteBuffer byteBuffer, long j) throws IOException {
        a((e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), byteBuffer, 8, j);
        return byteBuffer.getLong();
    }

    private static long c(e eVar, ByteBuffer byteBuffer, long j) throws IOException {
        a((e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), byteBuffer, 4, j);
        return byteBuffer.getInt() & 4294967295L;
    }

    private static int d(e eVar, ByteBuffer byteBuffer, long j) throws IOException {
        a((e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), byteBuffer, 2, j);
        return byteBuffer.getShort() & 65535;
    }

    private static short e(e eVar, ByteBuffer byteBuffer, long j) throws IOException {
        a((e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), byteBuffer, 1, j);
        return (short) (byteBuffer.get() & 255);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MinElf.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a extends RuntimeException {
        a(String str) {
            super(str);
        }
    }
}
