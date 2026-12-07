package com.yunke.versioncontrol.activity;
 class QuestionFeedActivity$1 extends androidx.recyclerview.widget.a0 {
    final synthetic com.yunke.versioncontrol.activity.QuestionFeedActivity this$0;

    public QuestionFeedActivity$1(com.yunke.versioncontrol.activity.QuestionFeedActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public void getItemOffsets(android.graphics.Rect p3, android.view.View p4, androidx.recyclerview.widget.RecyclerView p5, androidx.recyclerview.widget.u0 p6)
    {
        int v4_1 = p5.getChildAdapterPosition(p4);
        int v5_1 = (v4_1 + 1);
        if ((v5_1 % 5) != 0) {
            if (((v5_1 % 2) != 0) || (((v4_1 + 2) % 5) != 0)) {
                p3.set(10, 10, 0, 0);
                return;
            } else {
                p3.set(10, 10, 0, 0);
                return;
            }
        } else {
            p3.set(10, 10, 10, 0);
            return;
        }
    }
}
