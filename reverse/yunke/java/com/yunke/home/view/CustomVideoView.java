package com.yunke.home.view;
public final class CustomVideoView extends android.widget.VideoView {

    public CustomVideoView(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, 0, 0, 6, 0);
        return;
    }

    public CustomVideoView(android.content.Context p8, android.util.AttributeSet p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, p9, 0, 4, 0);
        return;
    }

    public CustomVideoView(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3, p4);
        return;
    }

    public synthetic CustomVideoView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic void a(boolean p0, android.media.MediaPlayer p1)
    {
        com.yunke.home.view.CustomVideoView.b(p0, p1);
        return;
    }

    public static final void b(boolean p2, android.media.MediaPlayer p3)
    {
        p3.setLooping(p2);
        Object[] v0_2 = p3.getVideoWidth();
        String v3_2 = p3.getVideoHeight();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(v0_2);
        v1_1.append(", ");
        v1_1.append(v3_2);
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.a(v1_1.toString(), v0_1);
        return;
    }

    public boolean onTouchEvent(android.view.MotionEvent p1)
    {
        return 0;
    }

    public final void setLooping(boolean p2)
    {
        this.setOnPreparedListener(new com.yunke.home.view.f(p2));
        return;
    }

    public final void setVideoFromRaw(int p4)
    {
        String v0_1 = this.getContext().getPackageName();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("android.resource://");
        v1_1.append(v0_1);
        v1_1.append("/");
        v1_1.append(p4);
        this.setVideoURI(android.net.Uri.parse(v1_1.toString()));
        return;
    }
}
