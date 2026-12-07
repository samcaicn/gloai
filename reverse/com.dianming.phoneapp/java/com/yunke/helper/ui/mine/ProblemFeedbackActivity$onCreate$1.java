package com.yunke.helper.ui.mine;
public final class ProblemFeedbackActivity$onCreate$1 implements com.hjq.bar.b {
    final synthetic com.yunke.helper.ui.mine.ProblemFeedbackActivity a;

    ProblemFeedbackActivity$onCreate$1(com.yunke.helper.ui.mine.ProblemFeedbackActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onLeftClick(com.hjq.bar.TitleBar p2)
    {
        if (!com.yunke.helper.ui.mine.ProblemFeedbackActivity.M(this.a)) {
            System.exit(0);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        } else {
            this.a.finish();
            return;
        }
    }
}
