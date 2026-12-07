package com.yunke.material;
public class e1 extends android.app.Dialog implements android.view.View$OnClickListener {
    private final com.yunke.common.net.entity.TaskEntity a;
    public android.content.Context b;
    private android.view.LayoutInflater c;
    private android.view.WindowManager$LayoutParams d;
    private int e;

    public e1(android.content.Context p2, com.yunke.common.net.entity.TaskEntity p3)
    {
        super(p2, com.yunke.helper.material.R$style.CustomDialog);
        super.e = 1;
        super.a = p3;
        super.b = p2;
        android.view.View v2_4 = ((android.view.LayoutInflater) p2.getSystemService("layout_inflater"));
        super.c = v2_4;
        android.view.View v2_1 = v2_4.inflate(com.yunke.helper.material.R$layout.widget_dialog_share_material, 0);
        super.setContentView(v2_1);
        int v3_3 = super.getWindow().getAttributes();
        super.d = v3_3;
        v3_3.gravity = 17;
        v3_3.width = -1;
        v3_3.height = -2;
        v3_3.alpha = 1065353216;
        super.getWindow().setAttributes(super.d);
        v2_1.findViewById(com.yunke.helper.material.R$id.fl_bg).setOnClickListener(super);
        v2_1.findViewById(com.yunke.helper.material.R$id.ll_wechat_circle).setOnClickListener(super);
        v2_1.findViewById(com.yunke.helper.material.R$id.ll_wechat).setOnClickListener(super);
        return;
    }

    private void a(com.yunke.material.i0 p4)
    {
        com.yunke.common.net.d.with().c0(new com.yunke.common.net.request.material.TransmitMaterialBody().id(this.a.getId()).spaceType(p4.b())).enqueue(new com.yunke.material.e1$a(this));
        return;
    }

    private java.util.LinkedList b(java.util.List p3)
    {
        java.util.LinkedList v0_1 = new java.util.LinkedList();
        if ((p3 != null) && (!p3.isEmpty())) {
            java.util.Iterator v3_2 = p3.iterator();
            while (v3_2.hasNext()) {
                v3_2.next();
            }
            return v0_1;
        } else {
            return 0;
        }
    }

    public static java.util.List c(String p2)
    {
        return new java.util.ArrayList(((java.util.List) new com.google.gson.Gson().fromJson(p2, new com.yunke.material.e1$b().getType())));
    }

