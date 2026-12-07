package com.yunke.home.ui.newai.agents.chat;
public final class ChatMessageAdapter extends androidx.recyclerview.widget.ListAdapter {
    public static final com.yunke.home.ui.newai.agents.chat.ChatMessageAdapter$Companion Companion;
    public static final com.yunke.home.ui.newai.agents.chat.ChatMessageAdapter$Companion$DIFF$1 b;
    public String a;

    static ChatMessageAdapter()
    {
        com.yunke.home.ui.newai.agents.chat.ChatMessageAdapter.Companion = new com.yunke.home.ui.newai.agents.chat.ChatMessageAdapter$Companion(0);
        com.yunke.home.ui.newai.agents.chat.ChatMessageAdapter.b = new com.yunke.home.ui.newai.agents.chat.ChatMessageAdapter$Companion$DIFF$1();
        return;
    }

    public ChatMessageAdapter()
    {
        super(com.yunke.home.ui.newai.agents.chat.ChatMessageAdapter.b);
        return;
    }

    public final void e(android.widget.ImageView p2)
    {
        com.bumptech.glide.RequestBuilder v1_2;
        com.bumptech.glide.RequestManager v0_0 = this.a;
        if ((v0_0 != null) && (v0_0.length() != 0)) {
            v1_2 = com.bumptech.glide.Glide.with(p2).load(this.a);
        } else {
            v1_2 = com.bumptech.glide.Glide.with(p2).load(Integer.valueOf(com.yunke.home.R$drawable.icon_szyg_ai_tx));
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
        ((com.bumptech.glide.RequestBuilder) v1_2.circleCrop()).into(p2);
        return;
    }

    public final void f(String p1)
    {
        this.a = p1;
        return;
    }

    public int getItemViewType(int p1)
    {
        kotlin.NoWhenBranchMatchedException v0_5 = ((com.yunke.home.ui.newai.agents.chat.a) this.getItem(p1));
        if (!(v0_5 instanceof com.yunke.home.ui.newai.agents.chat.a$c)) {
            if (!(v0_5 instanceof com.yunke.home.ui.newai.agents.chat.a$a)) {
                if (!(v0_5 instanceof com.yunke.home.ui.newai.agents.chat.a$b)) {
                    kotlin.NoWhenBranchMatchedException v0_7 = new kotlin.NoWhenBranchMatchedException;
                    v0_7();
                    throw v0_7;
                } else {
                    return 3;
                }
            } else {
                return 2;
            }
        } else {
            return 1;
        }
    }

    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "holder");
        android.widget.ImageView v4_7 = ((com.yunke.home.ui.newai.agents.chat.a) this.getItem(p4));
        if (!(v4_7 instanceof com.yunke.home.ui.newai.agents.chat.a$c)) {
            if (!(v4_7 instanceof com.yunke.home.ui.newai.agents.chat.a$a)) {
                if ((v4_7 instanceof com.yunke.home.ui.newai.agents.chat.a$b)) {
                    android.widget.ImageView v4_3 = ((com.yunke.home.ui.newai.agents.chat.ChatMessageAdapter$ThinkingVH) p3).a().ivAvatar;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "ivAvatar");
                    this.e(v4_3);
                    ((com.yunke.home.ui.newai.agents.chat.ChatMessageAdapter$ThinkingVH) p3).b();
                }
                return;
            } else {
                android.widget.ImageView v0_2 = ((com.yunke.home.ui.newai.agents.chat.ChatMessageAdapter$AssistantVH) p3).a().ivAvatar;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "ivAvatar");
                this.e(v0_2);
                ((com.yunke.home.ui.newai.agents.chat.ChatMessageAdapter$AssistantVH) p3).a().tvContent.setText(((com.yunke.home.ui.newai.agents.chat.a$a) v4_7).b());
                return;
            }
        } else {
            ((com.yunke.home.ui.newai.agents.chat.ChatMessageAdapter$UserVH) p3).a().tvContent.setText(((com.yunke.home.ui.newai.agents.chat.a$c) v4_7).b());
            return;
        }
    }

    public androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "parent");
        IllegalArgumentException v3_6 = android.view.LayoutInflater.from(p4.getContext());
        if (p5 == 1) {
            IllegalArgumentException v3_1 = com.yunke.home.databinding.ItemChatUserBinding.inflate(v3_6, p4, 0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "inflate(...)");
            return new com.yunke.home.ui.newai.agents.chat.ChatMessageAdapter$UserVH(v3_1);
        } else {
            if (p5 == 2) {
                IllegalArgumentException v3_2 = com.yunke.home.databinding.ItemChatAssistantBinding.inflate(v3_6, p4, 0);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "inflate(...)");
                return new com.yunke.home.ui.newai.agents.chat.ChatMessageAdapter$AssistantVH(v3_2);
            } else {
                if (p5 != 3) {
                    IllegalArgumentException v3_3 = new IllegalArgumentException;
                    String v4_2 = new StringBuilder();
                    v4_2.append("unknown viewType ");
                    v4_2.append(p5);
                    v3_3(v4_2.toString());
                    throw v3_3;
                } else {
                    IllegalArgumentException v3_5 = com.yunke.home.databinding.ItemChatThinkingBinding.inflate(v3_6, p4, 0);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "inflate(...)");
                    return new com.yunke.home.ui.newai.agents.chat.ChatMessageAdapter$ThinkingVH(v3_5);
                }
            }
        }
    }

    public void onViewRecycled(androidx.recyclerview.widget.RecyclerView$ViewHolder p2)
    {
        int v0_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "holder");
        if (!(p2 instanceof com.yunke.home.ui.newai.agents.chat.ChatMessageAdapter$ThinkingVH)) {
            v0_2 = 0;
        } else {
            v0_2 = ((com.yunke.home.ui.newai.agents.chat.ChatMessageAdapter$ThinkingVH) p2);
        }
        if (v0_2 != 0) {
            v0_2.c();
        }
        super.onViewRecycled(p2);
        return;
    }
}
