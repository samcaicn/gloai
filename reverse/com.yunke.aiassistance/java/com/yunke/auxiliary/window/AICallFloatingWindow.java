package com.yunke.auxiliary.window;
public final class AICallFloatingWindow extends com.yunke.auxiliary.window.BaseWindow {
    private float initialTouchX;
    private float initialTouchY;
    private int initialX;
    private int initialY;
    private boolean isCollapsed;
    private boolean isDragging;
    private boolean justFinishedDragging;

    public static synthetic void $r8$lambda$m0Np3OWuPT-UFxnTD5wCzBGesYg(com.yunke.auxiliary.window.AICallFloatingWindow p0, int p1)
    {
        com.yunke.auxiliary.window.AICallFloatingWindow.snapToRightEdge$lambda$5(p0, p1);
        return;
    }

    public static synthetic boolean $r8$lambda$n-fuhHUhWVuUADLm8P_LWrgI80c(com.yunke.auxiliary.window.AICallFloatingWindow p0, android.view.View p1, android.view.MotionEvent p2)
    {
        return com.yunke.auxiliary.window.AICallFloatingWindow.setListener$lambda$2(p0, p1, p2);
    }

    public static synthetic void $r8$lambda$oHMVp_sHL0gtN0CE7EV-OTN97yo(com.yunke.auxiliary.window.AICallFloatingWindow p0)
    {
        com.yunke.auxiliary.window.AICallFloatingWindow.setListener$lambda$2$lambda$1(p0);
        return;
    }

    public AICallFloatingWindow(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        return;
    }

    private final void applyPhoneSupportUi()
    {
        int v0_1;
        if (!com.yunke.auxiliary.AuxiliaryUtil.isPhoneSupport()) {
            v0_1 = com.yunke.auxiliary.R$mipmap.ic_full_btn_no_supported;
        } else {
            v0_1 = com.yunke.auxiliary.R$mipmap.ic_full_btn;
        }
        android.widget.ImageView v1_1 = ((com.yunke.auxiliary.databinding.WindowCallAiBinding) this.getMViewBinding());
        if (v1_1 != null) {
            android.widget.ImageView v1_2 = v1_1.ivIcon;
            if (v1_2 != null) {
                v1_2.setImageResource(v0_1);
            }
        }
        return;
    }

    private final int clampY(int p4)
    {
        int v1_1;
        int v0_3 = com.yunke.auxiliary.util.DisplayUtil.getHeight(this.getContext());
        int v1_3 = ((com.yunke.auxiliary.databinding.WindowCallAiBinding) this.getMViewBinding());
        if (v1_3 == 0) {
            v1_1 = 0;
        } else {
            int v1_0 = v1_3.getRoot();
            if (v1_0 == 0) {
            } else {
                v1_1 = v1_0.getHeight();
            }
        }
        return Math.min(Math.max(0, p4), Math.max(0, (v0_3 - v1_1)));
    }

    private final int getRightEdgeX()
    {
        int v1_1;
        int v0_3 = com.yunke.auxiliary.util.DisplayUtil.getWidth(this.getContext());
        int v1_3 = ((com.yunke.auxiliary.databinding.WindowCallAiBinding) this.getMViewBinding());
        if (v1_3 == 0) {
            v1_1 = 0;
        } else {
            int v1_0 = v1_3.getRoot();
            if (v1_0 == 0) {
            } else {
                v1_1 = v1_0.getWidth();
            }
        }
        return Math.max(0, (v0_3 - v1_1));
    }

    private final void handleTap(float p4)
    {
        if (com.yunke.auxiliary.AuxiliaryUtil.isUserSwitchEnabled()) {
            if (!this.isCollapsed) {
                if (p4 > ((float) com.yunke.auxiliary.util.DisplayUtil.dip2px(this.getContext(), 1103101952))) {
                    android.content.Context v4_2 = com.yunke.auxiliary.AuxiliaryUtil.getContext();
                    android.content.Intent v0_4 = new android.content.Intent();
                    v0_4.setAction("action_asr_resume");
                    v0_4.setClass(v4_2, com.yunke.auxiliary.service.CallingService);
                    v4_2.startForegroundService(v0_4);
                    com.yunke.auxiliary.util.WindowManage.showAuxiliaryWindow(com.yunke.auxiliary.AuxiliaryUtil.getContext());
                    return;
                } else {
                    this.setCollapsed(1, 1);
                    return;
                }
            } else {
                this.setCollapsed(0, 1);
                return;
            }
        } else {
            return;
        }
    }

