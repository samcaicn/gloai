package com.yunke.aivoicerecorder.data.remote.dto;
public final class ShowFieldConfigJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public volatile reflect.Constructor d;

    public ShowFieldConfigJsonAdapter(e3.z p10)
    {
        z4.j.f("moshi", p10);
        String v3 = "required";
        String v5 = "isDefine";
        this.a = V1.a.n(new String[] {"fieldCode", "editValue"}));
        l4.w v2 = l4.w.d;
        this.b = p10.b(String, v2, "fieldCode");
        this.c = p10.b(Integer.TYPE, v2, "required");
        return;
    }

    public final Object a(e3.p p27)
    {
        z4.j.f("reader", p27);
        Class v2_15 = Integer.valueOf(0);
        p27.d();
        int v4 = -1;
        Integer v7_0 = v2_15;
        Integer v8_0 = v7_0;
        Integer v9_1 = v8_0;
        Integer v10_1 = v9_1;
        Integer v11_0 = v10_1;
        Integer v12_0 = v11_0;
        int v14_1 = 0;
        String v15_1 = 0;
        while (p27.v()) {
            switch (p27.X(this.a)) {
                case -1:
                    p27.Z();
                    p27.f0();
                    break;
                case 0:
                    v14_1 = ((String) this.b.a(p27));
                    v4 &= -2;
                    break;
                case 1:
                    v15_1 = ((String) this.b.a(p27));
                    v4 &= -3;
                    break;
                case 2:
                    v7_0 = ((Integer) this.c.a(p27));
                    if (v7_0 == null) {
                        throw g3.e.j("required", "required", p27);
                    } else {
                        v4 &= -5;
                    }
                    break;
                case 3:
                    v8_0 = ((Integer) this.c.a(p27));
                    if (v8_0 == null) {
                        throw g3.e.j("type", "type", p27);
                    } else {
                        v4 &= -9;
                    }
                    break;
                case 4:
                    v9_1 = ((Integer) this.c.a(p27));
                    if (v9_1 == null) {
                        throw g3.e.j("isDefine", "isDefine", p27);
                    } else {
                        v4 &= -17;
                    }
                    break;
                case 5:
                    v10_1 = ((Integer) this.c.a(p27));
                    if (v10_1 == null) {
                        throw g3.e.j("fieldType", "fieldType", p27);
                    } else {
                        v4 &= -33;
                    }
                    break;
                case 6:
                    v11_0 = ((Integer) this.c.a(p27));
                    if (v11_0 == null) {
                        throw g3.e.j("orderNum", "orderNum", p27);
                    } else {
                        v4 &= -65;
                    }
                    break;
                case 7:
                    v12_0 = ((Integer) this.c.a(p27));
                    if (v12_0 == null) {
                        throw g3.e.j("editValue", "editValue", p27);
                    } else {
                        v4 &= -129;
                    }
                    break;
                default:
            }
        }
        p27.m();
        if (v4 != -256) {
            String v1_2 = this.d;
            if (v1_2 == null) {
                Class v18_0 = Integer.TYPE;
                Class v19 = v18_0;
                Class v21 = v18_0;
                Class v23 = v18_0;
                v1_2 = com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig.getDeclaredConstructor(new Class[] {String, g3.e.c}));
                this.d = v1_2;
                z4.j.e("also(...)", v1_2);
            }
            Integer.valueOf(v4);
            com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig v0_11 = v1_2.newInstance(new Object[] {v14_1, 0}));
            z4.j.e("newInstance(...)", v0_11);
            return ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig) v0_11);
        } else {
            return new com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig(v14_1, v15_1, v7_0.intValue(), v8_0.intValue(), v9_1.intValue(), v10_1.intValue(), v11_0.intValue(), v12_0.intValue());
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("fieldCode");
            e3.l v1 = this.b;
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig) p4).a);
            p3.u("showName");
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig) p4).b);
            p3.u("required");
            NullPointerException v2_1 = this.c;
            v2_1.e(p3, Integer.valueOf(((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig) p4).c));
            p3.u("type");
            v2_1.e(p3, Integer.valueOf(((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig) p4).d));
            p3.u("isDefine");
            v2_1.e(p3, Integer.valueOf(((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig) p4).e));
            p3.u("fieldType");
            v2_1.e(p3, Integer.valueOf(((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig) p4).f));
            p3.u("orderNum");
            v2_1.e(p3, Integer.valueOf(((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig) p4).g));
            p3.u("editValue");
            v2_1.e(p3, Integer.valueOf(((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig) p4).h));
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(37, "GeneratedJsonAdapter(ShowFieldConfig)");
    }
}
