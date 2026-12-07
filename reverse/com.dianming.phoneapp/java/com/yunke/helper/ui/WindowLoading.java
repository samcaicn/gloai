package com.yunke.helper.ui;
public class WindowLoading extends android.widget.FrameLayout {
    private android.view.View a;
    private java.util.LinkedHashMap b;
    private String c;
    private String d;
    private java.util.List e;
    private java.util.List f;
    private int g;

    public WindowLoading(android.content.Context p1)
    {
        super(p1);
        super.e(p1);
        return;
    }

    public static synthetic void a()
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_download_loading");
        return;
    }

    static synthetic void b(com.yunke.helper.ui.WindowLoading p0, int p1)
    {
        super.setVisibility(p1);
        return;
    }

    private void d()
    {
        com.yunke.helper.w0.d(new com.yunke.helper.ui.m9());
        return;
    }

    private void e(android.content.Context p2)
    {
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        android.view.LayoutInflater.from(p2).inflate(2131560541, this);
        this.a = this.findViewById(2131364356);
        return;
    }

    public static void f(android.content.Context p0, String p1, long p2, int p4)
    {
        com.yunke.helper.task.m4.S1(p0, p1, p2, p4);
        return;
    }

    public static void g(android.content.Context p9, java.util.ArrayList p10)
    {
        try {
            java.util.Iterator v10_1 = p10.iterator();
        } catch (Exception) {
            return;
        }
        while (v10_1.hasNext()) {
            android.net.Uri v0_7 = ((String) v10_1.next());
            String v1_0 = System.currentTimeMillis();
            android.content.ContentValues v3_1 = new android.content.ContentValues();
            android.content.ContentResolver v4 = p9.getContentResolver();
            v3_1.put("_data", v0_7);
            v3_1.put("_display_name", Long.valueOf(v1_0));
            v3_1.put("date_added", Long.valueOf((v1_0 / 1000)));
            v3_1.put("date_modified", Long.valueOf((v1_0 / 1000)));
            v3_1.put("mime_type", "video/mp4");
            v4.insert(android.provider.MediaStore$Video$Media.EXTERNAL_CONTENT_URI, v3_1);
        }
        return;
    }

    private boolean h(java.util.List p8)
    {
        java.util.LinkedList v0_1 = new java.util.LinkedList();
        int v8_3 = p8.iterator();
        while (v8_3.hasNext()) {
            v0_1.add(new java.io.File(((String) v8_3.next())));
        }
        long v1_3 = System.currentTimeMillis();
        int v8_2 = (v0_1.size() - 1);
        while (v8_2 >= 0) {
            ((java.io.File) v0_1.get(v8_2)).getAbsolutePath();
            com.yunke.helper.ui.WindowLoading.f(this.getContext(), ((java.io.File) v0_1.get(v8_2)).getAbsolutePath(), v1_3, (v0_1.size() - v8_2));
            v8_2--;
        }
        return 1;
    }

    public void c(String p20, String p21, java.util.LinkedHashMap p22, int p23)
    {
        void v0_1 = this.d();
        v0_1.b = p22;
        v0_1.c = p20;
        v0_1.d = java.util.UUID.randomUUID().toString();
        if (!android.text.TextUtils.isEmpty(p21)) {
            v0_1.e = java.util.Arrays.asList(p21.split(","));
        }
        v0_1.g = p23;
        int v1_7 = new java.util.ArrayList();
        v0_1.f = new java.util.ArrayList();
        String v2_5 = v0_1.b.entrySet().iterator();
        int v4_0 = 0;
        while (v2_5.hasNext()) {
            java.util.List v5_8 = ((com.yunke.helper.task.data.z) ((java.util.Map$Entry) v2_5.next()).getKey()).d().entrySet().iterator();
            while (v5_8.hasNext()) {
                java.util.List v6_6 = ((com.yunke.helper.task.data.y) ((java.util.Map$Entry) v5_8.next()).getKey());
                com.yunke.helper.task.data.VoiceCollectEntity v7_4 = v6_6.c();
                if (v6_6.j() != 3) {
                    if (v7_4 != null) {
                        v1_7.addAll(v7_4);
                    }
                } else {
                    if ((v7_4 != null) && (v7_4.size() > 0)) {
                        com.yunke.helper.task.data.VoiceCollectEntity v7_1 = ((String) v7_4.get(0));
                        com.yunke.helper.task.data.VoiceCollectEntity v8_2 = new StringBuilder();
                        v8_2.append("http://wxz.et-b.cn/share/audio.html?audio=");
                        v8_2.append(v7_1);
                        com.yunke.helper.task.data.VoiceCollectEntity v8_3 = v8_2.toString();
                        v4_0++;
                        com.yunke.helper.task.data.VoiceCollectEntity v9_3 = String.valueOf((System.currentTimeMillis() + ((long) v4_0)));
                        v6_6.x(v9_3);
                        v0_1.f.add(new com.yunke.helper.task.data.VoiceCollectEntity().title(v9_3).desc(com.yunke.common.utils.m.t(v7_1)).url(v8_3).path(v7_1));
                    }
                }
            }
        }
        if (v1_7.size() <= 0) {
            com.yunke.helper.task.TaskId.get().mTaskKey = v0_1.c;
            com.yunke.helper.task.m4.W3(0, v0_1.b, v0_1.f, v0_1.e, "", "", "0", 0, 0, 0, 0, "图片", 0, v0_1.g, 0, 0);
            v0_1.d();
            return;
        } else {
            com.yunke.material.ui.MaterialResourceDownloadService.d(v0_1.getContext(), v1_7, v0_1.d);
            return;
        }
    }

    protected void onAttachedToWindow()
    {
        super.onAttachedToWindow();
        this.setVisibility(0);
        return;
    }

    protected void onDetachedFromWindow()
    {
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        super.onDetachedFromWindow();
        return;
    }

    public void onDownloadResourceEvent(com.yunke.common.event.DowloadMaterialResourceEvent p20)
    {
        if (android.text.TextUtils.equals(p20.getDownloadTaskId(), this.d)) {
            if (p20.getCode() != 1) {
                if (!android.text.TextUtils.isEmpty(p20.getMessage())) {
                    com.yunke.helper.ui.FloatWindowUtil.Q().x0(p20.getMessage());
                }
            } else {
                int v1_5 = new java.util.LinkedHashMap();
                int v3_2 = this.b.entrySet().iterator();
                while (v3_2.hasNext()) {
                    int v4_9 = ((com.yunke.helper.task.data.z) ((java.util.Map$Entry) v3_2.next()).getKey()).d().entrySet().iterator();
                    while (v4_9.hasNext()) {
                        java.util.List v5_4 = ((com.yunke.helper.task.data.y) ((java.util.Map$Entry) v4_9.next()).getKey());
                        if (v5_4.j() != 5) {
                            if (v5_4.j() != 2) {
                                if ((v5_4.j() != 4) || (v5_4.c() == null)) {
                                } else {
                                    v5_4.c().size();
                                }
                            } else {
                                if ((v5_4.c() == null) || (v5_4.c().size() <= 0)) {
                                } else {
                                    android.content.Context v6_7 = v5_4.c();
                                    v5_4.t(v6_7.size());
                                    v1_5.put(v5_4, Integer.valueOf(v6_7.size()));
                                    java.util.List v5_7 = v5_4.c().iterator();
                                    while (v5_7.hasNext()) {
                                        android.content.Context v6_12 = ((String) v5_7.next());
                                        java.util.ArrayList v8_1 = com.yunke.common.utils.m.i(v6_12);
                                        if (v8_1 != 2) {
                                            if (v8_1 == 3) {
                                                java.util.ArrayList v8_3 = new java.util.ArrayList();
                                                v8_3.add(i3.d.a(v6_12, com.yunke.common.utils.m.l(v6_12)));
                                                com.yunke.helper.ui.WindowLoading.g(this.getContext(), v8_3);
                                            }
                                        } else {
                                            java.util.ArrayList v8_5 = new java.util.ArrayList();
                                            v8_5.add(i3.d.a(v6_12, com.yunke.common.utils.m.l(v6_12)));
                                            this.h(v8_5);
                                        }
                                    }
                                }
                            }
                        } else {
                            android.content.Context v6_17 = new java.util.ArrayList();
                            if (v5_4.c() != null) {
                                int v7_5 = v5_4.c().iterator();
                                while (v7_5.hasNext()) {
                                    java.util.ArrayList v8_8 = ((String) v7_5.next());
                                    v6_17.add(i3.d.b(v8_8, com.yunke.common.utils.m.l(v8_8)));
                                }
                            }
                            v5_4.q(v6_17);
                        }
                    }
                }
                int v3_4 = new java.util.LinkedList(v1_5.entrySet());
                int v4_1 = 0;
                while (v4_1 < v3_4.size()) {
                    java.util.List v5_11 = (v3_4.size() - 1);
                    android.content.Context v6_19 = 0;
                    while (v5_11 > v4_1) {
                        v6_19 += ((com.yunke.helper.task.data.y) ((java.util.Map$Entry) v3_4.get(v5_11)).getKey()).g();
                        v5_11--;
                    }
                    ((com.yunke.helper.task.data.y) ((java.util.Map$Entry) v3_4.get(v4_1)).getKey()).u(v6_19);
                    v4_1++;
                }
                com.yunke.helper.task.TaskId.get().mTaskKey = this.c;
                com.yunke.helper.task.m4.W3(0, this.b, this.f, this.e, "", "", "0", 0, 0, 0, 0, "图片", 0, this.g, 0, 0);
            }
            this.d();
        }
        return;
    }

    public void setVisibility(int p3)
    {
        if (p3 == null) {
            super.setVisibility(p3);
        }
        com.yunke.helper.ui.WindowLoading$1 v1_1;
        android.view.animation.Animation v0_0 = this.getContext();
        if (p3 != null) {
            v1_1 = 2130772006;
        } else {
            v1_1 = 2130772004;
        }
        android.view.animation.Animation v0_1 = android.view.animation.AnimationUtils.loadAnimation(v0_0, v1_1);
        v0_1.setAnimationListener(new com.yunke.helper.ui.WindowLoading$1(this, p3));
        this.a.startAnimation(v0_1);
        return;
    }
}
