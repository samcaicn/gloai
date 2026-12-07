package com.yunke.helper.ui.tiktok.adapter;
public final class TiktokMaterialLabelMyChannelProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static TiktokMaterialLabelMyChannelProvider()
    {
        return;
    }

    public TiktokMaterialLabelMyChannelProvider()
    {
        return;
    }

    public static synthetic void a(android.widget.EditText p0, android.view.View p1, boolean p2)
    {
        com.yunke.helper.ui.tiktok.adapter.TiktokMaterialLabelMyChannelProvider.d(p0, p1, p2);
        return;
    }

    public static final synthetic void b(com.yunke.helper.ui.tiktok.adapter.TiktokMaterialLabelMyChannelProvider p0, android.widget.EditText p1, String p2)
    {
        p0.e(p1, p2);
        return;
    }

    private static final void d(android.widget.EditText p0, android.view.View p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$editText");
        if (p2 == null) {
            String v1_3 = p0.getText();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "editText.text");
            if (v1_3.length() == 0) {
                p0.setHint("添加");
            }
            return;
        } else {
            p0.setHint("");
            return;
        }
    }

    private final void e(android.widget.EditText p4, String p5)
    {
        if ((!android.text.TextUtils.isEmpty(p5)) && (p5.length() >= 4)) {
            p4.setPadding(com.yunke.helper.ui.DpUtil.a(this.getContext(), 9), 0, com.yunke.helper.ui.DpUtil.a(this.getContext(), 23), 0);
            return;
        } else {
            p4.setPadding(0, 0, 0, 0);
            return;
        }
    }

    public void c(com.chad.library.adapter.base.viewholder.BaseViewHolder p6, com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity p7)
    {
        com.yunke.helper.ui.tiktok.adapter.TiktokMaterialLabelMyChannelProvider$convert$2 v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        com.yunke.helper.ui.tiktok.adapter.TiktokMaterialLabelMyChannelProvider$convert$2 v0_11 = p7.b();
        int v1_0 = 0;
        if (v0_11 == null) {
            v0_1 = 0;
        } else {
            v0_1 = v0_11.getName();
        }
        com.yunke.helper.ui.tiktok.adapter.TiktokMaterialLabelMyChannelProvider$convert$2 v0_6;
        int v3 = 1;
        p6.setGone(2131362946, (kotlin.jvm.internal.Intrinsics.areEqual(v0_1, "添加View¥¥##") ^ 1));
        com.yunke.helper.ui.tiktok.adapter.TiktokMaterialLabelMyChannelProvider$convert$2 v0_4 = p7.b();
        if (v0_4 == null) {
            v0_6 = 0;
        } else {
            v0_6 = v0_4.getName();
        }
        p6.setGone(2131363389, kotlin.jvm.internal.Intrinsics.areEqual(v0_6, "添加View¥¥##"));
        com.yunke.helper.ui.tiktok.adapter.TiktokMaterialLabelMyChannelProvider$convert$2 v0_10 = ((android.widget.TextView) p6.getView(2131365207));
        com.yunke.repository.db.table.TokerTiktokLabelModel v2_2 = p7.b();
        if (v2_2 != null) {
            v1_0 = v2_2.getName();
        }
        v0_10.setText(v1_0);
        android.widget.EditText v7_1 = p7.b();
        if ((v7_1 == null) || (v7_1.isSort() != 1)) {
            v3 = 0;
        }
        v0_10.setSelected(v3);
        android.widget.EditText v7_4 = ((android.widget.EditText) p6.getView(2131362946));
        v7_4.setPadding(0, 0, 0, 0);
        v7_4.setOnFocusChangeListener(new com.yunke.helper.ui.tiktok.adapter.c(v7_4));
        v7_4.addTextChangedListener(new com.yunke.helper.ui.tiktok.adapter.TiktokMaterialLabelMyChannelProvider$convert$2(p6, this, v7_4));
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.c(p1, ((com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 3;
    }

    public int getLayoutId()
    {
        return 2131559731;
    }
}
