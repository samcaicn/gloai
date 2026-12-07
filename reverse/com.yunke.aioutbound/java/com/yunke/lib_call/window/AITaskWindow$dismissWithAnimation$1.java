package com.yunke.lib_call.window;
public final class AITaskWindow$dismissWithAnimation$1 implements com.yunke.lib_common.animation.AnimationUtil$AnimationListener {
    final synthetic kotlin.jvm.functions.Function0 $after;
    final synthetic com.yunke.lib_call.window.AITaskWindow this$0;

    public AITaskWindow$dismissWithAnimation$1(com.yunke.lib_call.window.AITaskWindow p1, kotlin.jvm.functions.Function0 p2)
    {
        this.this$0 = p1;
        this.$after = p2;
        return;
    }

    public void onAnimationEnd(android.view.animation.Animation p3)
    {
        com.yunke.lib_call.window.AITaskWindow.access$setAnimatingOut$p(this.this$0, 0);
        androidx.constraintlayout.widget.ConstraintLayout v3_10 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.this$0.getMViewBinding());
        if (v3_10 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v3_11 = v3_10.contentLayout;
            if (v3_11 != null) {
                v3_11.clearAnimation();
                v3_11.setVisibility(4);
            }
        }
        this.$after.invoke();
        if (this.this$0.isShowing()) {
            androidx.constraintlayout.widget.ConstraintLayout v3_6 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.this$0.getMViewBinding());
            if (v3_6 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v3_7 = v3_6.rootView;
                if (v3_7 != null) {
                    v3_7.setBackgroundColor(0);
                }
            }
            this.this$0.dismiss();
        }
        return;
    }
}
