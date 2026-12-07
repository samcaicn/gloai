package com.yunke.material.card;
public class MaterialWindowCard extends com.yunke.material.card.WindowMaterialAbstractCard {
    public static final java.util.HashMap r;
    private final android.widget.ImageView d;
    private final android.widget.RelativeLayout e;
    private final android.widget.ImageView f;
    private final android.widget.ImageView g;
    private final android.widget.ImageView h;
    private final android.widget.ImageView i;
    private final android.view.View j;
    private final android.widget.TextView k;
    private final android.widget.TextView l;
    private final android.widget.TextView m;
    private final android.widget.TextView n;
    private final android.view.View o;
    private android.widget.TextView p;
    private int q;

    static MaterialWindowCard()
    {
        java.util.HashMap v0_1 = new java.util.HashMap();
        com.yunke.material.card.MaterialWindowCard.r = v0_1;
        Integer v1_6 = com.yunke.helper.material.R$drawable.icon_doc;
        v0_1.put("doc", Integer.valueOf(v1_6));
        v0_1.put("docx", Integer.valueOf(v1_6));
        v0_1.put("xml", Integer.valueOf(com.yunke.helper.material.R$drawable.icon_xml));
        v0_1.put("pdf", Integer.valueOf(com.yunke.helper.material.R$drawable.icon_pdf));
        Integer v1_4 = com.yunke.helper.material.R$drawable.icon_ppt;
        v0_1.put("ppt", Integer.valueOf(v1_4));
        v0_1.put("pptx", Integer.valueOf(v1_4));
        v0_1.put("zip", Integer.valueOf(com.yunke.helper.material.R$drawable.icon_zip));
        v0_1.put("rar", Integer.valueOf(com.yunke.helper.material.R$drawable.icon_rar));
        v0_1.put("mp3", Integer.valueOf(com.yunke.helper.material.R$drawable.icon_mp3));
        v0_1.put("mp4", Integer.valueOf(com.yunke.helper.material.R$drawable.icon_mp4));
        v0_1.put("avi", Integer.valueOf(com.yunke.helper.material.R$drawable.icon_avi));
        v0_1.put("txt", Integer.valueOf(com.yunke.helper.material.R$drawable.icon_txt));
        v0_1.put("html", Integer.valueOf(com.yunke.helper.material.R$drawable.icon_html));
        v0_1.put("json", Integer.valueOf(com.yunke.helper.material.R$drawable.icon_json));
        return;
    }

    public MaterialWindowCard(android.view.ViewGroup p4, android.content.Context p5)
    {
        super(com.yunke.helper.material.R$layout.item_material_window, p4, p5);
        super.j = super.itemView.findViewById(com.yunke.helper.material.R$id.ll_link_container);
        super.k = ((android.widget.TextView) super.itemView.findViewById(com.yunke.helper.material.R$id.tv_link_title));
        super.l = ((android.widget.TextView) super.itemView.findViewById(com.yunke.helper.material.R$id.tv_link_title_2));
        super.m = ((android.widget.TextView) super.itemView.findViewById(com.yunke.helper.material.R$id.tv_link_desc));
        super.i = ((android.widget.ImageView) super.itemView.findViewById(com.yunke.helper.material.R$id.iv_send));
        super.p = ((android.widget.TextView) super.itemView.findViewById(com.yunke.helper.material.R$id.tv_content));
        super.n = ((android.widget.TextView) super.itemView.findViewById(com.yunke.helper.material.R$id.tv_title));
        super.o = super.itemView.findViewById(com.yunke.helper.material.R$id.view_line);
        android.widget.ImageView v4_24 = ((android.widget.ImageView) super.itemView.findViewById(com.yunke.helper.material.R$id.iv_video));
        super.d = v4_24;
        android.widget.RelativeLayout v5_11 = ((android.widget.RelativeLayout) super.itemView.findViewById(com.yunke.helper.material.R$id.video_container));
        super.e = v5_11;
        android.widget.ImageView v0_4 = ((android.widget.ImageView) super.itemView.findViewById(com.yunke.helper.material.R$id.iv_one_pic));
        super.f = v0_4;
        super.g = ((android.widget.ImageView) super.itemView.findViewById(com.yunke.helper.material.R$id.iv_one_pic_link));
        super.h = ((android.widget.ImageView) super.itemView.findViewById(com.yunke.helper.material.R$id.iv_one_pic_link_2));
        v4_24.setOnClickListener(super);
        v0_4.setOnClickListener(super);
        v5_11.setOnClickListener(super);
        return;
    }

