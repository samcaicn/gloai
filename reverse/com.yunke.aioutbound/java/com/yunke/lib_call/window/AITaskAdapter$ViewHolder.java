package com.yunke.lib_call.window;
public final class AITaskAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    private final android.view.ViewGroup parent;
    private final com.yunke.module_call.databinding.ItemWindowAiTaskBinding viewBinding;

    public AITaskAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.module_call.databinding.ItemWindowAiTaskBinding p2)
    {
        p1.getClass();
        p2.getClass();
        super(p2);
        super.parent = p1;
        super.viewBinding = p2;
        return;
    }

    public void bindData(com.yunke.module_api.bean.StatisticsDataBean p2, int p3)
    {
        p2.getClass();
        this.viewBinding.tvTitle.setText(p2.getTitle());
        this.viewBinding.tvCount.setText(p2.getNumber());
        int v3_5 = this.viewBinding;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p2.getTitle(), this.parent.getContext().getString(com.yunke.lib_common.R$string.task_stat_connection_rate))) {
            v3_5.tvCount.setTextColor(fn0.a(this.parent.getContext(), com.yunke.lib_common.R$color.app_text_color));
            return;
        } else {
            v3_5.tvCount.setTextColor(fn0.a(this.parent.getContext(), com.yunke.lib_common.R$color.color_20CC63));
            return;
        }
    }

    public bridge synthetic void bindData(Object p1, int p2)
    {
        this.bindData(((com.yunke.module_api.bean.StatisticsDataBean) p1), p2);
        return;
    }
}
