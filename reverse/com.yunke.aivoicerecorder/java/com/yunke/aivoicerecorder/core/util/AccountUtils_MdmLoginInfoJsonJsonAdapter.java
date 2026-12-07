package com.yunke.aivoicerecorder.core.util;
public final class AccountUtils_MdmLoginInfoJsonJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public volatile reflect.Constructor d;

    public AccountUtils_MdmLoginInfoJsonJsonAdapter(e3.z p9)
    {
        z4.j.f("moshi", p9);
        String v3 = "userCompanyId";
        String v5 = "phone";
        this.a = V1.a.n(new String[] {"userId", "userType"}));
        l4.w v2 = l4.w.d;
        this.b = p9.b(String, v2, "userId");
        this.c = p9.b(Integer, v2, "userType");
        return;
    }

    public final Object a(e3.p p22)
    {
        z4.j.f("reader", p22);
        p22.d();
        int v3 = -1;
        com.yunke.aivoicerecorder.core.util.AccountUtils$MdmLoginInfoJson v4_1 = 0;
        String v5_1 = 0;
        String v6_1 = 0;
        String v7_0 = 0;
        String v8_0 = 0;
        String v9_0 = 0;
        String v10_0 = 0;
        while (p22.v()) {
            switch (p22.X(this.a)) {
                case -1:
                    p22.Z();
                    p22.f0();
                    break;
                case 0:
                    v4_1 = ((String) this.b.a(p22));
                    v3 &= -2;
                    break;
                case 1:
                    v5_1 = ((String) this.b.a(p22));
                    v3 &= -3;
                    break;
                case 2:
                    v6_1 = ((String) this.b.a(p22));
                    v3 &= -5;
                    break;
                case 3:
                    v7_0 = ((String) this.b.a(p22));
                    v3 &= -9;
                    break;
                case 4:
                    v8_0 = ((String) this.b.a(p22));
                    v3 &= -17;
                    break;
                case 5:
                    v9_0 = ((String) this.b.a(p22));
                    v3 &= -33;
                    break;
                case 6:
                    v10_0 = ((Integer) this.c.a(p22));
                    v3 &= -65;
                    break;
                default:
            }
        }
        p22.m();
        if (v3 != -128) {
            Integer v11_0 = v10_0;
            String v9_1 = v8_0;
            String v7_2 = v6_1;
            String v5_2 = v4_1;
            String v1_2 = this.d;
            if (v1_2 == null) {
                Class v14 = String;
                Class v16 = String;
                Class v18 = Integer;
                v1_2 = com.yunke.aivoicerecorder.core.util.AccountUtils$MdmLoginInfoJson.getDeclaredConstructor(new Class[] {String, g3.e.c}));
                this.d = v1_2;
                z4.j.e("also(...)", v1_2);
            }
            Integer.valueOf(v3);
            String v6 = v7_2;
            String v8 = v9_1;
            String v10 = v11_0;
            com.yunke.aivoicerecorder.core.util.AccountUtils$MdmLoginInfoJson v0_4 = v1_2.newInstance(new Object[] {v5_2, 0}));
            z4.j.e("newInstance(...)", v0_4);
            return ((com.yunke.aivoicerecorder.core.util.AccountUtils$MdmLoginInfoJson) v0_4);
        } else {
            return new com.yunke.aivoicerecorder.core.util.AccountUtils$MdmLoginInfoJson(v4_1, v5_1, v6_1, v7_0, v8_0, v9_0, v10_0);
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.core.util.AccountUtils$MdmLoginInfoJson) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("userId");
            e3.l v1 = this.b;
            v1.e(p3, ((com.yunke.aivoicerecorder.core.util.AccountUtils$MdmLoginInfoJson) p4).a);
            p3.u("company");
            v1.e(p3, ((com.yunke.aivoicerecorder.core.util.AccountUtils$MdmLoginInfoJson) p4).b);
            p3.u("userCompanyId");
            v1.e(p3, ((com.yunke.aivoicerecorder.core.util.AccountUtils$MdmLoginInfoJson) p4).c);
            p3.u("name");
            v1.e(p3, ((com.yunke.aivoicerecorder.core.util.AccountUtils$MdmLoginInfoJson) p4).d);
            p3.u("phone");
            v1.e(p3, ((com.yunke.aivoicerecorder.core.util.AccountUtils$MdmLoginInfoJson) p4).e);
            p3.u("token");
            v1.e(p3, ((com.yunke.aivoicerecorder.core.util.AccountUtils$MdmLoginInfoJson) p4).f);
            p3.u("userType");
            this.c.e(p3, ((com.yunke.aivoicerecorder.core.util.AccountUtils$MdmLoginInfoJson) p4).g);
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(51, "GeneratedJsonAdapter(AccountUtils.MdmLoginInfoJson)");
    }
}
