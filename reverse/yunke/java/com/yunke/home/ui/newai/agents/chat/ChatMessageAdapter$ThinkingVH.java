package com.yunke.home.ui.newai.agents.chat;
public final class ChatMessageAdapter$ThinkingVH extends androidx.recyclerview.widget.RecyclerView$ViewHolder {
    public final com.yunke.home.databinding.ItemChatThinkingBinding a;
    public final java.util.List b;

    public ChatMessageAdapter$ThinkingVH(com.yunke.home.databinding.ItemChatThinkingBinding p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "binding");
        super(p9.getRoot());
        super.a = p9;
        java.util.Iterator v9_2 = kotlin.collections.o.m(new android.view.View[] {p9.dot1, p9.dot2, p9.dot3}));
        java.util.ArrayList v0_2 = new java.util.ArrayList(kotlin.collections.p.t(v9_2, 10));
        java.util.Iterator v9_3 = v9_2.iterator();
        int v1_2 = 0;
        while (v9_3.hasNext()) {
            android.animation.ObjectAnimator v2_1 = v9_3.next();
            int v3 = (v1_2 + 1);
            if (v1_2 < 0) {
                kotlin.collections.o.s();
            }
            long v4_1 = new float[3];
            v4_1 = {1050253722, 1065353216, 1050253722};
            android.animation.ObjectAnimator v2_3 = android.animation.ObjectAnimator.ofFloat(((android.view.View) v2_1), "alpha", v4_1);
            v2_3.setDuration(600);
            v2_3.setStartDelay((((long) v1_2) * 200));
            v2_3.setRepeatCount(-1);
            v0_2.add(v2_3);
            v1_2 = v3;
        }
        super.b = v0_2;
        return;
    }

    public final com.yunke.home.databinding.ItemChatThinkingBinding a()
    {
        return this.a;
    }

    public final void b()
    {
        java.util.Iterator v1_2 = this.b.iterator();
        while (v1_2.hasNext()) {
            ((android.animation.ObjectAnimator) v1_2.next()).start();
        }
        return;
    }

    public final void c()
    {
        java.util.Iterator v1_2 = this.b.iterator();
        while (v1_2.hasNext()) {
            ((android.animation.ObjectAnimator) v1_2.next()).cancel();
        }
        return;
    }
}
