package WV;

import com.google.protobuf.InvalidProtocolBufferException;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import sun.misc.Unsafe;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.eD, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0949eD implements InterfaceC1154hN {
    public static final int[] p = new int[0];
    public static final Unsafe q = ZW.e();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final RC e;
    public final boolean f;
    public final boolean g;
    public final int[] h;
    public final int i;
    public final int j;
    public final YE k;
    public final C0932dz l;
    public final OW m;
    public final C1049fm n;
    public final C1781rB o;

    public C0949eD(int[] iArr, Object[] objArr, int i, int i2, RC rc, int[] iArr2, int i3, int i4, YE ye, C0932dz c0932dz, OW ow, C1049fm c1049fm, C1781rB c1781rB) {
        boolean z;
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.g = rc instanceof AbstractC1823rr;
        if (c1049fm != null && (rc instanceof AbstractC1568nr)) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        this.h = iArr2;
        this.i = i3;
        this.j = i4;
        this.k = ye;
        this.l = c0932dz;
        this.m = ow;
        this.n = c1049fm;
        this.e = rc;
        this.o = c1781rB;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x026b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static WV.C0949eD C(WV.C1216iK r35, WV.YE r36, WV.C0932dz r37, WV.OW r38, WV.C1049fm r39, WV.C1781rB r40) {
        /*
            Method dump skipped, instructions count: 1032
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0949eD.C(WV.iK, WV.YE, WV.dz, WV.OW, WV.fm, WV.rB):WV.eD");
    }

    public static long D(int i) {
        return i & 1048575;
    }

    public static int E(long j, Object obj) {
        return ((Integer) ZW.c.j(j, obj)).intValue();
    }

    public static long F(long j, Object obj) {
        return ((Long) ZW.c.j(j, obj)).longValue();
    }

    public static Field O(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    public static int U(int i) {
        return (i & 267386880) >>> 20;
    }

    public static void l(Object obj) {
        if (u(obj)) {
        } else {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    public static int m(byte[] bArr, int i, int i2, q10 q10Var, Class cls, P3 p3) {
        boolean z;
        switch (q10Var.ordinal()) {
            case 0:
                p3.c = Double.valueOf(Double.longBitsToDouble(Q3.c(bArr, i)));
                return i + 8;
            case 1:
                p3.c = Float.valueOf(Float.intBitsToFloat(Q3.b(bArr, i)));
                return i + 4;
            case 2:
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                int j = Q3.j(bArr, i, p3);
                p3.c = Long.valueOf(p3.b);
                return j;
            case 4:
            case 12:
            case 13:
                int h = Q3.h(bArr, i, p3);
                p3.c = Integer.valueOf(p3.a);
                return h;
            case 5:
            case 15:
                p3.c = Long.valueOf(Q3.c(bArr, i));
                return i + 8;
            case 6:
            case 14:
                p3.c = Integer.valueOf(Q3.b(bArr, i));
                return i + 4;
            case 7:
                int j2 = Q3.j(bArr, i, p3);
                if (p3.b != 0) {
                    z = true;
                } else {
                    z = false;
                }
                p3.c = Boolean.valueOf(z);
                return j2;
            case 8:
                int h2 = Q3.h(bArr, i, p3);
                int i3 = p3.a;
                if (i3 >= 0) {
                    if (i3 == 0) {
                        p3.c = "";
                        return h2;
                    }
                    p3.c = AbstractC2123wX.a.a(bArr, h2, i3);
                    return h2 + i3;
                }
                throw InvalidProtocolBufferException.f();
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                return Q3.d(C2109wJ.c.a(cls), bArr, i, i2, p3);
            case 11:
                return Q3.a(bArr, i, p3);
            case 16:
                int h3 = Q3.h(bArr, i, p3);
                p3.c = Integer.valueOf(AbstractC0471Se.b(p3.a));
                return h3;
            case 17:
                int j3 = Q3.j(bArr, i, p3);
                p3.c = Long.valueOf(AbstractC0471Se.c(p3.b));
                return j3;
        }
    }

    public static NW r(Object obj) {
        AbstractC1823rr abstractC1823rr = (AbstractC1823rr) obj;
        NW nw = abstractC1823rr.c;
        if (nw == NW.f) {
            NW c = NW.c();
            abstractC1823rr.c = c;
            return c;
        }
        return nw;
    }

    public static boolean u(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC1823rr) {
            return ((AbstractC1823rr) obj).k();
        }
        return true;
    }

    public final Object A(int i, Object obj) {
        InterfaceC1154hN q2 = q(i);
        long V = V(i) & 1048575;
        if (!s(i, obj)) {
            return q2.h();
        }
        Object object = q.getObject(obj, V);
        if (u(object)) {
            return object;
        }
        Object h = q2.h();
        if (object != null) {
            q2.c(h, object);
        }
        return h;
    }

    public final Object B(int i, int i2, Object obj) {
        InterfaceC1154hN q2 = q(i2);
        if (!v(i, i2, obj)) {
            return q2.h();
        }
        Object object = q.getObject(obj, V(i2) & 1048575);
        if (u(object)) {
            return object;
        }
        Object h = q2.h();
        if (object != null) {
            q2.c(h, object);
        }
        return h;
    }

    public final int G(Object obj, byte[] bArr, int i, int i2, int i3, long j, P3 p3) {
        Unsafe unsafe = q;
        Object p2 = p(i3);
        Object object = unsafe.getObject(obj, j);
        this.o.getClass();
        if (!((C1718qB) object).a) {
            C1718qB c = C1718qB.b.c();
            C1781rB.a(c, object);
            unsafe.putObject(obj, j, c);
            object = c;
        }
        ((AbstractC1654pB) p2).getClass();
        C1718qB c1718qB = (C1718qB) object;
        int h = Q3.h(bArr, i, p3);
        int i4 = p3.a;
        if (i4 >= 0 && i4 <= i2 - h) {
            int i5 = i4 + h;
            while (h < i5) {
                int i6 = h + 1;
                int i7 = bArr[h];
                if (i7 < 0) {
                    i6 = Q3.g(i7, bArr, i6, p3);
                    i7 = p3.a;
                }
                int i8 = i7 >>> 3;
                if (i8 != 1) {
                    if (i8 != 2) {
                        h = Q3.m(i7, bArr, i6, i2, p3);
                    } else {
                        throw null;
                    }
                } else {
                    throw null;
                }
            }
            if (h == i5) {
                c1718qB.put(0, 0);
                return i5;
            }
            throw InvalidProtocolBufferException.g();
        }
        throw InvalidProtocolBufferException.h();
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0660, code lost:
    
        if (r12 == 1048575) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0662, code lost:
    
        r27.putInt(r9, r12, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0668, code lost:
    
        r3 = null;
        r10 = r8.i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x066f, code lost:
    
        if (r10 >= r8.j) goto L253;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0671, code lost:
    
        r3 = (WV.NW) r8.n(r9, r8.h[r10], r3, r8.m, r31);
        r10 = r10 + 1;
        r9 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0687, code lost:
    
        r0 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0688, code lost:
    
        if (r3 == null) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x068a, code lost:
    
        r0.m.getClass();
        ((WV.AbstractC1823rr) r31).c = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0695, code lost:
    
        if (r7 != 0) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0697, code lost:
    
        if (r6 != r11) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x069e, code lost:
    
        throw com.google.protobuf.InvalidProtocolBufferException.g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x06a3, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x069f, code lost:
    
        if (r6 > r11) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x06a1, code lost:
    
        if (r13 != r7) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x06a8, code lost:
    
        throw com.google.protobuf.InvalidProtocolBufferException.g();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:100:0x00af. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int H(java.lang.Object r31, byte[] r32, int r33, int r34, int r35, WV.P3 r36) {
        /*
            Method dump skipped, instructions count: 1746
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0949eD.H(java.lang.Object, byte[], int, int, int, WV.P3):int");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x001b. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:84:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x018e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int I(java.lang.Object r17, byte[] r18, int r19, int r20, int r21, int r22, int r23, int r24, int r25, long r26, int r28, WV.P3 r29) {
        /*
            Method dump skipped, instructions count: 652
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0949eD.I(java.lang.Object, byte[], int, int, int, int, int, int, int, long, int, WV.P3):int");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x002e. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03e7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0311  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int J(java.lang.Object r19, byte[] r20, int r21, int r22, int r23, int r24, int r25, int r26, long r27, int r29, long r30, WV.P3 r32) {
        /*
            Method dump skipped, instructions count: 1868
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0949eD.J(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, WV.P3):int");
    }

    public final void K(Object obj, long j, C0497Te c0497Te, InterfaceC1154hN interfaceC1154hN, C0984em c0984em) {
        int B;
        this.l.getClass();
        InterfaceC0126Ew a = C0932dz.a(j, obj);
        int i = c0497Te.b;
        if ((i & 7) != 3) {
            throw InvalidProtocolBufferException.d();
        }
        do {
            Object h = interfaceC1154hN.h();
            c0497Te.b(h, interfaceC1154hN, c0984em);
            interfaceC1154hN.i(h);
            a.add(h);
            AbstractC0471Se abstractC0471Se = c0497Te.a;
            if (!abstractC0471Se.e() && c0497Te.d == 0) {
                B = abstractC0471Se.B();
            } else {
                return;
            }
        } while (B == i);
        c0497Te.d = B;
    }

    public final void L(Object obj, int i, C0497Te c0497Te, InterfaceC1154hN interfaceC1154hN, C0984em c0984em) {
        int B;
        this.l.getClass();
        InterfaceC0126Ew a = C0932dz.a(i & 1048575, obj);
        int i2 = c0497Te.b;
        if ((i2 & 7) != 2) {
            throw InvalidProtocolBufferException.d();
        }
        do {
            Object h = interfaceC1154hN.h();
            c0497Te.c(h, interfaceC1154hN, c0984em);
            interfaceC1154hN.i(h);
            a.add(h);
            AbstractC0471Se abstractC0471Se = c0497Te.a;
            if (!abstractC0471Se.e() && c0497Te.d == 0) {
                B = abstractC0471Se.B();
            } else {
                return;
            }
        } while (B == i2);
        c0497Te.d = B;
    }

    public final void M(int i, C0497Te c0497Te, Object obj) {
        boolean z;
        if ((536870912 & i) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            c0497Te.w(2);
            ZW.k(obj, i & 1048575, c0497Te.a.A());
        } else if (this.g) {
            c0497Te.w(2);
            ZW.k(obj, i & 1048575, c0497Te.a.z());
        } else {
            ZW.k(obj, i & 1048575, c0497Te.e());
        }
    }

    public final void N(int i, C0497Te c0497Te, Object obj) {
        boolean z;
        if ((536870912 & i) != 0) {
            z = true;
        } else {
            z = false;
        }
        C0932dz c0932dz = this.l;
        if (z) {
            c0932dz.getClass();
            c0497Te.s(C0932dz.a(i & 1048575, obj), true);
        } else {
            c0932dz.getClass();
            c0497Te.s(C0932dz.a(i & 1048575, obj), false);
        }
    }

    public final void P(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        ZW.i((1 << (i2 >>> 20)) | ZW.c.h(j, obj), j, obj);
    }

    public final void Q(int i, int i2, Object obj) {
        ZW.i(i, this.a[i2 + 2] & 1048575, obj);
    }

    public final int R(int i, int i2) {
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public final void S(int i, Object obj, Object obj2) {
        q.putObject(obj, V(i) & 1048575, obj2);
        P(i, obj);
    }

    public final void T(int i, int i2, Object obj, Object obj2) {
        q.putObject(obj, V(i2) & 1048575, obj2);
        Q(i, i2, obj);
    }

    public final int V(int i) {
        return this.a[i + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x00a7. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x05bf  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0604  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x063c  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0663  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x06ad  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x06dd  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x06f5  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0716  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x074a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0229  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W(java.lang.Object r25, WV.C0601Xe r26) {
        /*
            Method dump skipped, instructions count: 2044
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0949eD.W(java.lang.Object, WV.Xe):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0103, code lost:
    
        return false;
     */
    @Override // WV.InterfaceC1154hN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0949eD.a(java.lang.Object):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x0219, code lost:
    
        if (r4 != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e2, code lost:
    
        if (r4 != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e4, code lost:
    
        r8 = 1231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e5, code lost:
    
        r3 = r8 + r3;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x001c. Please report as an issue. */
    @Override // WV.InterfaceC1154hN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int b(WV.AbstractC1823rr r12) {
        /*
            Method dump skipped, instructions count: 820
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0949eD.b(WV.rr):int");
    }

    @Override // WV.InterfaceC1154hN
    public final void c(Object obj, Object obj2) {
        Object obj3;
        l(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int V = V(i);
                long j = 1048575 & V;
                int i2 = iArr[i];
                switch (U(V)) {
                    case 0:
                        if (s(i, obj2)) {
                            YW yw = ZW.c;
                            obj3 = obj;
                            yw.n(obj3, j, yw.f(j, obj2));
                            P(i, obj3);
                            break;
                        }
                        break;
                    case 1:
                        if (s(i, obj2)) {
                            YW yw2 = ZW.c;
                            yw2.o(yw2.g(j, obj2), j, obj);
                            P(i, obj);
                            break;
                        }
                        break;
                    case 2:
                        if (s(i, obj2)) {
                            ZW.j(obj, j, ZW.c.i(j, obj2));
                            P(i, obj);
                            break;
                        }
                        break;
                    case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                        if (s(i, obj2)) {
                            ZW.j(obj, j, ZW.c.i(j, obj2));
                            P(i, obj);
                            break;
                        }
                        break;
                    case 4:
                        if (s(i, obj2)) {
                            ZW.i(ZW.c.h(j, obj2), j, obj);
                            P(i, obj);
                            break;
                        }
                        break;
                    case 5:
                        if (s(i, obj2)) {
                            ZW.j(obj, j, ZW.c.i(j, obj2));
                            P(i, obj);
                            break;
                        }
                        break;
                    case 6:
                        if (s(i, obj2)) {
                            ZW.i(ZW.c.h(j, obj2), j, obj);
                            P(i, obj);
                            break;
                        }
                        break;
                    case 7:
                        if (s(i, obj2)) {
                            YW yw3 = ZW.c;
                            yw3.l(obj, j, yw3.d(j, obj2));
                            P(i, obj);
                            break;
                        }
                        break;
                    case 8:
                        if (s(i, obj2)) {
                            ZW.k(obj, j, ZW.c.j(j, obj2));
                            P(i, obj);
                            break;
                        }
                        break;
                    case 9:
                        y(i, obj, obj2);
                        break;
                    case 10:
                        if (s(i, obj2)) {
                            ZW.k(obj, j, ZW.c.j(j, obj2));
                            P(i, obj);
                            break;
                        }
                        break;
                    case 11:
                        if (s(i, obj2)) {
                            ZW.i(ZW.c.h(j, obj2), j, obj);
                            P(i, obj);
                            break;
                        }
                        break;
                    case 12:
                        if (s(i, obj2)) {
                            ZW.i(ZW.c.h(j, obj2), j, obj);
                            P(i, obj);
                            break;
                        }
                        break;
                    case 13:
                        if (s(i, obj2)) {
                            ZW.i(ZW.c.h(j, obj2), j, obj);
                            P(i, obj);
                            break;
                        }
                        break;
                    case 14:
                        if (s(i, obj2)) {
                            ZW.j(obj, j, ZW.c.i(j, obj2));
                            P(i, obj);
                            break;
                        }
                        break;
                    case 15:
                        if (s(i, obj2)) {
                            ZW.i(ZW.c.h(j, obj2), j, obj);
                            P(i, obj);
                            break;
                        }
                        break;
                    case 16:
                        if (s(i, obj2)) {
                            ZW.j(obj, j, ZW.c.i(j, obj2));
                            P(i, obj);
                            break;
                        }
                        break;
                    case 17:
                        y(i, obj, obj2);
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        this.l.getClass();
                        YW yw4 = ZW.c;
                        InterfaceC0126Ew interfaceC0126Ew = (InterfaceC0126Ew) yw4.j(j, obj);
                        InterfaceC0126Ew interfaceC0126Ew2 = (InterfaceC0126Ew) yw4.j(j, obj2);
                        int size = interfaceC0126Ew.size();
                        int size2 = interfaceC0126Ew2.size();
                        if (size > 0 && size2 > 0) {
                            if (!((AbstractC1896t) interfaceC0126Ew).a) {
                                interfaceC0126Ew = interfaceC0126Ew.a(size2 + size);
                            }
                            interfaceC0126Ew.addAll(interfaceC0126Ew2);
                        }
                        if (size > 0) {
                            interfaceC0126Ew2 = interfaceC0126Ew;
                        }
                        ZW.k(obj, j, interfaceC0126Ew2);
                        break;
                    case 50:
                        OW ow = AbstractC1219iN.a;
                        YW yw5 = ZW.c;
                        Object j2 = yw5.j(j, obj);
                        Object j3 = yw5.j(j, obj2);
                        this.o.getClass();
                        ZW.k(obj, j, C1781rB.a(j2, j3));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                        if (v(i2, i, obj2)) {
                            ZW.k(obj, j, ZW.c.j(j, obj2));
                            Q(i2, i, obj);
                            break;
                        }
                        break;
                    case 60:
                        z(i, obj, obj2);
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (v(i2, i, obj2)) {
                            ZW.k(obj, j, ZW.c.j(j, obj2));
                            Q(i2, i, obj);
                            break;
                        }
                        break;
                    case 68:
                        z(i, obj, obj2);
                        break;
                }
                obj3 = obj;
                i += 3;
                obj = obj3;
            } else {
                Object obj4 = obj;
                AbstractC1219iN.l(this.m, obj4, obj2);
                if (this.f) {
                    AbstractC1219iN.k(this.n, obj4, obj2);
                    return;
                }
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0074, code lost:
    
        if (WV.AbstractC1219iN.m(r5.j(r7, r12), r5.j(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008a, code lost:
    
        if (r5.i(r7, r12) == r5.i(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009e, code lost:
    
        if (r5.h(r7, r12) == r5.h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b4, code lost:
    
        if (r5.i(r7, r12) == r5.i(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c8, code lost:
    
        if (r5.h(r7, r12) == r5.h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00dc, code lost:
    
        if (r5.h(r7, r12) == r5.h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f0, code lost:
    
        if (r5.h(r7, r12) == r5.h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0108, code lost:
    
        if (WV.AbstractC1219iN.m(r5.j(r7, r12), r5.j(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0120, code lost:
    
        if (WV.AbstractC1219iN.m(r5.j(r7, r12), r5.j(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0138, code lost:
    
        if (WV.AbstractC1219iN.m(r5.j(r7, r12), r5.j(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x014c, code lost:
    
        if (r5.d(r7, r12) == r5.d(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0160, code lost:
    
        if (r5.h(r7, r12) == r5.h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0176, code lost:
    
        if (r5.i(r7, r12) == r5.i(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x018a, code lost:
    
        if (r5.h(r7, r12) == r5.h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x019f, code lost:
    
        if (r5.i(r7, r12) == r5.i(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b4, code lost:
    
        if (r5.i(r7, r12) == r5.i(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01cf, code lost:
    
        if (java.lang.Float.floatToIntBits(r5.g(r7, r12)) == java.lang.Float.floatToIntBits(r5.g(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ec, code lost:
    
        if (java.lang.Double.doubleToLongBits(r5.f(r7, r12)) == java.lang.Double.doubleToLongBits(r5.f(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
    
        if (WV.AbstractC1219iN.m(r9.j(r7, r12), r9.j(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0016. Please report as an issue. */
    @Override // WV.InterfaceC1154hN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d(WV.AbstractC1823rr r12, WV.AbstractC1823rr r13) {
        /*
            Method dump skipped, instructions count: 682
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0949eD.d(WV.rr, WV.rr):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x0051. Please report as an issue. */
    @Override // WV.InterfaceC1154hN
    public final int e(AbstractC1823rr abstractC1823rr) {
        int i;
        int f;
        int f2;
        int f3;
        int h;
        int f4;
        int h2;
        int f5;
        int f6;
        int e;
        int i2;
        int b;
        int f7;
        int i3;
        int c;
        int f8;
        int size;
        int i4;
        int f9;
        int f10;
        int f11;
        int i5;
        int f12;
        int size2;
        int f13;
        int g;
        int i6;
        int i7;
        int i8;
        int i9;
        int f14;
        int e2;
        int i10;
        int g2;
        int i11;
        C0949eD c0949eD = this;
        AbstractC1823rr abstractC1823rr2 = abstractC1823rr;
        AbstractC1590oB abstractC1590oB = null;
        Unsafe unsafe = q;
        int i12 = 1048575;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            int[] iArr = c0949eD.a;
            if (i14 < iArr.length) {
                int V = c0949eD.V(i14);
                int U = U(V);
                int i17 = iArr[i14];
                int i18 = iArr[i14 + 2];
                int i19 = i18 & i12;
                if (U <= 17) {
                    if (i19 != i13) {
                        if (i19 == i12) {
                            i15 = 0;
                        } else {
                            i15 = unsafe.getInt(abstractC1823rr2, i19);
                        }
                        i13 = i19;
                    }
                    i = 1 << (i18 >>> 20);
                } else {
                    i = 0;
                }
                int i20 = i16;
                long j = V & i12;
                if (U >= EnumC0117En.b.a) {
                    int i21 = EnumC0117En.c.a;
                }
                int i22 = Integer.MAX_VALUE;
                switch (U) {
                    case 0:
                        if (c0949eD.t(abstractC1823rr2, i14, i13, i15, i)) {
                            f = AbstractC0575We.f(i17);
                            c = f + 8;
                            i16 = c + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 1:
                        if (c0949eD.t(abstractC1823rr2, i14, i13, i15, i)) {
                            f2 = AbstractC0575We.f(i17);
                            f6 = f2 + 4;
                            i16 = f6 + i20;
                            c0949eD = this;
                            abstractC1823rr2 = abstractC1823rr;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        c0949eD = this;
                        abstractC1823rr2 = abstractC1823rr;
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 2:
                        if (c0949eD.t(abstractC1823rr2, i14, i13, i15, i)) {
                            long j2 = unsafe.getLong(abstractC1823rr2, j);
                            f3 = AbstractC0575We.f(i17);
                            h = AbstractC0575We.h(j2);
                            i16 = h + f3 + i20;
                            c0949eD = this;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        c0949eD = this;
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                        if (c0949eD.t(abstractC1823rr2, i14, i13, i15, i)) {
                            long j3 = unsafe.getLong(abstractC1823rr2, j);
                            f3 = AbstractC0575We.f(i17);
                            h = AbstractC0575We.h(j3);
                            i16 = h + f3 + i20;
                            c0949eD = this;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        c0949eD = this;
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 4:
                        if (c0949eD.t(abstractC1823rr2, i14, i13, i15, i)) {
                            int i23 = unsafe.getInt(abstractC1823rr2, j);
                            f4 = AbstractC0575We.f(i17);
                            h2 = AbstractC0575We.h(i23);
                            b = h2 + f4;
                            i16 = b + i20;
                            c0949eD = this;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        c0949eD = this;
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 5:
                        if (c0949eD.t(abstractC1823rr2, i14, i13, i15, i)) {
                            f5 = AbstractC0575We.f(i17);
                            f6 = f5 + 8;
                            i16 = f6 + i20;
                            c0949eD = this;
                            abstractC1823rr2 = abstractC1823rr;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        c0949eD = this;
                        abstractC1823rr2 = abstractC1823rr;
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 6:
                        if (c0949eD.t(abstractC1823rr2, i14, i13, i15, i)) {
                            f2 = AbstractC0575We.f(i17);
                            f6 = f2 + 4;
                            i16 = f6 + i20;
                            c0949eD = this;
                            abstractC1823rr2 = abstractC1823rr;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        c0949eD = this;
                        abstractC1823rr2 = abstractC1823rr;
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 7:
                        if (c0949eD.t(abstractC1823rr2, i14, i13, i15, i)) {
                            f6 = AbstractC0575We.f(i17) + 1;
                            i16 = f6 + i20;
                            c0949eD = this;
                            abstractC1823rr2 = abstractC1823rr;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        c0949eD = this;
                        abstractC1823rr2 = abstractC1823rr;
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 8:
                        if (c0949eD.t(abstractC1823rr2, i14, i13, i15, i)) {
                            Object object = unsafe.getObject(abstractC1823rr2, j);
                            if (object instanceof C0716ac) {
                                e = AbstractC0575We.b(i17, (C0716ac) object);
                            } else {
                                e = AbstractC0575We.e((String) object) + AbstractC0575We.f(i17);
                            }
                            i16 = e + i20;
                            c0949eD = this;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        c0949eD = this;
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 9:
                        if (c0949eD.t(abstractC1823rr2, i14, i13, i15, i)) {
                            Object object2 = unsafe.getObject(abstractC1823rr2, j);
                            InterfaceC1154hN q2 = c0949eD.q(i14);
                            OW ow = AbstractC1219iN.a;
                            int f15 = AbstractC0575We.f(i17);
                            AbstractC1823rr abstractC1823rr3 = (AbstractC1823rr) ((AbstractC1705q) ((RC) object2));
                            if (abstractC1823rr3.k()) {
                                i2 = q2.e(abstractC1823rr3);
                                if (i2 < 0) {
                                    throw new IllegalStateException(AbstractC0657Zi.a(i2, "serialized size must be non-negative, was "));
                                }
                            } else {
                                int i24 = abstractC1823rr3.b & Integer.MAX_VALUE;
                                if (i24 != Integer.MAX_VALUE) {
                                    i2 = i24;
                                } else {
                                    int e3 = q2.e(abstractC1823rr3);
                                    if (e3 >= 0) {
                                        abstractC1823rr3.b = (abstractC1823rr3.b & Integer.MIN_VALUE) | (e3 & Integer.MAX_VALUE);
                                        i2 = e3;
                                    } else {
                                        throw new IllegalStateException(AbstractC0657Zi.a(e3, "serialized size must be non-negative, was "));
                                    }
                                }
                            }
                            i16 = AbstractC0575We.g(i2) + i2 + f15 + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 10:
                        if (c0949eD.t(abstractC1823rr2, i14, i13, i15, i)) {
                            b = AbstractC0575We.b(i17, (C0716ac) unsafe.getObject(abstractC1823rr2, j));
                            i16 = b + i20;
                            c0949eD = this;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        c0949eD = this;
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 11:
                        if (c0949eD.t(abstractC1823rr2, i14, i13, i15, i)) {
                            int i25 = unsafe.getInt(abstractC1823rr2, j);
                            f4 = AbstractC0575We.f(i17);
                            h2 = AbstractC0575We.g(i25);
                            b = h2 + f4;
                            i16 = b + i20;
                            c0949eD = this;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        c0949eD = this;
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 12:
                        if (c0949eD.t(abstractC1823rr2, i14, i13, i15, i)) {
                            int i26 = unsafe.getInt(abstractC1823rr2, j);
                            f4 = AbstractC0575We.f(i17);
                            h2 = AbstractC0575We.h(i26);
                            b = h2 + f4;
                            i16 = b + i20;
                            c0949eD = this;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        c0949eD = this;
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 13:
                        if (c0949eD.t(abstractC1823rr2, i14, i13, i15, i)) {
                            f2 = AbstractC0575We.f(i17);
                            f6 = f2 + 4;
                            i16 = f6 + i20;
                            c0949eD = this;
                            abstractC1823rr2 = abstractC1823rr;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        c0949eD = this;
                        abstractC1823rr2 = abstractC1823rr;
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 14:
                        if (c0949eD.t(abstractC1823rr2, i14, i13, i15, i)) {
                            f5 = AbstractC0575We.f(i17);
                            f6 = f5 + 8;
                            i16 = f6 + i20;
                            c0949eD = this;
                            abstractC1823rr2 = abstractC1823rr;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        c0949eD = this;
                        abstractC1823rr2 = abstractC1823rr;
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 15:
                        if (c0949eD.t(abstractC1823rr2, i14, i13, i15, i)) {
                            int i27 = unsafe.getInt(abstractC1823rr2, j);
                            f4 = AbstractC0575We.f(i17);
                            h2 = AbstractC0575We.c(i27);
                            b = h2 + f4;
                            i16 = b + i20;
                            c0949eD = this;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        c0949eD = this;
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 16:
                        if (c0949eD.t(abstractC1823rr2, i14, i13, i15, i)) {
                            long j4 = unsafe.getLong(abstractC1823rr2, j);
                            f3 = AbstractC0575We.f(i17);
                            h = AbstractC0575We.d(j4);
                            i16 = h + f3 + i20;
                            c0949eD = this;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        c0949eD = this;
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 17:
                        if (c0949eD.t(abstractC1823rr2, i14, i13, i15, i)) {
                            RC rc = (RC) unsafe.getObject(abstractC1823rr2, j);
                            InterfaceC1154hN q3 = c0949eD.q(i14);
                            f7 = AbstractC0575We.f(i17) * 2;
                            AbstractC1823rr abstractC1823rr4 = (AbstractC1823rr) ((AbstractC1705q) rc);
                            if (abstractC1823rr4.k()) {
                                i3 = q3.e(abstractC1823rr4);
                                if (i3 < 0) {
                                    throw new IllegalStateException(AbstractC0657Zi.a(i3, "serialized size must be non-negative, was "));
                                }
                            } else {
                                int i28 = abstractC1823rr4.b & Integer.MAX_VALUE;
                                if (i28 != Integer.MAX_VALUE) {
                                    i3 = i28;
                                } else {
                                    int e4 = q3.e(abstractC1823rr4);
                                    if (e4 >= 0) {
                                        abstractC1823rr4.b = (abstractC1823rr4.b & Integer.MIN_VALUE) | (e4 & Integer.MAX_VALUE);
                                        i3 = e4;
                                    } else {
                                        throw new IllegalStateException(AbstractC0657Zi.a(e4, "serialized size must be non-negative, was "));
                                    }
                                }
                            }
                            c = i3 + f7;
                            i16 = c + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 18:
                        c = AbstractC1219iN.c(i17, (List) unsafe.getObject(abstractC1823rr2, j));
                        i16 = c + i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 19:
                        c = AbstractC1219iN.b(i17, (List) unsafe.getObject(abstractC1823rr2, j));
                        i16 = c + i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 20:
                        List list = (List) unsafe.getObject(abstractC1823rr2, j);
                        OW ow2 = AbstractC1219iN.a;
                        if (list.size() != 0) {
                            f8 = (AbstractC0575We.f(i17) * list.size()) + AbstractC1219iN.e(list);
                            i16 = i20 + f8;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        f8 = 0;
                        i16 = i20 + f8;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 21:
                        List list2 = (List) unsafe.getObject(abstractC1823rr2, j);
                        OW ow3 = AbstractC1219iN.a;
                        size = list2.size();
                        if (size != 0) {
                            i4 = AbstractC1219iN.i(list2);
                            f9 = AbstractC0575We.f(i17);
                            f8 = i4 + (f9 * size);
                            i16 = i20 + f8;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        f8 = 0;
                        i16 = i20 + f8;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 22:
                        List list3 = (List) unsafe.getObject(abstractC1823rr2, j);
                        OW ow4 = AbstractC1219iN.a;
                        size = list3.size();
                        if (size != 0) {
                            i4 = AbstractC1219iN.d(list3);
                            f9 = AbstractC0575We.f(i17);
                            f8 = i4 + (f9 * size);
                            i16 = i20 + f8;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        f8 = 0;
                        i16 = i20 + f8;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 23:
                        c = AbstractC1219iN.c(i17, (List) unsafe.getObject(abstractC1823rr2, j));
                        i16 = c + i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 24:
                        c = AbstractC1219iN.b(i17, (List) unsafe.getObject(abstractC1823rr2, j));
                        i16 = c + i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 25:
                        List list4 = (List) unsafe.getObject(abstractC1823rr2, j);
                        OW ow5 = AbstractC1219iN.a;
                        int size3 = list4.size();
                        if (size3 != 0) {
                            f8 = size3 * (AbstractC0575We.f(i17) + 1);
                            i16 = i20 + f8;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        f8 = 0;
                        i16 = i20 + f8;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 26:
                        List list5 = (List) unsafe.getObject(abstractC1823rr2, j);
                        OW ow6 = AbstractC1219iN.a;
                        int size4 = list5.size();
                        if (size4 == 0) {
                            f10 = 0;
                        } else {
                            f10 = AbstractC0575We.f(i17) * size4;
                            for (int i29 = 0; i29 < size4; i29++) {
                                Object obj = list5.get(i29);
                                if (obj instanceof C0716ac) {
                                    int size5 = ((C0716ac) obj).size();
                                    f10 = AbstractC0575We.g(size5) + size5 + f10;
                                } else {
                                    f10 = AbstractC0575We.e((String) obj) + f10;
                                }
                            }
                        }
                        i16 = i20 + f10;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 27:
                        int i30 = Integer.MAX_VALUE;
                        List list6 = (List) unsafe.getObject(abstractC1823rr2, j);
                        InterfaceC1154hN q4 = c0949eD.q(i14);
                        OW ow7 = AbstractC1219iN.a;
                        int size6 = list6.size();
                        if (size6 != 0) {
                            f11 = AbstractC0575We.f(i17) * size6;
                            int i31 = 0;
                            while (i31 < size6) {
                                AbstractC1823rr abstractC1823rr5 = (AbstractC1823rr) ((AbstractC1705q) ((RC) list6.get(i31)));
                                if (abstractC1823rr5.k()) {
                                    i5 = q4.e(abstractC1823rr5);
                                    if (i5 < 0) {
                                        throw new IllegalStateException(AbstractC0657Zi.a(i5, "serialized size must be non-negative, was "));
                                    }
                                } else {
                                    int i32 = abstractC1823rr5.b & i30;
                                    int i33 = i30;
                                    if (i32 == i33) {
                                        i32 = q4.e(abstractC1823rr5);
                                        if (i32 >= 0) {
                                            abstractC1823rr5.b = (abstractC1823rr5.b & Integer.MIN_VALUE) | (i32 & i33);
                                        } else {
                                            throw new IllegalStateException(AbstractC0657Zi.a(i32, "serialized size must be non-negative, was "));
                                        }
                                    }
                                    i5 = i32;
                                }
                                f11 += AbstractC0575We.g(i5) + i5;
                                i31++;
                                i30 = Integer.MAX_VALUE;
                            }
                            i16 = i20 + f11;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        f11 = 0;
                        i16 = i20 + f11;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 28:
                        List list7 = (List) unsafe.getObject(abstractC1823rr2, j);
                        OW ow8 = AbstractC1219iN.a;
                        int size7 = list7.size();
                        if (size7 == 0) {
                            f12 = 0;
                        } else {
                            f12 = AbstractC0575We.f(i17) * size7;
                            for (int i34 = 0; i34 < list7.size(); i34++) {
                                int size8 = ((C0716ac) list7.get(i34)).size();
                                f12 += AbstractC0575We.g(size8) + size8;
                            }
                        }
                        i16 = i20 + f12;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 29:
                        List list8 = (List) unsafe.getObject(abstractC1823rr2, j);
                        OW ow9 = AbstractC1219iN.a;
                        size = list8.size();
                        if (size != 0) {
                            i4 = AbstractC1219iN.h(list8);
                            f9 = AbstractC0575We.f(i17);
                            f8 = i4 + (f9 * size);
                            i16 = i20 + f8;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        f8 = 0;
                        i16 = i20 + f8;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 30:
                        List list9 = (List) unsafe.getObject(abstractC1823rr2, j);
                        OW ow10 = AbstractC1219iN.a;
                        size = list9.size();
                        if (size != 0) {
                            i4 = AbstractC1219iN.a(list9);
                            f9 = AbstractC0575We.f(i17);
                            f8 = i4 + (f9 * size);
                            i16 = i20 + f8;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        f8 = 0;
                        i16 = i20 + f8;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 31:
                        c = AbstractC1219iN.b(i17, (List) unsafe.getObject(abstractC1823rr2, j));
                        i16 = c + i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 32:
                        c = AbstractC1219iN.c(i17, (List) unsafe.getObject(abstractC1823rr2, j));
                        i16 = c + i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 33:
                        List list10 = (List) unsafe.getObject(abstractC1823rr2, j);
                        OW ow11 = AbstractC1219iN.a;
                        size = list10.size();
                        if (size != 0) {
                            i4 = AbstractC1219iN.f(list10);
                            f9 = AbstractC0575We.f(i17);
                            f8 = i4 + (f9 * size);
                            i16 = i20 + f8;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        f8 = 0;
                        i16 = i20 + f8;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 34:
                        List list11 = (List) unsafe.getObject(abstractC1823rr2, j);
                        OW ow12 = AbstractC1219iN.a;
                        size = list11.size();
                        if (size != 0) {
                            i4 = AbstractC1219iN.g(list11);
                            f9 = AbstractC0575We.f(i17);
                            f8 = i4 + (f9 * size);
                            i16 = i20 + f8;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        f8 = 0;
                        i16 = i20 + f8;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 35:
                        List list12 = (List) unsafe.getObject(abstractC1823rr2, j);
                        OW ow13 = AbstractC1219iN.a;
                        size2 = list12.size() * 8;
                        if (size2 > 0) {
                            f13 = AbstractC0575We.f(i17);
                            g = AbstractC0575We.g(size2);
                            i6 = g + f13;
                            g2 = i6 + size2;
                            i16 = g2 + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 36:
                        List list13 = (List) unsafe.getObject(abstractC1823rr2, j);
                        OW ow14 = AbstractC1219iN.a;
                        size2 = list13.size() * 4;
                        if (size2 > 0) {
                            f13 = AbstractC0575We.f(i17);
                            g = AbstractC0575We.g(size2);
                            i6 = g + f13;
                            g2 = i6 + size2;
                            i16 = g2 + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 37:
                        size2 = AbstractC1219iN.e((List) unsafe.getObject(abstractC1823rr2, j));
                        if (size2 > 0) {
                            f13 = AbstractC0575We.f(i17);
                            g = AbstractC0575We.g(size2);
                            i6 = g + f13;
                            g2 = i6 + size2;
                            i16 = g2 + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 38:
                        size2 = AbstractC1219iN.i((List) unsafe.getObject(abstractC1823rr2, j));
                        if (size2 > 0) {
                            f13 = AbstractC0575We.f(i17);
                            g = AbstractC0575We.g(size2);
                            i6 = g + f13;
                            g2 = i6 + size2;
                            i16 = g2 + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 39:
                        size2 = AbstractC1219iN.d((List) unsafe.getObject(abstractC1823rr2, j));
                        if (size2 > 0) {
                            f13 = AbstractC0575We.f(i17);
                            g = AbstractC0575We.g(size2);
                            i6 = g + f13;
                            g2 = i6 + size2;
                            i16 = g2 + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 40:
                        List list14 = (List) unsafe.getObject(abstractC1823rr2, j);
                        OW ow15 = AbstractC1219iN.a;
                        size2 = list14.size() * 8;
                        if (size2 > 0) {
                            f13 = AbstractC0575We.f(i17);
                            g = AbstractC0575We.g(size2);
                            i6 = g + f13;
                            g2 = i6 + size2;
                            i16 = g2 + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 41:
                        List list15 = (List) unsafe.getObject(abstractC1823rr2, j);
                        OW ow16 = AbstractC1219iN.a;
                        size2 = list15.size() * 4;
                        if (size2 > 0) {
                            f13 = AbstractC0575We.f(i17);
                            g = AbstractC0575We.g(size2);
                            i6 = g + f13;
                            g2 = i6 + size2;
                            i16 = g2 + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 42:
                        List list16 = (List) unsafe.getObject(abstractC1823rr2, j);
                        OW ow17 = AbstractC1219iN.a;
                        size2 = list16.size();
                        if (size2 > 0) {
                            f13 = AbstractC0575We.f(i17);
                            g = AbstractC0575We.g(size2);
                            i6 = g + f13;
                            g2 = i6 + size2;
                            i16 = g2 + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 43:
                        size2 = AbstractC1219iN.h((List) unsafe.getObject(abstractC1823rr2, j));
                        if (size2 > 0) {
                            f13 = AbstractC0575We.f(i17);
                            g = AbstractC0575We.g(size2);
                            i6 = g + f13;
                            g2 = i6 + size2;
                            i16 = g2 + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 44:
                        size2 = AbstractC1219iN.a((List) unsafe.getObject(abstractC1823rr2, j));
                        if (size2 > 0) {
                            f13 = AbstractC0575We.f(i17);
                            g = AbstractC0575We.g(size2);
                            i6 = g + f13;
                            g2 = i6 + size2;
                            i16 = g2 + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 45:
                        List list17 = (List) unsafe.getObject(abstractC1823rr2, j);
                        OW ow18 = AbstractC1219iN.a;
                        size2 = list17.size() * 4;
                        if (size2 > 0) {
                            f13 = AbstractC0575We.f(i17);
                            g = AbstractC0575We.g(size2);
                            i6 = g + f13;
                            g2 = i6 + size2;
                            i16 = g2 + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 46:
                        List list18 = (List) unsafe.getObject(abstractC1823rr2, j);
                        OW ow19 = AbstractC1219iN.a;
                        size2 = list18.size() * 8;
                        if (size2 > 0) {
                            f13 = AbstractC0575We.f(i17);
                            g = AbstractC0575We.g(size2);
                            i6 = g + f13;
                            g2 = i6 + size2;
                            i16 = g2 + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 47:
                        size2 = AbstractC1219iN.f((List) unsafe.getObject(abstractC1823rr2, j));
                        if (size2 > 0) {
                            f13 = AbstractC0575We.f(i17);
                            g = AbstractC0575We.g(size2);
                            i6 = g + f13;
                            g2 = i6 + size2;
                            i16 = g2 + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 48:
                        size2 = AbstractC1219iN.g((List) unsafe.getObject(abstractC1823rr2, j));
                        if (size2 > 0) {
                            f13 = AbstractC0575We.f(i17);
                            g = AbstractC0575We.g(size2);
                            i6 = g + f13;
                            g2 = i6 + size2;
                            i16 = g2 + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 49:
                        List list19 = (List) unsafe.getObject(abstractC1823rr2, j);
                        InterfaceC1154hN q5 = c0949eD.q(i14);
                        OW ow20 = AbstractC1219iN.a;
                        int size9 = list19.size();
                        if (size9 == 0) {
                            i7 = 0;
                        } else {
                            int i35 = 0;
                            i7 = 0;
                            while (i35 < size9) {
                                RC rc2 = (RC) list19.get(i35);
                                int f16 = AbstractC0575We.f(i17) * 2;
                                AbstractC1823rr abstractC1823rr6 = (AbstractC1823rr) ((AbstractC1705q) rc2);
                                if (abstractC1823rr6.k()) {
                                    i9 = q5.e(abstractC1823rr6);
                                    if (i9 >= 0) {
                                        i8 = i22;
                                    } else {
                                        throw new IllegalStateException(AbstractC0657Zi.a(i9, "serialized size must be non-negative, was "));
                                    }
                                } else {
                                    int i36 = abstractC1823rr6.b & i22;
                                    if (i36 != i22) {
                                        i8 = i22;
                                    } else {
                                        i36 = q5.e(abstractC1823rr6);
                                        if (i36 >= 0) {
                                            i8 = i22;
                                            abstractC1823rr6.b = (abstractC1823rr6.b & Integer.MIN_VALUE) | (i36 & i8);
                                        } else {
                                            throw new IllegalStateException(AbstractC0657Zi.a(i36, "serialized size must be non-negative, was "));
                                        }
                                    }
                                    i9 = i36;
                                }
                                i7 = i9 + f16 + i7;
                                i35++;
                                i22 = i8;
                            }
                        }
                        i16 = i20 + i7;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 50:
                        Object object3 = unsafe.getObject(abstractC1823rr2, j);
                        Object p2 = c0949eD.p(i14);
                        c0949eD.o.getClass();
                        C1718qB c1718qB = (C1718qB) object3;
                        AbstractC1654pB abstractC1654pB = (AbstractC1654pB) p2;
                        if (!c1718qB.isEmpty()) {
                            f11 = 0;
                            for (Map.Entry entry : c1718qB.entrySet()) {
                                Object key = entry.getKey();
                                Object value = entry.getValue();
                                abstractC1654pB.getClass();
                                int f17 = AbstractC0575We.f(i17);
                                int a = AbstractC1654pB.a(abstractC1590oB, key, value);
                                f11 += AbstractC0575We.g(a) + a + f17;
                            }
                            i16 = i20 + f11;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        f11 = 0;
                        i16 = i20 + f11;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 51:
                        if (c0949eD.v(i17, i14, abstractC1823rr2)) {
                            f = AbstractC0575We.f(i17);
                            c = f + 8;
                            i16 = c + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 52:
                        if (c0949eD.v(i17, i14, abstractC1823rr2)) {
                            f14 = AbstractC0575We.f(i17);
                            c = f14 + 4;
                            i16 = c + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 53:
                        if (c0949eD.v(i17, i14, abstractC1823rr2)) {
                            long F = F(j, abstractC1823rr2);
                            size2 = AbstractC0575We.f(i17);
                            i6 = AbstractC0575We.h(F);
                            g2 = i6 + size2;
                            i16 = g2 + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 54:
                        if (c0949eD.v(i17, i14, abstractC1823rr2)) {
                            long F2 = F(j, abstractC1823rr2);
                            size2 = AbstractC0575We.f(i17);
                            i6 = AbstractC0575We.h(F2);
                            g2 = i6 + size2;
                            i16 = g2 + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 55:
                        if (c0949eD.v(i17, i14, abstractC1823rr2)) {
                            int E = E(j, abstractC1823rr2);
                            f7 = AbstractC0575We.f(i17);
                            i3 = AbstractC0575We.h(E);
                            c = i3 + f7;
                            i16 = c + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 56:
                        if (c0949eD.v(i17, i14, abstractC1823rr2)) {
                            f = AbstractC0575We.f(i17);
                            c = f + 8;
                            i16 = c + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 57:
                        if (c0949eD.v(i17, i14, abstractC1823rr2)) {
                            f14 = AbstractC0575We.f(i17);
                            c = f14 + 4;
                            i16 = c + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 58:
                        if (c0949eD.v(i17, i14, abstractC1823rr2)) {
                            c = AbstractC0575We.f(i17) + 1;
                            i16 = c + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 59:
                        if (c0949eD.v(i17, i14, abstractC1823rr2)) {
                            Object object4 = unsafe.getObject(abstractC1823rr2, j);
                            if (object4 instanceof C0716ac) {
                                e2 = AbstractC0575We.b(i17, (C0716ac) object4);
                            } else {
                                e2 = AbstractC0575We.e((String) object4) + AbstractC0575We.f(i17);
                            }
                            i16 = e2 + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 60:
                        if (c0949eD.v(i17, i14, abstractC1823rr2)) {
                            Object object5 = unsafe.getObject(abstractC1823rr2, j);
                            InterfaceC1154hN q6 = c0949eD.q(i14);
                            OW ow21 = AbstractC1219iN.a;
                            int f18 = AbstractC0575We.f(i17);
                            AbstractC1823rr abstractC1823rr7 = (AbstractC1823rr) ((AbstractC1705q) ((RC) object5));
                            if (abstractC1823rr7.k()) {
                                i10 = q6.e(abstractC1823rr7);
                                if (i10 < 0) {
                                    throw new IllegalStateException(AbstractC0657Zi.a(i10, "serialized size must be non-negative, was "));
                                }
                            } else {
                                int i37 = abstractC1823rr7.b & Integer.MAX_VALUE;
                                if (i37 != Integer.MAX_VALUE) {
                                    i10 = i37;
                                } else {
                                    int e5 = q6.e(abstractC1823rr7);
                                    if (e5 >= 0) {
                                        abstractC1823rr7.b = (Integer.MAX_VALUE & e5) | (abstractC1823rr7.b & Integer.MIN_VALUE);
                                        i10 = e5;
                                    } else {
                                        throw new IllegalStateException(AbstractC0657Zi.a(e5, "serialized size must be non-negative, was "));
                                    }
                                }
                            }
                            g2 = AbstractC0575We.g(i10) + i10 + f18;
                            i16 = g2 + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 61:
                        if (c0949eD.v(i17, i14, abstractC1823rr2)) {
                            c = AbstractC0575We.b(i17, (C0716ac) unsafe.getObject(abstractC1823rr2, j));
                            i16 = c + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 62:
                        if (c0949eD.v(i17, i14, abstractC1823rr2)) {
                            int E2 = E(j, abstractC1823rr2);
                            f7 = AbstractC0575We.f(i17);
                            i3 = AbstractC0575We.g(E2);
                            c = i3 + f7;
                            i16 = c + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 63:
                        if (c0949eD.v(i17, i14, abstractC1823rr2)) {
                            int E3 = E(j, abstractC1823rr2);
                            f7 = AbstractC0575We.f(i17);
                            i3 = AbstractC0575We.h(E3);
                            c = i3 + f7;
                            i16 = c + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 64:
                        if (c0949eD.v(i17, i14, abstractC1823rr2)) {
                            f14 = AbstractC0575We.f(i17);
                            c = f14 + 4;
                            i16 = c + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 65:
                        if (c0949eD.v(i17, i14, abstractC1823rr2)) {
                            f = AbstractC0575We.f(i17);
                            c = f + 8;
                            i16 = c + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 66:
                        if (c0949eD.v(i17, i14, abstractC1823rr2)) {
                            int E4 = E(j, abstractC1823rr2);
                            f7 = AbstractC0575We.f(i17);
                            i3 = AbstractC0575We.c(E4);
                            c = i3 + f7;
                            i16 = c + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 67:
                        if (c0949eD.v(i17, i14, abstractC1823rr2)) {
                            long F3 = F(j, abstractC1823rr2);
                            size2 = AbstractC0575We.f(i17);
                            i6 = AbstractC0575We.d(F3);
                            g2 = i6 + size2;
                            i16 = g2 + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    case 68:
                        if (c0949eD.v(i17, i14, abstractC1823rr2)) {
                            RC rc3 = (RC) unsafe.getObject(abstractC1823rr2, j);
                            InterfaceC1154hN q7 = c0949eD.q(i14);
                            int f19 = AbstractC0575We.f(i17) * 2;
                            AbstractC1823rr abstractC1823rr8 = (AbstractC1823rr) ((AbstractC1705q) rc3);
                            if (abstractC1823rr8.k()) {
                                i11 = q7.e(abstractC1823rr8);
                                if (i11 < 0) {
                                    throw new IllegalStateException(AbstractC0657Zi.a(i11, "serialized size must be non-negative, was "));
                                }
                            } else {
                                int i38 = abstractC1823rr8.b & Integer.MAX_VALUE;
                                if (i38 != Integer.MAX_VALUE) {
                                    i11 = i38;
                                } else {
                                    int e6 = q7.e(abstractC1823rr8);
                                    if (e6 >= 0) {
                                        abstractC1823rr8.b = (Integer.MAX_VALUE & e6) | (abstractC1823rr8.b & Integer.MIN_VALUE);
                                        i11 = e6;
                                    } else {
                                        throw new IllegalStateException(AbstractC0657Zi.a(e6, "serialized size must be non-negative, was "));
                                    }
                                }
                            }
                            c = i11 + f19;
                            i16 = c + i20;
                            i14 += 3;
                            abstractC1590oB = null;
                            i12 = 1048575;
                        }
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                    default:
                        i16 = i20;
                        i14 += 3;
                        abstractC1590oB = null;
                        i12 = 1048575;
                }
            } else {
                c0949eD.m.getClass();
                int b2 = abstractC1823rr2.c.b() + i16;
                if (c0949eD.f) {
                    c0949eD.n.getClass();
                    KP kp = ((AbstractC1568nr) abstractC1823rr2).e.a;
                    int i39 = kp.b;
                    int i40 = 0;
                    for (int i41 = 0; i41 < i39; i41++) {
                        LP c2 = kp.c(i41);
                        AbstractC1632or abstractC1632or = (AbstractC1632or) c2.a;
                        Object obj2 = c2.b;
                        abstractC1632or.getClass();
                        i40 += C0091Dn.b(null, 0, obj2);
                    }
                    for (Map.Entry entry2 : kp.d()) {
                        AbstractC1632or abstractC1632or2 = (AbstractC1632or) entry2.getKey();
                        Object value2 = entry2.getValue();
                        abstractC1632or2.getClass();
                        i40 += C0091Dn.b(null, 0, value2);
                    }
                    return b2 + i40;
                }
                return b2;
            }
        }
    }

    @Override // WV.InterfaceC1154hN
    public final void f(Object obj, C0601Xe c0601Xe) {
        c0601Xe.getClass();
        W(obj, c0601Xe);
    }

    @Override // WV.InterfaceC1154hN
    public final void g(Object obj, C0497Te c0497Te, C0984em c0984em) {
        c0984em.getClass();
        l(obj);
        w(this.m, this.n, obj, c0497Te, c0984em);
    }

    @Override // WV.InterfaceC1154hN
    public final Object h() {
        this.k.getClass();
        return (AbstractC1823rr) ((AbstractC1823rr) this.e).h(EnumC1760qr.d, null, null);
    }

    @Override // WV.InterfaceC1154hN
    public final void i(Object obj) {
        if (u(obj)) {
            if (obj instanceof AbstractC1823rr) {
                AbstractC1823rr abstractC1823rr = (AbstractC1823rr) obj;
                int i = (abstractC1823rr.b & Integer.MIN_VALUE) | Integer.MAX_VALUE;
                abstractC1823rr.a = 0;
                abstractC1823rr.b = i & Integer.MAX_VALUE;
            }
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i2 = 0; i2 < length; i2 += 3) {
                int V = V(i2);
                long j = 1048575 & V;
                int U = U(V);
                if (U != 9) {
                    if (U != 60 && U != 68) {
                        switch (U) {
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.l.getClass();
                                AbstractC1896t abstractC1896t = (AbstractC1896t) ((InterfaceC0126Ew) ZW.c.j(j, obj));
                                if (abstractC1896t.a) {
                                    abstractC1896t.a = false;
                                    break;
                                } else {
                                    break;
                                }
                            case 50:
                                Unsafe unsafe = q;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.o.getClass();
                                    ((C1718qB) object).a = false;
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (v(iArr[i2], i2, obj)) {
                        q(i2).i(q.getObject(obj, j));
                    }
                }
                if (s(i2, obj)) {
                    q(i2).i(q.getObject(obj, j));
                }
            }
            this.m.getClass();
            NW nw = ((AbstractC1823rr) obj).c;
            if (nw.e) {
                nw.e = false;
            }
            if (this.f) {
                this.n.getClass();
                ((AbstractC1568nr) obj).e.g();
            }
        }
    }

    @Override // WV.InterfaceC1154hN
    public final void j(Object obj, byte[] bArr, int i, int i2, P3 p3) {
        H(obj, bArr, i, i2, 0, p3);
    }

    public final boolean k(AbstractC1823rr abstractC1823rr, AbstractC1823rr abstractC1823rr2, int i) {
        if (s(i, abstractC1823rr) == s(i, abstractC1823rr2)) {
            return true;
        }
        return false;
    }

    public final Object n(Object obj, int i, Object obj2, OW ow, Object obj3) {
        InterfaceC0100Dw o;
        int i2 = this.a[i];
        Object j = ZW.c.j(V(i) & 1048575, obj);
        if (j == null || (o = o(i)) == null) {
            return obj2;
        }
        this.o.getClass();
        ((AbstractC1654pB) p(i)).getClass();
        Iterator it = ((C1718qB) j).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!o.a(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    ow.getClass();
                    obj2 = OW.a(obj3);
                }
                int a = AbstractC1654pB.a(null, entry.getKey(), entry.getValue());
                byte[] bArr = new byte[a];
                boolean z = AbstractC0575We.b;
                C0523Ue c0523Ue = new C0523Ue(bArr, a);
                try {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    C0091Dn.j(c0523Ue, null, 1, key);
                    C0091Dn.j(c0523Ue, null, 2, value);
                    if (c0523Ue.F() == 0) {
                        C0716ac c0716ac = new C0716ac(bArr);
                        ow.getClass();
                        ((NW) obj2).d(2 | (i2 << 3), c0716ac);
                        it.remove();
                    } else {
                        throw new IllegalStateException("Did not write as much data as expected.");
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return obj2;
    }

    public final InterfaceC0100Dw o(int i) {
        return (InterfaceC0100Dw) this.b[((i / 3) * 2) + 1];
    }

    public final Object p(int i) {
        return this.b[(i / 3) * 2];
    }

    public final InterfaceC1154hN q(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.b;
        InterfaceC1154hN interfaceC1154hN = (InterfaceC1154hN) objArr[i2];
        if (interfaceC1154hN != null) {
            return interfaceC1154hN;
        }
        InterfaceC1154hN a = C2109wJ.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final boolean s(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j == 1048575) {
            int V = V(i);
            long j2 = V & 1048575;
            switch (U(V)) {
                case 0:
                    if (Double.doubleToRawLongBits(ZW.c.f(j2, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(ZW.c.g(j2, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (ZW.c.i(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    if (ZW.c.i(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (ZW.c.h(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (ZW.c.i(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (ZW.c.h(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return ZW.c.d(j2, obj);
                case 8:
                    Object j3 = ZW.c.j(j2, obj);
                    if (j3 instanceof String) {
                        return !((String) j3).isEmpty();
                    }
                    if (j3 instanceof C0716ac) {
                        return !C0716ac.c.equals(j3);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (ZW.c.j(j2, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !C0716ac.c.equals(ZW.c.j(j2, obj));
                case 11:
                    if (ZW.c.h(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (ZW.c.h(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (ZW.c.h(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (ZW.c.i(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (ZW.c.h(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (ZW.c.i(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (ZW.c.j(j2, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i2 >>> 20)) & ZW.c.h(j, obj)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean t(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return s(i, obj);
        }
        if ((i3 & i4) != 0) {
            return true;
        }
        return false;
    }

    public final boolean v(int i, int i2, Object obj) {
        if (ZW.c.h(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0087, code lost:
    
        WV.OW.c(r6, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:?, code lost:
    
        return;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x00a0. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:45:0x086f A[LOOP:2: B:44:0x086d->B:45:0x086f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0880  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0839 A[Catch: all -> 0x0517, TryCatch #29 {all -> 0x0517, blocks: (B:57:0x0834, B:59:0x0839, B:60:0x083e, B:203:0x0505, B:206:0x051a, B:209:0x0534, B:221:0x0554, B:222:0x0558, B:223:0x056e, B:224:0x0584, B:225:0x059b, B:226:0x05b2, B:227:0x05c9, B:228:0x05e0, B:229:0x05f7, B:230:0x060e, B:233:0x0634, B:236:0x0647, B:237:0x0664, B:238:0x0682, B:239:0x06a0, B:241:0x06b8, B:244:0x06bf, B:245:0x06c5, B:246:0x06d1, B:247:0x06ee, B:248:0x0708, B:249:0x0727, B:250:0x0739, B:251:0x0758, B:252:0x0776, B:253:0x0794, B:254:0x07b1, B:255:0x07ce, B:256:0x07eb, B:257:0x080b, B:262:0x082a), top: B:56:0x0834 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0844 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void w(WV.OW r18, WV.C1049fm r19, java.lang.Object r20, WV.C0497Te r21, WV.C0984em r22) {
        /*
            Method dump skipped, instructions count: 2326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0949eD.w(WV.OW, WV.fm, java.lang.Object, WV.Te, WV.em):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        r8.put(r1, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a0, code lost:
    
        r7.i(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a3, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x(java.lang.Object r7, int r8, java.lang.Object r9, WV.C0984em r10, WV.C0497Te r11) {
        /*
            r6 = this;
            int r8 = r6.V(r8)
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r8 = r8 & r0
            long r0 = (long) r8
            WV.YW r8 = WV.ZW.c
            java.lang.Object r8 = r8.j(r0, r7)
            WV.rB r6 = r6.o
            if (r8 != 0) goto L20
            r6.getClass()
            WV.qB r8 = WV.C1718qB.b
            WV.qB r8 = r8.c()
            WV.ZW.k(r7, r0, r8)
            goto L37
        L20:
            r6.getClass()
            r2 = r8
            WV.qB r2 = (WV.C1718qB) r2
            boolean r2 = r2.a
            if (r2 != 0) goto L37
            WV.qB r2 = WV.C1718qB.b
            WV.qB r2 = r2.c()
            WV.C1781rB.a(r2, r8)
            WV.ZW.k(r7, r0, r2)
            r8 = r2
        L37:
            r6.getClass()
            WV.qB r8 = (WV.C1718qB) r8
            WV.pB r9 = (WV.AbstractC1654pB) r9
            r9.getClass()
            r6 = 2
            r11.w(r6)
            WV.Se r7 = r11.a
            int r9 = r7.C()
            int r9 = r7.j(r9)
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2 = r0
        L59:
            int r3 = r11.a()     // Catch: java.lang.Throwable -> L7d
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r3 == r4) goto L9d
            boolean r4 = r7.e()     // Catch: java.lang.Throwable -> L7d
            if (r4 == 0) goto L69
            goto L9d
        L69:
            r4 = 1
            java.lang.String r5 = "Unable to parse map entry."
            if (r3 == r4) goto L89
            if (r3 == r6) goto L7f
            boolean r3 = r11.x()     // Catch: java.lang.Throwable -> L7d com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
            if (r3 == 0) goto L77
            goto L59
        L77:
            com.google.protobuf.InvalidProtocolBufferException r3 = new com.google.protobuf.InvalidProtocolBufferException     // Catch: java.lang.Throwable -> L7d com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L7d com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
            throw r3     // Catch: java.lang.Throwable -> L7d com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
        L7d:
            r6 = move-exception
            goto La4
        L7f:
            r3 = 0
            java.lang.Class r4 = r0.getClass()     // Catch: java.lang.Throwable -> L7d com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
            java.lang.Object r2 = r11.i(r3, r4, r10)     // Catch: java.lang.Throwable -> L7d com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
            goto L59
        L89:
            r3 = 0
            r4 = 0
            java.lang.Object r1 = r11.i(r3, r4, r4)     // Catch: java.lang.Throwable -> L7d com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
            goto L59
        L90:
            boolean r3 = r11.x()     // Catch: java.lang.Throwable -> L7d
            if (r3 == 0) goto L97
            goto L59
        L97:
            com.google.protobuf.InvalidProtocolBufferException r6 = new com.google.protobuf.InvalidProtocolBufferException     // Catch: java.lang.Throwable -> L7d
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L7d
            throw r6     // Catch: java.lang.Throwable -> L7d
        L9d:
            r8.put(r1, r2)     // Catch: java.lang.Throwable -> L7d
            r7.i(r9)
            return
        La4:
            r7.i(r9)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0949eD.x(java.lang.Object, int, java.lang.Object, WV.em, WV.Te):void");
    }

    public final void y(int i, Object obj, Object obj2) {
        if (!s(i, obj2)) {
            return;
        }
        long V = V(i) & 1048575;
        Unsafe unsafe = q;
        Object object = unsafe.getObject(obj2, V);
        if (object != null) {
            InterfaceC1154hN q2 = q(i);
            if (!s(i, obj)) {
                if (!u(object)) {
                    unsafe.putObject(obj, V, object);
                } else {
                    Object h = q2.h();
                    q2.c(h, object);
                    unsafe.putObject(obj, V, h);
                }
                P(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, V);
            if (!u(object2)) {
                Object h2 = q2.h();
                q2.c(h2, object2);
                unsafe.putObject(obj, V, h2);
                object2 = h2;
            }
            q2.c(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + this.a[i] + " is present but null: " + String.valueOf(obj2));
    }

    public final void z(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (!v(i2, i, obj2)) {
            return;
        }
        long V = V(i) & 1048575;
        Unsafe unsafe = q;
        Object object = unsafe.getObject(obj2, V);
        if (object != null) {
            InterfaceC1154hN q2 = q(i);
            if (!v(i2, i, obj)) {
                if (!u(object)) {
                    unsafe.putObject(obj, V, object);
                } else {
                    Object h = q2.h();
                    q2.c(h, object);
                    unsafe.putObject(obj, V, h);
                }
                Q(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, V);
            if (!u(object2)) {
                Object h2 = q2.h();
                q2.c(h2, object2);
                unsafe.putObject(obj, V, h2);
                object2 = h2;
            }
            q2.c(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + String.valueOf(obj2));
    }
}