    private final void setCollapsed(boolean p5, boolean p6)
    {
        this.isCollapsed = p5;
        android.widget.ImageView v0_4 = ((com.yunke.auxiliary.databinding.WindowCallAiBinding) this.getMViewBinding());
        int v1 = 8;
        int v2 = 0;
        if (v0_4 != null) {
            android.widget.ImageView v0_5 = v0_4.ivIcon;
            if (v0_5 != null) {
                int v3;
                if (p5 == 0) {
                    v3 = 0;
                } else {
                    v3 = 8;
                }
                v0_5.setVisibility(v3);
            }
        }
        android.widget.ImageView v0_1 = ((com.yunke.auxiliary.databinding.WindowCallAiBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.ImageView v0_2 = v0_1.ivHalfIcon;
            if (v0_2 != null) {
                if (p5 != 0) {
                    v1 = 0;
                }
                v0_2.setVisibility(v1);
            }
        }
        if (p6) {
            int v5_1 = this.getLayoutParams();
            if (v5_1 != 0) {
                v2 = v5_1.y;
            }
            this.snapToRightEdge(this.clampY(v2));
        }
        return;
    }

    private static final boolean setListener$lambda$2(com.yunke.auxiliary.window.AICallFloatingWindow p5, android.view.View p6, android.view.MotionEvent p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        float v0_2 = p7.getAction();
        if (v0_2 == 0) {
            p5.initialTouchX = p7.getRawX();
            p5.initialTouchY = p7.getRawY();
            int v6_2 = p5.getLayoutParams();
            if (v6_2 != 0) {
                p5.initialX = v6_2.x;
                p5.initialY = v6_2.y;
            }
            p5.isDragging = 0;
            p5.justFinishedDragging = 0;
            return 1;
        } else {
            if (v0_2 == 1) {
                if (!p5.isDragging) {
                    p5.justFinishedDragging = 0;
                    p5.handleTap(p7.getX());
                    return 1;
                } else {
                    p5.justFinishedDragging = 1;
                    p6.postDelayed(new com.yunke.auxiliary.window.AICallFloatingWindow$$ExternalSyntheticLambda1(p5), 300);
                    p5.isDragging = 0;
                    return 1;
                }
            } else {
                if (v0_2 == 2) {
                    int v6_7 = (p7.getRawX() - p5.initialTouchX);
                    int v7_5 = (p7.getRawY() - p5.initialTouchY);
                    if ((Math.abs(v6_7) > 1092616192) || (Math.abs(v7_5) > 1092616192)) {
                        p5.isDragging = 1;
                    }
                    if (p5.isDragging) {
                        int v7_7 = p5.clampY(((int) (((float) p5.initialY) + v7_5)));
                        if (!p5.isCollapsed) {
                            p5.updateWindowPosition(((int) (((float) p5.initialX) + v6_7)), v7_7);
                        } else {
                            p5.updateWindowPosition(p5.getRightEdgeX(), v7_7);
                        }
                    }
                    return 1;
                } else {
                    if (v0_2 == 3) {
                        p5.isDragging = 0;
                        p5.justFinishedDragging = 0;
                        return 1;
                    } else {
                        return 0;
                    }
                }
            }
        }
    }

    private static final void setListener$lambda$2$lambda$1(com.yunke.auxiliary.window.AICallFloatingWindow p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.justFinishedDragging = 0;
        return;
    }

    private final void snapToRightEdge(int p3)
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = ((com.yunke.auxiliary.databinding.WindowCallAiBinding) this.getMViewBinding());
        if (v0_1 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_2 = v0_1.getRoot();
            if (v0_2 != null) {
                v0_2.post(new com.yunke.auxiliary.window.AICallFloatingWindow$$ExternalSyntheticLambda0(this, p3));
            }
        }
        return;
    }

    private static final void snapToRightEdge$lambda$5(com.yunke.auxiliary.window.AICallFloatingWindow p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.updateWindowPosition(p1.getRightEdgeX(), p2);
        return;
    }

    public void initData()
    {
        this.setWindow(com.yunke.auxiliary.util.WindowManage.aiFloating(this.getContext()));
        this.applyPhoneSupportUi();
        this.setCollapsed(1, 0);
        return;
    }

    public void onDismiss()
    {
        return;
    }

    public void onShow()
    {
        this.setCollapsed(1, 1);
        this.applyPhoneSupportUi();
        return;
    }

    public void setListener()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = ((com.yunke.auxiliary.databinding.WindowCallAiBinding) this.getMViewBinding());
        if (v0_1 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_2 = v0_1.getRoot();
            if (v0_2 != null) {
                v0_2.setOnTouchListener(new com.yunke.auxiliary.window.AICallFloatingWindow$$ExternalSyntheticLambda2(this));
            }
        }
        return;
    }
}
