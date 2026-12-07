package com.yunke.home.ui.newai.model;
public final class NewAiModelListAdapter extends com.chad.library.adapter4.BaseQuickAdapter {
    private String selectedId;

    public NewAiModelListAdapter()
    {
        this(0, 1, 0);
        return;
    }

    public NewAiModelListAdapter(String p3)
    {
        super(0, 1, 0);
        super.selectedId = p3;
        return;
    }

    public synthetic NewAiModelListAdapter(String p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    private final String truncateString(String p2)
    {
        if ((p2 != null) && (!android.text.TextUtils.isEmpty(p2))) {
            if (p2.length() > 24) {
                String v1_0 = p2.substring(0, 22);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "substring(...)");
                StringBuilder v2_3 = new StringBuilder();
                v2_3.append(v1_0);
                v2_3.append("...");
                return v2_3.toString();
            } else {
                return p2;
            }
        } else {
            return "";
        }
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2, Object p3)
    {
        this.onBindViewHolder(((com.yunke.home.ui.newai.model.NewAiModelListAdapter$VH) p1), p2, ((com.yunke.home.model.response.Model) p3));
        return;
    }

    public void onBindViewHolder(com.yunke.home.ui.newai.model.NewAiModelListAdapter$VH p3, int p4, com.yunke.home.model.response.Model p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "holder");
        if (p5 != null) {
            p3.getBinding().tvWxyy.setText(p5.getModel_name());
            p3.getBinding().tvContent.setText(this.truncateString(p5.getType()));
            p3.getBinding().checkboxWxyy.setChecked(kotlin.jvm.internal.Intrinsics.areEqual(p5.getId(), this.selectedId));
            if (android.text.TextUtils.isEmpty(p5.getLogo())) {
                com.bumptech.glide.Glide.with(this.getContext()).load("").into(p3.getBinding().ivWxyy);
                return;
            } else {
                com.bumptech.glide.Glide.with(this.getContext()).load(p5.getLogo()).into(p3.getBinding().ivWxyy);
                return;
            }
        } else {
            return;
        }
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        return this.onCreateViewHolder(p1, p2, p3);
    }

    public com.yunke.home.ui.newai.model.NewAiModelListAdapter$VH onCreateViewHolder(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        com.yunke.home.ui.newai.model.NewAiModelListAdapter$VH v0_2 = new com.yunke.home.ui.newai.model.NewAiModelListAdapter$VH;
        v0_2(p2, 0, 2, 0);
        return v0_2;
    }

    public final void setSelectedId(String p1)
    {
        this.selectedId = p1;
        this.notifyDataSetChanged();
        return;
    }
}
