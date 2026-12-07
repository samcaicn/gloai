package com.yunke.aivoicerecorder.core.identity;
public final class LoginSessionJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public volatile reflect.Constructor d;

    public LoginSessionJsonAdapter(e3.z p9)
    {
        z4.j.f("moshi", p9);
        String v3 = "token";
        String v5 = "phone";
        this.a = V1.a.n(new String[] {"userId", "companyName"}));
        l4.w v2 = l4.w.d;
        this.b = p9.b(String, v2, "userId");
        this.c = p9.b(String, v2, "userName");
        return;
    }

    public final Object a(e3.p p24)
    {
        z4.j.f("reader", p24);
        p24.d();
        int v3 = -1;
        com.yunke.aivoicerecorder.core.identity.LoginSession v4_2 = 0;
        String v5_1 = 0;
        String v6_1 = 0;
        String v7_0 = 0;
        String v8_0 = 0;
        String v9_1 = 0;
        String v10_1 = 0;
        while (p24.v()) {
            switch (p24.X(this.a)) {
                case -1:
                    p24.Z();
                    p24.f0();
                    break;
                case 0:
                    v4_2 = ((String) this.b.a(p24));
                    if (v4_2 == null) {
                        throw g3.e.j("userId", "userId", p24);
                    }
                    break;
                case 1:
                    v5_1 = ((String) this.b.a(p24));
                    if (v5_1 == null) {
                        throw g3.e.j("companyCode", "companyCode", p24);
                    }
                    break;
                case 2:
                    v6_1 = ((String) this.b.a(p24));
                    if (v6_1 == null) {
                        throw g3.e.j("token", "token", p24);
                    }
                    break;
                case 3:
                    v7_0 = ((String) this.c.a(p24));
                    v3 &= -9;
                    break;
                case 4:
                    v8_0 = ((String) this.c.a(p24));
                    v3 &= -17;
                    break;
                case 5:
                    v9_1 = ((String) this.c.a(p24));
                    v3 &= -33;
                    break;
                case 6:
                    v10_1 = ((String) this.c.a(p24));
                    v3 &= -65;
                    break;
                default:
            }
        }
        p24.m();
        if (v3 != -121) {
            Integer v11_1 = v10_1;
            String v9_2 = v8_0;
            String v7_2 = v6_1;
            String v6_2 = v5_1;
            String v5_2 = v4_2;
            com.yunke.aivoicerecorder.core.identity.LoginSession v4_3 = this.d;
            if (v4_3 == null) {
                Class v16 = String;
                Class v18 = String;
                Class v20 = String;
                v4_3 = com.yunke.aivoicerecorder.core.identity.LoginSession.getDeclaredConstructor(new Class[] {String, g3.e.c}));
                this.d = v4_3;
                z4.j.e("also(...)", v4_3);
            }
            G0.e v0_6 = v4_3;
            if (v5_2 == null) {
                throw g3.e.e("userId", "userId", p24);
            } else {
                if (v6_2 == null) {
                    throw g3.e.e("companyCode", "companyCode", p24);
                } else {
                    if (v7_2 == null) {
                        throw g3.e.e("token", "token", p24);
                    } else {
                        Integer.valueOf(v3);
                        String v6 = v7_2;
                        String v8 = v9_2;
                        String v10 = v11_1;
                        G0.e v0_10 = v0_6.newInstance(new Object[] {v5_2, 0}));
                        z4.j.e("newInstance(...)", v0_10);
                        return ((com.yunke.aivoicerecorder.core.identity.LoginSession) v0_10);
                    }
                }
            }
        } else {
            String v7_3 = v6_1;
            String v6_3 = v5_1;
            String v5_3 = v4_2;
            if (v5_3 == null) {
                throw g3.e.e("userId", "userId", p24);
            } else {
                if (v6_3 == null) {
                    throw g3.e.e("companyCode", "companyCode", p24);
                } else {
                    if (v7_3 == null) {
                        throw g3.e.e("token", "token", p24);
                    } else {
                        return new com.yunke.aivoicerecorder.core.identity.LoginSession(v5_3, v6_3, v7_3, v7_0, v8_0, v9_1, v10_1);
                    }
                }
            }
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.core.identity.LoginSession) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("userId");
            e3.l v1 = this.b;
            v1.e(p3, ((com.yunke.aivoicerecorder.core.identity.LoginSession) p4).a);
            p3.u("companyCode");
            v1.e(p3, ((com.yunke.aivoicerecorder.core.identity.LoginSession) p4).b);
            p3.u("token");
            v1.e(p3, ((com.yunke.aivoicerecorder.core.identity.LoginSession) p4).c);
            p3.u("userName");
            NullPointerException v2_1 = this.c;
            v2_1.e(p3, ((com.yunke.aivoicerecorder.core.identity.LoginSession) p4).d);
            p3.u("phone");
            v2_1.e(p3, ((com.yunke.aivoicerecorder.core.identity.LoginSession) p4).e);
            p3.u("headUrl");
            v2_1.e(p3, ((com.yunke.aivoicerecorder.core.identity.LoginSession) p4).f);
            p3.u("companyName");
            v2_1.e(p3, ((com.yunke.aivoicerecorder.core.identity.LoginSession) p4).g);
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(34, "GeneratedJsonAdapter(LoginSession)");
    }
}
