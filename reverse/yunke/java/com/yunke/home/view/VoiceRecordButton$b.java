package com.yunke.home.view;
public class VoiceRecordButton$b extends android.os.Handler {
    public final synthetic com.yunke.home.view.VoiceRecordButton a;

    public VoiceRecordButton$b(com.yunke.home.view.VoiceRecordButton p1, android.os.Looper p2)
    {
        this.a = p1;
        super(p2);
        return;
    }

    public void dispatchMessage(android.os.Message p10)
    {
        if (com.yunke.home.view.VoiceRecordButton.c(this.a)) {
            android.graphics.RectF v0_25 = p10.what;
            if (v0_25 == 1) {
                float v10_3 = this.a.c.iterator();
                while (v10_3.hasNext()) {
                    int v8_0;
                    android.graphics.RectF v0_24 = ((com.yunke.home.view.VoiceRecordButton$a) v10_3.next());
                    int v4_6 = (v0_24.f + (1098907648 / ((float) v0_24.g)));
                    android.graphics.RectF v5_5 = com.yunke.home.view.VoiceRecordButton.e(this.a).getInterpolation(v4_6);
                    int v6_1 = v0_24.d;
                    if (v6_1 == 0) {
                        v8_0 = v0_24.b;
                    } else {
                        v5_5 = (1065353216 - v5_5);
                        v8_0 = v0_24.b;
                    }
                    android.graphics.RectF v5_7 = ((int) (v5_5 * ((float) v8_0)));
                    if (v4_6 < 1065353216) {
                        v0_24.f = v4_6;
                    } else {
                        v0_24.d = (v6_1 ^ 1);
                        v0_24.f = 0;
                    }
                    int v4_8 = Math.max(v5_7, 10);
                    android.graphics.RectF v5_8 = v0_24.a;
                    v5_8.top = ((((float) (- v4_8)) * 1065353216) / 1073741824);
                    v5_8.bottom = ((((float) v4_8) * 1065353216) / 1073741824);
                    v0_24.c = v4_8;
                }
                this.a.postInvalidate();
                this.removeMessages(1);
                this.sendEmptyMessageDelayed(1, 16);
                return;
            } else {
                if (v0_25 == 2) {
                    if (com.yunke.home.view.VoiceRecordButton.f(this.a) < 1061997773) {
                        float v10_28 = this.a;
                        com.yunke.home.view.VoiceRecordButton.i(v10_28, (com.yunke.home.view.VoiceRecordButton.f(v10_28) + 1000593162));
                        this.a.postInvalidate();
                        com.yunke.home.view.VoiceRecordButton.d(this.a).sendEmptyMessageDelayed(2, 500);
                    }
                } else {
                    int v6_0 = 0;
                    if (v0_25 == 3) {
                        float v10_33 = ((Integer) p10.obj).intValue();
                        if (v10_33 >= 30) {
                            com.yunke.home.view.VoiceRecordButton.h(this.a, 0);
                            this.removeMessages(4);
                            android.graphics.RectF v0_2 = this.a.c.iterator();
                            while (v0_2.hasNext()) {
                                com.yunke.home.view.VoiceRecordButton$a v2_2 = ((com.yunke.home.view.VoiceRecordButton$a) v0_2.next());
                                v2_2.f = 0;
                                v2_2.d = 0;
                                v2_2.b = ((int) (v2_2.e * ((float) v10_33)));
                            }
                            this.sendEmptyMessage(1);
                            return;
                        } else {
                            if (!com.yunke.home.view.VoiceRecordButton.b(this.a)) {
                                com.yunke.home.view.VoiceRecordButton.h(this.a, 1);
                                float v10_6 = this.a;
                                com.yunke.home.view.VoiceRecordButton.g(v10_6, (v10_6.c.size() - 1));
                                this.sendEmptyMessage(4);
                                return;
                            }
                        }
                    } else {
                        if ((v0_25 == 4) && (com.yunke.home.view.VoiceRecordButton.b(this.a))) {
                            this.removeMessages(1);
                            while (v6_0 < this.a.c.size()) {
                                float v10_21 = ((com.yunke.home.view.VoiceRecordButton$a) this.a.c.get(v6_0));
                                android.graphics.RectF v0_18 = (v6_0 - com.yunke.home.view.VoiceRecordButton.a(this.a));
                                if ((v0_18 < null) || (v0_18 >= com.yunke.home.view.VoiceRecordButton.j().length)) {
                                    v10_21.c = 10;
                                } else {
                                    v10_21.c = com.yunke.home.view.VoiceRecordButton.j()[v0_18];
                                }
                                android.graphics.RectF v0_20 = v10_21.a;
                                float v10_22 = v10_21.c;
                                v0_20.top = ((float) ((- v10_22) / 2));
                                v0_20.bottom = ((float) (v10_22 / 2));
                                v6_0++;
                            }
                            float v10_12 = this.a;
                            com.yunke.home.view.VoiceRecordButton.g(v10_12, (com.yunke.home.view.VoiceRecordButton.a(v10_12) - 1));
                            if (com.yunke.home.view.VoiceRecordButton.a(this.a) == (- com.yunke.home.view.VoiceRecordButton.j().length)) {
                                float v10_15 = this.a;
                                com.yunke.home.view.VoiceRecordButton.g(v10_15, (v10_15.c.size() - 1));
                            }
                            this.a.postInvalidate();
                            this.removeMessages(4);
                            this.sendEmptyMessageDelayed(4, 100);
                            return;
                        }
                    }
                }
            }
        }
        return;
    }
}
