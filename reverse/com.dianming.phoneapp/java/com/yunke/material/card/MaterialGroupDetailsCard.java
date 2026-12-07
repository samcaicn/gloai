package com.yunke.material.card;
public class MaterialGroupDetailsCard extends com.yunke.view.YunkeCard {
    public static final java.util.HashMap u;
    private final android.widget.ImageView c;
    private final android.widget.RelativeLayout d;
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
    private final android.widget.TextView o;
    private final android.widget.TextView p;
    private android.widget.TextView q;
    private int r;
    private java.util.ArrayList s;
    private int t;

    static MaterialGroupDetailsCard()
    {
        java.util.HashMap v0_1 = new java.util.HashMap();
        com.yunke.material.card.MaterialGroupDetailsCard.u = v0_1;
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

    public MaterialGroupDetailsCard(android.view.ViewGroup p5, android.content.Context p6)
    {
        super(com.yunke.helper.material.R$layout.item_material_group_details, p5, ((android.app.Activity) p6));
        super.j = super.itemView.findViewById(com.yunke.helper.material.R$id.ll_link_container);
        super.k = ((android.widget.TextView) super.itemView.findViewById(com.yunke.helper.material.R$id.tv_link_title));
        super.l = ((android.widget.TextView) super.itemView.findViewById(com.yunke.helper.material.R$id.tv_link_title_2));
        super.m = ((android.widget.TextView) super.itemView.findViewById(com.yunke.helper.material.R$id.tv_link_desc));
        super.q = ((android.widget.TextView) super.itemView.findViewById(com.yunke.helper.material.R$id.tv_content));
        android.widget.ImageView v5_15 = ((android.widget.ImageView) super.itemView.findViewById(com.yunke.helper.material.R$id.iv_video));
        super.c = v5_15;
        android.widget.ImageView v6_9 = ((android.widget.ImageView) super.itemView.findViewById(com.yunke.helper.material.R$id.iv_voice));
        super.i = v6_9;
        android.widget.RelativeLayout v0_4 = ((android.widget.RelativeLayout) super.itemView.findViewById(com.yunke.helper.material.R$id.video_container));
        super.d = v0_4;
        super.e = ((android.widget.RelativeLayout) super.itemView.findViewById(com.yunke.helper.material.R$id.voice_container));
        android.widget.ImageView v1_6 = ((android.widget.ImageView) super.itemView.findViewById(com.yunke.helper.material.R$id.iv_one_pic));
        super.f = v1_6;
        super.g = ((android.widget.ImageView) super.itemView.findViewById(com.yunke.helper.material.R$id.iv_one_pic_link));
        super.h = ((android.widget.ImageView) super.itemView.findViewById(com.yunke.helper.material.R$id.iv_one_pic_link_2));
        super.n = ((android.widget.TextView) super.itemView.findViewById(com.yunke.helper.material.R$id.time));
        super.o = ((android.widget.TextView) super.itemView.findViewById(com.yunke.helper.material.R$id.voice_title));
        super.p = ((android.widget.TextView) super.itemView.findViewById(com.yunke.helper.material.R$id.voice_length));
        v5_15.setOnClickListener(super);
        v6_9.setOnClickListener(super);
        v1_6.setOnClickListener(super);
        v0_4.setOnClickListener(super);
        return;
    }

    private void g(android.app.Activity p3, String p4)
    {
        if (!android.text.TextUtils.isEmpty(p4)) {
            if ((!p4.startsWith("http://")) && (!p4.startsWith("https://"))) {
                StringBuilder v1_1 = new StringBuilder();
                v1_1.append("http://");
                v1_1.append(p4);
                p4 = v1_1.toString();
            }
            com.yunke.common.module.web.WebActivity.N(p3, p4);
            return;
        } else {
            return;
        }
    }

    private void i(com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean p5)
    {
        if (((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getType() != 6) {
            if (!com.yunke.common.net.entity.MaterialTypeEnum.TYPE_VIDEO.equals(com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getType()))) {
                if (!com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC.equals(com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getType()))) {
                    if ((!com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK.equals(com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getType()))) && (((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getType() != 7)) {
                        if (!com.yunke.common.net.entity.MaterialTypeEnum.TYPE_FILE.equals(com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getType()))) {
                            this.q.setVisibility(0);
                            this.f.setVisibility(8);
                            this.c.setVisibility(8);
                            this.d.setVisibility(8);
                            return;
                        } else {
                            this.q.setVisibility(0);
                            this.f.setVisibility(0);
                            this.c.setVisibility(8);
                            this.d.setVisibility(8);
                            if ((android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getContent())) || (((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getContent().endsWith("."))) {
                                this.f.setImageResource(com.yunke.helper.material.R$drawable.icon_unknown);
                                return;
                            } else {
                                com.yunke.common.h v5_4;
                                com.yunke.common.h v5_3 = ((Integer) com.yunke.material.card.MaterialGroupDetailsCard.u.get(((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getContent().substring((((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getContent().lastIndexOf(".") + 1))));
                                android.app.Activity v0_5 = this.f;
                                if (v5_3 == null) {
                                    v5_4 = com.yunke.helper.material.R$drawable.icon_unknown;
                                } else {
                                    v5_4 = v5_3.intValue();
                                }
                                v0_5.setImageResource(v5_4);
                                return;
                            }
                        }
                    } else {
                        this.c.setVisibility(8);
                        this.d.setVisibility(8);
                        this.f.setVisibility(8);
                        this.q.setVisibility(0);
                        if ((android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getImagePath())) || ((android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getTitle())) || (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getRemark())))) {
                            this.g.setVisibility(0);
                            this.q.setText(((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getLinkUrl());
                            this.g.setImageResource(com.yunke.helper.material.R$drawable.icon_link);
                            return;
                        } else {
                            this.h.setVisibility(0);
                            this.j.setVisibility(0);
                            this.q.setVisibility(8);
                            this.m.setText(((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getRemark());
                            if (((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getTitle().length() > 10) {
                                this.k.setVisibility(8);
                                this.l.setVisibility(0);
                                this.l.setText(((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getTitle());
                            } else {
                                this.l.setVisibility(8);
                                this.k.setVisibility(0);
                                this.k.setText(((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getTitle());
                            }
                            com.yunke.common.h.a().i(this.b, ((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getImagePath(), this.h);
                            return;
                        }
                    }
                } else {
                    this.c.setVisibility(8);
                    this.d.setVisibility(8);
                    if ((((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getPics() != null) && (((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getPics().size() > 0)) {
                        this.f.setVisibility(0);
                        com.yunke.common.h.a().i(this.b, ((String) ((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getPics().get(0)), this.f);
                    }
                    return;
                }
            } else {
                this.c.setVisibility(0);
                this.d.setVisibility(0);
                com.yunke.common.h.a().l(this.b, ((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getVideoUrl(), this.c);
                this.f.setVisibility(8);
                return;
            }
        } else {
            this.c.setVisibility(8);
            this.d.setVisibility(8);
            this.f.setVisibility(8);
            this.q.setVisibility(8);
            this.e.setVisibility(0);
            this.o.setText(p5.getRemark());
            android.app.Activity v0_35 = this.p;
            String v1_13 = new StringBuilder();
            v1_13.append("时长 ");
            v1_13.append(p5.getTitle());
            v0_35.setText(v1_13.toString());
            return;
        }
    }

    protected bridge synthetic void b(x2.b p1)
    {
        this.f(((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) p1));
        return;
    }

    protected bridge synthetic void d(android.view.View p1, x2.b p2)
    {
        this.h(p1, ((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) p2));
        return;
    }

    public void e(com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean p1, int p2, java.util.ArrayList p3)
    {
        this.t = p2;
        this.s = p3;
        super.a(p1);
        return;
    }

    protected void f(com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean p9)
    {
        String v0_0 = p9.getIntervalTime();
        int v4 = 0;
        if (this.t != (this.s.size() - 1)) {
            String v0_3;
            String v2_0 = p9.getIntervalType();
            this.n.setVisibility(0);
            android.widget.TextView v3_1 = this.n;
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append("间隔时间：");
            v6_1.append(v0_0);
            if (!"m".equals(v2_0)) {
                v0_3 = "秒";
            } else {
                v0_3 = "分钟";
            }
            v6_1.append(v0_3);
            v3_1.setText(v6_1.toString());
        } else {
            this.n.setVisibility(8);
        }
        this.l.setVisibility(8);
        this.q.setText(((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getContent());
        if (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getContent())) {
            v4 = 8;
        }
        this.q.setVisibility(v4);
        this.q.setVisibility(4);
        this.g.setVisibility(8);
        this.h.setVisibility(8);
        this.j.setVisibility(8);
        this.i(p9);
        com.yunke.common.utils.v.k(this.b, this.q);
        return;
    }

    protected void h(android.view.View p2, com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean p3)
    {
        if (com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK.equals(com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(p3.getType()))) {
            this.g(com.yunke.common.utils.a.d(), p3.getContent());
        }
        return;
    }

    public void j(int p1)
    {
        this.r = p1;
        return;
    }

    public void onClick(android.view.View p4)
    {
        super.onClick(p4);
        if (p4.getId() != com.yunke.helper.material.R$id.iv_one_pic) {
            if ((p4.getId() == com.yunke.helper.material.R$id.iv_video) || (p4.getId() == com.yunke.helper.material.R$id.video_container)) {
                com.yunke.material.tools.photo.a.i(this.b, ((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getVideoUrl());
                return;
            }
        } else {
            if ((((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getPics() != null) && (((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getPics().size() > 0)) {
                com.yunke.material.tools.photo.a.d(this.b, this.f, ((String) ((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.a).getPics().get(0)));
                return;
            }
        }
        return;
    }
}
