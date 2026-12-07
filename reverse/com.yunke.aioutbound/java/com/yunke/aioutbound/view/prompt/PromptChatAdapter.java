package com.yunke.aioutbound.view.prompt;
public final class PromptChatAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public int a;
    public int b;
    public int c;

    public PromptChatAdapter()
    {
        this.a = -1;
        this.b = -1;
        this.c = -1;
        return;
    }

    public final int getItemViewType(int p1)
    {
        int v0_2 = ((jf0) this.getItem(p1));
        if (v0_2 == 0) {
            return 2;
        } else {
            return v0_2.b;
        }
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p7, int p8)
    {
        p7.getClass();
        com.yunke.aioutbound.view.prompt.PromptChatAdapter$ViewHolder v6_3 = p7.getContext();
        android.widget.FrameLayout v7_2 = new android.widget.FrameLayout(v6_3);
        v7_2.setLayoutParams(new android.view.ViewGroup$LayoutParams(-1, -2));
        android.widget.TextView v0_1 = new android.widget.TextView(v6_3);
        v0_1.setPadding(28, 18, 28, 18);
        v0_1.setTextSize(1097859072);
        if (p8 == null) {
            v0_1.setBackgroundResource(co3.bg_bubble_user);
            v0_1.setTextColor(-14540254);
            com.yunke.aioutbound.view.prompt.PromptChatAdapter$SimpleViewBinding v8_4 = new android.widget.FrameLayout$LayoutParams(-2, -2);
            v8_4.gravity = 8388611;
            v8_4.setMargins(16, 12, 64, 12);
            v0_1.setLayoutParams(v8_4);
        } else {
            if (p8 == 1) {
                v0_1.setBackgroundResource(co3.bg_bubble_ai);
                v0_1.setTextColor(-1);
                com.yunke.aioutbound.view.prompt.PromptChatAdapter$SimpleViewBinding v8_7 = new android.widget.FrameLayout$LayoutParams(-2, -2);
                v8_7.gravity = 8388613;
                v8_7.setMargins(64, 12, 16, 12);
                v0_1.setLayoutParams(v8_7);
            } else {
                v0_1.setBackgroundResource(co3.bg_bubble_system);
                v0_1.setTextColor(-11184811);
                com.yunke.aioutbound.view.prompt.PromptChatAdapter$ViewHolder v6_6 = new android.widget.FrameLayout$LayoutParams;
                v6_6(-2, -2);
                v6_6.gravity = 1;
                v6_6.setMargins(16, 10, 16, 10);
                v0_1.setLayoutParams(v6_6);
                v0_1.setTextSize(1094713344);
            }
        }
        v7_2.addView(v0_1);
        com.yunke.aioutbound.view.prompt.PromptChatAdapter$ViewHolder v6_8 = new com.yunke.aioutbound.view.prompt.PromptChatAdapter$ViewHolder;
        v6_8(new com.yunke.aioutbound.view.prompt.PromptChatAdapter$SimpleViewBinding(v7_2, v0_1));
        return v6_8;
    }
}
