package com.yunke.helper.ui.windows;
public final class Windows$windowsGptChattingResult$1$2$onWindowShow$1 extends android.os.CountDownTimer {
    final synthetic com.hjq.window.n a;

    Windows$windowsGptChattingResult$1$2$onWindowShow$1(com.hjq.window.n p5)
    {
        this.a = p5;
        super(3000, 1000);
        return;
    }

    public void onFinish()
    {
        com.hjq.window.n v0 = this.a;
        if (v0 != null) {
            v0.j();
        }
        return;
    }

    public void onTick(long p1)
    {
        return;
    }
}
