package com.yunke.helper.ui;
public class VipListView extends android.widget.LinearLayout implements android.view.View$OnClickListener {
    private java.util.List a;
    private com.yunke.helper.ui.VipListView$OnSpriteSelectListener b;
    private boolean c;

    public VipListView(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public VipListView(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public VipListView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.a = new java.util.ArrayList();
        super.c = 1;
        return;
    }

    public void a()
    {
        this.c = 0;
        return;
    }

    public void b(java.util.List p4, String p5)
    {
        this.a.clear();
        this.removeAllViews();
        int v0_1 = 0;
        while (v0_1 < p4.size()) {
            com.yunke.helper.ui.VipProductSprite v1_2 = new com.yunke.helper.ui.VipProductSprite(this.getContext()).c(((com.yunke.common.net.entity.VipProductEntity) p4.get(v0_1))).d(v0_1);
            v1_2.setOnClickListener(this);
            this.a.add(v1_2);
            this.addView(v1_2);
            if (((com.yunke.common.net.entity.VipProductEntity) p4.get(v0_1)).getId().equals(p5)) {
                v1_2.performClick();
            }
            v0_1++;
        }
        return;
    }

    public String getSelectedVipProduct()
    {
        String v0_3 = this.a.iterator();
        while (v0_3.hasNext()) {
            com.yunke.helper.ui.VipProductSprite v1_0 = ((com.yunke.helper.ui.VipProductSprite) v0_3.next());
            if (v1_0.b()) {
                return v1_0.getEntity().getId();
            }
        }
        return 0;
    }

    public void onClick(android.view.View p4)
    {
        if ((this.c) && ((p4 instanceof com.yunke.helper.ui.VipProductSprite))) {
            java.util.Iterator v0_3 = this.a.iterator();
            while (v0_3.hasNext()) {
                com.yunke.helper.ui.VipListView$OnSpriteSelectListener v2_0;
                com.yunke.common.net.entity.VipProductEntity v1_1 = ((com.yunke.helper.ui.VipProductSprite) v0_3.next());
                if (v1_1 != p4) {
                    v2_0 = 0;
                } else {
                    v2_0 = 1;
                }
                v1_1.setSpriteSelect(v2_0);
                com.yunke.helper.ui.VipListView$OnSpriteSelectListener v2_1 = this.b;
                if ((v2_1 != null) && (v1_1 == p4)) {
                    v2_1.a(v1_1.getEntity());
                }
            }
        }
        return;
    }

    public void setSpriteSelectListener(com.yunke.helper.ui.VipListView$OnSpriteSelectListener p1)
    {
        this.b = p1;
        return;
    }
}
