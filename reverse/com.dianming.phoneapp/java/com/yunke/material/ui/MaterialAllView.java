package com.yunke.material.ui;
public class MaterialAllView extends androidx.constraintlayout.widget.ConstraintLayout {
    private android.content.Context a;
    private android.widget.ImageView b;
    private android.widget.ImageView c;
    private android.widget.ImageView d;
    private android.widget.ImageView e;
    private android.widget.ImageView f;
    private android.widget.TextView g;
    private android.widget.TextView h;
    private android.widget.TextView i;
    private android.widget.TextView j;
    private android.widget.TextView k;
    private boolean l;

    public MaterialAllView(android.content.Context p4)
    {
        this(p4, 0);
        this.addView(android.view.LayoutInflater.from(p4).inflate(com.yunke.helper.material.R$layout.view_material_all, 0));
        this.a = p4;
        this.initView();
        return;
    }

    public MaterialAllView(android.content.Context p3, android.util.AttributeSet p4)
    {
        this(p3, p4, 0);
        this.addView(android.view.LayoutInflater.from(p3).inflate(com.yunke.helper.material.R$layout.view_material_all, 0));
        this.a = p3;
        this.initView();
        return;
    }

    public MaterialAllView(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        super(p2, p3, p4);
        super.addView(android.view.LayoutInflater.from(p2).inflate(com.yunke.helper.material.R$layout.view_material_all, 0));
        super.a = p2;
        super.initView();
        return;
    }

