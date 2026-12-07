package com.yunke.helper.compose.components;
final class FunctionSmallEditKt$FunctionSmallEdit$1$1$1$a implements android.view.View$OnTouchListener {
    public static final com.yunke.helper.compose.components.FunctionSmallEditKt$FunctionSmallEdit$1$1$1$a a;

    static FunctionSmallEditKt$FunctionSmallEdit$1$1$1$a()
    {
        com.yunke.helper.compose.components.FunctionSmallEditKt$FunctionSmallEdit$1$1$1$a.a = new com.yunke.helper.compose.components.FunctionSmallEditKt$FunctionSmallEdit$1$1$1$a();
        return;
    }

    FunctionSmallEditKt$FunctionSmallEdit$1$1$1$a()
    {
        return;
    }

    public final boolean onTouch(android.view.View p1, android.view.MotionEvent p2)
    {
        int v1_1 = p1.getParent();
        if (v1_1 != 0) {
            v1_1.requestDisallowInterceptTouchEvent(1);
        }
        return 0;
    }
}
