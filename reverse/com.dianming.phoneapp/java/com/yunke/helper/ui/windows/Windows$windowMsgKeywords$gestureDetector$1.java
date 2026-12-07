package com.yunke.helper.ui.windows;
public final class Windows$windowMsgKeywords$gestureDetector$1 extends android.view.GestureDetector$SimpleOnGestureListener {

    Windows$windowMsgKeywords$gestureDetector$1()
    {
        return;
    }

    public boolean onDown(android.view.MotionEvent p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "e");
        return 1;
    }

    public boolean onFling(android.view.MotionEvent p2, android.view.MotionEvent p3, float p4, float p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "e1");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "e2");
        int v2_7 = (p2.getRawY() - p3.getRawY());
        com.yunke.util.LogUtils v3_2 = com.yunke.util.LogUtils.a;
        float v4_2 = new StringBuilder();
        v4_2.append("---distanceY--");
        v4_2.append(v2_7);
        v4_2.append("--velocityY--");
        v4_2.append(p5);
        v4_2.append("----threshold--");
        v4_2.append(80);
        v3_2.c(v4_2.toString());
        if (v2_7 <= ((float) 80)) {
            return 0;
        } else {
            v3_2.c("检测到向上滑动，关闭悬浮窗");
            com.hjq.window.n.m("msg_keyword");
            return 1;
        }
    }
}
