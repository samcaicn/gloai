package com.yunke.aivoicerecorder.data.remote.dto;
public final class VoiceListRowJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public volatile reflect.Constructor e;

    public VoiceListRowJsonAdapter(e3.z p40)
    {
        z4.j.f("moshi", p40);
        com.yunke.aivoicerecorder.data.remote.dto.VoiceListRowJsonAdapter v0_1 = ;
String v5 = "customer_Cellphone";
        String v7 = "company_Code";
        String v9 = "theme";
        String v11 = "end_Time";
        String v13 = "transcript_Url";
        String v15 = "voicetime";
        String v17 = "progressName";
        String v19 = "img_Url";
        String v21 = "remark";
        String v23 = "createUserName";
        String v25 = "createUserCellphone";
        String v27 = "isTranslate";
        String v29 = "is_Del";
        String v31 = "longitude";
        String v33 = "deviceType";
        String v35 = "callActionId";
        v0_1.a = V1.a.n(new String[] {"id", "departmentName"}));
        l4.w v4 = l4.w.d;
        v0_1.b = p40.b(String, v4, "id");
        v0_1.c = p40.b(Integer, v4, "voiceTime");
        v0_1.d = p40.b(Double, v4, "longitude");
        return;
    }

    public final Object a(e3.p p81)
    {
        z4.j.f("reader", p81);
        p81.d();
        int v3 = -1;
        String v4_6 = 0;
        String v5_3 = 0;
        String v6_3 = 0;
        String v7_0 = 0;
        String v8_0 = 0;
        String v9_0 = 0;
        String v10_0 = 0;
        String v11_0 = 0;
        String v12_0 = 0;
        String v14_0 = 0;
        String v15_0 = 0;
        Integer v16_0 = 0;
        Integer v17_0 = 0;
        String v18_0 = 0;
        Integer v19_0 = 0;
        String v20_0 = 0;
        String v21_0 = 0;
        String v22_0 = 0;
        String v23_0 = 0;
        String v24_0 = 0;
        String v25_1 = 0;
        String v26_1 = 0;
        String v27_1 = 0;
        Integer v28_1 = 0;
        String v29_1 = 0;
        Integer v30_1 = 0;
        String v31_1 = 0;
        Double v32_1 = 0;
        Double v33_1 = 0;
        Integer v34_1 = 0;
        String v35_1 = 0;
        String v36_1 = 0;
        String v37_1 = 0;
        String v38_1 = 0;
        String v39_1 = 0;
        Integer v40_1 = 0;
        int v2_0 = -1;
        while (p81.v()) {
            String v13_13;
            switch (p81.X(this.a)) {
                case -1:
                    p81.Z();
                    p81.f0();
                    break;
                case 0:
                    v4_6 = ((String) this.b.a(p81));
                    v3 &= -2;
                    break;
                case 1:
                    v5_3 = ((String) this.b.a(p81));
                    v3 &= -3;
                    break;
                case 2:
                    v6_3 = ((String) this.b.a(p81));
                    v3 &= -5;
                    break;
                case 3:
                    v7_0 = ((String) this.b.a(p81));
                    v3 &= -9;
                    break;
                case 4:
                    v8_0 = ((String) this.b.a(p81));
                    v3 &= -17;
                    break;
                case 5:
                    v9_0 = ((String) this.b.a(p81));
                    v3 &= -33;
                    break;
                case 6:
                    v10_0 = ((String) this.b.a(p81));
                    v3 &= -65;
                    break;
                case 7:
                    v11_0 = ((String) this.b.a(p81));
                    v3 &= -129;
                    break;
                case 8:
                    v12_0 = ((String) this.b.a(p81));
                    v3 &= -257;
                    break;
                case 9:
                    v14_0 = ((String) this.b.a(p81));
                    v3 &= -513;
                    break;
                case 10:
                    v15_0 = ((String) this.b.a(p81));
                    v3 &= -1025;
                    break;
                case 11:
                    v16_0 = ((String) this.b.a(p81));
                    v3 &= -2049;
                    break;
                case 12:
                    v17_0 = ((Integer) this.c.a(p81));
                    v3 &= -4097;
                    break;
                case 13:
                    v18_0 = ((Integer) this.c.a(p81));
                    v3 &= -8193;
                    break;
                case 14:
                    v19_0 = ((String) this.b.a(p81));
                    v3 &= -16385;
                    break;
                case 15:
                    v20_0 = ((Integer) this.c.a(p81));
                    v13_13 = -32769;
                    break;
                case 16:
                    v21_0 = ((String) this.b.a(p81));
                    v13_13 = -65537;
                    break;
                case 17:
                    v22_0 = ((String) this.b.a(p81));
                    v13_13 = -131073;
                    break;
                case 18:
                    v23_0 = ((String) this.b.a(p81));
                    v13_13 = -262145;
                    break;
                case 19:
                    v24_0 = ((String) this.b.a(p81));
                    v13_13 = -524289;
                    break;
                case 20:
                    v25_1 = ((String) this.b.a(p81));
                    v13_13 = -1048577;
                    break;
                case 21:
                    v26_1 = ((String) this.b.a(p81));
                    v13_13 = -2097153;
                    break;
                case 22:
                    v27_1 = ((String) this.b.a(p81));
                    v13_13 = -4194305;
                    break;
                case 23:
                    v28_1 = ((String) this.b.a(p81));
                    v13_13 = -8388609;
                    break;
                case 24:
                    v29_1 = ((Integer) this.c.a(p81));
                    v13_13 = -16777217;
                    break;
                case 25:
                    v30_1 = ((String) this.b.a(p81));
                    v13_13 = -33554433;
                    break;
                case 26:
                    v31_1 = ((Integer) this.c.a(p81));
                    v13_13 = -67108865;
                    break;
                case 27:
                    v32_1 = ((String) this.b.a(p81));
                    v13_13 = -134217729;
                    break;
                case 28:
                    v33_1 = ((Double) this.d.a(p81));
                    v13_13 = -268435457;
                    break;
                case 29:
                    v34_1 = ((Double) this.d.a(p81));
                    v13_13 = -536870913;
                    break;
                case 30:
                    v35_1 = ((Integer) this.c.a(p81));
                    v13_13 = -1073741825;
                    break;
                case 31:
                    v36_1 = ((String) this.b.a(p81));
                    v13_13 = 2147483647;
                    break;
                case 32:
                    v37_1 = ((String) this.b.a(p81));
                    v2_0 &= -2;
                    break;
                case 33:
                    v38_1 = ((String) this.b.a(p81));
                    v2_0 &= -3;
                    break;
                case 34:
                    v39_1 = ((String) this.b.a(p81));
                    v2_0 &= -5;
                    break;
                case 35:
                    v40_1 = ((String) this.b.a(p81));
                    v2_0 &= -9;
                    break;
                default:
            }
            v3 &= v13_13;
        }
        p81.m();
        if ((v3 != 0) || (v2_0 != -16)) {
            String v13_59 = v12_0;
            String v11_4 = v10_0;
            String v9_4 = v8_0;
            String v7_4 = v6_3;
            String v5_4 = v4_6;
            String v1_2 = this.e;
            if (v1_2 == null) {
                Class v43 = String;
                Class v45 = String;
                Class v47 = String;
                Class v49 = String;
                Class v51 = String;
                Class v53 = Integer;
                Class v55 = String;
                Class v57 = String;
                Class v59 = String;
                Class v61 = String;
                Class v63 = String;
                Class v65 = Integer;
                Class v67 = Integer;
                Class v69 = Double;
                Class v71 = Integer;
                Class v73 = String;
                Class v75 = String;
                Class v78 = Integer.TYPE;
                v1_2 = com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow.getDeclaredConstructor(new Class[] {String, g3.e.c}));
                this.e = v1_2;
                z4.j.e("also(...)", v1_2);
            }
            com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow v0_2 = Integer.valueOf(v3);
            Integer.valueOf(v2_0);
            String v6 = v7_4;
            String v8 = v9_4;
            String v10 = v11_4;
            String v12 = v13_59;
            String v14 = v15_0;
            Integer v16 = v17_0;
            String v18 = v19_0;
            String v20 = v21_0;
            String v22 = v23_0;
            String v24 = v25_1;
            String v26 = v27_1;
            Integer v28 = v29_1;
            Integer v30 = v31_1;
            Double v32 = v33_1;
            Integer v34 = v35_1;
            String v36 = v37_1;
            String v38 = v39_1;
            Integer v40 = v0_2;
            com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow v0_4 = v1_2.newInstance(new Object[] {v5_4, 0}));
            z4.j.e("newInstance(...)", v0_4);
            return ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) v0_4);
        } else {
            return new com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow(v4_6, v5_3, v6_3, v7_0, v8_0, v9_0, v10_0, v11_0, v12_0, v14_0, v15_0, v16_0, v17_0, v18_0, v19_0, v20_0, v21_0, v22_0, v23_0, v24_0, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1, v32_1, v33_1, v34_1, v35_1, v36_1, v37_1, v38_1, v39_1, v40_1);
        }
    }

    public final void e(e3.s p4, Object p5)
    {
        z4.j.f("writer", p4);
        if (((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5) == null) {
            NullPointerException v3_14 = new NullPointerException;
            v3_14("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v3_14;
        } else {
            p4.d();
            p4.u("id");
            e3.l v1 = this.b;
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).a);
            p4.u("customer_Name");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).b);
            p4.u("customer_Cellphone");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).c);
            p4.u("customer_Id");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).d);
            p4.u("company_Code");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).e);
            p4.u("company_Name");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).f);
            p4.u("theme");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).g);
            p4.u("start_Time");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).h);
            p4.u("end_Time");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).i);
            p4.u("voice_Url");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).j);
            p4.u("transcript_Url");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).k);
            p4.u("marks_Url");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).l);
            p4.u("voicetime");
            e3.l v2 = this.c;
            v2.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).m);
            p4.u("sales_Progress");
            v2.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).n);
            p4.u("progressName");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).o);
            p4.u("progressType");
            v2.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).p);
            p4.u("img_Url");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).q);
            p4.u("mark");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).r);
            p4.u("remark");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).s);
            p4.u("create_UserId");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).t);
            p4.u("createUserName");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).u);
            p4.u("createUserPhone");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).v);
            p4.u("createUserCellphone");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).w);
            p4.u("createtime");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).x);
            p4.u("isTranslate");
            v2.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).y);
            p4.u("translate_Message");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).z);
            p4.u("is_Del");
            v2.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).A);
            p4.u("location");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).B);
            p4.u("longitude");
            NullPointerException v3_1 = this.d;
            v3_1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).C);
            p4.u("latitude");
            v3_1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).D);
            p4.u("deviceType");
            v2.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).E);
            p4.u("deviceNo");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).F);
            p4.u("callActionId");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).G);
            p4.u("partnerId");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).H);
            p4.u("departmentId");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).I);
            p4.u("departmentName");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow) p5).J);
            p4.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(34, "GeneratedJsonAdapter(VoiceListRow)");
    }
}
