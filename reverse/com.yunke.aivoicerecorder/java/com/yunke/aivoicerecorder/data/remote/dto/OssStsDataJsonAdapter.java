package com.yunke.aivoicerecorder.data.remote.dto;
public final class OssStsDataJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public volatile reflect.Constructor c;

    public OssStsDataJsonAdapter(e3.z p6)
    {
        z4.j.f("moshi", p6);
        this.a = V1.a.n(new String[] {"accessKeyId", "accessKeySecret", "securityToken", "token", "expiration"}));
        this.b = p6.b(String, l4.w.d, "accessKeyId");
        return;
    }

    public final Object a(e3.p p18)
    {
        z4.j.f("reader", p18);
        p18.d();
        com.yunke.aivoicerecorder.data.remote.dto.OssStsData v4_3 = 0;
        String v5_2 = 0;
        String v6_4 = 0;
        String v7_0 = 0;
        String v8_2 = 0;
        int v2_0 = -1;
        while (p18.v()) {
            Integer v9_4 = p18.X(this.a);
            if (v9_4 == -1) {
                p18.Z();
                p18.f0();
            } else {
                if (v9_4 == null) {
                    v4_3 = ((String) this.b.a(p18));
                    v2_0 &= -2;
                } else {
                    if (v9_4 == 1) {
                        v5_2 = ((String) this.b.a(p18));
                        v2_0 &= -3;
                    } else {
                        if (v9_4 == 2) {
                            v6_4 = ((String) this.b.a(p18));
                            v2_0 &= -5;
                        } else {
                            if (v9_4 == 3) {
                                v7_0 = ((String) this.b.a(p18));
                                v2_0 &= -9;
                            } else {
                                if (v9_4 == 4) {
                                    v8_2 = ((String) this.b.a(p18));
                                    v2_0 &= -17;
                                }
                            }
                        }
                    }
                }
            }
        }
        p18.m();
        if (v2_0 != -32) {
            Integer v9_1 = v8_2;
            String v7_1 = v6_4;
            String v5_0 = v4_3;
            String v1_2 = this.c;
            if (v1_2 == null) {
                Class v12 = String;
                Class v14 = String;
                v1_2 = com.yunke.aivoicerecorder.data.remote.dto.OssStsData.getDeclaredConstructor(new Class[] {String, g3.e.c}));
                this.c = v1_2;
                z4.j.e("also(...)", v1_2);
            }
            Integer.valueOf(v2_0);
            String v6 = v7_1;
            String v8 = v9_1;
            com.yunke.aivoicerecorder.data.remote.dto.OssStsData v0_4 = v1_2.newInstance(new Object[] {v5_0, 0}));
            z4.j.e("newInstance(...)", v0_4);
            return ((com.yunke.aivoicerecorder.data.remote.dto.OssStsData) v0_4);
        } else {
            return new com.yunke.aivoicerecorder.data.remote.dto.OssStsData(v4_3, v5_2, v6_4, v7_0, v8_2);
        }
    }

    public final void e(e3.s p2, Object p3)
    {
        z4.j.f("writer", p2);
        if (((com.yunke.aivoicerecorder.data.remote.dto.OssStsData) p3) == null) {
            NullPointerException v1_2 = new NullPointerException;
            v1_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v1_2;
        } else {
            p2.d();
            p2.u("accessKeyId");
            NullPointerException v1_1 = this.b;
            v1_1.e(p2, ((com.yunke.aivoicerecorder.data.remote.dto.OssStsData) p3).a);
            p2.u("accessKeySecret");
            v1_1.e(p2, ((com.yunke.aivoicerecorder.data.remote.dto.OssStsData) p3).b);
            p2.u("securityToken");
            v1_1.e(p2, ((com.yunke.aivoicerecorder.data.remote.dto.OssStsData) p3).c);
            p2.u("token");
            v1_1.e(p2, ((com.yunke.aivoicerecorder.data.remote.dto.OssStsData) p3).d);
            p2.u("expiration");
            v1_1.e(p2, ((com.yunke.aivoicerecorder.data.remote.dto.OssStsData) p3).e);
            p2.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(32, "GeneratedJsonAdapter(OssStsData)");
    }
}
