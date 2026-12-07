package com.yunke.material.ui;
public class a {
    private final java.util.LinkedHashMap a;
    private final String b;
    private final android.app.Activity c;
    private final String d;
    private final String e;
    private final int f;
    private final int g;
    private final com.yunke.material.ui.a$a h;
    private java.util.List i;
    private String j;
    private String k;
    private java.util.List l;
    private int m;

    public a(android.app.Activity p12, com.yunke.material.ui.a$a p13, String p14, String p15, java.util.LinkedHashMap p16, int p17)
    {
        this(p12, p13, p14, p15, p16, "", "0", 0, 0, "");
        this.m = p17;
        return;
    }

    public a(android.app.Activity p1, com.yunke.material.ui.a$a p2, String p3, String p4, java.util.LinkedHashMap p5, String p6, String p7, int p8, int p9, String p10)
    {
        this.c = p1;
        this.h = p2;
        this.a = p5;
        this.b = p3;
        this.j = java.util.UUID.randomUUID().toString();
        if (!android.text.TextUtils.isEmpty(p4)) {
            this.i = java.util.Arrays.asList(p4.split(","));
        }
        this.d = p6;
        this.e = p7;
        this.f = p8;
        this.g = p9;
        this.k = p10;
        this.b();
        return;
    }

    private void b()
    {
        this.a();
        this.l = new java.util.ArrayList();
        android.app.Activity v1_12 = this.a.entrySet().iterator();
        int v3_0 = 0;
        while (v1_12.hasNext()) {
            java.util.LinkedHashMap v4_9 = ((com.yunke.helper.task.data.z) ((java.util.Map$Entry) v1_12.next()).getKey()).d().entrySet().iterator();
            while (v4_9.hasNext()) {
                java.util.List v5_7 = ((com.yunke.helper.task.data.y) ((java.util.Map$Entry) v4_9.next()).getKey());
                com.yunke.helper.task.data.VoiceCollectEntity v6_5 = v5_7.c();
                if ((v5_7.j() == 3) && ((v6_5 != null) && (v6_5.size() > 0))) {
                    com.yunke.helper.task.data.VoiceCollectEntity v6_1 = ((String) v6_5.get(0));
                    com.yunke.helper.task.data.VoiceCollectEntity v7_2 = new StringBuilder();
                    v7_2.append("http://wxz.et-b.cn/share/audio.html?audio=");
                    v7_2.append(v6_1);
                    com.yunke.helper.task.data.VoiceCollectEntity v7_3 = v7_2.toString();
                    v3_0++;
                    com.yunke.helper.task.data.VoiceCollectEntity v8_3 = String.valueOf((System.currentTimeMillis() + ((long) v3_0)));
                    v5_7.x(v8_3);
                    this.l.add(new com.yunke.helper.task.data.VoiceCollectEntity().title(v8_3).desc(com.yunke.common.utils.m.t(v6_1)).url(v7_3).path(v6_1));
                }
            }
        }
        com.yunke.helper.task.TaskId.get().mTaskKey = this.b;
        android.app.Activity v1_1 = this.h;
        if (v1_1 != com.yunke.material.ui.a$a.b) {
            if ((v1_1 == com.yunke.material.ui.a$a.a) && (com.yunke.helper.task.m4.B4(this.c, this.a, this.l, "", this.d, this.g, this.e, this.f, 0, "", 0, "图片", 0, this.m, 0, this.k, 0))) {
                android.app.Activity v1_6 = this.c;
                if (v1_6 != null) {
                    v1_6.finish();
                }
            }
        } else {
            if (com.yunke.helper.task.m4.W3(this.c, this.a, this.l, this.i, "", this.d, this.e, this.f, 0, this.g, 0, "图片", 0, this.m, 0, 0)) {
                android.app.Activity v1_10 = this.c;
                if (v1_10 != null) {
                    v1_10.finish();
                    return;
                }
            }
        }
        return;
    }

    public void a()
    {
        int v0_1 = new java.util.LinkedHashMap();
        java.util.LinkedList v1_4 = this.a.entrySet().iterator();
        while (v1_4.hasNext()) {
            int v2_7 = ((com.yunke.helper.task.data.z) ((java.util.Map$Entry) v1_4.next()).getKey()).d().entrySet().iterator();
            while (v2_7.hasNext()) {
                java.util.Iterator v3_13 = ((com.yunke.helper.task.data.y) ((java.util.Map$Entry) v2_7.next()).getKey());
                if (v3_13.j() != 5) {
                    if (v3_13.j() != 2) {
                        if ((v3_13.j() != 4) || ((v3_13.c() == null) || (v3_13.c().size() <= 0))) {
                        } else {
                            v3_13.c();
                        }
                    } else {
                        if ((v3_13.c() == null) || (v3_13.c().size() <= 0)) {
                        } else {
                            String v4_18 = v3_13.c();
                            v3_13.t(v4_18.size());
                            v0_1.put(v3_13, Integer.valueOf(v4_18.size()));
                            java.util.Iterator v3_1 = v3_13.c().iterator();
                            while (v3_1.hasNext()) {
                                String v4_3 = ((String) v3_1.next());
                                java.util.ArrayList v6_0 = com.yunke.common.utils.m.i(v4_3);
                                if (v6_0 != 2) {
                                    if (v6_0 == 3) {
                                        new java.util.ArrayList().add(i3.d.a(v4_3, com.yunke.common.utils.m.l(v4_3)));
                                    }
                                } else {
                                    new java.util.ArrayList().add(i3.d.a(v4_3, com.yunke.common.utils.m.l(v4_3)));
                                }
                            }
                        }
                    }
                } else {
                    String v4_7 = new java.util.ArrayList();
                    if (v3_13.c() != null) {
                        int v5_2 = v3_13.c().iterator();
                        while (v5_2.hasNext()) {
                            java.util.ArrayList v6_7 = ((String) v5_2.next());
                            v4_7.add(i3.d.b(v6_7, com.yunke.common.utils.m.l(v6_7)));
                        }
                    }
                    com.yunke.util.GsonUtils.a.d(v4_7);
                    v3_13.q(v4_7);
                }
            }
        }
        java.util.LinkedList v1_1 = new java.util.LinkedList(v0_1.entrySet());
        int v2_0 = 0;
        while (v2_0 < v1_1.size()) {
            java.util.Iterator v3_4 = (v1_1.size() - 1);
            String v4_8 = 0;
            while (v3_4 > v2_0) {
                v4_8 += ((com.yunke.helper.task.data.y) ((java.util.Map$Entry) v1_1.get(v3_4)).getKey()).g();
                v3_4--;
            }
            ((com.yunke.helper.task.data.y) ((java.util.Map$Entry) v1_1.get(v2_0)).getKey()).u(v4_8);
            v2_0++;
        }
        return;
    }
}
