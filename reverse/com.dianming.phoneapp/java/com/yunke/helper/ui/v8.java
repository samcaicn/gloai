package com.yunke.helper.ui;
public final synthetic class v8 implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic com.yunke.helper.ui.WindowAutoLikeCommentsSetting b;
    public final synthetic kotlin.jvm.internal.Ref$ObjectRef c;

    public synthetic v8(int p1, com.yunke.helper.ui.WindowAutoLikeCommentsSetting p2, kotlin.jvm.internal.Ref$ObjectRef p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.WindowAutoLikeCommentsSetting.a(this.a, this.b, this.c);
        return;
    }
}
