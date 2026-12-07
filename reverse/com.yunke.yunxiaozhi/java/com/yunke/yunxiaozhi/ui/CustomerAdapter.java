package com.yunke.yunxiaozhi.ui;
public class CustomerAdapter extends androidx.recyclerview.widget.RecyclerView$Adapter {
    private final com.yunke.yunxiaozhi.ui.CustomerAdapter$OnItemClick click;
    private final java.util.List data;

    public CustomerAdapter(java.util.List p1, com.yunke.yunxiaozhi.ui.CustomerAdapter$OnItemClick p2)
    {
        this.data = p1;
        this.click = p2;
        return;
    }

    private String buildContent(com.yunke.yunxiaozhi.model.Customer p4)
    {
        StringBuilder v0_1 = new StringBuilder();
        if ((com.yunke.yunxiaozhi.ui.CustomerAdapter.isEmpty(p4.company)) || (com.yunke.yunxiaozhi.ui.CustomerAdapter.isEmpty(p4.position))) {
            if (com.yunke.yunxiaozhi.ui.CustomerAdapter.isEmpty(p4.company)) {
                if (!com.yunke.yunxiaozhi.ui.CustomerAdapter.isEmpty(p4.position)) {
                    v0_1.append(p4.position);
                }
            } else {
                v0_1.append(p4.company);
            }
        } else {
            v0_1.append(p4.company).append(47).append(p4.position);
        }
        if (!com.yunke.yunxiaozhi.ui.CustomerAdapter.isEmpty(p4.lastConnectTime)) {
            if (v0_1.length() > 0) {
                v0_1.append(10);
            }
            v0_1.append("最近联系时间 ").append(p4.lastConnectTime);
        }
        return v0_1.toString();
    }

    private String displayName(com.yunke.yunxiaozhi.model.Customer p3)
    {
        String v0_0 = p3.customerName;
        if (!com.yunke.yunxiaozhi.ui.CustomerAdapter.isEmpty(v0_0)) {
            if ((!com.yunke.yunxiaozhi.ui.CustomerAdapter.isPhoneLike(v0_0)) && ((!com.yunke.yunxiaozhi.ui.CustomerAdapter.isPhoneLike(p3.cellPhone)) || (!v0_0.equals(p3.cellPhone)))) {
                if (v0_0.length() < 2) {
                    return v0_0;
                } else {
                    return new StringBuilder().append(v0_0.charAt(0)).append("**").toString();
                }
            } else {
                return com.yunke.yunxiaozhi.ui.CustomerAdapter.maskPhone(v0_0);
            }
        } else {
            return "";
        }
    }

    private static boolean isEmpty(String p0)
    {
        if ((p0 != 0) && (!p0.trim().isEmpty())) {
            int v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        return v0_3;
    }

    private static boolean isPhoneLike(String p1)
    {
        if ((p1 == 0) || (!p1.matches("1\\d{10}"))) {
            int v1_2 = 0;
        } else {
            v1_2 = 1;
        }
        return v1_2;
    }

    private static String maskPhone(String p3)
    {
        if ((p3 != null) && (p3.length() >= 7)) {
            p3 = new StringBuilder().append(p3.substring(0, 3)).append("****").append(p3.substring((p3.length() - 4))).toString();
        }
        return p3;
    }

    public int getItemCount()
    {
        int v0_1;
        int v0_0 = this.data;
        if (v0_0 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.size();
        }
        return v0_1;
    }

    synthetic void lambda$onBindViewHolder$0$com-yunke-yunxiaozhi-ui-CustomerAdapter(com.yunke.yunxiaozhi.ui.CustomerAdapter$Holder p1, android.view.View p2)
    {
        p2 = this.click;
        if (p2 != null) {
            p2.onClick(p1.getAdapterPosition());
        }
        return;
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        this.onBindViewHolder(((com.yunke.yunxiaozhi.ui.CustomerAdapter$Holder) p1), p2);
        return;
    }

    public void onBindViewHolder(com.yunke.yunxiaozhi.ui.CustomerAdapter$Holder p3, int p4)
    {
        com.yunke.yunxiaozhi.ui.CustomerAdapter$$ExternalSyntheticLambda0 v0_4;
        android.view.View v4_6 = ((com.yunke.yunxiaozhi.model.Customer) this.data.get(p4));
        p3.tvName.setText(this.displayName(v4_6));
        p3.tvContent.setText(this.buildContent(v4_6));
        if (p3.tvContent.getText().length() <= 0) {
            v0_4 = 8;
        } else {
            v0_4 = 0;
        }
        p3.tvContent.setVisibility(v0_4);
        p3.tvProgress.setVisibility(8);
        p3.itemView.setOnClickListener(new com.yunke.yunxiaozhi.ui.CustomerAdapter$$ExternalSyntheticLambda0(this, p3));
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p1, int p2)
    {
        return this.onCreateViewHolder(p1, p2);
    }

    public com.yunke.yunxiaozhi.ui.CustomerAdapter$Holder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        return new com.yunke.yunxiaozhi.ui.CustomerAdapter$Holder(android.view.LayoutInflater.from(p3.getContext()).inflate(com.yunke.yunxiaozhi.R$layout.item_customer, p3, 0));
    }
}
