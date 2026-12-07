package com.yunke.lib_call.window;
public final class AITaskFloating extends com.yunke.lib_call.window.BaseWindow {
    public static final com.yunke.lib_call.window.AITaskFloating$Companion Companion;
    private static Integer savedX;
    private static Integer savedY;
    private float downRawX;
    private float downRawY;
    private boolean dragging;
    private final boolean keepAttachedWhenParked;
    private kotlin.jvm.functions.Function0 onFloatingClick;
    private boolean parkedOffScreen;
    private boolean restorePosted;
    private int startX;
    private int startY;
    private final int touchSlop;
    private Integer unparkedFlags;
    private int unparkedHeight;
    private int unparkedWidth;

    static AITaskFloating()
    {
        com.yunke.lib_call.window.AITaskFloating.Companion = new com.yunke.lib_call.window.AITaskFloating$Companion(0);
        return;
    }

    public AITaskFloating(android.content.Context p2)
    {
        int v2_1;
        p2.getClass();
        super(p2);
        super.touchSlop = android.view.ViewConfiguration.get(p2).getScaledTouchSlop();
        int v2_5 = com.yunke.lib_common.util.AppUtil.getPhoneType();
        if ((v2_5 != com.yunke.lib_common.bean.PhoneBrandEnum.VIVO) && ((v2_5 != com.yunke.lib_common.bean.PhoneBrandEnum.HONOR) && (v2_5 != com.yunke.lib_common.bean.PhoneBrandEnum.HUAWEI))) {
            v2_1 = 0;
        } else {
            v2_1 = 1;
        }
        super.keepAttachedWhenParked = v2_1;
        super.unparkedWidth = -2;
        super.unparkedHeight = -2;
        return;
    }

    private final void applyParkedLayoutParams()
    {
        android.view.WindowManager$LayoutParams v4_1 = this.windowLayoutParams();
        if (v4_1 != null) {
            int v0_1;
            v4_1.width = 1;
            v4_1.height = 1;
            v4_1.flags = (v4_1.flags | 16);
            int v0_0 = com.yunke.lib_call.window.AITaskFloating.savedX;
            int v1_0 = 0;
            if (v0_0 == 0) {
                v0_1 = v4_1.x;
            } else {
                if (v0_0.intValue() < 0) {
                    v0_0 = 0;
                }
                if (v0_0 == 0) {
                } else {
                    v0_1 = v0_0.intValue();
                }
            }
            int v1_1;
            Integer v2_1 = com.yunke.lib_call.window.AITaskFloating.savedY;
            if (v2_1 == null) {
                v1_1 = v4_1.y;
            } else {
                if (v2_1.intValue() >= 0) {
                    v1_0 = v2_1;
                }
                if (v1_0 == 0) {
                } else {
                    v1_1 = v1_0.intValue();
                }
            }
            if (v0_1 >= 0) {
                v4_1.x = v0_1;
            }
            if (v1_1 >= 0) {
                v4_1.y = v1_1;
            }
        }
        return;
    }

    public static synthetic boolean c(com.yunke.lib_call.window.AITaskFloating p0, android.view.View p1, android.view.MotionEvent p2)
    {
        return com.yunke.lib_call.window.AITaskFloating.setListener$lambda$2(p0, p1, p2);
    }

