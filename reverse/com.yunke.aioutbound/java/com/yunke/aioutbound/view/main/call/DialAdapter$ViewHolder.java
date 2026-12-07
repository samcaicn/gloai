package com.yunke.aioutbound.view.main.call;
public final class DialAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public static final synthetic int d;
    public final com.yunke.aioutbound.databinding.ItemDialBinding a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;
    public final com.yunke.lib_common.listener.OnItemLongClickListener c;

    public DialAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemDialBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3, com.yunke.lib_common.listener.OnItemLongClickListener p4)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p2;
        super.b = p3;
        super.c = p4;
        return;
    }

    public final void bindData(Object p7, int p8)
    {
        String v4_13;
        ((com.yunke.aioutbound.bean.DialBean) p7).getClass();
        com.yunke.aioutbound.databinding.ItemDialBinding v0 = this.a;
        g41 v3_0 = 8;
        if (p8 != 0) {
            v4_13 = 8;
        } else {
            v4_13 = 0;
        }
        v0.ivLetter.setVisibility(v4_13);
        if (((com.yunke.aioutbound.bean.DialBean) p7).getNumber() == null) {
            String v4_2 = v0.tvNumber;
            if (((com.yunke.aioutbound.bean.DialBean) p7).getSymbol() == null) {
                v4_2.setVisibility(8);
                v0.tvLetter.setVisibility(8);
                v0.llSymbol.setVisibility(8);
            } else {
                String v4_6;
                v4_2.setVisibility(8);
                v0.tvLetter.setVisibility(8);
                v0.llSymbol.setVisibility(0);
                v0.tvSymbol.setText(((com.yunke.aioutbound.bean.DialBean) p7).getSymbol());
                android.widget.TextView v1_10 = v0.tvSymbol;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.aioutbound.bean.DialBean) p7).getSymbol(), "*")) {
                    v4_6 = 0;
                } else {
                    v4_6 = (v0.tvSymbol.getTextSize() * 1046562734);
                }
                v1_10.setTranslationY(v4_6);
                android.widget.TextView v1_11 = ((com.yunke.aioutbound.bean.DialBean) p7).getLetter();
                if ((v1_11 == null) || (v1_11.length() <= 0)) {
                    v0.tvSymbolLetter.setVisibility(8);
                } else {
                    v0.tvSymbolLetter.setText(((com.yunke.aioutbound.bean.DialBean) p7).getLetter());
                    v0.tvSymbolLetter.setVisibility(0);
                }
            }
        } else {
            String v4_16;
            v0.tvNumber.setText(String.valueOf(((com.yunke.aioutbound.bean.DialBean) p7).getNumber().intValue()));
            v0.tvNumber.setVisibility(0);
            v0.llSymbol.setVisibility(8);
            android.widget.TextView v1_19 = v0.tvLetter;
            String v4_14 = ((com.yunke.aioutbound.bean.DialBean) p7).getLetter();
            if ((v4_14 == null) || (v4_14.length() <= 0)) {
                v4_16 = 8;
            } else {
                v0.tvLetter.setText(((com.yunke.aioutbound.bean.DialBean) p7).getLetter());
                v4_16 = 0;
            }
            v1_19.setVisibility(v4_16);
        }
        if (p8 == 0) {
            v0.tvLetter.setVisibility(8);
        }
        android.widget.TextView v1_21 = v0.ibButton;
        if (((com.yunke.aioutbound.bean.DialBean) p7).getImage() != null) {
            v0.ibButton.setImageResource(((com.yunke.aioutbound.bean.DialBean) p7).getImage().intValue());
            v0.ibButton.setOnClickListener(new f41(this, p8, ((com.yunke.aioutbound.bean.DialBean) p7), 0));
            v3_0 = 0;
        }
        v1_21.setVisibility(v3_0);
        v0.getRoot().setOnClickListener(new f41(this, p8, ((com.yunke.aioutbound.bean.DialBean) p7), 1));
        v0.getRoot().setOnLongClickListener(new g41(((com.yunke.aioutbound.bean.DialBean) p7), this, p8));
        v0.getRoot().setOnTouchListener(new h41(0));
        return;
    }
}
