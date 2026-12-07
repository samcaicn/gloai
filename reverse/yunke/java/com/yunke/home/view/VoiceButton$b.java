package com.yunke.home.view;
public class VoiceButton$b extends android.os.Handler {
    public final synthetic com.yunke.home.view.VoiceButton a;

    public VoiceButton$b(com.yunke.home.view.VoiceButton p1, android.os.Looper p2)
    {
        this.a = p1;
        super(p2);
        return;
    }

    public void dispatchMessage(android.os.Message p10)
    {
        android.graphics.RectF v0_0 = p10.what;
        if (v0_0 == 1) {
            float v10_30 = this.a.c.iterator();
            while (v10_30.hasNext()) {
                int v8_0;
                android.graphics.RectF v0_21 = ((com.yunke.home.view.VoiceButton$a) v10_30.next());
                int v4_6 = (v0_21.f + (1098907648 / ((float) v0_21.g)));
                android.graphics.RectF v5_5 = com.yunke.home.view.VoiceButton.d(this.a).getInterpolation(v4_6);
                int v6_1 = v0_21.d;
                if (v6_1 == 0) {
                    v8_0 = v0_21.b;
                } else {
                    v5_5 = (1065353216 - v5_5);
                    v8_0 = v0_21.b;
                }
                android.graphics.RectF v5_7 = ((int) (v5_5 * ((float) v8_0)));
                if (v4_6 < 1065353216) {
                    v0_21.f = v4_6;
                } else {
                    v0_21.d = (v6_1 ^ 1);
                    v0_21.f = 0;
                }
                int v4_8 = Math.max(v5_7, 10);
                android.graphics.RectF v5_8 = v0_21.a;
                v5_8.top = ((((float) (- v4_8)) * 1065353216) / 1073741824);
                v5_8.bottom = ((((float) v4_8) * 1065353216) / 1073741824);
                v0_21.c = v4_8;
            }
            this.a.postInvalidate();
            this.removeMessages(1);
            this.sendEmptyMessageDelayed(1, 16);
            return;
        } else {
            if (v0_0 == 2) {
                if (com.yunke.home.view.VoiceButton.e(this.a) < 1061997773) {
                    float v10_28 = this.a;
                    com.yunke.home.view.VoiceButton.h(v10_28, (com.yunke.home.view.VoiceButton.e(v10_28) + 1000593162));
                    this.a.postInvalidate();
                    this.a.f.sendEmptyMessageDelayed(2, 500);
                }
            } else {
                int v6_0 = 0;
                if (v0_0 == 3) {
                    float v10_33 = ((Integer) p10.obj).intValue();
                    if (v10_33 >= 30) {
                        com.yunke.home.view.VoiceButton.g(this.a, 0);
                        this.removeMessages(4);
                        android.graphics.RectF v0_30 = this.a.c.iterator();
                        while (v0_30.hasNext()) {
                            com.yunke.home.view.VoiceButton$a v2_1 = ((com.yunke.home.view.VoiceButton$a) v0_30.next());
                            v2_1.f = 0;
                            v2_1.d = 0;
                            v2_1.b = ((int) (v2_1.e * ((float) v10_33)));
                        }
                        this.sendEmptyMessage(1);
                        return;
                    } else {
                        if (!com.yunke.home.view.VoiceButton.c(this.a)) {
                            com.yunke.home.view.VoiceButton.g(this.a, 1);
                            float v10_4 = this.a;
                            com.yunke.home.view.VoiceButton.f(v10_4, (v10_4.c.size() - 1));
                            this.sendEmptyMessage(4);
                            return;
                        }
                    }
                } else {
                    if ((v0_0 == 4) && (com.yunke.home.view.VoiceButton.c(this.a))) {
                        this.removeMessages(1);
                        while (v6_0 < this.a.c.size()) {
                            float v10_19 = ((com.yunke.home.view.VoiceButton$a) this.a.c.get(v6_0));
                            android.graphics.RectF v0_17 = (v6_0 - com.yunke.home.view.VoiceButton.b(this.a));
                            if ((v0_17 < null) || (v0_17 >= com.yunke.home.view.VoiceButton.i().length)) {
                                v10_19.c = 10;
                            } else {
                                v10_19.c = com.yunke.home.view.VoiceButton.i()[v0_17];
                            }
                            android.graphics.RectF v0_19 = v10_19.a;
                            float v10_20 = v10_19.c;
                            v0_19.top = ((float) ((- v10_20) / 2));
                            v0_19.bottom = ((float) (v10_20 / 2));
                            v6_0++;
                        }
                        float v10_11 = this.a;
                        com.yunke.home.view.VoiceButton.f(v10_11, (com.yunke.home.view.VoiceButton.b(v10_11) - 1));
                        if (com.yunke.home.view.VoiceButton.b(this.a) == (- com.yunke.home.view.VoiceButton.i().length)) {
                            float v10_14 = this.a;
                            com.yunke.home.view.VoiceButton.f(v10_14, (v10_14.c.size() - 1));
                        }
                        this.a.postInvalidate();
                        this.removeMessages(4);
                        this.sendEmptyMessageDelayed(4, 100);
                        return;
                    }
                }
            }
            return;
        }
    }
}