    private final void clampToScreen()
    {
        if (!this.parkedOffScreen) {
            android.view.WindowManager$LayoutParams v0_1 = this.windowLayoutParams();
            if (v0_1 != null) {
                int v1_6 = ((com.yunke.module_call.databinding.ViewAiTaskFloatingBinding) this.getMViewBinding());
                if (v1_6 != 0) {
                    int v1_0 = v1_6.getRoot();
                    if (v1_0 != 0) {
                        int v2_1 = com.yunke.lib_common.util.DisplayUtil.getWidth(this.getContext());
                        int v3_1 = com.yunke.lib_common.util.DisplayUtil.getHeight(this.getContext());
                        if ((v2_1 > 0) && (v3_1 > 0)) {
                            int v4_2;
                            if (v1_0.getWidth() <= 0) {
                                v4_2 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1120403456);
                            } else {
                                v4_2 = v1_0.getWidth();
                            }
                            int v1_2;
                            if (v1_0.getHeight() <= 0) {
                                v1_2 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1115684864);
                            } else {
                                v1_2 = v1_0.getHeight();
                            }
                            int v2_3 = kotlin.ranges.RangesKt.coerceAtLeast((v2_1 - v4_2), 0);
                            int v1_3 = kotlin.ranges.RangesKt.coerceAtLeast((v3_1 - v1_2), 0);
                            v0_1.x = kotlin.ranges.RangesKt.coerceIn(v0_1.x, 0, v2_3);
                            v0_1.y = kotlin.ranges.RangesKt.coerceIn(v0_1.y, 0, v1_3);
                            this.updateWindowLayout();
                        }
                    }
                }
            }
        }
        return;
    }

    public static synthetic void d(com.yunke.lib_call.window.AITaskFloating p0, android.view.View p1)
    {
        com.yunke.lib_call.window.AITaskFloating.setListener$lambda$0(p0, p1);
        return;
    }

    public static synthetic void e(com.yunke.lib_call.window.AITaskFloating p0)
    {
        com.yunke.lib_call.window.AITaskFloating.scheduleRestorePosition$lambda$0(p0);
        return;
    }

    public static synthetic void f(com.yunke.lib_call.window.AITaskFloating p0, android.view.View p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9)
    {
        com.yunke.lib_call.window.AITaskFloating.setListener$lambda$1(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public static synthetic void g(com.yunke.lib_call.window.AITaskFloating p0)
    {
        com.yunke.lib_call.window.AITaskFloating.onShow$lambda$0(p0);
        return;
    }

    private final void hideVisualImmediate()
    {
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = ((com.yunke.module_call.databinding.ViewAiTaskFloatingBinding) this.getMViewBinding());
        if (v1_2 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v1_3 = v1_2.getRoot();
            if (v1_3 != null) {
                v1_3.animate().cancel();
                v1_3.setScaleX(0);
                v1_3.setScaleY(0);
                v1_3.setAlpha(1065353216);
                v1_3.setVisibility(0);
            }
        }
        return;
    }

    private static final void onShow$lambda$0(com.yunke.lib_call.window.AITaskFloating p0)
    {
        p0.clampToScreen();
        return;
    }

    private final void rememberOnScreenPosition(int p1, int p2)
    {
        if ((p1 >= 0) && (p2 >= 0)) {
            com.yunke.lib_call.window.AITaskFloating.savedX = Integer.valueOf(p1);
            com.yunke.lib_call.window.AITaskFloating.savedY = Integer.valueOf(p2);
        }
        return;
    }

    private final void rememberUnparkedLayout()
    {
        Integer v0_0 = this.windowLayoutParams();
        if (v0_0 != null) {
            int v1_0 = v0_0.width;
            if (v1_0 > 1) {
                this.unparkedWidth = v1_0;
            }
            int v1_1 = v0_0.height;
            if (v1_1 > 1) {
                this.unparkedHeight = v1_1;
            }
            this.unparkedFlags = Integer.valueOf((v0_0.flags & -17));
            return;
        } else {
            return;
        }
    }

    private final void restoreUnparkedLayout(android.view.WindowManager$LayoutParams p2)
    {
        int v1_2;
        p2.width = this.unparkedWidth;
        p2.height = this.unparkedHeight;
        int v1_1 = this.unparkedFlags;
        if (v1_1 == 0) {
            v1_2 = p2.flags;
        } else {
            v1_2 = v1_1.intValue();
        }
        p2.flags = (v1_2 & -17);
        return;
    }

    private final void scheduleRestorePosition()
    {
        if ((!this.restorePosted) && ((!this.dragging) && (!this.parkedOffScreen))) {
            androidx.constraintlayout.widget.ConstraintLayout v0_5 = ((com.yunke.module_call.databinding.ViewAiTaskFloatingBinding) this.getMViewBinding());
            if (v0_5 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v0_1 = v0_5.getRoot();
                if (v0_1 != null) {
                    this.restorePosted = 1;
                    v0_1.post(new a1(this, 0));
                }
            }
        }
        return;
    }

    private static final void scheduleRestorePosition$lambda$0(com.yunke.lib_call.window.AITaskFloating p5)
    {
        p5.restorePosted = 0;
        if ((!p5.dragging) && (!p5.parkedOffScreen)) {
            android.view.WindowManager$LayoutParams v0_3 = p5.windowLayoutParams();
            if (v0_3 != null) {
                int v1_0 = com.yunke.lib_call.window.AITaskFloating.savedX;
                if (v1_0 != 0) {
                    int v3_0 = 0;
                    if (v1_0.intValue() < 0) {
                        v1_0 = 0;
                    }
                    if (v1_0 != 0) {
                        int v1_1 = v1_0.intValue();
                        int v2_1 = com.yunke.lib_call.window.AITaskFloating.savedY;
                        if (v2_1 != 0) {
                            if (v2_1.intValue() >= 0) {
                                v3_0 = v2_1;
                            }
                            if (v3_0 != 0) {
                                int v2_2 = v3_0.intValue();
                                if ((v0_3.x != v1_1) || (v0_3.y != v2_2)) {
                                    v0_3.x = v1_1;
                                    v0_3.y = v2_2;
                                    p5.updateWindowLayout();
                                }
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    private static final void setListener$lambda$0(com.yunke.lib_call.window.AITaskFloating p0, android.view.View p1)
    {
        kotlin.jvm.functions.Function0 v0_1 = p0.onFloatingClick;
        if (v0_1 != null) {
            v0_1.invoke();
        }
        return;
    }

    private static final void setListener$lambda$1(com.yunke.lib_call.window.AITaskFloating p0, android.view.View p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9)
    {
        p0.scheduleRestorePosition();
        return;
    }

    private static final boolean setListener$lambda$2(com.yunke.lib_call.window.AITaskFloating p6, android.view.View p7, android.view.MotionEvent p8)
    {
        android.view.WindowManager$LayoutParams v0_0 = p8.getActionMasked();
        int v3 = 0;
        if (v0_0 == null) {
            int v8_4;
            p6.dragging = 0;
            p6.downRawX = p8.getRawX();
            p6.downRawY = p8.getRawY();
            int v8_3 = p6.windowLayoutParams();
            if (v8_3 == 0) {
                v8_4 = 0;
            } else {
                v8_4 = v8_3.x;
            }
            p6.startX = v8_4;
            int v8_5 = p6.windowLayoutParams();
            if (v8_5 != 0) {
                v3 = v8_5.y;
            }
            p6.startY = v3;
            p7.animate().scaleX(1064682127).scaleY(1064682127).setDuration(80).start();
            return 1;
        } else {
            if (v0_0 != 1) {
                if (v0_0 == 2) {
                    int v7_4 = (p8.getRawX() - p6.downRawX);
                    int v8_7 = (p8.getRawY() - p6.downRawY);
                    if ((!p6.dragging) && ((Math.abs(v7_4) > ((float) p6.touchSlop)) || (Math.abs(v8_7) > ((float) p6.touchSlop)))) {
                        p6.dragging = 1;
                    }
                    if (p6.dragging) {
                        android.view.WindowManager$LayoutParams v0_9 = p6.windowLayoutParams();
                        if (v0_9 != null) {
                            v0_9.x = (p6.startX + ((int) v7_4));
                            v0_9.y = (p6.startY + ((int) v8_7));
                            p6.clampToScreen();
                        } else {
                            return 1;
                        }
                    }
                    return 1;
                } else {
                    if (v0_0 != 3) {
                        return 0;
                    }
                }
            }
            if (!p6.parkedOffScreen) {
                android.view.WindowManager$LayoutParams v0_12 = p6.windowLayoutParams();
                if (v0_12 != null) {
                    p6 = p6.rememberOnScreenPosition(v0_12.x, v0_12.y);
                }
            }
            if ((p6.dragging) || (p8.getActionMasked() != 1)) {
                p7.animate().scaleX(1065353216).scaleY(1065353216).setDuration(80).start();
            } else {
                p7.animate().cancel();
                p7.performClick();
            }
            p6.dragging = 0;
            return 1;
        }
    }

    private final void showVisualImmediate()
    {
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = ((com.yunke.module_call.databinding.ViewAiTaskFloatingBinding) this.getMViewBinding());
        if (v1_2 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v1_3 = v1_2.getRoot();
            if (v1_3 != null) {
                v1_3.animate().cancel();
                v1_3.setScaleX(1065353216);
                v1_3.setScaleY(1065353216);
                v1_3.setAlpha(1065353216);
                v1_3.setVisibility(0);
            }
        }
        return;
    }

    public final boolean getKeepAttachedWhenParked()
    {
        return this.keepAttachedWhenParked;
    }

    public final kotlin.jvm.functions.Function0 getOnFloatingClick()
    {
        return this.onFloatingClick;
    }

    public void initData()
    {
        int v1_3 = this.getContext();
        v1_3.getClass();
        android.view.WindowManager$LayoutParams v0_1 = com.yunke.lib_call.window.WindowManage.INSTANCE.aiTaskFloating(v1_3);
        int v1_0 = com.yunke.lib_call.window.AITaskFloating.savedX;
        int v2 = 0;
        if (v1_0 != 0) {
            if (v1_0.intValue() < 0) {
                v1_0 = 0;
            }
            if (v1_0 != 0) {
                v0_1.x = v1_0.intValue();
            }
        }
        int v1_2 = com.yunke.lib_call.window.AITaskFloating.savedY;
        if (v1_2 != 0) {
            if (v1_2.intValue() >= 0) {
                v2 = v1_2;
            }
            if (v2 != 0) {
                v0_1.y = v2.intValue();
            }
        }
        this.setWindow(v0_1);
        return;
    }

    public final boolean isParked()
    {
        return this.parkedOffScreen;
    }

    public void onDismiss()
    {
        return;
    }

    public void onShow()
    {
        if (!this.parkedOffScreen) {
            this.showVisualImmediate();
            androidx.constraintlayout.widget.ConstraintLayout v0_2 = ((com.yunke.module_call.databinding.ViewAiTaskFloatingBinding) this.getMViewBinding());
            if (v0_2 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v0_3 = v0_2.getRoot();
                if (v0_3 != null) {
                    v0_3.post(new a1(this, 1));
                }
            }
            return;
        } else {
            this.hideVisualImmediate();
            return;
        }
    }

    public final void parkOffScreen()
    {
        if (!this.parkedOffScreen) {
            int v0_1 = this.windowLayoutParams();
            if (v0_1 != 0) {
                this.rememberOnScreenPosition(v0_1.x, v0_1.y);
            }
            this.rememberUnparkedLayout();
        }
        int v0_3 = 1;
        this.parkedOffScreen = 1;
        this.hideVisualImmediate();
        if (!this.keepAttachedWhenParked) {
            int v1_3 = Integer.valueOf(com.yunke.lib_common.util.DisplayUtil.getWidth(this.getContext()));
            int v3 = 0;
            if (v1_3.intValue() <= 0) {
                v1_3 = 0;
            }
            int v1_9;
            if (v1_3 == 0) {
                v1_3 = Integer.valueOf(this.getContext().getResources().getDisplayMetrics().widthPixels);
                if (v1_3.intValue() <= 0) {
                    v1_3 = 0;
                }
                if (v1_3 == 0) {
                    v1_9 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1137180672);
                } else {
                    v1_9 = v1_3.intValue();
                }
            }
            int v2_3 = this.windowLayoutParams();
            if (v2_3 != 0) {
                v2_3.x = (- (com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1111490560) + v1_9));
                int v1_12 = com.yunke.lib_call.window.AITaskFloating.savedY;
                int v4_3 = 0;
                if (v1_12 != 0) {
                    if (v1_12.intValue() < 0) {
                        v0_3 = 0;
                    }
                    if (v0_3 != 0) {
                        v3 = v1_12;
                    }
                    if (v3 != 0) {
                        v4_3 = v3.intValue();
                    }
                }
                v2_3.y = v4_3;
            }
            if (this.isShowing()) {
                this.updateWindowLayout();
            }
            return;
        } else {
            this.applyParkedLayoutParams();
            if (this.isShowing()) {
                this.updateWindowLayout();
            }
            ec4.w("park 1px keepAttached ", this.positionLabel(), this.getTAG());
            return;
        }
    }

    public final String positionLabel()
    {
        String v2_3;
        StringBuilder v0_0 = this.windowLayoutParams();
        Integer v1 = 0;
        if (v0_0 == null) {
            v2_3 = 0;
        } else {
            v2_3 = Integer.valueOf(v0_0.x);
        }
        String v3_1;
        if (v0_0 == null) {
            v3_1 = 0;
        } else {
            v3_1 = Integer.valueOf(v0_0.y);
        }
        int v4_0;
        if (v0_0 == null) {
            v4_0 = 0;
        } else {
            v4_0 = Integer.valueOf(v0_0.width);
        }
        if (v0_0 != null) {
            v1 = Integer.valueOf(v0_0.height);
        }
        String v6_1 = this.parkedOffScreen;
        StringBuilder v0_3 = new StringBuilder("x=");
        v0_3.append(v2_3);
        v0_3.append(" y=");
        v0_3.append(v3_1);
        v0_3.append(" w=");
        s12.x(v0_3, v4_0, " h=", v1, " parked=");
        v0_3.append(v6_1);
        return v0_3.toString();
    }

    public final void presentOnScreen()
    {
        this.parkedOffScreen = 0;
        int v0_1 = this.windowLayoutParams();
        if (v0_1 != 0) {
            int v2_1;
            this.restoreUnparkedLayout(v0_1);
            int v2_3 = this.getContext();
            v2_3.getClass();
            int v1_0 = com.yunke.lib_call.window.WindowManage.INSTANCE.aiTaskFloating(v2_3);
            int v2_0 = com.yunke.lib_call.window.AITaskFloating.savedX;
            int v3 = 0;
            if (v2_0 == 0) {
                v2_1 = v1_0.x;
            } else {
                if (v2_0.intValue() < 0) {
                    v2_0 = 0;
                }
                if (v2_0 == 0) {
                } else {
                    v2_1 = v2_0.intValue();
                }
            }
            int v1_1;
            v0_1.x = v2_1;
            int v2_2 = com.yunke.lib_call.window.AITaskFloating.savedY;
            if (v2_2 == 0) {
                v1_1 = v1_0.y;
            } else {
                if (v2_2.intValue() >= 0) {
                    v3 = v2_2;
                }
                if (v3 == 0) {
                } else {
                    v1_1 = v3.intValue();
                }
            }
            v0_1.y = v1_1;
            if ((this.isShowing()) && (!this.isActuallyAttached())) {
                this.markNotAdded();
            }
            if (this.isShowing()) {
                this.clampToScreen();
            }
            int v0_5 = this.windowLayoutParams();
            if (v0_5 != 0) {
                this.rememberOnScreenPosition(v0_5.x, v0_5.y);
            }
            this.showVisualImmediate();
            return;
        } else {
            return;
        }
    }

    public void setListener()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = ((com.yunke.module_call.databinding.ViewAiTaskFloatingBinding) this.getMViewBinding());
        if (v0_1 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_2 = v0_1.getRoot();
            if (v0_2 != null) {
                v0_2.setClickable(1);
                v0_2.setOnClickListener(new i(this, 1));
                v0_2.addOnLayoutChangeListener(new b1(this));
                v0_2.setOnTouchListener(new c1(this, 0));
            }
        }
        return;
    }

    public final void setOnFloatingClick(kotlin.jvm.functions.Function0 p1)
    {
        this.onFloatingClick = p1;
        return;
    }

    public final void setTaskData(com.yunke.module_api.bean.TaskBean p8)
    {
        android.widget.TextView v0_2 = ((com.yunke.module_call.databinding.ViewAiTaskFloatingBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvProgress;
            if (v0_3 != null) {
                v0_3.setVisibility(8);
            }
        }
        if (p8 == null) {
            android.widget.TextView v7_6 = ((com.yunke.module_call.databinding.ViewAiTaskFloatingBinding) this.getMViewBinding());
            if (v7_6 != null) {
                android.widget.TextView v7_8 = v7_6.ivFloating;
                if (v7_8 != null) {
                    v7_8.setImageResource(com.yunke.module_call.R$mipmap.ic_task_float_no);
                }
            }
        } else {
            android.widget.TextView v0_1 = p8.getTaskStatus();
            if (v0_1 != com.yunke.module_api.bean.TaskEnum.IN_PROGRESS.getKey()) {
                if (v0_1 != com.yunke.module_api.bean.TaskEnum.COMPLETE.getKey()) {
                    android.widget.TextView v7_10 = ((com.yunke.module_call.databinding.ViewAiTaskFloatingBinding) this.getMViewBinding());
                    if (v7_10 != null) {
                        android.widget.TextView v7_11 = v7_10.ivFloating;
                        if (v7_11 != null) {
                            v7_11.setImageResource(com.yunke.module_call.R$mipmap.ic_task_float_no);
                            return;
                        }
                    }
                } else {
                    android.widget.TextView v7_13 = ((com.yunke.module_call.databinding.ViewAiTaskFloatingBinding) this.getMViewBinding());
                    if (v7_13 != null) {
                        android.widget.TextView v7_14 = v7_13.ivFloating;
                        if (v7_14 != null) {
                            v7_14.setImageResource(com.yunke.module_call.R$mipmap.ic_task_float_complete);
                            return;
                        }
                    }
                }
            } else {
                if (p8.isPaused() != com.yunke.module_api.bean.TaskStatusEnum.PAUSE.getType()) {
                    android.widget.TextView v0_6 = ((com.yunke.module_call.databinding.ViewAiTaskFloatingBinding) this.getMViewBinding());
                    if (v0_6 != null) {
                        android.widget.TextView v0_7 = v0_6.ivFloating;
                        if (v0_7 != null) {
                            v0_7.setImageResource(com.yunke.module_call.R$mipmap.ic_task_float_in_progress);
                        }
                    }
                    android.widget.TextView v0_9;
                    android.widget.TextView v0_8 = p8.getPhoneCount();
                    if (v0_8 == null) {
                        v0_9 = 0;
                    } else {
                        v0_9 = v0_8.intValue();
                    }
                    String v8_8;
                    String v8_7 = p8.getCalledNum();
                    if (v8_7 == null) {
                        v8_8 = 0;
                    } else {
                        v8_8 = v8_7.intValue();
                    }
                    if ((v8_8 != null) && (v0_9 != null)) {
                        String v8_11 = a65.a(kotlin.text.StringsKt.K(String.valueOf(com.yunke.lib_common.util.DataUtil.INSTANCE.ceilWithBigDecimal(((((double) v8_8) / ((double) v0_9)) * 4636737291354636288))), ".0"), "%");
                    } else {
                        v8_11 = "0%";
                    }
                    android.widget.TextView v0_13 = ((com.yunke.module_call.databinding.ViewAiTaskFloatingBinding) this.getMViewBinding());
                    if (v0_13 != null) {
                        android.widget.TextView v0_14 = v0_13.tvProgress;
                        if (v0_14 != null) {
                            v0_14.setText(v8_11);
                        }
                    }
                    android.widget.TextView v7_2 = ((com.yunke.module_call.databinding.ViewAiTaskFloatingBinding) this.getMViewBinding());
                    if (v7_2 != null) {
                        android.widget.TextView v7_3 = v7_2.tvProgress;
                        if (v7_3 != null) {
                            v7_3.setVisibility(0);
                            return;
                        }
                    }
                } else {
                    android.widget.TextView v7_5 = ((com.yunke.module_call.databinding.ViewAiTaskFloatingBinding) this.getMViewBinding());
                    if (v7_5 != null) {
                        android.widget.TextView v7_7 = v7_5.ivFloating;
                        if (v7_7 != null) {
                            v7_7.setImageResource(com.yunke.module_call.R$mipmap.ic_task_float_stop);
                            return;
                        }
                    }
                }
            }
        }
        return;
    }
}
