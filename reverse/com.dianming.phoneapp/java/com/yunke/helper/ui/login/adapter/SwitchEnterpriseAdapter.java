package com.yunke.helper.ui.login.adapter;
public final class SwitchEnterpriseAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static SwitchEnterpriseAdapter()
    {
        return;
    }

    public SwitchEnterpriseAdapter()
    {
        super(2131559702, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p4, com.yunke.common.net.entity.CompanyConfigEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        if (!android.text.TextUtils.isEmpty(p5.getHeadUrl())) {
            com.bumptech.glide.b.F(this.getContext()).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().i()).x(2131231804)).x0(2131231804))).O(com.yunke.material.tools.photo.a.a(p5.getHeadUrl())).p1(((android.widget.ImageView) p4.getView(2131362175)));
        }
        p4.setText(2131365595, p5.getCompany());
        ((android.widget.CheckBox) p4.getView(2131362078)).setChecked(p5.isChecked());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.CompanyConfigEntity) p2));
        return;
    }
}
