package com.yunke.aivoicerecorder.data.remote.dto;
public final class CrmCustomerSyncRequestJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public volatile reflect.Constructor e;

    public CrmCustomerSyncRequestJsonAdapter(e3.z p31)
    {
        z4.j.f("moshi", p31);
        com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequestJsonAdapter v0_1 = ;
String v5 = "cellPhone2";
        String v7 = "position";
        String v9 = "qq";
        String v11 = "birthday";
        String v13 = "groups";
        String v15 = "userName";
        String v17 = "comAdress";
        String v19 = "scope";
        String v21 = "registCapi";
        String v23 = "employeesNum";
        String v25 = "industry";
        String v27 = "comInfo";
        v0_1.a = V1.a.n(new String[] {"customerName", "status"}));
        l4.w v4 = l4.w.d;
        v0_1.b = p31.b(String, v4, "customerName");
        v0_1.c = p31.b(String, v4, "cellPhone");
        v0_1.d = p31.b(Integer.TYPE, v4, "status");
        return;
    }

    public final Object a(e3.p p62)
    {
        z4.j.f("reader", p62);
        reflect.Constructor v2_6 = Integer.valueOf(0);
        p62.d();
        Class v3_2 = 0;
        Integer v31_0 = v2_6;
        reflect.Constructor v2_0 = 0;
        String v5_0 = 0;
        int v6_0 = 0;
        Class v7_0 = 0;
        String v8_0 = 0;
        String v9_1 = 0;
        String v13_1 = 0;
        String v14_1 = 0;
        String v15_1 = 0;
        String v16_1 = 0;
        String v17_1 = 0;
        String v18_1 = 0;
        String v19_1 = 0;
        String v20_2 = 0;
        String v21_2 = 0;
        String v22_2 = 0;
        String v23_2 = 0;
        String v24_2 = 0;
        String v25_2 = 0;
        String v26_2 = 0;
        String v27_2 = 0;
        String v28_1 = 0;
        String v29_1 = 0;
        String v30_1 = 0;
        String v10_1 = -1;
        String v4_2 = 0;
        while (p62.v()) {
            String v11_5;
            switch (p62.X(this.a)) {
                case -1:
                    p62.Z();
                    p62.f0();
                    break;
                case 0:
                    v5_0 = ((String) this.b.a(p62));
                    if (v5_0 == null) {
                        throw g3.e.j("customerName", "customerName", p62);
                    }
                    break;
                case 1:
                    v2_0 = ((String) this.c.a(p62));
                    v10_1 &= -3;
                    break;
                case 2:
                    v3_2 = ((String) this.c.a(p62));
                    v10_1 &= -5;
                    break;
                case 3:
                    v4_2 = ((String) this.c.a(p62));
                    v10_1 &= -9;
                    break;
                case 4:
                    v9_1 = ((String) this.c.a(p62));
                    v10_1 &= -17;
                    break;
                case 5:
                    v6_0 = ((String) this.c.a(p62));
                    v10_1 &= -33;
                    break;
                case 6:
                    v7_0 = ((String) this.c.a(p62));
                    v10_1 &= -65;
                    break;
                case 7:
                    v8_0 = ((String) this.c.a(p62));
                    v10_1 &= -129;
                    break;
                case 8:
                    v13_1 = ((String) this.c.a(p62));
                    v10_1 &= -257;
                    break;
                case 9:
                    v14_1 = ((String) this.c.a(p62));
                    v10_1 &= -513;
                    break;
                case 10:
                    v15_1 = ((String) this.c.a(p62));
                    v10_1 &= -1025;
                    break;
                case 11:
                    v16_1 = ((String) this.c.a(p62));
                    v10_1 &= -2049;
                    break;
                case 12:
                    v17_1 = ((String) this.c.a(p62));
                    v10_1 &= -4097;
                    break;
                case 13:
                    v18_1 = ((String) this.c.a(p62));
                    v10_1 &= -8193;
                    break;
                case 14:
                    v19_1 = ((String) this.c.a(p62));
                    v10_1 &= -16385;
                    break;
                case 15:
                    v20_2 = ((String) this.c.a(p62));
                    v11_5 = -32769;
                    break;
                case 16:
                    v21_2 = ((String) this.c.a(p62));
                    v11_5 = -65537;
                    break;
                case 17:
                    v22_2 = ((String) this.c.a(p62));
                    v11_5 = -131073;
                    break;
                case 18:
                    v23_2 = ((String) this.c.a(p62));
                    v11_5 = -262145;
                    break;
                case 19:
                    v24_2 = ((String) this.c.a(p62));
                    v11_5 = -524289;
                    break;
                case 20:
                    v25_2 = ((String) this.c.a(p62));
                    v11_5 = -1048577;
                    break;
                case 21:
                    v26_2 = ((String) this.c.a(p62));
                    v11_5 = -2097153;
                    break;
                case 22:
                    v27_2 = ((String) this.c.a(p62));
                    v11_5 = -4194305;
                    break;
                case 23:
                    v28_1 = ((String) this.c.a(p62));
                    v11_5 = -8388609;
                    break;
                case 24:
                    v29_1 = ((String) this.c.a(p62));
                    v11_5 = -16777217;
                    break;
                case 25:
                    v30_1 = ((String) this.c.a(p62));
                    v11_5 = -33554433;
                    break;
                case 26:
                    v31_0 = ((Integer) this.d.a(p62));
                    if (v31_0 == null) {
                        throw g3.e.j("status", "status", p62);
                    } else {
                        v11_5 = -67108865;
                    }
                    break;
                default:
            }
            v10_1 &= v11_5;
        }
        p62.m();
        if (v10_1 != -134217727) {
            Integer v32_0;
            String v11_44 = v15_1;
            String v19_3 = v23_2;
            reflect.Constructor v2_5 = this.e;
            if (v2_5 != null) {
                v32_0 = v3_2;
            } else {
                Class v34 = String;
                Class v36 = String;
                Class v38 = String;
                Class v40 = String;
                Class v42 = String;
                Class v44 = String;
                Class v46 = String;
                Class v48 = String;
                Class v50 = String;
                Class v52 = String;
                Class v54 = String;
                Class v56 = String;
                Class v59 = Integer.TYPE;
                v32_0 = v3_2;
                v2_5 = com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest.getDeclaredConstructor(new Class[] {String, g3.e.c}));
                this.e = v2_5;
                z4.j.e("also(...)", v2_5);
            }
            if (v5_0 == null) {
                throw g3.e.e("customerName", "customerName", p62);
            } else {
                Integer.valueOf(v10_1);
                String v12 = v8_0;
                String v8 = v4_2;
                String v23 = v19_3;
                String v15 = v11_44;
                Class v7 = v32_0;
                G0.e v0_2 = v2_5.newInstance(new Object[] {v5_0, 0}));
                z4.j.e("newInstance(...)", v0_2);
                return ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) v0_2);
            }
        } else {
            if (v5_0 == null) {
                throw g3.e.e("customerName", "customerName", p62);
            } else {
                return new com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest(v5_0, v2_0, v3_2, v4_2, v9_1, v6_0, v7_0, v8_0, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_2, v21_2, v22_2, v23_2, v24_2, v25_2, v26_2, v27_2, v28_1, v29_1, v30_1, v31_0.intValue());
            }
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("customerName");
            this.b.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4).a);
            p3.u("cellPhone");
            e3.l v1_1 = this.c;
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4).b);
            p3.u("cellPhone2");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4).c);
            p3.u("company");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4).d);
            p3.u("position");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4).e);
            p3.u("email");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4).f);
            p3.u("qq");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4).g);
            p3.u("wechatID");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4).h);
            p3.u("birthday");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4).i);
            p3.u("gender");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4).j);
            p3.u("groups");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4).k);
            p3.u("groupId");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4).l);
            p3.u("userName");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4).m);
            p3.u("creditCodeNa");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4).n);
            p3.u("comAdress");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4).o);
            p3.u("econKind");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4).p);
            p3.u("scope");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4).q);
            p3.u("telephone");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4).r);
            p3.u("registCapi");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4).s);
            p3.u("operName");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4).t);
            p3.u("employeesNum");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4).u);
            p3.u("comType");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4).v);
            p3.u("industry");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4).w);
            p3.u("mainProduce");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4).x);
            p3.u("comInfo");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4).y);
            p3.u("customValues");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4).z);
            p3.u("status");
            this.d.e(p3, Integer.valueOf(((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSyncRequest) p4).A));
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(44, "GeneratedJsonAdapter(CrmCustomerSyncRequest)");
    }
}