    private void b(int p10, String p11)
    {
        if (p10 == 0) {
            this.c(p11, this.b, this.g, "视频", "文本", "文件", "链接", 0);
            return;
        } else {
            if (p10 == 1) {
                this.c(p11, this.c, this.h, "视频", "文本", "文件", "链接", 1);
                return;
            } else {
                if (p10 == 2) {
                    this.c(p11, this.d, this.i, "视频", "文本", "文件", "链接", 2);
                    return;
                } else {
                    if (p10 == 3) {
                        this.c(p11, this.e, this.j, "视频", "文本", "文件", "链接", 3);
                        return;
                    } else {
                        if (p10 == 4) {
                            this.c(p11, this.f, this.k, "视频", "文本", "文件", "链接", 4);
                            return;
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }

    private void c(String p8, android.widget.ImageView p9, android.widget.TextView p10, String p11, String p12, String p13, String p14, int p15)
    {
        int v4_1 = 0;
        p9.setVisibility(0);
        p10.setVisibility(0);
        p8.getClass();
        switch (p8.hashCode()) {
            case 719625:
                if (p8.equals("图片")) {
                } else {
                    v4_1 = -1;
                }
                break;
            case 825935:
                if (p8.equals("文件")) {
                    v4_1 = 1;
                } else {
                }
                break;
            case 832133:
                if (p8.equals("文本")) {
                    v4_1 = 2;
                } else {
                }
                break;
            case 1132427:
                if (p8.equals("视频")) {
                    v4_1 = 3;
                } else {
                }
                break;
            case 1207911:
                if (p8.equals("链接")) {
                    v4_1 = 4;
                } else {
                }
                break;
            default:
        }
        switch (v4_1) {
            case 0:
                if (!this.l) {
                    p9.setBackgroundResource(com.yunke.helper.material.R$drawable.icon_material_img);
                } else {
                    p9.setBackgroundResource(com.yunke.helper.material.R$drawable.icon_material_img_green);
                    p10.setTextColor(androidx.core.content.ContextCompat.getColor(this.getContext(), com.yunke.helper.material.R$color.individualMaterialColor));
                }
                p10.setText("图片");
                break;
            case 1:
                if (!this.l) {
                    p9.setBackgroundResource(com.yunke.helper.material.R$drawable.icon_material_file);
                } else {
                    p9.setBackgroundResource(com.yunke.helper.material.R$drawable.icon_material_file_green);
                    p10.setTextColor(androidx.core.content.ContextCompat.getColor(this.getContext(), com.yunke.helper.material.R$color.individualMaterialColor));
                }
                p10.setText(p13);
                break;
            case 2:
                if (!this.l) {
                    p9.setBackgroundResource(com.yunke.helper.material.R$drawable.icon_material_text);
                } else {
                    p9.setBackgroundResource(com.yunke.helper.material.R$drawable.icon_material_text_green);
                    p10.setTextColor(androidx.core.content.ContextCompat.getColor(this.getContext(), com.yunke.helper.material.R$color.individualMaterialColor));
                }
                p10.setText(p12);
                break;
            case 3:
                if (!this.l) {
                    p9.setBackgroundResource(com.yunke.helper.material.R$drawable.icon_material_video);
                } else {
                    p9.setBackgroundResource(com.yunke.helper.material.R$drawable.icon_material_video_green);
                    p10.setTextColor(androidx.core.content.ContextCompat.getColor(this.getContext(), com.yunke.helper.material.R$color.individualMaterialColor));
                }
                p10.setText(p11);
                break;
            case 4:
                if (!this.l) {
                    p9.setBackgroundResource(com.yunke.helper.material.R$drawable.icon_material_link);
                } else {
                    p9.setBackgroundResource(com.yunke.helper.material.R$drawable.icon_material_link_green);
                    p10.setTextColor(androidx.core.content.ContextCompat.getColor(this.getContext(), com.yunke.helper.material.R$color.individualMaterialColor));
                }
                p10.setText(p14);
                break;
            default:
        }
        if (p15 == 1) {
            android.widget.TextView v9_1 = this.g;
            StringBuilder v10_2 = new StringBuilder();
            v10_2.append(this.g.getText().toString());
            v10_2.append("   +");
            v9_1.setText(v10_2.toString());
            return;
        } else {
            if (p15 == 2) {
                android.widget.TextView v9_2 = this.h;
                StringBuilder v10_4 = new StringBuilder();
                v10_4.append(this.h.getText().toString());
                v10_4.append("   +");
                v9_2.setText(v10_4.toString());
                return;
            } else {
                if (p15 == 4) {
                    android.widget.TextView v9_3 = this.j;
                    StringBuilder v10_6 = new StringBuilder();
                    v10_6.append(this.j.getText().toString());
                    v10_6.append("   +");
                    v9_3.setText(v10_6.toString());
                    return;
                } else {
                    return;
                }
            }
        }
    }

    private void initView()
    {
        this.b = ((android.widget.ImageView) this.findViewById(com.yunke.helper.material.R$id.image1));
        this.c = ((android.widget.ImageView) this.findViewById(com.yunke.helper.material.R$id.image2));
        this.d = ((android.widget.ImageView) this.findViewById(com.yunke.helper.material.R$id.image3));
        this.e = ((android.widget.ImageView) this.findViewById(com.yunke.helper.material.R$id.image4));
        this.f = ((android.widget.ImageView) this.findViewById(com.yunke.helper.material.R$id.image5));
        this.g = ((android.widget.TextView) this.findViewById(com.yunke.helper.material.R$id.tv1));
        this.h = ((android.widget.TextView) this.findViewById(com.yunke.helper.material.R$id.tv2));
        this.i = ((android.widget.TextView) this.findViewById(com.yunke.helper.material.R$id.tv3));
        this.j = ((android.widget.TextView) this.findViewById(com.yunke.helper.material.R$id.tv4));
        this.k = ((android.widget.TextView) this.findViewById(com.yunke.helper.material.R$id.tv5));
        return;
    }

    public void d(java.util.List p2, boolean p3)
    {
        this.l = p3;
        this.b.setVisibility(8);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.f.setVisibility(8);
        this.g.setVisibility(8);
        this.h.setVisibility(8);
        this.i.setVisibility(8);
        this.j.setVisibility(8);
        this.k.setVisibility(8);
        p2.toString();
        java.util.Iterator v2_1 = new java.util.LinkedHashSet(p2).iterator();
        int v3_10 = 0;
        while (v2_1.hasNext()) {
            this.b(v3_10, ((String) v2_1.next()));
            v3_10++;
        }
        return;
    }

    public void setDatas(java.util.List p3)
    {
        this.b.setVisibility(8);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.f.setVisibility(8);
        this.g.setVisibility(8);
        this.h.setVisibility(8);
        this.i.setVisibility(8);
        this.j.setVisibility(8);
        this.k.setVisibility(8);
        p3.toString();
        java.util.Iterator v3_1 = new java.util.LinkedHashSet(p3).iterator();
        int v0_8 = 0;
        while (v3_1.hasNext()) {
            this.b(v0_8, ((String) v3_1.next()));
            v0_8++;
        }
        return;
    }
}
