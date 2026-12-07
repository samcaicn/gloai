package com.yunke.lib_call.window;
public final class CallingWindow$hideWarningView$1 implements com.yunke.lib_common.animation.AnimationUtil$AnimationListener {
    final synthetic com.yunke.lib_call.window.CallingWindow this$0;

    public CallingWindow$hideWarningView$1(com.yunke.lib_call.window.CallingWindow p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onAnimationEnd(android.view.animation.Animation p2)
    {
        android.view.View v2_2 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.this$0.getMViewBinding());
        if (v2_2 != null) {
            android.view.View v2_3 = v2_2.warningView;
            if (v2_3 != null) {
                v2_3.setVisibility(8);
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.this$0.getMViewBinding());
        if (v1_2 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v1_3 = v1_2.warningLayout;
            if (v1_3 != null) {
                v1_3.setVisibility(8);
            }
        }
        return;
    }
}
