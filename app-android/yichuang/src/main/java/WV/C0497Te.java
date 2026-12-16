package WV;

import com.google.protobuf.InvalidProtocolBufferException;
import java.io.IOException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Te, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0497Te {
    public final AbstractC0471Se a;
    public int b;
    public int c;
    public int d = 0;

    public C0497Te(AbstractC0471Se abstractC0471Se) {
        AbstractC0152Fw.a(abstractC0471Se, "input");
        this.a = abstractC0471Se;
        abstractC0471Se.c = this;
    }

    public static void y(int i) {
        if ((i & 3) == 0) {
        } else {
            throw InvalidProtocolBufferException.g();
        }
    }

    public static void z(int i) {
        if ((i & 7) == 0) {
        } else {
            throw InvalidProtocolBufferException.g();
        }
    }

    public final int a() {
        int i = this.d;
        if (i != 0) {
            this.b = i;
            this.d = 0;
        } else {
            this.b = this.a.B();
        }
        int i2 = this.b;
        if (i2 != 0 && i2 != this.c) {
            return i2 >>> 3;
        }
        return Integer.MAX_VALUE;
    }

    public final void b(Object obj, InterfaceC1154hN interfaceC1154hN, C0984em c0984em) {
        int i = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        try {
            interfaceC1154hN.g(obj, this, c0984em);
            if (this.b == this.c) {
            } else {
                throw InvalidProtocolBufferException.g();
            }
        } finally {
            this.c = i;
        }
    }

    public final void c(Object obj, InterfaceC1154hN interfaceC1154hN, C0984em c0984em) {
        AbstractC0471Se abstractC0471Se = this.a;
        int C = abstractC0471Se.C();
        if (abstractC0471Se.a + abstractC0471Se.b < 100) {
            int j = abstractC0471Se.j(C);
            abstractC0471Se.a++;
            interfaceC1154hN.g(obj, this, c0984em);
            abstractC0471Se.a(0);
            abstractC0471Se.a--;
            abstractC0471Se.i(j);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void d(InterfaceC0126Ew interfaceC0126Ew) {
        int B;
        int B2;
        boolean z = interfaceC0126Ew instanceof AbstractC0131Fb;
        AbstractC0471Se abstractC0471Se = this.a;
        if (z) {
            AbstractC0131Fb abstractC0131Fb = (AbstractC0131Fb) interfaceC0126Ew;
            int i = this.b & 7;
            if (i != 0) {
                if (i == 2) {
                    int d = abstractC0471Se.d() + abstractC0471Se.C();
                    do {
                        abstractC0131Fb.c(abstractC0471Se.k());
                    } while (abstractC0471Se.d() < d);
                    v(d);
                    return;
                }
                throw InvalidProtocolBufferException.d();
            }
            do {
                abstractC0131Fb.c(abstractC0471Se.k());
                if (!abstractC0471Se.e()) {
                    B2 = abstractC0471Se.B();
                } else {
                    return;
                }
            } while (B2 == this.b);
            this.d = B2;
            return;
        }
        int i2 = this.b & 7;
        if (i2 != 0) {
            if (i2 == 2) {
                int d2 = abstractC0471Se.d() + abstractC0471Se.C();
                do {
                    interfaceC0126Ew.add(Boolean.valueOf(abstractC0471Se.k()));
                } while (abstractC0471Se.d() < d2);
                v(d2);
                return;
            }
            throw InvalidProtocolBufferException.d();
        }
        do {
            interfaceC0126Ew.add(Boolean.valueOf(abstractC0471Se.k()));
            if (abstractC0471Se.e()) {
                return;
            } else {
                B = abstractC0471Se.B();
            }
        } while (B == this.b);
        this.d = B;
    }

    public final C0716ac e() {
        w(2);
        return this.a.l();
    }

    public final void f(InterfaceC0126Ew interfaceC0126Ew) {
        int B;
        if ((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.d();
        }
        do {
            interfaceC0126Ew.add(e());
            AbstractC0471Se abstractC0471Se = this.a;
            if (abstractC0471Se.e()) {
                return;
            } else {
                B = abstractC0471Se.B();
            }
        } while (B == this.b);
        this.d = B;
    }

    public final void g(InterfaceC0126Ew interfaceC0126Ew) {
        int B;
        int B2;
        boolean z = interfaceC0126Ew instanceof AbstractC1625ok;
        AbstractC0471Se abstractC0471Se = this.a;
        if (z) {
            AbstractC1625ok abstractC1625ok = (AbstractC1625ok) interfaceC0126Ew;
            int i = this.b & 7;
            if (i != 1) {
                if (i == 2) {
                    int C = abstractC0471Se.C();
                    z(C);
                    int d = abstractC0471Se.d() + C;
                    do {
                        abstractC1625ok.c(abstractC0471Se.m());
                    } while (abstractC0471Se.d() < d);
                    return;
                }
                throw InvalidProtocolBufferException.d();
            }
            do {
                abstractC1625ok.c(abstractC0471Se.m());
                if (!abstractC0471Se.e()) {
                    B2 = abstractC0471Se.B();
                } else {
                    return;
                }
            } while (B2 == this.b);
            this.d = B2;
            return;
        }
        int i2 = this.b & 7;
        if (i2 != 1) {
            if (i2 == 2) {
                int C2 = abstractC0471Se.C();
                z(C2);
                int d2 = abstractC0471Se.d() + C2;
                do {
                    interfaceC0126Ew.add(Double.valueOf(abstractC0471Se.m()));
                } while (abstractC0471Se.d() < d2);
                return;
            }
            throw InvalidProtocolBufferException.d();
        }
        do {
            interfaceC0126Ew.add(Double.valueOf(abstractC0471Se.m()));
            if (abstractC0471Se.e()) {
                return;
            } else {
                B = abstractC0471Se.B();
            }
        } while (B == this.b);
        this.d = B;
    }

    public final void h(InterfaceC0126Ew interfaceC0126Ew) {
        int B;
        int B2;
        boolean z = interfaceC0126Ew instanceof C1124gw;
        AbstractC0471Se abstractC0471Se = this.a;
        if (z) {
            C1124gw c1124gw = (C1124gw) interfaceC0126Ew;
            int i = this.b & 7;
            if (i != 0) {
                if (i == 2) {
                    int d = abstractC0471Se.d() + abstractC0471Se.C();
                    do {
                        c1124gw.c(abstractC0471Se.n());
                    } while (abstractC0471Se.d() < d);
                    v(d);
                    return;
                }
                throw InvalidProtocolBufferException.d();
            }
            do {
                c1124gw.c(abstractC0471Se.n());
                if (!abstractC0471Se.e()) {
                    B2 = abstractC0471Se.B();
                } else {
                    return;
                }
            } while (B2 == this.b);
            this.d = B2;
            return;
        }
        int i2 = this.b & 7;
        if (i2 != 0) {
            if (i2 == 2) {
                int d2 = abstractC0471Se.d() + abstractC0471Se.C();
                do {
                    interfaceC0126Ew.add(Integer.valueOf(abstractC0471Se.n()));
                } while (abstractC0471Se.d() < d2);
                v(d2);
                return;
            }
            throw InvalidProtocolBufferException.d();
        }
        do {
            interfaceC0126Ew.add(Integer.valueOf(abstractC0471Se.n()));
            if (abstractC0471Se.e()) {
                return;
            } else {
                B = abstractC0471Se.B();
            }
        } while (B == this.b);
        this.d = B;
    }

    public final Object i(q10 q10Var, Class cls, C0984em c0984em) {
        int ordinal = q10Var.ordinal();
        AbstractC0471Se abstractC0471Se = this.a;
        switch (ordinal) {
            case 0:
                w(1);
                return Double.valueOf(abstractC0471Se.m());
            case 1:
                w(5);
                return Float.valueOf(abstractC0471Se.q());
            case 2:
                w(0);
                return Long.valueOf(abstractC0471Se.s());
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                w(0);
                return Long.valueOf(abstractC0471Se.D());
            case 4:
                w(0);
                return Integer.valueOf(abstractC0471Se.r());
            case 5:
                w(1);
                return Long.valueOf(abstractC0471Se.p());
            case 6:
                w(5);
                return Integer.valueOf(abstractC0471Se.o());
            case 7:
                w(0);
                return Boolean.valueOf(abstractC0471Se.k());
            case 8:
                w(2);
                return abstractC0471Se.A();
            case 9:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case 10:
                w(2);
                InterfaceC1154hN a = C2109wJ.c.a(cls);
                Object h = a.h();
                c(h, a, c0984em);
                a.i(h);
                return h;
            case 11:
                return e();
            case 12:
                w(0);
                return Integer.valueOf(abstractC0471Se.C());
            case 13:
                w(0);
                return Integer.valueOf(abstractC0471Se.n());
            case 14:
                w(5);
                return Integer.valueOf(abstractC0471Se.v());
            case 15:
                w(1);
                return Long.valueOf(abstractC0471Se.w());
            case 16:
                w(0);
                return Integer.valueOf(abstractC0471Se.x());
            case 17:
                w(0);
                return Long.valueOf(abstractC0471Se.y());
        }
    }

    public final void j(InterfaceC0126Ew interfaceC0126Ew) {
        int B;
        int B2;
        boolean z = interfaceC0126Ew instanceof C1124gw;
        AbstractC0471Se abstractC0471Se = this.a;
        if (z) {
            C1124gw c1124gw = (C1124gw) interfaceC0126Ew;
            int i = this.b & 7;
            if (i != 2) {
                if (i != 5) {
                    throw InvalidProtocolBufferException.d();
                }
                do {
                    c1124gw.c(abstractC0471Se.o());
                    if (!abstractC0471Se.e()) {
                        B2 = abstractC0471Se.B();
                    } else {
                        return;
                    }
                } while (B2 == this.b);
                this.d = B2;
                return;
            }
            int C = abstractC0471Se.C();
            y(C);
            int d = abstractC0471Se.d() + C;
            do {
                c1124gw.c(abstractC0471Se.o());
            } while (abstractC0471Se.d() < d);
            return;
        }
        int i2 = this.b & 7;
        if (i2 != 2) {
            if (i2 != 5) {
                throw InvalidProtocolBufferException.d();
            }
            do {
                interfaceC0126Ew.add(Integer.valueOf(abstractC0471Se.o()));
                if (!abstractC0471Se.e()) {
                    B = abstractC0471Se.B();
                } else {
                    return;
                }
            } while (B == this.b);
            this.d = B;
            return;
        }
        int C2 = abstractC0471Se.C();
        y(C2);
        int d2 = abstractC0471Se.d() + C2;
        do {
            interfaceC0126Ew.add(Integer.valueOf(abstractC0471Se.o()));
        } while (abstractC0471Se.d() < d2);
    }

    public final void k(InterfaceC0126Ew interfaceC0126Ew) {
        int B;
        int B2;
        boolean z = interfaceC0126Ew instanceof IA;
        AbstractC0471Se abstractC0471Se = this.a;
        if (z) {
            IA ia = (IA) interfaceC0126Ew;
            int i = this.b & 7;
            if (i != 1) {
                if (i == 2) {
                    int C = abstractC0471Se.C();
                    z(C);
                    int d = abstractC0471Se.d() + C;
                    do {
                        ia.c(abstractC0471Se.p());
                    } while (abstractC0471Se.d() < d);
                    return;
                }
                throw InvalidProtocolBufferException.d();
            }
            do {
                ia.c(abstractC0471Se.p());
                if (!abstractC0471Se.e()) {
                    B2 = abstractC0471Se.B();
                } else {
                    return;
                }
            } while (B2 == this.b);
            this.d = B2;
            return;
        }
        int i2 = this.b & 7;
        if (i2 != 1) {
            if (i2 == 2) {
                int C2 = abstractC0471Se.C();
                z(C2);
                int d2 = abstractC0471Se.d() + C2;
                do {
                    interfaceC0126Ew.add(Long.valueOf(abstractC0471Se.p()));
                } while (abstractC0471Se.d() < d2);
                return;
            }
            throw InvalidProtocolBufferException.d();
        }
        do {
            interfaceC0126Ew.add(Long.valueOf(abstractC0471Se.p()));
            if (abstractC0471Se.e()) {
                return;
            } else {
                B = abstractC0471Se.B();
            }
        } while (B == this.b);
        this.d = B;
    }

    public final void l(InterfaceC0126Ew interfaceC0126Ew) {
        int B;
        int B2;
        boolean z = interfaceC0126Ew instanceof AbstractC0118Eo;
        AbstractC0471Se abstractC0471Se = this.a;
        if (z) {
            AbstractC0118Eo abstractC0118Eo = (AbstractC0118Eo) interfaceC0126Ew;
            int i = this.b & 7;
            if (i != 2) {
                if (i != 5) {
                    throw InvalidProtocolBufferException.d();
                }
                do {
                    abstractC0118Eo.c(abstractC0471Se.q());
                    if (!abstractC0471Se.e()) {
                        B2 = abstractC0471Se.B();
                    } else {
                        return;
                    }
                } while (B2 == this.b);
                this.d = B2;
                return;
            }
            int C = abstractC0471Se.C();
            y(C);
            int d = abstractC0471Se.d() + C;
            do {
                abstractC0118Eo.c(abstractC0471Se.q());
            } while (abstractC0471Se.d() < d);
            return;
        }
        int i2 = this.b & 7;
        if (i2 != 2) {
            if (i2 != 5) {
                throw InvalidProtocolBufferException.d();
            }
            do {
                interfaceC0126Ew.add(Float.valueOf(abstractC0471Se.q()));
                if (!abstractC0471Se.e()) {
                    B = abstractC0471Se.B();
                } else {
                    return;
                }
            } while (B == this.b);
            this.d = B;
            return;
        }
        int C2 = abstractC0471Se.C();
        y(C2);
        int d2 = abstractC0471Se.d() + C2;
        do {
            interfaceC0126Ew.add(Float.valueOf(abstractC0471Se.q()));
        } while (abstractC0471Se.d() < d2);
    }

    public final void m(InterfaceC0126Ew interfaceC0126Ew) {
        int B;
        int B2;
        boolean z = interfaceC0126Ew instanceof C1124gw;
        AbstractC0471Se abstractC0471Se = this.a;
        if (z) {
            C1124gw c1124gw = (C1124gw) interfaceC0126Ew;
            int i = this.b & 7;
            if (i != 0) {
                if (i == 2) {
                    int d = abstractC0471Se.d() + abstractC0471Se.C();
                    do {
                        c1124gw.c(abstractC0471Se.r());
                    } while (abstractC0471Se.d() < d);
                    v(d);
                    return;
                }
                throw InvalidProtocolBufferException.d();
            }
            do {
                c1124gw.c(abstractC0471Se.r());
                if (!abstractC0471Se.e()) {
                    B2 = abstractC0471Se.B();
                } else {
                    return;
                }
            } while (B2 == this.b);
            this.d = B2;
            return;
        }
        int i2 = this.b & 7;
        if (i2 != 0) {
            if (i2 == 2) {
                int d2 = abstractC0471Se.d() + abstractC0471Se.C();
                do {
                    interfaceC0126Ew.add(Integer.valueOf(abstractC0471Se.r()));
                } while (abstractC0471Se.d() < d2);
                v(d2);
                return;
            }
            throw InvalidProtocolBufferException.d();
        }
        do {
            interfaceC0126Ew.add(Integer.valueOf(abstractC0471Se.r()));
            if (abstractC0471Se.e()) {
                return;
            } else {
                B = abstractC0471Se.B();
            }
        } while (B == this.b);
        this.d = B;
    }

    public final void n(InterfaceC0126Ew interfaceC0126Ew) {
        int B;
        int B2;
        boolean z = interfaceC0126Ew instanceof IA;
        AbstractC0471Se abstractC0471Se = this.a;
        if (z) {
            IA ia = (IA) interfaceC0126Ew;
            int i = this.b & 7;
            if (i != 0) {
                if (i == 2) {
                    int d = abstractC0471Se.d() + abstractC0471Se.C();
                    do {
                        ia.c(abstractC0471Se.s());
                    } while (abstractC0471Se.d() < d);
                    v(d);
                    return;
                }
                throw InvalidProtocolBufferException.d();
            }
            do {
                ia.c(abstractC0471Se.s());
                if (!abstractC0471Se.e()) {
                    B2 = abstractC0471Se.B();
                } else {
                    return;
                }
            } while (B2 == this.b);
            this.d = B2;
            return;
        }
        int i2 = this.b & 7;
        if (i2 != 0) {
            if (i2 == 2) {
                int d2 = abstractC0471Se.d() + abstractC0471Se.C();
                do {
                    interfaceC0126Ew.add(Long.valueOf(abstractC0471Se.s()));
                } while (abstractC0471Se.d() < d2);
                v(d2);
                return;
            }
            throw InvalidProtocolBufferException.d();
        }
        do {
            interfaceC0126Ew.add(Long.valueOf(abstractC0471Se.s()));
            if (abstractC0471Se.e()) {
                return;
            } else {
                B = abstractC0471Se.B();
            }
        } while (B == this.b);
        this.d = B;
    }

    public final void o(InterfaceC0126Ew interfaceC0126Ew) {
        int B;
        int B2;
        boolean z = interfaceC0126Ew instanceof C1124gw;
        AbstractC0471Se abstractC0471Se = this.a;
        if (z) {
            C1124gw c1124gw = (C1124gw) interfaceC0126Ew;
            int i = this.b & 7;
            if (i != 2) {
                if (i != 5) {
                    throw InvalidProtocolBufferException.d();
                }
                do {
                    c1124gw.c(abstractC0471Se.v());
                    if (!abstractC0471Se.e()) {
                        B2 = abstractC0471Se.B();
                    } else {
                        return;
                    }
                } while (B2 == this.b);
                this.d = B2;
                return;
            }
            int C = abstractC0471Se.C();
            y(C);
            int d = abstractC0471Se.d() + C;
            do {
                c1124gw.c(abstractC0471Se.v());
            } while (abstractC0471Se.d() < d);
            return;
        }
        int i2 = this.b & 7;
        if (i2 != 2) {
            if (i2 != 5) {
                throw InvalidProtocolBufferException.d();
            }
            do {
                interfaceC0126Ew.add(Integer.valueOf(abstractC0471Se.v()));
                if (!abstractC0471Se.e()) {
                    B = abstractC0471Se.B();
                } else {
                    return;
                }
            } while (B == this.b);
            this.d = B;
            return;
        }
        int C2 = abstractC0471Se.C();
        y(C2);
        int d2 = abstractC0471Se.d() + C2;
        do {
            interfaceC0126Ew.add(Integer.valueOf(abstractC0471Se.v()));
        } while (abstractC0471Se.d() < d2);
    }

    public final void p(InterfaceC0126Ew interfaceC0126Ew) {
        int B;
        int B2;
        boolean z = interfaceC0126Ew instanceof IA;
        AbstractC0471Se abstractC0471Se = this.a;
        if (z) {
            IA ia = (IA) interfaceC0126Ew;
            int i = this.b & 7;
            if (i != 1) {
                if (i == 2) {
                    int C = abstractC0471Se.C();
                    z(C);
                    int d = abstractC0471Se.d() + C;
                    do {
                        ia.c(abstractC0471Se.w());
                    } while (abstractC0471Se.d() < d);
                    return;
                }
                throw InvalidProtocolBufferException.d();
            }
            do {
                ia.c(abstractC0471Se.w());
                if (!abstractC0471Se.e()) {
                    B2 = abstractC0471Se.B();
                } else {
                    return;
                }
            } while (B2 == this.b);
            this.d = B2;
            return;
        }
        int i2 = this.b & 7;
        if (i2 != 1) {
            if (i2 == 2) {
                int C2 = abstractC0471Se.C();
                z(C2);
                int d2 = abstractC0471Se.d() + C2;
                do {
                    interfaceC0126Ew.add(Long.valueOf(abstractC0471Se.w()));
                } while (abstractC0471Se.d() < d2);
                return;
            }
            throw InvalidProtocolBufferException.d();
        }
        do {
            interfaceC0126Ew.add(Long.valueOf(abstractC0471Se.w()));
            if (abstractC0471Se.e()) {
                return;
            } else {
                B = abstractC0471Se.B();
            }
        } while (B == this.b);
        this.d = B;
    }

    public final void q(InterfaceC0126Ew interfaceC0126Ew) {
        int B;
        int B2;
        boolean z = interfaceC0126Ew instanceof C1124gw;
        AbstractC0471Se abstractC0471Se = this.a;
        if (z) {
            C1124gw c1124gw = (C1124gw) interfaceC0126Ew;
            int i = this.b & 7;
            if (i != 0) {
                if (i == 2) {
                    int d = abstractC0471Se.d() + abstractC0471Se.C();
                    do {
                        c1124gw.c(abstractC0471Se.x());
                    } while (abstractC0471Se.d() < d);
                    v(d);
                    return;
                }
                throw InvalidProtocolBufferException.d();
            }
            do {
                c1124gw.c(abstractC0471Se.x());
                if (!abstractC0471Se.e()) {
                    B2 = abstractC0471Se.B();
                } else {
                    return;
                }
            } while (B2 == this.b);
            this.d = B2;
            return;
        }
        int i2 = this.b & 7;
        if (i2 != 0) {
            if (i2 == 2) {
                int d2 = abstractC0471Se.d() + abstractC0471Se.C();
                do {
                    interfaceC0126Ew.add(Integer.valueOf(abstractC0471Se.x()));
                } while (abstractC0471Se.d() < d2);
                v(d2);
                return;
            }
            throw InvalidProtocolBufferException.d();
        }
        do {
            interfaceC0126Ew.add(Integer.valueOf(abstractC0471Se.x()));
            if (abstractC0471Se.e()) {
                return;
            } else {
                B = abstractC0471Se.B();
            }
        } while (B == this.b);
        this.d = B;
    }

    public final void r(InterfaceC0126Ew interfaceC0126Ew) {
        int B;
        int B2;
        boolean z = interfaceC0126Ew instanceof IA;
        AbstractC0471Se abstractC0471Se = this.a;
        if (z) {
            IA ia = (IA) interfaceC0126Ew;
            int i = this.b & 7;
            if (i != 0) {
                if (i == 2) {
                    int d = abstractC0471Se.d() + abstractC0471Se.C();
                    do {
                        ia.c(abstractC0471Se.y());
                    } while (abstractC0471Se.d() < d);
                    v(d);
                    return;
                }
                throw InvalidProtocolBufferException.d();
            }
            do {
                ia.c(abstractC0471Se.y());
                if (!abstractC0471Se.e()) {
                    B2 = abstractC0471Se.B();
                } else {
                    return;
                }
            } while (B2 == this.b);
            this.d = B2;
            return;
        }
        int i2 = this.b & 7;
        if (i2 != 0) {
            if (i2 == 2) {
                int d2 = abstractC0471Se.d() + abstractC0471Se.C();
                do {
                    interfaceC0126Ew.add(Long.valueOf(abstractC0471Se.y()));
                } while (abstractC0471Se.d() < d2);
                v(d2);
                return;
            }
            throw InvalidProtocolBufferException.d();
        }
        do {
            interfaceC0126Ew.add(Long.valueOf(abstractC0471Se.y()));
            if (abstractC0471Se.e()) {
                return;
            } else {
                B = abstractC0471Se.B();
            }
        } while (B == this.b);
        this.d = B;
    }

    public final void s(InterfaceC0126Ew interfaceC0126Ew, boolean z) {
        String z2;
        int B;
        if ((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.d();
        }
        do {
            AbstractC0471Se abstractC0471Se = this.a;
            if (z) {
                w(2);
                z2 = abstractC0471Se.A();
            } else {
                w(2);
                z2 = abstractC0471Se.z();
            }
            interfaceC0126Ew.add(z2);
            if (abstractC0471Se.e()) {
                return;
            } else {
                B = abstractC0471Se.B();
            }
        } while (B == this.b);
        this.d = B;
    }

    public final void t(InterfaceC0126Ew interfaceC0126Ew) {
        int B;
        int B2;
        boolean z = interfaceC0126Ew instanceof C1124gw;
        AbstractC0471Se abstractC0471Se = this.a;
        if (z) {
            C1124gw c1124gw = (C1124gw) interfaceC0126Ew;
            int i = this.b & 7;
            if (i != 0) {
                if (i == 2) {
                    int d = abstractC0471Se.d() + abstractC0471Se.C();
                    do {
                        c1124gw.c(abstractC0471Se.C());
                    } while (abstractC0471Se.d() < d);
                    v(d);
                    return;
                }
                throw InvalidProtocolBufferException.d();
            }
            do {
                c1124gw.c(abstractC0471Se.C());
                if (!abstractC0471Se.e()) {
                    B2 = abstractC0471Se.B();
                } else {
                    return;
                }
            } while (B2 == this.b);
            this.d = B2;
            return;
        }
        int i2 = this.b & 7;
        if (i2 != 0) {
            if (i2 == 2) {
                int d2 = abstractC0471Se.d() + abstractC0471Se.C();
                do {
                    interfaceC0126Ew.add(Integer.valueOf(abstractC0471Se.C()));
                } while (abstractC0471Se.d() < d2);
                v(d2);
                return;
            }
            throw InvalidProtocolBufferException.d();
        }
        do {
            interfaceC0126Ew.add(Integer.valueOf(abstractC0471Se.C()));
            if (abstractC0471Se.e()) {
                return;
            } else {
                B = abstractC0471Se.B();
            }
        } while (B == this.b);
        this.d = B;
    }

    public final void u(InterfaceC0126Ew interfaceC0126Ew) {
        int B;
        int B2;
        boolean z = interfaceC0126Ew instanceof IA;
        AbstractC0471Se abstractC0471Se = this.a;
        if (z) {
            IA ia = (IA) interfaceC0126Ew;
            int i = this.b & 7;
            if (i != 0) {
                if (i == 2) {
                    int d = abstractC0471Se.d() + abstractC0471Se.C();
                    do {
                        ia.c(abstractC0471Se.D());
                    } while (abstractC0471Se.d() < d);
                    v(d);
                    return;
                }
                throw InvalidProtocolBufferException.d();
            }
            do {
                ia.c(abstractC0471Se.D());
                if (!abstractC0471Se.e()) {
                    B2 = abstractC0471Se.B();
                } else {
                    return;
                }
            } while (B2 == this.b);
            this.d = B2;
            return;
        }
        int i2 = this.b & 7;
        if (i2 != 0) {
            if (i2 == 2) {
                int d2 = abstractC0471Se.d() + abstractC0471Se.C();
                do {
                    interfaceC0126Ew.add(Long.valueOf(abstractC0471Se.D()));
                } while (abstractC0471Se.d() < d2);
                v(d2);
                return;
            }
            throw InvalidProtocolBufferException.d();
        }
        do {
            interfaceC0126Ew.add(Long.valueOf(abstractC0471Se.D()));
            if (abstractC0471Se.e()) {
                return;
            } else {
                B = abstractC0471Se.B();
            }
        } while (B == this.b);
        this.d = B;
    }

    public final void v(int i) {
        if (this.a.d() == i) {
        } else {
            throw InvalidProtocolBufferException.h();
        }
    }

    public final void w(int i) {
        if ((this.b & 7) == i) {
        } else {
            throw InvalidProtocolBufferException.d();
        }
    }

    public final boolean x() {
        int i;
        AbstractC0471Se abstractC0471Se = this.a;
        if (!abstractC0471Se.e() && (i = this.b) != this.c) {
            return abstractC0471Se.E(i);
        }
        return false;
    }
}
