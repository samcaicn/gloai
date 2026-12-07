package com.yunke.helper.ui.associated.provider;
public final class AssociatedProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static AssociatedProvider()
    {
        return;
    }

    public AssociatedProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p5, com.yunke.helper.entity.AssociatedMultiEntity p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "item");
        if (p6.getData() != null) {
            int v0_1 = p6.getData().getCwxNickname();
            int v1_0 = "";
            if (v0_1 == 0) {
                v0_1 = "";
            }
            p5.setText(2131365595, v0_1);
            int v0_3 = p6.getData().getCwxAlias();
            if (v0_3 == 0) {
                v0_3 = "";
            }
            String v2_2 = new StringBuilder();
            v2_2.append("微信号：");
            v2_2.append(v0_3);
            p5.setText(2131366162, v2_2.toString());
            int v0_7 = p6.getData().getPhone();
            if (v0_7 != 0) {
                v1_0 = v0_7;
            }
            int v0_9 = new StringBuilder();
            v0_9.append("手机号：");
            v0_9.append(v1_0);
            p5.setText(2131365688, v0_9.toString());
            if ((p6.getData().getHeadImg() != null) && (!android.text.TextUtils.isEmpty(p6.getData().getHeadImg()))) {
                com.bumptech.glide.b.F(this.getContext()).O(p6.getData().getHeadImg()).p1(((android.widget.ImageView) p5.getView(2131363452)));
            }
        }
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.helper.entity.AssociatedMultiEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 1;
    }

    public int getLayoutId()
    {
        return 2131559557;
    }
}
