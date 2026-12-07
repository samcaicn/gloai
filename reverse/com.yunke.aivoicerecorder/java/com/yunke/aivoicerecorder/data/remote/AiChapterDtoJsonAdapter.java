package com.yunke.aivoicerecorder.data.remote;
public final class AiChapterDtoJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public volatile reflect.Constructor d;

    public AiChapterDtoJsonAdapter(e3.z p5)
    {
        z4.j.f("moshi", p5);
        this.a = V1.a.n(new String[] {"title", "summary", "startMs", "endMs"}));
        l4.w v2_0 = l4.w.d;
        this.b = p5.b(String, v2_0, "title");
        this.c = p5.b(Long, v2_0, "startMs");
        return;
    }

    public final Object a(e3.p p13)
    {
        z4.j.f("reader", p13);
        p13.d();
        String v2_0 = 0;
        String v3_0 = 0;
        Long v4_2 = 0;
        Long v5_2 = 0;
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
                            v4_2 = ((Long) this.c.a(p13));
                            v0_2 &= -5;
                        } else {
                            if (v6_3 == 3) {
                                v5_2 = ((Long) this.c.a(p13));
                                v0_2 &= -9;
                            }
                        }
                    }
                }
            }
        }
        p13.m();
        if (v0_2 != -16) {
            String v13_2 = this.d;
            if (v13_2 == null) {
                Class v8 = Long;
                v13_2 = com.yunke.aivoicerecorder.data.remote.AiChapterDto.getDeclaredConstructor(new Class[] {String, g3.e.c}));
                this.d = v13_2;
                z4.j.e("also(...)", v13_2);
            }
            Integer.valueOf(v0_2);
            com.yunke.aivoicerecorder.data.remote.AiChapterDto v12_3 = v13_2.newInstance(new Object[] {v2_0, 0}));
            z4.j.e("newInstance(...)", v12_3);
            return ((com.yunke.aivoicerecorder.data.remote.AiChapterDto) v12_3);
        } else {
            com.yunke.aivoicerecorder.data.remote.AiChapterDto v12_5 = new com.yunke.aivoicerecorder.data.remote.AiChapterDto;
            v12_5(v2_0, v3_0, v4_2, v5_2);
            return v12_5;
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.data.remote.AiChapterDto) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("title");
            e3.l v1 = this.b;
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.AiChapterDto) p4).a);
            p3.u("summary");
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.AiChapterDto) p4).b);
            p3.u("startMs");
            NullPointerException v2_1 = this.c;
            v2_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.AiChapterDto) p4).c);
            p3.u("endMs");
            v2_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.AiChapterDto) p4).d);
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(34, "GeneratedJsonAdapter(AiChapterDto)");
    }
}
