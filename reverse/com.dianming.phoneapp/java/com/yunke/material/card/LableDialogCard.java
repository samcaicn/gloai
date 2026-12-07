package com.yunke.material.card;
public class LableDialogCard extends com.yunke.material.card.MaterialAbstractCard {
    private final android.widget.TextView d;
    private final android.widget.ImageView e;
    private final android.widget.ImageView f;

    public LableDialogCard(android.view.ViewGroup p2, android.app.Activity p3)
    {
        super(com.yunke.helper.material.R$layout.item_dialog_lable, p2, p3);
        super.d = ((android.widget.TextView) super.itemView.findViewById(com.yunke.helper.material.R$id.tv_name));
        super.e = ((android.widget.ImageView) super.itemView.findViewById(com.yunke.helper.material.R$id.iv_icon));
        super.f = ((android.widget.ImageView) super.itemView.findViewById(com.yunke.helper.material.R$id.iv_select_right));
        return;
    }

    protected bridge synthetic void b(x2.b p1)
    {
        this.e(((com.yunke.common.net.entity.PublishLabelGroupEntity) p1));
        return;
    }

    protected bridge synthetic void d(android.view.View p1, x2.b p2)
    {
        this.f(p1, ((com.yunke.common.net.entity.PublishLabelGroupEntity) p2));
        return;
    }

    protected void e(com.yunke.common.net.entity.PublishLabelGroupEntity p3)
    {
        int v3_2;
        this.d.setText(p3.getContent());
        this.d.setSelected(p3.isSelected());
        this.e.setSelected(p3.isSelected());
        if (!p3.isSelected()) {
            v3_2 = 4;
        } else {
            v3_2 = 0;
        }
        this.f.setVisibility(v3_2);
        return;
    }

    protected void f(android.view.View p1, com.yunke.common.net.entity.PublishLabelGroupEntity p2)
    {
        if (!p2.isSelected()) {
            p2.setSelected((p2.isSelected() ^ 1));
        }
        this.e(p2);
        org.greenrobot.eventbus.EventBus.getDefault().post(p2);
        return;
    }
}
