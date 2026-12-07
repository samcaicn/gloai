package com.yunke.yunxiaozhi.ui;
public final class EdgeSwipeBackHelper {
    private static final float START_ZONE_DP = 16944;
    private static final float TRIGGER_DISTANCE_DP = 17040;
    private final android.app.Activity activity;
    private final float density;
    private float downX;
    private float downY;
    private final com.yunke.yunxiaozhi.widget.EdgeSwipeIndicatorView indicator;
    private boolean lockedHorizontal;
    private boolean readyHapticSent;
    private final int touchSlop;
    private boolean tracking;

    private EdgeSwipeBackHelper(android.app.Activity p1, com.yunke.yunxiaozhi.widget.EdgeSwipeIndicatorView p2)
    {
        this.activity = p1;
        this.indicator = p2;
        this.density = p1.getResources().getDisplayMetrics().density;
        this.touchSlop = android.view.ViewConfiguration.get(p1).getScaledTouchSlop();
        return;
    }

    public static com.yunke.yunxiaozhi.ui.EdgeSwipeBackHelper attach(android.app.Activity p4)
    {
        com.yunke.yunxiaozhi.ui.EdgeSwipeBackHelper v0_4 = ((android.widget.FrameLayout) p4.findViewById(16908290));
        com.yunke.yunxiaozhi.widget.EdgeSwipeIndicatorView v1_1 = new com.yunke.yunxiaozhi.widget.EdgeSwipeIndicatorView(p4);
        if (v0_4 != null) {
            v0_4.addView(v1_1, new android.widget.FrameLayout$LayoutParams(-1, -1));
        }
        return new com.yunke.yunxiaozhi.ui.EdgeSwipeBackHelper(p4, v1_1);
    }

    private void cancelChildTouch(android.view.MotionEvent p9)
    {
        long v2 = android.os.SystemClock.uptimeMillis();
        android.view.MotionEvent v9_1 = android.view.MotionEvent.obtain(v2, v2, 3, p9.getX(), p9.getY(), 0);
        this.activity.getWindow().superDispatchTouchEvent(v9_1);
        v9_1.recycle();
        return;
    }

    public boolean handleDispatchTouchEvent(android.view.MotionEvent p9)
    {
        if ((p9 != 0) && ((!this.activity.isFinishing()) && (!this.activity.isDestroyed()))) {
            int v1_0 = p9.getActionMasked();
            int v2 = 1;
            if (v1_0 == 0) {
                this.downX = p9.getX();
                this.downY = p9.getY();
                if (this.downX > (this.density * 1110441984)) {
                    v2 = 0;
                }
                this.tracking = v2;
                this.lockedHorizontal = 0;
                this.readyHapticSent = 0;
                this.indicator.hide();
            } else {
                if (v1_0 == 1) {
                    if (this.tracking) {
                        int v1_7 = this.lockedHorizontal;
                        int v5_3 = (p9.getX() - this.downX);
                        float v9_11 = Math.abs((p9.getY() - this.downY));
                        this.tracking = 0;
                        this.lockedHorizontal = 0;
                        this.indicator.hide();
                        if ((v1_7 == 0) || ((v5_3 < (this.density * 1116733440)) || (v5_3 < (v9_11 * 1070386381)))) {
                            return v1_7;
                        } else {
                            this.activity.onBackPressed();
                            return 1;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    if (v1_0 == 2) {
                        if (this.tracking) {
                            int v1_12 = (p9.getX() - this.downX);
                            int v5_8 = Math.abs((p9.getY() - this.downY));
                            if (!this.lockedHorizontal) {
                                if ((v5_8 <= ((float) this.touchSlop)) || (v5_8 <= Math.abs(v1_12))) {
                                    if ((v1_12 > ((float) this.touchSlop)) && (v1_12 > (1068708659 * v5_8))) {
                                        this.lockedHorizontal = 1;
                                        this.cancelChildTouch(p9);
                                    }
                                } else {
                                    this.tracking = 0;
                                    this.indicator.hide();
                                    return 0;
                                }
                            }
                            if (!this.lockedHorizontal) {
                                return 0;
                            } else {
                                int v1_2;
                                float v6_1 = (this.density * 1116733440);
                                float v4_2 = Math.max(0, Math.min(1065353216, (v1_12 / v6_1)));
                                if ((v1_12 < v6_1) || (v1_12 < (v5_8 * 1070386381))) {
                                    v1_2 = 0;
                                } else {
                                    v1_2 = 1;
                                }
                                if ((v1_2 == 0) || (this.readyHapticSent)) {
                                    if (v1_2 == 0) {
                                        this.readyHapticSent = 0;
                                    }
                                } else {
                                    this.readyHapticSent = 1;
                                    this.indicator.performHapticFeedback(4);
                                }
                                this.indicator.showProgress(p9.getY(), v4_2, v1_2, 0);
                                return 1;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        if (v1_0 == 3) {
                            this.tracking = 0;
                            this.lockedHorizontal = 0;
                            this.indicator.hide();
                            return 0;
                        } else {
                            return 0;
                        }
                    }
                }
            }
        }
        return 0;
    }
}