    private void d()
    {
        if (this.a.getType() != 9) {
            String v0_3;
            if (!this.a.getIsCondition().equals("5")) {
                v0_3 = this.a.getCondition();
            } else {
                v0_3 = "";
            }
            java.util.ArrayList v2_1 = new java.util.ArrayList();
            if ((this.a.getIsCondition().equals("5")) && (!android.text.TextUtils.isEmpty(this.a.getCondition()))) {
                v2_1.addAll(com.yunke.material.e1.c(this.a.getCondition()));
            }
            java.util.List v1_9 = com.yunke.material.e1$c.a[com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.a.getType()).ordinal()];
            if (v1_9 == 2) {
                this.i(v0_3, v2_1);
                return;
            } else {
                if (v1_9 == 3) {
                    this.f(v0_3, v2_1);
                    return;
                } else {
                    if (v1_9 == 4) {
                        this.j(v0_3, v2_1);
                        return;
                    } else {
                        if (v1_9 == 5) {
                            this.e(v0_3, v2_1);
                            return;
                        } else {
                            return;
                        }
                    }
                }
            }
        } else {
            this.g();
            return;
        }
    }

    private void e(String p12, java.util.ArrayList p13)
    {
        android.content.Context v0 = this.b;
        String v1_1 = this.a.getImagePath();
        String v2_1 = this.a.getLinkUrl();
        String v3_1 = this.a.getTitle();
        String v4_1 = this.a.getRemark();
        String v7_0 = 1;
        if (this.a.getIsAutoTran() != 1) {
            v7_0 = 0;
        }
        com.yunke.helper.task.m4.X1(v0, v1_1, v2_1, v3_1, v4_1, this.e, v7_0, p12, this.a.getSearchType(), p13, this.a);
        return;
    }

    private void f(String p15, java.util.ArrayList p16)
    {
        com.yunke.common.net.entity.TaskEntity v0_8 = this.b(this.a.getPosters());
        if (v0_8 != null) {
            int v1_4 = this.e;
            int v2 = 0;
            if (v1_4 != 1) {
                if (v1_4 == 0) {
                    String v15_2 = this.a.getContent();
                    if (this.a.getIsAutoTran() == 1) {
                        v2 = 1;
                    }
                    com.yunke.helper.task.m4.b2(0, v15_2, v0_8, v2, this.a.getSearchType());
                }
                return;
            } else {
                int v7;
                String v5 = this.a.getContent();
                int v6 = this.a.getPics().size();
                if (this.a.getIsAutoTran() != 1) {
                    v7 = 0;
                } else {
                    v7 = 1;
                }
                com.yunke.helper.task.m4.c2(0, v5, v6, v7, p15, this.a.getSearchType(), 0, p16, 1, this.a);
                return;
            }
        } else {
            com.yunke.material.f1.c("请先等待图片加载完毕");
            return;
        }
    }

    private void g()
    {
        com.yunke.common.net.entity.TaskEntity v0_8 = this.b(this.a.getPosters());
        if (v0_8 != null) {
            android.content.Context v1_1 = this.e;
            int v2 = 0;
            if (v1_1 != 1) {
                if (v1_1 == null) {
                    android.content.Context v1_0 = this.b;
                    int v4_1 = this.a.getContent();
                    if (this.a.getIsAutoTran() == 1) {
                        v2 = 1;
                    }
                    com.yunke.helper.task.m4.b2(v1_0, v4_1, v0_8, v2, this.a.getSearchType());
                }
                return;
            } else {
                int v7;
                int v5_2 = this.a.getContent();
                int v6 = this.a.getPosters().size();
                if (this.a.getIsAutoTran() != 1) {
                    v7 = 0;
                } else {
                    v7 = 1;
                }
                com.yunke.helper.task.m4.c2(0, v5_2, v6, v7, this.a.getCondition(), this.a.getSearchType(), 0, 0, 1, this.a);
                return;
            }
        } else {
            com.yunke.material.f1.c("请先等待图片加载完毕");
            return;
        }
    }

    private void i(String p10, java.util.ArrayList p11)
    {
        android.content.Context v0 = this.b;
        String v1_1 = this.a.getContent();
        String v4_0 = 1;
        if (this.a.getIsAutoTran() != 1) {
            v4_0 = 0;
        }
        com.yunke.helper.task.m4.Y1(v0, v1_1, this.e, v4_0, p10, this.a.getSearchType(), p11, 1, this.a);
        return;
    }

    private void j(String p4, java.util.ArrayList p5)
    {
        com.yunke.material.g v4_2 = new com.yunke.material.g(this.b, com.yunke.helper.material.R$style.Theme_AppCompat_Light_Dialog_Alert).i(this.a.getVideoUrl()).d(this.a.getContent()).c(p4).g(this.e);
        int v1_2 = 1;
        if (this.a.getIsAutoTran() != 1) {
            v1_2 = 0;
        }
        v4_2.b(v1_2).e(this.a.getSearchType()).a(p5).show();
        return;
    }

    public void h()
    {
        this.e = 1;
        this.d();
        return;
    }

    public void onClick(android.view.View p2)
    {
        com.yunke.material.i0 v2_1 = p2.getId();
        if (v2_1 != com.yunke.helper.material.R$id.fl_bg) {
            if (v2_1 != com.yunke.helper.material.R$id.ll_wechat) {
                if (v2_1 == com.yunke.helper.material.R$id.ll_wechat_circle) {
                    this.e = 1;
                    this.d();
                    this.a(com.yunke.material.i0.d);
                    this.dismiss();
                }
                return;
            } else {
                this.e = 0;
                this.d();
                this.a(com.yunke.material.i0.c);
                this.dismiss();
                return;
            }
        } else {
            this.dismiss();
            return;
        }
    }
}
