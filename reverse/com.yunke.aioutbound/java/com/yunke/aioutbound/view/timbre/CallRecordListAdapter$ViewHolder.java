package com.yunke.aioutbound.view.timbre;
public final class CallRecordListAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemCallRecordListBinding b;

    public CallRecordListAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemCallRecordListBinding p2)
    {
        p2.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        return;
    }

    public final void bindData(Object p8, int p9)
    {
        int v1_3;
        ((com.yunke.module_api.bean.CallRecord) p8).getClass();
        int v9_0 = this.b;
        v9_0.tvName.setText(tm2.L(((com.yunke.module_api.bean.CallRecord) p8).getCallNumber()));
        android.widget.ImageView v0_0 = v9_0.tvTime;
        int v1_0 = ((com.yunke.module_api.bean.CallRecord) p8).getCreatedTime();
        if ((v1_0 != 0) && (v1_0.length() != 0)) {
            int v1_2 = com.yunke.lib_common.util.DateUtil.INSTANCE;
            Long v3_0 = ((com.yunke.module_api.bean.CallRecord) p8).getCreatedTime();
            if (v3_0 == null) {
                v3_0 = "";
            }
            String[] v4_2 = new String[0];
            v1_3 = v1_2.timeStampToDate(Long.valueOf(v1_2.dateToTimeStamp(v3_0, new String[] {0}))), v4_2);
        } else {
            v1_3 = "--";
        }
        v0_0.setText(v1_3);
        v9_0.tvCallSeconds.setText(com.yunke.lib_common.util.DateUtil.INSTANCE.timeToString((((long) ((com.yunke.module_api.bean.CallRecord) p8).getCallSeconds()) * 1000)));
        int v8_2 = ((com.yunke.module_api.bean.CallRecord) p8).getIncomingCall();
        android.widget.ImageView v0_3 = v9_0.ivCallType;
        if (v8_2 == 0) {
            v0_3.setVisibility(0);
            v9_0.ivCallType.setImageResource(ep3.ic_item_call_out);
            return;
        } else {
            if (v8_2 == 1) {
                v0_3.setVisibility(0);
                v9_0.ivCallType.setImageResource(ep3.ic_item_call_in);
                return;
            } else {
                v0_3.setVisibility(4);
                v9_0.tvName.setTextColor(fn0.a(this.a.getContext(), com.yunke.lib_common.R$color.color_FF3042));
                return;
            }
        }
    }
}
