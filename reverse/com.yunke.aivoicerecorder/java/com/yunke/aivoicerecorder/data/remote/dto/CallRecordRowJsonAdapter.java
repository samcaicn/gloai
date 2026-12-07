package com.yunke.aivoicerecorder.data.remote.dto;
public final class CallRecordRowJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public volatile reflect.Constructor d;

    public CallRecordRowJsonAdapter(e3.z p26)
    {
        z4.j.f("moshi", p26);
        com.yunke.aivoicerecorder.data.remote.dto.CallRecordRowJsonAdapter v0_1 = ;
String v5 = "startCallTime";
        String v7 = "callSeconds";
        String v9 = "callStatus";
        String v11 = "aiAsr";
        String v13 = "userId";
        String v15 = "planCustomerId";
        String v17 = "planCustomerCompany";
        String v19 = "callNumber";
        String v21 = "imei";
        v0_1.a = V1.a.n(new String[] {"id", "progressType"}));
        l4.w v4 = l4.w.d;
        v0_1.b = p26.b(String, v4, "id");
        v0_1.c = p26.b(Integer, v4, "callSeconds");
        return;
    }

    public final Object a(e3.p p52)
    {
        z4.j.f("reader", p52);
        p52.d();
        int v3 = -1;
        com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow v4_3 = 0;
        String v5_2 = 0;
        String v6_2 = 0;
        String v7_0 = 0;
        String v8_0 = 0;
        Integer v9_1 = 0;
        String v10_1 = 0;
        Integer v11_1 = 0;
        Integer v12_1 = 0;
        String v14_0 = 0;
        String v15_0 = 0;
        String v16_0 = 0;
        String v17_1 = 0;
        String v18_1 = 0;
        String v19_1 = 0;
        String v20_1 = 0;
        String v21_1 = 0;
        String v22_1 = 0;
        String v23_1 = 0;
        String v24_1 = 0;
        Integer v25_1 = 0;
        Integer v26_1 = 0;
        while (p52.v()) {
            Class v2_4;
            switch (p52.X(this.a)) {
                case -1:
                    p52.Z();
                    p52.f0();
                    break;
                case 0:
                    v4_3 = ((String) this.b.a(p52));
                    v3 &= -2;
                    break;
                case 1:
                    v5_2 = ((String) this.b.a(p52));
                    v3 &= -3;
                    break;
                case 2:
                    v6_2 = ((String) this.b.a(p52));
                    v3 &= -5;
                    break;
                case 3:
                    v7_0 = ((String) this.b.a(p52));
                    v3 &= -9;
                    break;
                case 4:
                    v8_0 = ((Integer) this.c.a(p52));
                    v3 &= -17;
                    break;
                case 5:
                    v9_1 = ((String) this.b.a(p52));
                    v3 &= -33;
                    break;
                case 6:
                    v10_1 = ((Integer) this.c.a(p52));
                    v3 &= -65;
                    break;
                case 7:
                    v11_1 = ((Integer) this.c.a(p52));
                    v3 &= -129;
                    break;
                case 8:
                    v12_1 = ((Integer) this.c.a(p52));
                    v3 &= -257;
                    break;
                case 9:
                    v14_0 = ((Integer) this.c.a(p52));
                    v3 &= -513;
                    break;
                case 10:
                    v15_0 = ((String) this.b.a(p52));
                    v3 &= -1025;
                    break;
                case 11:
                    v16_0 = ((String) this.b.a(p52));
                    v3 &= -2049;
                    break;
                case 12:
                    v17_1 = ((String) this.b.a(p52));
                    v3 &= -4097;
                    break;
                case 13:
                    v18_1 = ((String) this.b.a(p52));
                    v3 &= -8193;
                    break;
                case 14:
                    v19_1 = ((String) this.b.a(p52));
                    v3 &= -16385;
                    break;
                case 15:
                    v20_1 = ((String) this.b.a(p52));
                    v2_4 = -32769;
                    break;
                case 16:
                    v21_1 = ((String) this.b.a(p52));
                    v2_4 = -65537;
                    break;
                case 17:
                    v22_1 = ((String) this.b.a(p52));
                    v2_4 = -131073;
                    break;
                case 18:
                    v23_1 = ((String) this.b.a(p52));
                    v2_4 = -262145;
                    break;
                case 19:
                    v24_1 = ((String) this.b.a(p52));
                    v2_4 = -524289;
                    break;
                case 20:
                    v25_1 = ((String) this.b.a(p52));
                    v2_4 = -1048577;
                    break;
                case 21:
                    v26_1 = ((Integer) this.c.a(p52));
                    v2_4 = -2097153;
                    break;
                default:
            }
            v3 &= v2_4;
        }
        p52.m();
        if (v3 != -4194304) {
            Integer v13_1 = v12_1;
            Integer v11_3 = v10_1;
            Integer v9_3 = v8_0;
            String v7_3 = v6_2;
            String v5_3 = v4_3;
            String v1_3 = this.d;
            if (v1_3 == null) {
                Class v29 = String;
                Class v31 = Integer;
                Class v33 = Integer;
                Class v35 = Integer;
                Class v37 = String;
                Class v39 = String;
                Class v41 = String;
                Class v43 = String;
                Class v45 = String;
                Class v47 = String;
                v1_3 = com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow.getDeclaredConstructor(new Class[] {String, g3.e.c}));
                this.d = v1_3;
                z4.j.e("also(...)", v1_3);
            }
            String v6 = v7_3;
            String v8 = v9_3;
            String v10 = v11_3;
            Integer v12 = v13_1;
            String v14 = v15_0;
            String v16 = v17_1;
            String v18 = v19_1;
            String v20 = v21_1;
            String v22 = v23_1;
            String v24 = v25_1;
            Integer v26 = Integer.valueOf(v3);
            com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow v0_2 = v1_3.newInstance(new Object[] {v5_3, 0}));
            z4.j.e("newInstance(...)", v0_2);
            return ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) v0_2);
        } else {
            return new com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow(v4_3, v5_2, v6_2, v7_0, v8_0, v9_1, v10_1, v11_1, v12_1, v14_0, v15_0, v16_0, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1);
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("id");
            e3.l v1 = this.b;
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p4).a);
            p3.u("callId");
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p4).b);
            p3.u("startCallTime");
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p4).c);
            p3.u("createdTime");
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p4).d);
            p3.u("callSeconds");
            NullPointerException v2_1 = this.c;
            v2_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p4).e);
            p3.u("callDuration");
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p4).f);
            p3.u("callStatus");
            v2_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p4).g);
            p3.u("incomingCall");
            v2_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p4).h);
            p3.u("aiAsr");
            v2_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p4).i);
            p3.u("canTrans");
            v2_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p4).j);
            p3.u("userId");
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p4).k);
            p3.u("userIdName");
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p4).l);
            p3.u("planCustomerId");
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p4).m);
            p3.u("planCustomerName");
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p4).n);
            p3.u("planCustomerCompany");
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p4).o);
            p3.u("companyCode");
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p4).p);
            p3.u("callNumber");
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p4).q);
            p3.u("simPhone");
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p4).r);
            p3.u("imei");
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p4).s);
            p3.u("recordFile");
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p4).t);
            p3.u("progressName");
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p4).u);
            p3.u("progressType");
            v2_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p4).v);
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(35, "GeneratedJsonAdapter(CallRecordRow)");
    }
}
