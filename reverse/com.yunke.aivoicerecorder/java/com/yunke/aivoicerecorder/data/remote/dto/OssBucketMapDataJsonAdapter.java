package com.yunke.aivoicerecorder.data.remote.dto;
public final class OssBucketMapDataJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public volatile reflect.Constructor c;

    public OssBucketMapDataJsonAdapter(e3.z p8)
    {
        z4.j.f("moshi", p8);
        String v3 = "weChatCall";
        this.a = V1.a.n(new String[] {"weChatFile", "phoneCallPrefix"}));
        this.b = p8.b(String, l4.w.d, "weChatFile");
        return;
    }

    public final Object a(e3.p p20)
    {
        z4.j.f("reader", p20);
        p20.d();
        int v3 = -1;
        com.yunke.aivoicerecorder.data.remote.dto.OssBucketMapData v4_1 = 0;
        String v5_1 = 0;
        String v6_2 = 0;
        String v7_0 = 0;
        String v8_0 = 0;
        String v9_0 = 0;
        while (p20.v()) {
            switch (p20.X(this.a)) {
                case -1:
                    p20.Z();
                    p20.f0();
                    break;
                case 0:
                    v4_1 = ((String) this.b.a(p20));
                    v3 &= -2;
                    break;
                case 1:
                    v5_1 = ((String) this.b.a(p20));
                    v3 &= -3;
                    break;
                case 2:
                    v6_2 = ((String) this.b.a(p20));
                    v3 &= -5;
                    break;
                case 3:
                    v7_0 = ((String) this.b.a(p20));
                    v3 &= -9;
                    break;
                case 4:
                    v8_0 = ((String) this.b.a(p20));
                    v3 &= -17;
                    break;
                case 5:
                    v9_0 = ((String) this.b.a(p20));
                    v3 &= -33;
                    break;
                default:
            }
        }
        p20.m();
        if (v3 != -64) {
            String v9_1 = v8_0;
            String v7_1 = v6_2;
            String v5_2 = v4_1;
            String v1_2 = this.c;
            if (v1_2 == null) {
                Class v13 = String;
                Class v15 = String;
                v1_2 = com.yunke.aivoicerecorder.data.remote.dto.OssBucketMapData.getDeclaredConstructor(new Class[] {String, g3.e.c}));
                this.c = v1_2;
                z4.j.e("also(...)", v1_2);
            }
            String v6 = v7_1;
            String v8 = v9_1;
            Integer v10 = Integer.valueOf(v3);
            com.yunke.aivoicerecorder.data.remote.dto.OssBucketMapData v0_4 = v1_2.newInstance(new Object[] {v5_2, 0}));
            z4.j.e("newInstance(...)", v0_4);
            return ((com.yunke.aivoicerecorder.data.remote.dto.OssBucketMapData) v0_4);
        } else {
            return new com.yunke.aivoicerecorder.data.remote.dto.OssBucketMapData(v4_1, v5_1, v6_2, v7_0, v8_0, v9_0);
        }
    }

    public final void e(e3.s p2, Object p3)
    {
        z4.j.f("writer", p2);
        if (((com.yunke.aivoicerecorder.data.remote.dto.OssBucketMapData) p3) == null) {
            NullPointerException v1_2 = new NullPointerException;
            v1_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v1_2;
        } else {
            p2.d();
            p2.u("weChatFile");
            NullPointerException v1_1 = this.b;
            v1_1.e(p2, ((com.yunke.aivoicerecorder.data.remote.dto.OssBucketMapData) p3).a);
            p2.u("weChatVoice");
            v1_1.e(p2, ((com.yunke.aivoicerecorder.data.remote.dto.OssBucketMapData) p3).b);
            p2.u("weChatCall");
            v1_1.e(p2, ((com.yunke.aivoicerecorder.data.remote.dto.OssBucketMapData) p3).c);
            p2.u("weChatPic");
            v1_1.e(p2, ((com.yunke.aivoicerecorder.data.remote.dto.OssBucketMapData) p3).d);
            p2.u("phoneCall");
            v1_1.e(p2, ((com.yunke.aivoicerecorder.data.remote.dto.OssBucketMapData) p3).e);
            p2.u("phoneCallPrefix");
            v1_1.e(p2, ((com.yunke.aivoicerecorder.data.remote.dto.OssBucketMapData) p3).f);
            p2.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(38, "GeneratedJsonAdapter(OssBucketMapData)");
    }
}
