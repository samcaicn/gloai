package com.bytedance.android.tools.a.a;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.tools.a.a.a.d;
import com.bytedance.android.tools.a.a.a.e;
import com.bytedance.android.tools.a.a.a.f;
import com.bytedance.android.tools.a.a.a.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: KVProto.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class b {
    public String b;
    public int c;
    public boolean d;
    public int e;
    public long f;
    public float g;
    public double h;
    public String i;
    public byte[] j;
    private transient int l = 0;
    public volatile transient int a = 0;
    public List<String> k = new ArrayList();

    public void a() {
        this.d = false;
        this.e = 0;
        this.f = 0L;
        this.g = 0.0f;
        this.h = 0.0d;
        this.i = null;
        this.j = null;
        this.k.clear();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(obj, b.class)) {
            return false;
        }
        b bVar = (b) ZeusTransformUtils.preCheckCast(obj, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return a(this.b, bVar.b) && a(Integer.valueOf(this.c), Integer.valueOf(bVar.c)) && a(Boolean.valueOf(this.d), Boolean.valueOf(bVar.d)) && a(Integer.valueOf(this.e), Integer.valueOf(bVar.e)) && a(Long.valueOf(this.f), Long.valueOf(bVar.f)) && a(Float.valueOf(this.g), Float.valueOf(bVar.g)) && a(Double.valueOf(this.h), Double.valueOf(bVar.h)) && a(this.i, bVar.i) && Arrays.equals(this.j, bVar.j) && this.k.equals(bVar.k);
    }

    public int hashCode() {
        int i = this.l;
        if (i != 0) {
            return i;
        }
        int hashCode = ((((((this.b.hashCode() * 37) + this.c) * 37) + (this.d ? 1231 : 1237)) * 37) + this.e) * 37;
        long j = this.f;
        int floatToIntBits = ((hashCode + ((int) (j ^ (j >>> 32)))) * 37) + Float.floatToIntBits(this.g);
        long doubleToLongBits = Double.doubleToLongBits(this.h);
        int i2 = ((floatToIntBits * 37) + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)))) * 37;
        String str = this.i;
        int hashCode2 = (i2 + (str != null ? str.hashCode() : 0)) * 37;
        byte[] bArr = this.j;
        int hashCode3 = ((hashCode2 + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 37) + this.k.hashCode();
        this.l = hashCode3;
        return hashCode3;
    }

    public String toString() {
        return "KVProto{ key=" + this.b + ", type=" + this.c + ", booleanValue=" + this.d + ", intValue=" + this.e + ", longValue=" + this.f + ", floatValue=" + this.g + ", doubleValue=" + this.h + ", stringValue=" + this.i + ", bytesValue=" + Arrays.toString(this.j) + ", stringListValue=" + this.k + " }";
    }

    /* compiled from: KVProto.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        public static int a(b bVar) {
            int a;
            int a2 = e.a(2, bVar.c) + g.a(1, bVar.b);
            if (bVar.c == 0) {
                return a2;
            }
            switch (bVar.c) {
                case 2:
                    a = e.a(2, bVar.c);
                    break;
                case 3:
                    a = com.bytedance.android.tools.a.a.a.a.a(3);
                    break;
                case 4:
                    a = e.a(4, bVar.e);
                    break;
                case 5:
                    a = f.a(5, bVar.f);
                    break;
                case 6:
                    a = d.a(6);
                    break;
                case 7:
                    a = com.bytedance.android.tools.a.a.a.c.a(7);
                    break;
                case 8:
                    a = g.a(8, bVar.i);
                    break;
                case 9:
                    a = com.bytedance.android.tools.a.a.a.b.a(9, bVar.j);
                    break;
                case 10:
                    a = g.a(10, bVar.k);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown type!");
            }
            return a2 + a;
        }

        public static String a(com.bytedance.android.tools.a.c cVar) throws IOException {
            int b;
            c cVar2 = new c(cVar);
            cVar2.a();
            do {
                b = cVar2.b();
                if (b == -1) {
                    throw new IllegalArgumentException("No key found in proto");
                }
            } while (b != 1);
            return cVar2.d();
        }

        public static void a(com.bytedance.android.tools.a.a.a aVar, b bVar) {
            g.a(aVar, 1, bVar.b);
            if (bVar.c == 0) {
                return;
            }
            e.a(aVar, 2, bVar.c);
            switch (bVar.c) {
                case 3:
                    com.bytedance.android.tools.a.a.a.a.a(aVar, 3, bVar.d);
                    return;
                case 4:
                    e.a(aVar, 4, bVar.e);
                    return;
                case 5:
                    f.a(aVar, 5, bVar.f);
                    return;
                case 6:
                    d.a(aVar, 6, bVar.g);
                    return;
                case 7:
                    com.bytedance.android.tools.a.a.a.c.a(aVar, 7, bVar.h);
                    return;
                case 8:
                    g.a(aVar, 8, bVar.i);
                    return;
                case 9:
                    com.bytedance.android.tools.a.a.a.b.a(aVar, 9, bVar.j);
                    return;
                case 10:
                    g.a(aVar, 10, bVar.k);
                    return;
                default:
                    throw new IllegalArgumentException("Unknown type!");
            }
        }

        public static b a(c cVar, b bVar) throws IOException {
            cVar.a();
            bVar.k.clear();
            while (true) {
                int b = cVar.b();
                if (b == -1) {
                    return bVar;
                }
                switch (b) {
                    case 1:
                        bVar.b = cVar.d();
                        break;
                    case 2:
                        bVar.c = cVar.e();
                        if (bVar.c != 0) {
                            break;
                        } else {
                            return bVar;
                        }
                    case 3:
                        bVar.d = cVar.e() == 1;
                        return bVar;
                    case 4:
                        bVar.e = cVar.e();
                        return bVar;
                    case 5:
                        bVar.f = cVar.f();
                        return bVar;
                    case 6:
                        bVar.g = Float.intBitsToFloat(cVar.g());
                        return bVar;
                    case 7:
                        bVar.h = Double.longBitsToDouble(cVar.h());
                        return bVar;
                    case 8:
                        bVar.i = cVar.d();
                        return bVar;
                    case 9:
                        bVar.j = cVar.c();
                        return bVar;
                    case 10:
                        bVar.k.add(cVar.d());
                        break;
                    default:
                        throw new IllegalStateException("Unexpected tag: " + b);
                }
            }
        }
    }

    public static String a(Integer num) {
        if (num == null) {
            return null;
        }
        switch (num.intValue()) {
            case 2:
                return "TYPE";
            case 3:
                return "Boolean";
            case 4:
                return "Integer";
            case 5:
                return "Long";
            case 6:
                return "Float";
            case 7:
                return "Double";
            case 8:
                return "String";
            case 9:
                return "Bytes";
            case 10:
                return "StringList";
            default:
                return "UNKNOWN";
        }
    }

    private static boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }
}
