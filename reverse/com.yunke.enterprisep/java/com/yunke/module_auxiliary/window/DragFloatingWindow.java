package com.yunke.module_auxiliary.window;
public final class DragFloatingWindow extends com.yunke.module_auxiliary.window.BaseWindow {
    private final java.util.Map carModelBgMap;
    private com.yunke.module_auxiliary.window.AuxiliaryAdapter chatAdapter;
    private androidx.recyclerview.widget.ConcatAdapter concatAdapter;
    private boolean hasFirstChat;
    private com.yunke.module_auxiliary.window.DragFloatHeaderAdapter headerAdapter;
    private android.animation.ValueAnimator heightAnimator;
    private float initialTouchX;
    private float initialTouchY;
    private int initialX;
    private int initialY;
    private boolean isDragging;
    private boolean isExpanded;
    private boolean isSendEnd;
    private int lastFixedHeight;
    private String leadsId;
    private java.util.ArrayList mList;
    private String phone;

    public DragFloatingWindow(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        super(p4);
        java.util.Map v4_2 = new kotlin.Pair[7];
        v4_2[0] = kotlin.TuplesKt.to("梦想家", Integer.valueOf(com.yunke.module_auxiliary.R$drawable.bg_car_mengxiangjia));
        v4_2[1] = kotlin.TuplesKt.to("泰山", Integer.valueOf(com.yunke.module_auxiliary.R$drawable.bg_car_taishan));
        v4_2[2] = kotlin.TuplesKt.to("泰山X8", Integer.valueOf(com.yunke.module_auxiliary.R$drawable.bg_car_taishan_x8));
        v4_2[3] = kotlin.TuplesKt.to("知音", Integer.valueOf(com.yunke.module_auxiliary.R$drawable.bg_car_zhiyin));
        v4_2[4] = kotlin.TuplesKt.to("追光", Integer.valueOf(com.yunke.module_auxiliary.R$drawable.bg_car_zhuiguang));
        v4_2[5] = kotlin.TuplesKt.to("追光S", Integer.valueOf(com.yunke.module_auxiliary.R$drawable.bg_car_zhuiguang_s));
        v4_2[6] = kotlin.TuplesKt.to("FREE", Integer.valueOf(com.yunke.module_auxiliary.R$drawable.bg_car_free));
        super.carModelBgMap = kotlin.collections.MapsKt.mapOf(v4_2);
        super.isSendEnd = 1;
        super.isExpanded = 1;
        return;
    }

    public static synthetic void a(com.yunke.module_auxiliary.window.DragFloatingWindow p0, android.animation.ValueAnimator p1, android.animation.ValueAnimator p2)
    {
        com.yunke.module_auxiliary.window.DragFloatingWindow.animateWindowHeight$lambda$11$lambda$10(p0, p1, p2);
        return;
    }

    private final void animateWindowHeight(int p4, int p5)
    {
        if (p4 != p5) {
            android.view.WindowManager v0_0 = this.heightAnimator;
            if (v0_0 != null) {
                v0_0.cancel();
            }
            long v1_1 = new int[2];
            v1_1[0] = p4;
            v1_1[1] = p5;
            android.animation.ValueAnimator v4_1 = android.animation.ValueAnimator.ofInt(v1_1);
            v4_1.setDuration(250);
            v4_1.setInterpolator(new android.view.animation.DecelerateInterpolator());
            v4_1.addUpdateListener(new com.yunke.module_auxiliary.util.a(this, v4_1, 2));
            v4_1.start();
            this.heightAnimator = v4_1;
            return;
        } else {
            this.lastFixedHeight = p5;
            android.animation.ValueAnimator v4_2 = this.getLayoutParams();
            if (v4_2 != null) {
                v4_2.height = p5;
                androidx.constraintlayout.widget.ConstraintLayout v5_6 = ((com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding) this.getMViewBinding());
                if (v5_6 != null) {
                    androidx.constraintlayout.widget.ConstraintLayout v5_7 = v5_6.getRoot();
                    if (v5_7 != null) {
                        android.view.WindowManager v0_1 = this.getWindowManager();
                        if (v0_1 != null) {
                            v0_1.updateViewLayout(v5_7, v4_2);
                        }
                    }
                }
                return;
            } else {
                return;
            }
        }
    }

