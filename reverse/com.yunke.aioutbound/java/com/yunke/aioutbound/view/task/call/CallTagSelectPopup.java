package com.yunke.aioutbound.view.task.call;
public final class CallTagSelectPopup extends com.lxj.xpopup.core.BottomPopupView {
    public final java.util.List s;
    public final String t;
    public final int u;
    public final a50 v;
    public int w;

    public CallTagSelectPopup(com.yunke.aioutbound.view.task.call.CallRecordActivity p1, java.util.List p2, String p3, int p4, a50 p5)
    {
        p1.getClass();
        p2.getClass();
        super(p1);
        super.s = p2;
        super.t = p3;
        super.u = p4;
        super.v = p5;
        super.w = -1;
        return;
    }

    public int getImplLayoutId()
    {
        return ap3.dialog_call_tag_select;
    }

    public int getMaxHeight()
    {
        return ((int) (((double) this.getContext().getResources().getDisplayMetrics().heightPixels) * 4602678819172646912));
    }

    public final void k()
    {
        t60 v0_3 = ((android.widget.TextView) this.findViewById(jo3.tvTitle));
        if (v0_3 != null) {
            v0_3.setText(this.getContext().getString(com.yunke.lib_common.R$string.modify_intention_tag));
        }
        t60 v0_1 = -1;
        int v1_0 = 0;
        java.util.Iterator v2_0 = this.s;
        int v3_0 = this.t;
        if ((v3_0 != 0) && (v3_0.length() != 0)) {
            int v4_1 = v2_0.iterator();
            int v5 = 0;
            while (v4_1.hasNext()) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.module_api.bean.SystemTagBean) v4_1.next()).getTagName(), v3_0)) {
                    v5++;
                }
                this.w = v5;
            }
            v5 = -1;
        }
        if (this.w < 0) {
            int v3_2 = this.u;
            if (v3_2 != 0) {
                java.util.Iterator v2_1 = v2_0.iterator();
                while (v2_1.hasNext()) {
                    if (((com.yunke.module_api.bean.SystemTagBean) v2_1.next()).getTagCode() != v3_2) {
                        v1_0++;
                    } else {
                        v0_1 = v1_0;
                        break;
                    }
                }
                this.w = v0_1;
            }
        }
        t60 v0_6 = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(jo3.rvTags));
        v0_6.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
        v0_6.setAdapter(new t60(this));
        return;
    }
}
