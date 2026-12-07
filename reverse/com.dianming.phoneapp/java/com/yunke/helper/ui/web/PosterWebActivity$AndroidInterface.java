package com.yunke.helper.ui.web;
public final class PosterWebActivity$AndroidInterface {
    public static final int b = 8;
    private final com.yunke.helper.ui.web.PosterWebActivity a;

    static PosterWebActivity$AndroidInterface()
    {
        return;
    }

    public PosterWebActivity$AndroidInterface(com.yunke.helper.ui.web.PosterWebActivity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "activity");
        this.a = p2;
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.web.PosterWebActivity$AndroidInterface p0, String p1)
    {
        com.yunke.helper.ui.web.PosterWebActivity$AndroidInterface.c(p0, p1);
        return;
    }

    private static final void c(com.yunke.helper.ui.web.PosterWebActivity$AndroidInterface p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$str");
        android.widget.Toast.makeText(p1.a, p2, 0).show();
        return;
    }

    public final com.yunke.helper.ui.web.PosterWebActivity b()
    {
        return this.a;
    }

    public final void finish()
    {
        this.a.finish();
        return;
    }

    public final void startPosterDetails(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "id");
        android.content.Intent v1_1 = new android.content.Intent();
        v1_1.setClass(this.a, com.yunke.helper.ui.poster.PosterDetailsActivity);
        v1_1.putExtra("id", p5);
        this.a.startActivity(v1_1);
        this.a.finish();
        return;
    }

    public final void toast(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "str");
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new com.yunke.helper.ui.web.a(this, p3));
        return;
    }
}
