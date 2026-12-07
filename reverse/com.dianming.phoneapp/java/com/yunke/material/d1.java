package com.yunke.material;
public class d1 extends android.app.Dialog implements android.view.View$OnClickListener {
    private final com.yunke.common.net.entity.material.MaterialEntity a;
    public android.app.Activity b;
    private android.view.WindowManager$LayoutParams c;
    private int d;
    private final android.view.ViewGroup e;
    private boolean f;

    public d1(android.app.Activity p2, com.yunke.common.net.entity.material.MaterialEntity p3, boolean p4)
    {
        super(p2, com.yunke.helper.material.R$style.CustomDialog);
        super.d = 1;
        super.a = p3;
        super.b = p2;
        super.f = p4;
        long v3_2 = ((android.view.ViewGroup) android.view.LayoutInflater.from(p2).inflate(com.yunke.helper.material.R$layout.widget_dialog_share_material, 0));
        super.e = v3_2;
        super.setContentView(v3_2);
        android.view.View v4_2 = super.getWindow().getAttributes();
        super.c = v4_2;
        v4_2.gravity = 80;
        v4_2.width = -1;
        v4_2.height = ((com.yunke.common.utils.e0.b(p2) * 3) / 4);
        super.c.dimAmount = 1053609165;
        super.getWindow().setAttributes(super.c);
        super.getWindow().setSoftInputMode(18);
        v3_2.findViewById(com.yunke.helper.material.R$id.fl_bg).setOnClickListener(super);
        android.view.View[] v2_9 = com.yunke.helper.material.R$id.ll_wechat_circle;
        v3_2.findViewById(v2_9).setOnClickListener(super);
        com.blankj.utilcode.util.u.s(new android.view.View[] {v3_2.findViewById(com.yunke.helper.material.R$id.ll_wechat), v3_2.findViewById(v2_9)}), 2000, super);
        return;
    }

    static bridge synthetic com.yunke.common.net.entity.material.MaterialEntity a(com.yunke.material.d1 p0)
    {
        return p0.a;
    }

    static bridge synthetic int b(com.yunke.material.d1 p0)
    {
        return p0.d;
    }

    private void c(com.yunke.material.i0 p4)
    {
        com.yunke.common.net.d.with().c0(new com.yunke.common.net.request.material.TransmitMaterialBody().id(this.a.getId()).spaceType(p4.b())).enqueue(new com.yunke.material.d1$a(this));
        return;
    }

    private void d()
    {
        int v0_1 = com.yunke.material.d1$e.a[com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.a.getType()).ordinal()];
        if (v0_1 == 2) {
            this.g();
            return;
        } else {
            if (v0_1 == 3) {
                this.f();
                return;
            } else {
                if (v0_1 == 4) {
                    this.h();
                    return;
                } else {
                    if (v0_1 == 5) {
                        this.e();
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    private void e()
    {
        if (android.text.TextUtils.isEmpty(this.a.getImagePath())) {
            android.app.Activity v3_1 = this.b;
            String v4 = this.a.getImagePath();
            String v5 = this.a.getLinkUrl();
            String v6 = this.a.getTitle();
            String v7 = this.a.getRemark();
            int v1_0 = 1;
            if (this.a.getIsAutoTran() != 1) {
                v1_0 = 0;
            }
            com.yunke.helper.task.m4.X1(v3_1, v4, v5, v6, v7, this.d, v1_0, "", 1, 0, 0);
            return;
        } else {
            int v0_8 = new java.util.ArrayList();
            v0_8.add(new com.yunke.common.net.entity.DownloadModel(this.a.getImagePath(), "thumbnails"));
            com.yunke.service.DownloadResourcesService.n(this.b, v0_8, new com.yunke.material.d1$b(this));
            return;
        }
    }

    private void f()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        android.app.Activity v1_3 = this.a.getPics().iterator();
        while (v1_3.hasNext()) {
            v0_1.add(new com.yunke.common.net.entity.DownloadModel(((String) v1_3.next()), "image"));
        }
        com.yunke.service.DownloadResourcesService.n(this.b, v0_1, new com.yunke.material.d1$d(this));
        return;
    }

    private void g()
    {
        android.app.Activity v0 = this.b;
        String v1_1 = this.a.getContent();
        String v4_0 = 1;
        if (this.a.getIsAutoTran() != 1) {
            v4_0 = 0;
        }
        com.yunke.helper.task.m4.Y1(v0, v1_1, this.d, v4_0, " ", 1, 0, 1, 0);
        return;
    }

    private void h()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        v0_1.add(new com.yunke.common.net.entity.DownloadModel(this.a.getVideoUrl(), "video"));
        com.yunke.service.DownloadResourcesService.n(this.b, v0_1, new com.yunke.material.d1$c(this));
        return;
    }

    public void onClick(android.view.View p3)
    {
        android.content.Context v3_1 = p3.getId();
        if (v3_1 != com.yunke.helper.material.R$id.fl_bg) {
            if (v3_1 != com.yunke.helper.material.R$id.ll_wechat) {
                if (v3_1 == com.yunke.helper.material.R$id.ll_wechat_circle) {
                    this.d = 1;
                    this.d();
                    this.c(com.yunke.material.i0.d);
                    this.dismiss();
                    if (this.f) {
                        com.yunke.helper.OperationInfoService.b(this.getContext(), "1", this.a.getId());
                    }
                }
            } else {
                this.d = 0;
                this.d();
                this.c(com.yunke.material.i0.c);
                this.dismiss();
                if (this.f) {
                    com.yunke.helper.OperationInfoService.b(this.getContext(), "1", this.a.getId());
                    return;
                }
            }
            return;
        } else {
            this.dismiss();
            return;
        }
    }
}
