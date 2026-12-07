package com.yunke.aioutbound.dialog;
public final class WorkerAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemWorkerModelBinding a;

    public WorkerAdapter$ViewHolder(com.yunke.aioutbound.databinding.ItemWorkerModelBinding p1)
    {
        p1.getClass();
        super(p1);
        super.a = p1;
        return;
    }

    public final void bindData(Object p4, int p5)
    {
        ((com.yunke.module_api.bean.WorkModelBean) p4).getClass();
        String v5_0 = ((com.yunke.module_api.bean.WorkModelBean) p4).getName();
        if (v5_0 == null) {
            v5_0 = ((com.yunke.module_api.bean.WorkModelBean) p4).getCode();
            if (v5_0 == null) {
                v5_0 = "";
            }
        } else {
            if (v5_0.length() <= 0) {
                v5_0 = 0;
            }
            if (v5_0 == null) {
            }
        }
        int v0_2;
        android.widget.ImageView v3_1 = this.a;
        v3_1.tvName.setText(v5_0);
        int v1 = 8;
        if (!((com.yunke.module_api.bean.WorkModelBean) p4).isSelect()) {
            v0_2 = 8;
        } else {
            v0_2 = 0;
        }
        v3_1.rbSelect.setVisibility(v0_2);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.module_api.bean.WorkModelBean) p4).getCode(), com.yunke.module_api.bean.WorkModelEnum.LOCAL.getCode())) {
            v1 = 0;
        }
        v3_1.ivIcon.setVisibility(v1);
        return;
    }
}