    private static final void animateWindowHeight$lambda$11$lambda$10(com.yunke.module_auxiliary.window.DragFloatingWindow p2, android.animation.ValueAnimator p3, android.animation.ValueAnimator p4)
    {
        int v0_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "anim");
        int v0_2 = ((com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding) p2.getMViewBinding());
        if (v0_2 == 0) {
            v0_3 = 0;
        } else {
            v0_3 = v0_2.getRoot();
        }
        if ((v0_3 != 0) && (v0_3.isAttachedToWindow())) {
            android.view.WindowManager$LayoutParams v1_1 = p2.getLayoutParams();
            if (v1_1 != null) {
                int v3_1 = p4.getAnimatedValue();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1, "null cannot be cast to non-null type kotlin.Int");
                int v3_3 = ((Integer) v3_1).intValue();
                p2.lastFixedHeight = v3_3;
                v1_1.height = v3_3;
                android.view.WindowManager v2_1 = p2.getWindowManager();
                if (v2_1 != null) {
                    v2_1.updateViewLayout(v0_3, v1_1);
                }
                return;
            } else {
                p3.cancel();
                return;
            }
        } else {
            p3.cancel();
            return;
        }
    }

    private final void applyChevronForExpanded(boolean p2)
    {
        this.isExpanded = p2;
        android.widget.ImageView v0_1 = ((com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.ImageView v0_2 = v0_1.tvExpandChevron;
            if (v0_2 != null) {
                int v2_1;
                if (p2 == 0) {
                    v2_1 = com.yunke.module_auxiliary.R$drawable.ic_drag_collapse_chevron;
                } else {
                    v2_1 = com.yunke.module_auxiliary.R$drawable.ic_drag_expand_chevron;
                }
                v0_2.setImageResource(v2_1);
            }
        }
        return;
    }

    public static synthetic void b(com.yunke.module_auxiliary.window.DragFloatingWindow p0, android.view.View p1)
    {
        com.yunke.module_auxiliary.window.DragFloatingWindow.setListener$lambda$5(p0, p1);
        return;
    }

    public static synthetic void c(androidx.constraintlayout.widget.ConstraintLayout p0, com.yunke.module_auxiliary.window.DragFloatingWindow p1)
    {
        com.yunke.module_auxiliary.window.DragFloatingWindow.onShow$lambda$15(p0, p1);
        return;
    }

    private final int clampX(int p4)
    {
        int v1_1;
        int v0_3 = com.yunke.module_auxiliary.util.DisplayUtil.getWidth(this.getContext());
        int v1_3 = ((com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding) this.getMViewBinding());
        if (v1_3 == 0) {
            v1_1 = 0;
        } else {
            int v1_0 = v1_3.getRoot();
            if (v1_0 == 0) {
            } else {
                v1_1 = v1_0.getWidth();
            }
        }
        return Math.min(Math.max(0, p4), Math.max(0, (v0_3 - v1_1)));
    }

    private final int clampY(int p4)
    {
        int v1_1;
        int v0_3 = com.yunke.module_auxiliary.util.DisplayUtil.getHeight(this.getContext());
        int v1_3 = ((com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding) this.getMViewBinding());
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

    public static synthetic void d(com.yunke.module_auxiliary.window.DragFloatingWindow p0, com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding p1, android.widget.CompoundButton p2, boolean p3)
    {
        com.yunke.module_auxiliary.window.DragFloatingWindow.setListener$lambda$9(p0, p1, p2, p3);
        return;
    }

    public static synthetic void e(androidx.constraintlayout.widget.ConstraintLayout p0, com.yunke.module_auxiliary.window.DragFloatingWindow p1, androidx.recyclerview.widget.RecyclerView p2)
    {
        com.yunke.module_auxiliary.window.DragFloatingWindow.growWindowHeightIfNeeded$lambda$14(p0, p1, p2);
        return;
    }

    public static synthetic void f(com.yunke.module_auxiliary.window.DragFloatingWindow p0, com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding p1, android.view.View p2)
    {
        com.yunke.module_auxiliary.window.DragFloatingWindow.setListener$lambda$6(p0, p1, p2);
        return;
    }

    private final void fixHeightForDrag()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = ((com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding) this.getMViewBinding());
        if (v0_1 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_2 = v0_1.getRoot();
            if (v0_2 != null) {
                android.view.WindowManager$LayoutParams v1 = this.getLayoutParams();
                if (v1 != null) {
                    if ((v1.height == -2) && (v0_2.getMeasuredHeight() > 0)) {
                        android.view.WindowManager v2_5 = kotlin.ranges.RangesKt.coerceAtMost(v0_2.getMeasuredHeight(), this.getContext().getResources().getDimensionPixelSize(com.yunke.module_auxiliary.R$dimen.drag_float_window_max_height));
                        this.lastFixedHeight = v2_5;
                        v1.height = v2_5;
                        android.view.WindowManager v2_6 = this.getWindowManager();
                        if (v2_6 != null) {
                            v2_6.updateViewLayout(v0_2, v1);
                        }
                    }
                } else {
                    return;
                }
            }
        }
        return;
    }

    public static synthetic void g(com.yunke.module_auxiliary.window.DragFloatingWindow p0, androidx.recyclerview.widget.RecyclerView p1)
    {
        com.yunke.module_auxiliary.window.DragFloatingWindow.scrollDetailExpandedToBottom$lambda$13(p0, p1);
        return;
    }

    private final void growWindowHeightIfNeeded()
    {
        if (!this.isDragging) {
            androidx.constraintlayout.widget.ConstraintLayout v0_4 = this.heightAnimator;
            androidx.recyclerview.widget.RecyclerView v1_3 = 0;
            if ((v0_4 != null) && (v0_4.isRunning() == 1)) {
                v1_3 = 1;
            }
            if (v1_3 == null) {
                androidx.constraintlayout.widget.ConstraintLayout v0_2 = ((com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding) this.getMViewBinding());
                if (v0_2 != null) {
                    androidx.constraintlayout.widget.ConstraintLayout v0_3 = v0_2.getRoot();
                    if (v0_3 != null) {
                        androidx.recyclerview.widget.RecyclerView v1_1 = ((com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding) this.getMViewBinding());
                        if (v1_1 != null) {
                            androidx.recyclerview.widget.RecyclerView v1_2 = v1_1.rvDragFloatingChat;
                            if (v1_2 != null) {
                                if (v1_2.getVisibility() == 0) {
                                    v0_3.post(new androidx.camera.core.processing.a(v0_3, 14, this, v1_2));
                                } else {
                                    return;
                                }
                            }
                        }
                    }
                }
                return;
            } else {
                return;
            }
        } else {
            return;
        }
    }

    private static final void growWindowHeightIfNeeded$lambda$14(androidx.constraintlayout.widget.ConstraintLayout p3, com.yunke.module_auxiliary.window.DragFloatingWindow p4, androidx.recyclerview.widget.RecyclerView p5)
    {
        if ((p3.isAttachedToWindow()) && (!p4.isDragging)) {
            android.view.WindowManager$LayoutParams v0_2 = p4.getLayoutParams();
            if (v0_2 != null) {
                int v1_1 = p4.getContext().getResources().getDimensionPixelSize(com.yunke.module_auxiliary.R$dimen.drag_float_window_max_height);
                if (p4.lastFixedHeight < v1_1) {
                    int v2_2 = p5.getHeight();
                    if (v2_2 > 0) {
                        int v5_1 = p5.computeVerticalScrollRange();
                        if (v5_1 > v2_2) {
                            int v5_3 = kotlin.ranges.RangesKt.coerceAtMost((p4.lastFixedHeight + (v5_1 - v2_2)), v1_1);
                            if (v5_3 > p4.lastFixedHeight) {
                                p4.lastFixedHeight = v5_3;
                                v0_2.height = v5_3;
                                android.view.WindowManager v4_1 = p4.getWindowManager();
                                if (v4_1 != null) {
                                    v4_1.updateViewLayout(p3, v0_2);
                                }
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        return;
    }

    public static synthetic boolean h(com.yunke.module_auxiliary.window.DragFloatingWindow p0, android.view.View p1, android.view.MotionEvent p2)
    {
        return com.yunke.module_auxiliary.window.DragFloatingWindow.setListener$lambda$4(p0, p1, p2);
    }

    private static final void onShow$lambda$15(androidx.constraintlayout.widget.ConstraintLayout p3, com.yunke.module_auxiliary.window.DragFloatingWindow p4)
    {
        if (p3.isAttachedToWindow()) {
            android.view.WindowManager$LayoutParams v0_1 = p4.getLayoutParams();
            if (v0_1 != null) {
                if (p3.getMeasuredHeight() > 0) {
                    int v1_3 = kotlin.ranges.RangesKt.coerceAtMost(p3.getMeasuredHeight(), p4.getContext().getResources().getDimensionPixelSize(com.yunke.module_auxiliary.R$dimen.drag_float_window_max_height));
                    p4.lastFixedHeight = v1_3;
                    v0_1.height = v1_3;
                    android.view.WindowManager v4_1 = p4.getWindowManager();
                    if (v4_1 != null) {
                        v4_1.updateViewLayout(p3, v0_1);
                    }
                    return;
                } else {
                    return;
                }
            } else {
                return;
            }
        } else {
            return;
        }
    }

    private final void refitWindowHeight()
    {
        int v0_1 = ((com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding) this.getMViewBinding());
        if (v0_1 != 0) {
            int v0_4 = v0_1.getRoot();
            if (v0_4 != 0) {
                int v1_1 = this.heightAnimator;
                if (v1_1 != 0) {
                    v1_1.cancel();
                }
                int v1_0 = this.lastFixedHeight;
                if (v1_0 <= 0) {
                    v1_0 = v0_4.getHeight();
                }
                if (v1_0 > 0) {
                    int v2_2 = this.getContext().getResources().getDimensionPixelSize(com.yunke.module_auxiliary.R$dimen.drag_float_window_max_height);
                    v0_4.measure(android.view.View$MeasureSpec.makeMeasureSpec(kotlin.ranges.RangesKt.coerceAtLeast(v0_4.getMeasuredWidth(), com.yunke.module_auxiliary.util.DisplayUtil.dip2px(this.getContext(), 1135312896)), 1073741824), android.view.View$MeasureSpec.makeMeasureSpec(v2_2, -2147483648));
                    this.animateWindowHeight(v1_0, kotlin.ranges.RangesKt.coerceAtMost(v0_4.getMeasuredHeight(), v2_2));
                } else {
                    return;
                }
            }
        }
        return;
    }

    private final void restoreContentVisibility()
    {
        android.widget.LinearLayout v0_1 = ((com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding) this.getMViewBinding());
        if (v0_1 != null) {
            if (!v0_1.switchCallAssistant.isChecked()) {
                androidx.recyclerview.widget.RecyclerView v1_10 = this.headerAdapter;
                if (v1_10 != null) {
                    v1_10.setAiAssistVisible(0);
                }
                androidx.recyclerview.widget.RecyclerView v1_0 = this.chatAdapter;
                if (v1_0 != null) {
                    v1_0.showChat(0);
                }
                if (v0_1.hsvDragTags.getVisibility() != 0) {
                    v0_1.rvDragFloatingChat.setVisibility(8);
                } else {
                    v0_1.rvDragFloatingChat.setVisibility(0);
                }
            } else {
                androidx.recyclerview.widget.RecyclerView v1_5 = this.headerAdapter;
                if (v1_5 != null) {
                    v1_5.setAiAssistVisible((this.hasFirstChat ^ 1));
                }
                androidx.recyclerview.widget.RecyclerView v1_6 = this.chatAdapter;
                if (v1_6 != null) {
                    v1_6.showChat(1);
                }
                v0_1.rvDragFloatingChat.setVisibility(0);
            }
            v0_1.rowDragActions.setVisibility(0);
            return;
        } else {
            return;
        }
    }

    private final void scrollDetailExpandedToBottom()
    {
        androidx.recyclerview.widget.RecyclerView v0_1 = ((com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding) this.getMViewBinding());
        if (v0_1 != null) {
            androidx.recyclerview.widget.RecyclerView v0_2 = v0_1.rvDragFloatingChat;
            if (v0_2 != null) {
                v0_2.post(new androidx.constraintlayout.motion.widget.a(this, v0_2, 28));
            }
        }
        return;
    }

    private static final void scrollDetailExpandedToBottom$lambda$13(com.yunke.module_auxiliary.window.DragFloatingWindow p0, androidx.recyclerview.widget.RecyclerView p1)
    {
        int v0_2;
        int v0_1 = p0.concatAdapter;
        if (v0_1 == 0) {
            v0_2 = -1;
        } else {
            v0_2 = (v0_1.getItemCount() - 1);
        }
        if (v0_2 >= 0) {
            p1.scrollToPosition(v0_2);
        }
        return;
    }

    private static final boolean setListener$lambda$4(com.yunke.module_auxiliary.window.DragFloatingWindow p3, android.view.View p4, android.view.MotionEvent p5)
    {
        int v4_0 = p5.getAction();
        float v0_0 = 0;
        if (v4_0 == 0) {
            p3.initialTouchX = p5.getRawX();
            p3.initialTouchY = p5.getRawY();
            int v4_1 = p3.getLayoutParams();
            if (v4_1 != 0) {
                p3.initialX = v4_1.x;
                p3.initialY = v4_1.y;
            }
            p3.isDragging = 0;
            p3.fixHeightForDrag();
            v0_0 = 1;
        } else {
            if (v4_0 != 1) {
                if (v4_0 == 2) {
                    int v4_4 = (p5.getRawX() - p3.initialTouchX);
                    int v5_3 = (p5.getRawY() - p3.initialTouchY);
                    if ((Math.abs(v4_4) > 1092616192) || (Math.abs(v5_3) > 1092616192)) {
                        p3.isDragging = 1;
                    }
                    if (!p3.isDragging) {
                    } else {
                        p3.updateWindowPosition(p3.clampX(((int) (((float) p3.initialX) + v4_4))), p3.clampY(((int) (((float) p3.initialY) + v5_3))));
                    }
                } else {
                    if (v4_0 != 3) {
                        return v0_0;
                    }
                }
            }
            p3.isDragging = 0;
            p3.growWindowHeightIfNeeded();
        }
        return v0_0;
    }

    private static final void setListener$lambda$5(com.yunke.module_auxiliary.window.DragFloatingWindow p2, android.view.View p3)
    {
        android.content.Context v0 = com.yunke.module_auxiliary.AuxiliaryUtil.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0, "getContext(...)");
        com.yunke.module_auxiliary.util.YunkeUtil.INSTANCE.startLanTuClueDetail(v0, p2.leadsId);
        return;
    }

    private static final void setListener$lambda$6(com.yunke.module_auxiliary.window.DragFloatingWindow p2, com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding p3, android.view.View p4)
    {
        void v2_1;
        if (!p2.isExpanded) {
            p3.viewTagDetailDivider.setVisibility(0);
            v2_1 = p2.restoreContentVisibility().applyChevronForExpanded(1);
        } else {
            p3.viewTagDetailDivider.setVisibility(8);
            p3.rvDragFloatingChat.setVisibility(8);
            p3.rowDragActions.setVisibility(8);
            v2_1 = p2.applyChevronForExpanded(0);
        }
        v2_1.refitWindowHeight();
        return;
    }

    private static final void setListener$lambda$9(com.yunke.module_auxiliary.window.DragFloatingWindow p3, com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding p4, android.widget.CompoundButton p5, boolean p6)
    {
        if (!p6) {
            int v0_2 = p3.headerAdapter;
            if (v0_2 != 0) {
                v0_2.setAiAssistVisible(0);
            }
            int v0_4 = p3.chatAdapter;
            if (v0_4 != 0) {
                v0_4.showChat(0);
            }
            if (p4.hsvDragTags.getVisibility() != 0) {
                p4.rvDragFloatingChat.setVisibility(8);
            } else {
                p4.rvDragFloatingChat.setVisibility(0);
            }
        } else {
            int v0_1 = p3.headerAdapter;
            if (v0_1 != 0) {
                v0_1.setAiAssistVisible((p3.hasFirstChat ^ 1));
            }
            int v0_3 = p3.chatAdapter;
            if (v0_3 != 0) {
                v0_3.showChat(1);
            }
            p4.rvDragFloatingChat.setVisibility(0);
            p3 = p3.scrollDetailExpandedToBottom();
        }
        Class v5_2;
        p3.refitWindowHeight();
        android.content.Context v3_1 = com.yunke.module_auxiliary.AuxiliaryUtil.getContext();
        androidx.recyclerview.widget.RecyclerView v4_5 = new android.content.Intent();
        if (!p6) {
            v5_2 = "action_asr_pause";
        } else {
            v5_2 = "action_asr_resume";
        }
        v4_5.setAction(v5_2);
        v4_5.setClass(v3_1, com.yunke.module_auxiliary.service.CallingService);
        v3_1.startForegroundService(v4_5);
        return;
    }

    public final declared_synchronized void addChat(com.yunke.module_auxiliary.bean.ChatBean p11)
    {
        try {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "chatBean");
        } catch (com.yunke.module_auxiliary.window.AuxiliaryAdapter v11_6) {
            throw v11_6;
        }
        if (((com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding) this.getMViewBinding()) != null) {
            int v1 = 0;
            if (!this.hasFirstChat) {
                this.hasFirstChat = 1;
                com.yunke.module_auxiliary.bean.ChatBean v0_2 = this.headerAdapter;
                if (v0_2 != null) {
                    v0_2.setAiAssistVisible(0);
                }
            }
            int v4 = -1;
            String v5 = 0;
            if (p11.getType() != com.yunke.module_auxiliary.bean.ChatEnum.OTHER) {
                if (!this.isSendEnd) {
                    com.yunke.module_auxiliary.bean.ChatBean v0_7 = this.mList;
                    if (v0_7 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mList");
                        v0_7 = 0;
                    }
                    com.yunke.module_auxiliary.bean.ChatBean v0_9 = v0_7.iterator();
                    while (v0_9.hasNext()) {
                        com.yunke.module_auxiliary.bean.ChatEnum v2_1 = v0_9.next();
                        int v3_2 = (v1 + 1);
                        if (v1 < 0) {
                            kotlin.collections.CollectionsKt.throwIndexOverflow();
                        }
                        if (((com.yunke.module_auxiliary.bean.ChatBean) v2_1).getType() == com.yunke.module_auxiliary.bean.ChatEnum.ME) {
                            v4 = v1;
                        }
                        v1 = v3_2;
                    }
                    if (v4 >= 0) {
                        com.yunke.module_auxiliary.bean.ChatBean v0_11 = this.mList;
                        if (v0_11 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mList");
                            v0_11 = 0;
                        }
                        if (v4 < v0_11.size()) {
                            com.yunke.module_auxiliary.bean.ChatBean v0_15 = this.mList;
                            if (v0_15 != null) {
                                v5 = v0_15;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mList");
                            }
                            ((com.yunke.module_auxiliary.bean.ChatBean) v5.get(v4)).setContent(p11.getContent());
                            com.yunke.module_auxiliary.window.AuxiliaryAdapter v11_8 = this.chatAdapter;
                            if (v11_8 != null) {
                                v11_8.notifyItemChanged(v4);
                            }
                        }
                    }
                } else {
                    this.isSendEnd = 0;
                    com.yunke.module_auxiliary.bean.ChatBean v0_20 = this.mList;
                    if (v0_20 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mList");
                        v0_20 = 0;
                    }
                    v0_20.add(p11);
                    com.yunke.module_auxiliary.window.AuxiliaryAdapter v11_9 = this.chatAdapter;
                    if (v11_9 != null) {
                        com.yunke.module_auxiliary.bean.ChatBean v0_22 = this.mList;
                        if (v0_22 != null) {
                            v5 = v0_22;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mList");
                        }
                        v11_9.notifyItemInserted((v5.size() - 1));
                    }
                }
            } else {
                com.yunke.module_auxiliary.bean.ChatBean v0_26 = this.mList;
                if (v0_26 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mList");
                    v0_26 = 0;
                }
                com.yunke.module_auxiliary.bean.ChatBean v0_28 = v0_26.iterator();
                int v3_0 = 0;
                int v6_0 = 0;
                while (v0_28.hasNext()) {
                    com.yunke.module_auxiliary.bean.ChatBean v7_0 = v0_28.next();
                    int v8 = (v3_0 + 1);
                    if (v3_0 < 0) {
                        kotlin.collections.CollectionsKt.throwIndexOverflow();
                    }
                    com.yunke.module_auxiliary.bean.ChatBean v7_1 = ((com.yunke.module_auxiliary.bean.ChatBean) v7_0);
                    if (v7_1.isNew()) {
                        v7_1.setNew(0);
                        if (v4 < 0) {
                            v4 = v3_0;
                        }
                        v6_0++;
                    }
                    v3_0 = v8;
                }
                com.yunke.module_auxiliary.bean.ChatBean v0_1 = this.mList;
                if (v0_1 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mList");
                    v0_1 = 0;
                }
                v0_1.add(p11);
                com.yunke.module_auxiliary.window.AuxiliaryAdapter v11_1 = this.mList;
                if (v11_1 != null) {
                    v5 = v11_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mList");
                }
                com.yunke.module_auxiliary.window.AuxiliaryAdapter v11_4 = (v5.size() - 1);
                if (v4 < 0) {
                    com.yunke.module_auxiliary.bean.ChatBean v0_3 = this.chatAdapter;
                    if (v0_3 != null) {
                        v0_3.notifyItemInserted(v11_4);
                    }
                } else {
                    com.yunke.module_auxiliary.bean.ChatBean v0_4 = this.chatAdapter;
                    if (v0_4 != null) {
                        v0_4.notifyItemInserted(v11_4);
                    }
                    com.yunke.module_auxiliary.window.AuxiliaryAdapter v11_5 = this.chatAdapter;
                    if (v11_5 != null) {
                        v11_5.notifyItemRangeChanged(v4, v6_0);
                    }
                }
            }
            this.scrollDetailExpandedToBottom();
            this.growWindowHeightIfNeeded();
            return;
        } else {
            return;
        }
    }

    public final declared_synchronized java.util.List getChatList()
    {
        try {
            int v1_0 = this.mList;
        } catch (Throwable v0_1) {
            throw v0_1;
        }
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mList");
            v1_0 = 0;
        }
        return new java.util.ArrayList(v1_0);
    }

    public void initData()
    {
        this.setWindow(com.yunke.module_auxiliary.util.WindowManage.dragFloating(this.getContext()));
        androidx.recyclerview.widget.RecyclerView v0_3 = ((com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding) this.getMViewBinding());
        if (v0_3 != null) {
            this.mList = new java.util.ArrayList();
            int v1_2 = new com.yunke.module_auxiliary.window.DragFloatHeaderAdapter();
            this.headerAdapter = v1_2;
            v1_2.setInfoVisible(0);
            int v1_3 = com.yunke.module_auxiliary.AuxiliaryUtil.isOpenAI();
            int v3_0 = this.headerAdapter;
            if (v3_0 != 0) {
                v3_0.setAiAssistVisible(v1_3);
            }
            int v3_1 = this.headerAdapter;
            if (v3_1 != 0) {
                v3_1.setLastFollowTime("—");
            }
            int v3_2 = this.headerAdapter;
            if (v3_2 != 0) {
                v3_2.setLastFollowContent("—");
            }
            com.yunke.module_auxiliary.util.SpaceItemDecoration v4_3 = this.mList;
            if (v4_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mList");
                v4_3 = 0;
            }
            int v3_4 = new com.yunke.module_auxiliary.window.AuxiliaryAdapter(v4_3);
            this.chatAdapter = v3_4;
            if (v1_3 == 0) {
                v3_4.showChat(0);
                v0_3.rvDragFloatingChat.setVisibility(8);
            } else {
                v3_4.showChat(1);
                v0_3.rvDragFloatingChat.setVisibility(0);
            }
            v0_3.hsvDragTags.setVisibility(8);
            v0_3.btnLeadDetail.setVisibility(8);
            v0_3.llExpandHint.setVisibility(0);
            v0_3.switchCallAssistant.setChecked(com.yunke.module_auxiliary.AuxiliaryUtil.isOpenAI());
            v0_3.switchCallAssistant.setClickable(1);
            v0_3.switchCallAssistant.setFocusable(1);
            this.applyChevronForExpanded(1);
            int v3_7 = new androidx.recyclerview.widget.RecyclerView$Adapter[2];
            com.yunke.module_auxiliary.util.SpaceItemDecoration v4_6 = this.headerAdapter;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_6);
            v3_7[0] = v4_6;
            int v2_1 = this.chatAdapter;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
            v3_7[1] = v2_1;
            this.concatAdapter = new androidx.recyclerview.widget.ConcatAdapter(v3_7);
            int v1_15 = com.yunke.module_auxiliary.util.DisplayUtil.dip2px(this.getContext(), 1090519040);
            int v2_4 = com.yunke.module_auxiliary.util.DisplayUtil.dip2px(this.getContext(), 1084227584);
            int v3_10 = com.yunke.module_auxiliary.util.DisplayUtil.dip2px(this.getContext(), 1093664768);
            v0_3.rvDragFloatingChat.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
            v0_3.rvDragFloatingChat.setAdapter(this.concatAdapter);
            v0_3.rvDragFloatingChat.setItemAnimator(0);
            v0_3.rvDragFloatingChat.addItemDecoration(new com.yunke.module_auxiliary.util.SpaceItemDecoration(v2_4, v1_15, v3_10, v1_15));
            return;
        } else {
            return;
        }
    }

    public void onDismiss()
    {
        android.animation.ValueAnimator v0 = this.heightAnimator;
        if (v0 != null) {
            v0.cancel();
        }
        return;
    }

    public void onShow()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = ((com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding) this.getMViewBinding());
        if (v0_1 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_2 = v0_1.getRoot();
            if (v0_2 != null) {
                v0_2.post(new androidx.constraintlayout.motion.widget.a(v0_2, this, 27));
            }
        }
        return;
    }

    public final void sendEnd()
    {
        this.isSendEnd = 1;
        return;
    }

    public final void setLabel(java.util.List p8)
    {
        int v0_1 = ((com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding) this.getMViewBinding());
        if (v0_1 != 0) {
            Iterable v1_2 = new android.widget.TextView[5];
            v1_2[0] = v0_1.tvTag0;
            int v4_0 = 1;
            v1_2[1] = v0_1.tvTag1;
            v1_2[2] = v0_1.tvTag2;
            v1_2[3] = v0_1.tvTag3;
            v1_2[4] = v0_1.tvTag4;
            Iterable v1_0 = kotlin.collections.CollectionsKt.listOf(v1_2);
            if ((((java.util.Collection) p8) != null) && (!((java.util.Collection) p8).isEmpty())) {
                v4_0 = 0;
            }
            if (v4_0 == 0) {
                int v4_5;
                v0_1.hsvDragTags.setVisibility(0);
                int v4_4 = ((Integer) this.carModelBgMap.get(p8.get(0)));
                if (v4_4 == 0) {
                    v4_5 = com.yunke.module_auxiliary.R$drawable.bg_car_unconfirmed;
                } else {
                    v4_5 = v4_4.intValue();
                }
                v0_1.tvTag0.setBackground(androidx.core.content.ContextCompat.getDrawable(this.getContext(), v4_5));
                int v0_5 = ((java.util.Collection) v1_0).size();
                int v4_7 = 0;
                while (v4_7 < v0_5) {
                    if (v4_7 >= p8.size()) {
                        ((android.widget.TextView) v1_0.get(v4_7)).setVisibility(8);
                    } else {
                        ((android.widget.TextView) v1_0.get(v4_7)).setText(((CharSequence) p8.get(v4_7)));
                        ((android.widget.TextView) v1_0.get(v4_7)).setVisibility(0);
                    }
                    v4_7++;
                }
                return;
            } else {
                v0_1.hsvDragTags.setVisibility(8);
                java.util.Iterator v8_2 = ((Iterable) v1_0).iterator();
                while (v8_2.hasNext()) {
                    ((android.widget.TextView) v8_2.next()).setVisibility(8);
                }
                this.refitWindowHeight();
                return;
            }
        } else {
            return;
        }
    }

    public final void setLeadsId(String p1)
    {
        this.leadsId = p1;
        return;
    }

    public void setListener()
    {
        com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding v0_1 = ((com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding) this.getMViewBinding());
        if (v0_1 != null) {
            com.kyleduo.switchbutton.SwitchButton v1_3 = this.headerAdapter;
            if (v1_3 != null) {
                v1_3.setupLastFollowContentDynamicGravity();
            }
            com.kyleduo.switchbutton.SwitchButton v1_5 = new com.valence.safe.keyboard.d(this, 2);
            v0_1.flDragHandle.setOnTouchListener(v1_5);
            v0_1.rowDragCustomer.setOnTouchListener(v1_5);
            v0_1.btnLeadDetail.setOnClickListener(new com.king.zxing.c(this, 2));
            v0_1.llExpandHint.setOnClickListener(new com.yunke.module_auxiliary.window.b(this, v0_1, 0));
            v0_1.switchCallAssistant.setOnCheckedChangeListener(new com.yunke.module_auxiliary.window.c(this, v0_1));
            return;
        } else {
            return;
        }
    }

    public final void setNumber(String p10, java.util.List p11)
    {
        this.phone = p10;
        int v0_1 = ((com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding) this.getMViewBinding());
        if (v0_1 != 0) {
            String v1_2;
            int v2 = 1;
            if ((((java.util.Collection) p11) != null) && (!((java.util.Collection) p11).isEmpty())) {
                v1_2 = 0;
            } else {
                v1_2 = 1;
            }
            if (v1_2 == null) {
                String v1_3 = this.headerAdapter;
                if (v1_3 != null) {
                    v1_3.setInfoVisible(1);
                }
                v0_1.hsvDragTags.setVisibility(0);
                v0_1.btnLeadDetail.setVisibility(0);
                v0_1.rvDragFloatingChat.setVisibility(0);
                String v11_5 = p11.iterator();
                String v1_0 = 0;
                String v4 = 0;
                String v5 = 0;
                while (v11_5.hasNext()) {
                    com.yunke.module_auxiliary.http.bean.FiledBean v6_2 = ((com.yunke.module_auxiliary.http.bean.FiledBean) v11_5.next());
                    boolean v7_2 = v6_2.getSort();
                    switch (v7_2.hashCode()) {
                        case 49:
                            if (v7_2.equals("1")) {
                                v1_0 = v6_2.getValue();
                            }
                            break;
                        case 50:
                            if (v7_2.equals("2")) {
                                v4 = v6_2.getValue();
                            }
                            break;
                        case 51:
                            if (v7_2.equals("3")) {
                                v5 = v6_2.getValue();
                            }
                            break;
                        default:
                    }
                }
                if ((v1_0 != null) && (v1_0.length() != 0)) {
                    String v11_7 = 0;
                } else {
                    v11_7 = 1;
                }
                if (v11_7 != null) {
                    v0_1.tvCustomerName.setText(com.yunke.module_auxiliary.util.YunkeUtil.INSTANCE.hidePhoneNumberSafe(p10));
                } else {
                    v0_1.tvCustomerName.setText(v1_0);
                }
                String v11_10 = this.headerAdapter;
                if (v11_10 != null) {
                    if ((v1_0 != null) && (v1_0.length() != 0)) {
                        int v0_5 = 0;
                    } else {
                        v0_5 = 1;
                    }
                    if (v0_5 != 0) {
                        v1_0 = com.yunke.module_auxiliary.util.YunkeUtil.INSTANCE.hidePhoneNumberSafe(p10);
                    }
                    v11_10.setLeadNickname(v1_0);
                }
                com.yunke.module_auxiliary.window.DragFloatHeaderAdapter v10_5 = this.headerAdapter;
                if (v10_5 != null) {
                    if ((v4 != null) && (v4.length() != 0)) {
                        int v0_8 = 0;
                    } else {
                        v0_8 = 1;
                    }
                    if (v0_8 != 0) {
                        v4 = "—";
                    }
                    v10_5.setLastFollowTime(v4);
                }
                com.yunke.module_auxiliary.window.DragFloatHeaderAdapter v10_6 = this.headerAdapter;
                if (v10_6 != null) {
                    if ((v5 != null) && (v5.length() != 0)) {
                        v2 = 0;
                    }
                    if (v2 != 0) {
                        v5 = "—";
                    }
                    v10_6.setLastFollowContent(v5);
                }
                this.refitWindowHeight();
                return;
            } else {
                com.yunke.module_auxiliary.window.DragFloatHeaderAdapter v10_1 = com.yunke.module_auxiliary.util.YunkeUtil.INSTANCE.hidePhoneNumberSafe(p10);
                v0_1.tvCustomerName.setText(v10_1);
                String v11_3 = this.headerAdapter;
                if (v11_3 != null) {
                    v11_3.setLeadNickname(v10_1);
                }
                com.yunke.module_auxiliary.window.DragFloatHeaderAdapter v10_2 = this.headerAdapter;
                if (v10_2 != null) {
                    v10_2.setInfoVisible(0);
                }
                v0_1.hsvDragTags.setVisibility(8);
                v0_1.btnLeadDetail.setVisibility(8);
                this.refitWindowHeight();
                return;
            }
        } else {
            return;
        }
    }

    public final void setTime(long p3)
    {
        android.widget.TextView v0_1 = ((com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvCallTime;
            if (v0_2 != null) {
                v0_2.setText(com.yunke.module_auxiliary.util.DateUtil.INSTANCE.basketballSecondsTimeToString2(p3));
            }
        }
        return;
    }
}
