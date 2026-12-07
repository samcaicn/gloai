package com.yunke.aivoicerecorder.data.remote.dto;
public final class VoiceSaveDataJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public volatile reflect.Constructor c;

    public VoiceSaveDataJsonAdapter(e3.z p5)
    {
        z4.j.f("moshi", p5);
        this.a = V1.a.n(new String[] {"id", "voice_Url", "transcript_Url", "marks_Url"}));
        this.b = p5.b(String, l4.w.d, "id");
        return;
    }

    public final Object a(e3.p p13)
    {
        z4.j.f("reader", p13);
        p13.d();
        String v2_0 = 0;
        String v3_0 = 0;
        String v4_2 = 0;
        String v5_2 = 0;
        int v0_2 = -1;
        while (p13.v()) {
            Integer v6_3 = p13.X(this.a);
            if (v6_3 == -1) {
                p13.Z();
                p13.f0();
            } else {
                if (v6_3 == null) {
                    v2_0 = ((String) this.b.a(p13));
                    v0_2 &= -2;
                } else {
                    if (v6_3 == 1) {
                        v3_0 = ((String) this.b.a(p13));
                        v0_2 &= -3;
                    } else {
                        if (v6_3 == 2) {
                            v4_2 = ((String) this.b.a(p13));
                            v0_2 &= -5;
                        } else {
                            if (v6_3 == 3) {
                                v5_2 = ((String) this.b.a(p13));
                                v0_2 &= -9;
                            }
                        }
                    }
                }
            }
        }
        p13.m();
        if (v0_2 != -16) {
            String v13_2 = this.c;
            if (v13_2 == null) {
                Class v8 = String;
                v13_2 = com.yunke.aivoicerecorder.data.remote.dto.VoiceSaveData.getDeclaredConstructor(new Class[] {String, g3.e.c}));
                this.c = v13_2;
                z4.j.e("also(...)", v13_2);
            }
            Integer.valueOf(v0_2);
            com.yunke.aivoicerecorder.data.remote.dto.VoiceSaveData v12_3 = v13_2.newInstance(new Object[] {v2_0, 0}));
            z4.j.e("newInstance(...)", v12_3);
            return ((com.yunke.aivoicerecorder.data.remote.dto.VoiceSaveData) v12_3);
        } else {
            com.yunke.aivoicerecorder.data.remote.dto.VoiceSaveData v12_5 = new com.yunke.aivoicerecorder.data.remote.dto.VoiceSaveData;
            v12_5(v2_0, v3_0, v4_2, v5_2);
            return v12_5;
        }
    }

    public final void e(e3.s p2, Object p3)
    {
        z4.j.f("writer", p2);
        if (((com.yunke.aivoicerecorder.data.remote.dto.VoiceSaveData) p3) == null) {
            NullPointerException v1_2 = new NullPointerException;
            v1_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v1_2;
        } else {
            p2.d();
            p2.u("id");
            NullPointerException v1_1 = this.b;
            v1_1.e(p2, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceSaveData) p3).a);
            p2.u("voice_Url");
            v1_1.e(p2, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceSaveData) p3).b);
            p2.u("transcript_Url");
            v1_1.e(p2, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceSaveData) p3).c);
            p2.u("marks_Url");
            v1_1.e(p2, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceSaveData) p3).d);
            p2.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(35, "GeneratedJsonAdapter(VoiceSaveData)");
    }
}
