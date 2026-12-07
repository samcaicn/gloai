package com.yunke.lib_call.window;
public final class CallingWindow$showWarningView$1 implements com.yunke.lib_common.animation.AnimationUtil$AnimationListener {
    final synthetic boolean $autoSwitch;
    final synthetic com.yunke.lib_call.window.CallingWindow this$0;

    public CallingWindow$showWarningView$1(com.yunke.lib_call.window.CallingWindow p1, boolean p2)
    {
        this.this$0 = p1;
        this.$autoSwitch = p2;
        return;
    }

    public void onAnimationEnd(android.view.animation.Animation p10)
    {
        int v10_5 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.this$0.getMViewBinding());
        if (v10_5 != 0) {
            int v10_6 = v10_5.warningView;
            if (v10_6 != 0) {
                v10_6.setVisibility(0);
            }
        }
        com.yunke.lib_call.window.CallingWindow v1 = this.this$0;
        if (!this.$autoSwitch) {
            com.yunke.lib_call.window.CallingWindow.access$setCancel$p(v1, 1);
            kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.GlobalScope.INSTANCE, kotlinx.coroutines.Dispatchers.getMain(), 0, new com.yunke.lib_call.window.CallingWindow$showWarningView$1$onAnimationEnd$2(this.this$0, 0), 2, 0);
            return;
        } else {
            com.yunke.lib_call.window.CallingWindow.access$setCountDown$p(v1, com.yunke.lib_call.window.CallingWindow.access$getCOUNT_DOWN_TIME$p(v1));
            com.yunke.lib_call.window.CallingWindow.access$setCancel$p(this.this$0, 0);
            kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.GlobalScope.INSTANCE, kotlinx.coroutines.Dispatchers.getIO(), 0, new com.yunke.lib_call.window.CallingWindow$showWarningView$1$onAnimationEnd$1(this.this$0, 0), 2, 0);
            return;
        }
    }
}
