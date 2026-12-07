package com.yunke.capture;
 class e$a extends android.view.OrientationEventListener {
    final synthetic com.yunke.capture.e a;

    e$a(com.yunke.capture.e p1, android.content.Context p2)
    {
        this.a = p1;
        super(p2);
        return;
    }

    public void onOrientationChanged(int p2)
    {
        Exception v2_5 = com.yunke.capture.e.c(this.a).getResources().getConfiguration().orientation;
        if ((com.yunke.capture.e.e(this.a) == 0) && (com.yunke.capture.e.d(this.a) != v2_5)) {
            com.yunke.capture.e.f(this.a, v2_5);
            try {
                com.yunke.capture.e.h(this.a, v2_5);
                return;
            } catch (Exception v2_2) {
                com.yunke.capture.e.g(this.a, v2_2);
            }
        }
        return;
    }
}
