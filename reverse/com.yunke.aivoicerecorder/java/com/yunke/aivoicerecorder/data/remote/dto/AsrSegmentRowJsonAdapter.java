package com.yunke.aivoicerecorder.data.remote.dto;
public final class AsrSegmentRowJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public volatile reflect.Constructor e;

    public AsrSegmentRowJsonAdapter(e3.z p6)
    {
        z4.j.f("moshi", p6);
        this.a = V1.a.n(new String[] {"beginTime", "endTime", "text", "channelId"}));
        l4.w v4 = l4.w.d;
        this.b = p6.b(Long, v4, "beginTime");
        this.c = p6.b(String, v4, "text");
        this.d = p6.b(Integer, v4, "channelId");
        return;
    }

    public final Object a(e3.p p13)
    {
        z4.j.f("reader", p13);
        p13.d();
        Long v2_0 = 0;
        Long v3_0 = 0;
        String v4_2 = 0;
        Integer v5_2 = 0;
        int v0_2 = -1;
        while (p13.v()) {
            Integer v6_3 = p13.X(this.a);
            if (v6_3 == -1) {
                p13.Z();
                p13.f0();
            } else {
                if (v6_3 == null) {
                    v2_0 = ((Long) this.b.a(p13));
                    v0_2 &= -2;
                } else {
                    if (v6_3 == 1) {
                        v3_0 = ((Long) this.b.a(p13));
                        v0_2 &= -3;
                    } else {
                        if (v6_3 == 2) {
                            v4_2 = ((String) this.c.a(p13));
                            v0_2 &= -5;
                        } else {
                            if (v6_3 == 3) {
                                v5_2 = ((Integer) this.d.a(p13));
                                v0_2 &= -9;
                            }
                        }
                    }
                }
            }
        }
        p13.m();
        if (v0_2 != -16) {
            String v13_2 = this.e;
            if (v13_2 == null) {
                Class v8 = String;
                v13_2 = com.yunke.aivoicerecorder.data.remote.dto.AsrSegmentRow.getDeclaredConstructor(new Class[] {Long, g3.e.c}));
                this.e = v13_2;
                z4.j.e("also(...)", v13_2);
            }
            Integer.valueOf(v0_2);
            com.yunke.aivoicerecorder.data.remote.dto.AsrSegmentRow v12_3 = v13_2.newInstance(new Object[] {v2_0, 0}));
            z4.j.e("newInstance(...)", v12_3);
            return ((com.yunke.aivoicerecorder.data.remote.dto.AsrSegmentRow) v12_3);
        } else {
            com.yunke.aivoicerecorder.data.remote.dto.AsrSegmentRow v12_5 = new com.yunke.aivoicerecorder.data.remote.dto.AsrSegmentRow;
            v12_5(v2_0, v3_0, v4_2, v5_2);
            return v12_5;
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.data.remote.dto.AsrSegmentRow) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("beginTime");
            String v1_0 = this.b;
            v1_0.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.AsrSegmentRow) p4).a);
            p3.u("endTime");
            v1_0.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.AsrSegmentRow) p4).b);
            p3.u("text");
            this.c.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.AsrSegmentRow) p4).c);
            p3.u("channelId");
            this.d.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.AsrSegmentRow) p4).d);
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(35, "GeneratedJsonAdapter(AsrSegmentRow)");
    }
}