    public static synthetic void e(com.yunke.material.card.MaterialWindowCard p1, android.view.View p2)
    {
        p1.g(p1.itemView, ((com.yunke.common.net.entity.material.MaterialEntity) p1.a));
        return;
    }

    private void h()
    {
        if ((!com.yunke.common.net.entity.MaterialTypeEnum.TYPE_VIDEO.equals(com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(((com.yunke.common.net.entity.material.MaterialEntity) this.a).getType()))) || (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.material.MaterialEntity) this.a).getVideoUrl()))) {
            if (!com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC.equals(com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(((com.yunke.common.net.entity.material.MaterialEntity) this.a).getType()))) {
                if (!com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK.equals(com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(((com.yunke.common.net.entity.material.MaterialEntity) this.a).getType()))) {
                    if (!com.yunke.common.net.entity.MaterialTypeEnum.TYPE_FILE.equals(com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(((com.yunke.common.net.entity.material.MaterialEntity) this.a).getType()))) {
                        this.p.setVisibility(0);
                        this.f.setVisibility(8);
                        this.d.setVisibility(8);
                        this.e.setVisibility(8);
                        return;
                    } else {
                        this.p.setVisibility(0);
                        this.f.setVisibility(0);
                        this.d.setVisibility(8);
                        this.e.setVisibility(8);
                        if ((android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.material.MaterialEntity) this.a).getContent())) || (((com.yunke.common.net.entity.material.MaterialEntity) this.a).getContent().endsWith("."))) {
                            this.f.setImageResource(com.yunke.helper.material.R$drawable.icon_unknown);
                            return;
                        } else {
                            com.yunke.common.h v0_3;
                            com.yunke.common.h v0_2 = ((Integer) com.yunke.material.card.MaterialWindowCard.r.get(((com.yunke.common.net.entity.material.MaterialEntity) this.a).getContent().substring((((com.yunke.common.net.entity.material.MaterialEntity) this.a).getContent().lastIndexOf(".") + 1))));
                            android.content.Context v1_1 = this.f;
                            if (v0_2 == null) {
                                v0_3 = com.yunke.helper.material.R$drawable.icon_unknown;
                            } else {
                                v0_3 = v0_2.intValue();
                            }
                            v1_1.setImageResource(v0_3);
                            return;
                        }
                    }
                } else {
                    this.d.setVisibility(8);
                    this.e.setVisibility(8);
                    this.f.setVisibility(8);
                    this.p.setVisibility(0);
                    if ((android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.material.MaterialEntity) this.a).getImagePath())) || ((android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.material.MaterialEntity) this.a).getTitle())) || (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.material.MaterialEntity) this.a).getRemark())))) {
                        this.g.setVisibility(0);
                        this.p.setText(((com.yunke.common.net.entity.material.MaterialEntity) this.a).getLinkUrl());
                        this.g.setImageResource(com.yunke.helper.material.R$drawable.icon_link);
                        return;
                    } else {
                        this.h.setVisibility(0);
                        this.j.setVisibility(0);
                        this.p.setVisibility(8);
                        this.m.setText(((com.yunke.common.net.entity.material.MaterialEntity) this.a).getRemark());
                        if (((com.yunke.common.net.entity.material.MaterialEntity) this.a).getTitle().length() > 10) {
                            this.k.setVisibility(8);
                            this.l.setVisibility(0);
                            this.l.setText(((com.yunke.common.net.entity.material.MaterialEntity) this.a).getTitle());
                        } else {
                            this.l.setVisibility(8);
                            this.k.setVisibility(0);
                            this.k.setText(((com.yunke.common.net.entity.material.MaterialEntity) this.a).getTitle());
                        }
                        com.yunke.common.h.a().i(this.b, ((com.yunke.common.net.entity.material.MaterialEntity) this.a).getImagePath(), this.h);
                        return;
                    }
                }
            } else {
                this.d.setVisibility(8);
                this.e.setVisibility(8);
                if ((((com.yunke.common.net.entity.material.MaterialEntity) this.a).getPics() != null) && (((com.yunke.common.net.entity.material.MaterialEntity) this.a).getPics().size() > 0)) {
                    this.f.setVisibility(0);
                    com.yunke.common.h.a().i(this.b, ((String) ((com.yunke.common.net.entity.material.MaterialEntity) this.a).getPics().get(0)), this.f);
                }
                return;
            }
        } else {
            this.d.setVisibility(0);
            this.e.setVisibility(0);
            com.yunke.common.h.a().l(this.b, ((com.yunke.common.net.entity.material.MaterialEntity) this.a).getVideoUrl(), this.d);
            this.f.setVisibility(8);
            return;
        }
    }

    private void j(com.yunke.common.net.entity.material.MaterialEntity p7)
    {
        String v0_1 = new java.util.ArrayList();
        if (!com.yunke.common.net.entity.MaterialTypeEnum.TYPE_TEXT.equals(com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(((com.yunke.common.net.entity.material.MaterialEntity) this.a).getType()))) {
            if (!com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK.equals(com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(((com.yunke.common.net.entity.material.MaterialEntity) this.a).getType()))) {
                if (!com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC.equals(com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(((com.yunke.common.net.entity.material.MaterialEntity) this.a).getType()))) {
                    if (!com.yunke.common.net.entity.MaterialTypeEnum.TYPE_VIDEO.equals(com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(((com.yunke.common.net.entity.material.MaterialEntity) this.a).getType()))) {
                        if (com.yunke.common.net.entity.MaterialTypeEnum.TYPE_FILE.equals(com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(((com.yunke.common.net.entity.material.MaterialEntity) this.a).getType()))) {
                            v0_1.add(new com.yunke.common.net.entity.DownloadModel(p7.getFileUrl(), "file", p7.getRemark()));
                            com.yunke.service.DownloadResourcesService.q(this.b, 0, 0, v0_1, new com.yunke.material.card.MaterialWindowCard$d(this, p7));
                        }
                        return;
                    } else {
                        if (!android.text.TextUtils.isEmpty(p7.getVideoUrl())) {
                            v0_1.add(new com.yunke.common.net.entity.DownloadModel(p7.getVideoUrl(), "video"));
                            com.yunke.service.DownloadResourcesService.q(this.b, 0, 0, v0_1, new com.yunke.material.card.MaterialWindowCard$c(this, p7));
                            return;
                        } else {
                            com.yunke.helper.a0.n().p().c0("视频下载地址为空！");
                            return;
                        }
                    }
                } else {
                    v0_1.add(new com.yunke.common.net.entity.DownloadModel(((String) p7.getPics().get(0)), "image"));
                    com.yunke.helper.a0.n().p().c0("请先等待图片加载完毕");
                    com.yunke.service.DownloadResourcesService.q(this.b, 0, 0, v0_1, new com.yunke.material.card.MaterialWindowCard$b(this, p7));
                    return;
                }
            } else {
                if (android.text.TextUtils.isEmpty(p7.getImagePath())) {
                    com.yunke.helper.task.m4.E4(p7.getImagePath(), p7.getTitle(), p7.getRemark(), p7.getLinkUrl());
                    return;
                } else {
                    v0_1.add(new com.yunke.common.net.entity.DownloadModel(p7.getImagePath(), "thumbnails"));
                    com.yunke.service.DownloadResourcesService.o(this.b, 0, v0_1, new com.yunke.material.card.MaterialWindowCard$a(this, p7));
                    return;
                }
            }
        } else {
            com.yunke.helper.a0$i v7_2;
            String v0_3 = p7.getType();
            if (!com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK.equals(com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(((com.yunke.common.net.entity.material.MaterialEntity) this.a).getType()))) {
                v7_2 = p7.getContent();
            } else {
                v7_2 = p7.getLinkUrl();
            }
            com.yunke.helper.task.m4.f4(v0_3, v7_2);
            return;
        }
    }

    protected bridge synthetic void b(x2.b p1)
    {
        this.f(((com.yunke.common.net.entity.material.MaterialEntity) p1));
        return;
    }

    protected bridge synthetic void d(android.view.View p1, x2.b p2)
    {
        this.g(p1, ((com.yunke.common.net.entity.material.MaterialEntity) p2));
        return;
    }

    protected void f(com.yunke.common.net.entity.material.MaterialEntity p5)
    {
        com.yunke.util.GsonUtils.a.d(this.a);
        if (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.material.MaterialEntity) this.a).getReplyTitle())) {
            this.n.setText(((com.yunke.common.net.entity.material.MaterialEntity) this.a).getReplyTitle());
        }
        boolean v1_8;
        int v2 = 0;
        if (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.material.MaterialEntity) this.a).getReplyTitle())) {
            v1_8 = 0;
        } else {
            v1_8 = 8;
        }
        boolean v1_13;
        this.o.setVisibility(v1_8);
        if (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.material.MaterialEntity) this.a).getReplyTitle())) {
            v1_13 = 0;
        } else {
            v1_13 = 8;
        }
        this.n.setVisibility(v1_13);
        this.l.setVisibility(8);
        this.p.setText(((com.yunke.common.net.entity.material.MaterialEntity) this.a).getContent());
        if (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.material.MaterialEntity) this.a).getContent())) {
            v2 = 8;
        }
        this.p.setVisibility(v2);
        if (!android.text.TextUtils.isEmpty(p5.getCreateTime())) {
            com.yunke.material.common.utils.a.F(com.yunke.material.common.utils.a.M(p5.getCreateTime()));
        }
        this.p.setVisibility(4);
        this.g.setVisibility(8);
        this.h.setVisibility(8);
        this.j.setVisibility(8);
        this.i.setOnClickListener(new com.yunke.material.card.a(this));
        this.h();
        com.yunke.common.utils.v.k(this.b, this.p);
        return;
    }

    protected void g(android.view.View p3, com.yunke.common.net.entity.material.MaterialEntity p4)
    {
        org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.common.event.HideQuickAnswerWindowEvent());
        com.yunke.helper.task.TaskId.get().mStartFromWindow = 1;
        com.yunke.helper.OperationInfoService.b(this.b, "3", p4.getId());
        this.j(p4);
        return;
    }

    public void i(int p1)
    {
        this.q = p1;
        return;
    }

    public void onClick(android.view.View p5)
    {
        super.onClick(p5);
        if (p5.getId() != com.yunke.helper.material.R$id.iv_one_pic) {
            if ((p5.getId() == com.yunke.helper.material.R$id.iv_video) || (p5.getId() == com.yunke.helper.material.R$id.video_container)) {
                com.yunke.material.f0.b().c().e(((com.yunke.common.net.entity.material.MaterialEntity) this.a).getVideoUrl());
                return;
            }
        } else {
            if (((com.yunke.common.net.entity.material.MaterialEntity) this.a).getPics() != null) {
                com.yunke.material.g0 v5_8 = new int[2];
                this.f.getLocationOnScreen(v5_8);
                com.yunke.material.f0.b().c().d(new com.yunke.common.net.entity.material.ImageViewLocationEntity().url(((String) ((com.yunke.common.net.entity.material.MaterialEntity) this.a).getPics().get(0))).x(v5_8[0]).y(v5_8[1]).width(this.f.getWidth()).height(this.f.getHeight()));
                return;
            }
        }
        return;
    }
}
