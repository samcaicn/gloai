package com.yunke.lib_call.window;
public final class MessageWindow extends com.yunke.lib_call.window.BaseWindow {
    private String confirmText;
    private int count;
    private int countDown;
    private boolean countdownPauseBottomLayout;
    private final com.yunke.lib_call.window.MessageWindow$OnMessageListener mListener;
    private final android.os.Handler mainHandler;
    private sk0 resetDefaultLayoutParams;
    private final com.yunke.lib_call.window.MessageWindow$tickRunnable$1 tickRunnable;

    public MessageWindow(android.content.Context p1, com.yunke.lib_call.window.MessageWindow$OnMessageListener p2)
    {
        p1.getClass();
        p2.getClass();
        super(p1);
        super.mListener = p2;
        super.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        super.confirmText = "";
        super.tickRunnable = new com.yunke.lib_call.window.MessageWindow$tickRunnable$1(super);
        return;
    }

    public static final synthetic int access$getCount$p(com.yunke.lib_call.window.MessageWindow p0)
    {
        return p0.count;
    }

    public static final synthetic void access$onCountDownTick(com.yunke.lib_call.window.MessageWindow p0)
    {
        p0.onCountDownTick();
        return;
    }

    public static final synthetic void access$setCount$p(com.yunke.lib_call.window.MessageWindow p0, int p1)
    {
        p0.count = p1;
        return;
    }

    public static synthetic void c(com.yunke.lib_call.window.MessageWindow p0, android.view.View p1)
    {
        com.yunke.lib_call.window.MessageWindow.setListener$lambda$0(p0, p1);
        return;
    }

    public static synthetic void d(com.yunke.lib_call.window.MessageWindow p0, android.view.View p1)
    {
        com.yunke.lib_call.window.MessageWindow.setListener$lambda$1(p0, p1);
        return;
    }

    private final void onCountDownTick()
    {
        android.os.Handler v0_0 = this.countDown;
        if (v0_0 > null) {
            android.os.Handler v0_2 = (v0_0 - this.count);
            if (v0_2 <= null) {
                this.dismiss();
                this.mListener.onConfirm();
            } else {
                long v1_1 = ((com.yunke.module_call.databinding.WindowMessageBinding) this.getMViewBinding());
                if (v1_1 != 0) {
                    long v1_2 = v1_1.tvConfirm;
                    if (v1_2 != 0) {
                        android.content.Context v2_0 = this.confirmText;
                        long v3_1 = new StringBuilder();
                        v3_1.append(v2_0);
                        v3_1.append("(");
                        v3_1.append(v0_2);
                        v3_1.append("s)");
                        v1_2.setText(v3_1.toString());
                    }
                }
                if ((v0_2 % 2) == 0) {
                    android.content.Context v2_4 = this.getContext();
                    v2_4.getClass();
                    com.yunke.lib_common.util.AlarmEffectUtils.triggerAlarmEffect$default(com.yunke.lib_common.util.AlarmEffectUtils.INSTANCE, v2_4, 0, 2, 0);
                }
                this.mainHandler.postDelayed(this.tickRunnable, 1000);
                return;
            }
        }
        return;
    }

    private static final void setListener$lambda$0(com.yunke.lib_call.window.MessageWindow p0, android.view.View p1)
    {
        p0.dismiss();
        p0.mListener.onConfirm();
        return;
    }

    private static final void setListener$lambda$1(com.yunke.lib_call.window.MessageWindow p0, android.view.View p1)
    {
        p0.dismiss();
        p0.mListener.onReset();
        return;
    }

    public final void applyScheduledCountdownPauseLayout(String p5)
    {
        p5.getClass();
        android.widget.TextView v0_1 = ((com.yunke.module_call.databinding.WindowMessageBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvReset;
            if (v0_2 != null) {
                int v1_6 = ((com.yunke.module_call.databinding.WindowMessageBinding) this.getMViewBinding());
                if (v1_6 != 0) {
                    int v1_0 = v1_6.tvConfirm;
                    if (v1_0 != 0) {
                        v1_0.setVisibility(8);
                    }
                }
                int v2_5;
                v0_2.setVisibility(0);
                v0_2.setText(p5);
                int v5_3 = this.getContext().getResources().getDimensionPixelSize(com.yunke.lib_common.R$dimen.dp_20);
                int v2_2 = this.resetDefaultLayoutParams;
                if (v2_2 == 0) {
                    v2_5 = this.getContext().getResources().getDimensionPixelSize(com.yunke.lib_common.R$dimen.bottom_height);
                } else {
                    if (v2_2.height <= 0) {
                        v2_2 = 0;
                    }
                    if (v2_2 == 0) {
                    } else {
                        v2_5 = v2_2.height;
                    }
                }
                sk0 v3_3 = new sk0(0, v2_5);
                v3_3.i = com.yunke.module_call.R$id.tvContent;
                v3_3.q = 0;
                v3_3.s = 0;
                v3_3.topMargin = this.getContext().getResources().getDimensionPixelSize(com.yunke.lib_common.R$dimen.dp_11);
                v3_3.setMarginStart(v5_3);
                v3_3.setMarginEnd(v5_3);
                v0_2.setLayoutParams(v3_3);
                this.countdownPauseBottomLayout = 1;
            }
        }
        return;
    }

    public final com.yunke.lib_call.window.MessageWindow$OnMessageListener getMListener()
    {
        return this.mListener;
    }

    public void initData()
    {
        this.setWindow(com.yunke.lib_call.window.WindowManage.INSTANCE.translucent());
        sk0 v0_5 = ((com.yunke.module_call.databinding.WindowMessageBinding) this.getMViewBinding());
        if (v0_5 != null) {
            sk0 v0_6 = v0_5.tvReset;
            if (v0_6 != null) {
                sk0 v0_1 = v0_6.getLayoutParams();
                if ((v0_1 != null) && ((v0_1 instanceof sk0))) {
                    this.resetDefaultLayoutParams = new sk0(((sk0) v0_1));
                }
            }
        }
        return;
    }

    public void onDismiss()
    {
        this.mainHandler.removeCallbacks(this.tickRunnable);
        int v0_9 = ((com.yunke.module_call.databinding.WindowMessageBinding) this.getMViewBinding());
        if (v0_9 != 0) {
            int v0_10 = v0_9.tvContent;
            if (v0_10 != 0) {
                v0_10.setText("");
            }
        }
        this.confirmText = "";
        int v0_2 = ((com.yunke.module_call.databinding.WindowMessageBinding) this.getMViewBinding());
        if (v0_2 != 0) {
            int v0_3 = v0_2.tvConfirm;
            if (v0_3 != 0) {
                v0_3.setVisibility(0);
            }
        }
        if (this.countdownPauseBottomLayout) {
            int v0_7;
            this.countdownPauseBottomLayout = 0;
            int v0_6 = ((com.yunke.module_call.databinding.WindowMessageBinding) this.getMViewBinding());
            if (v0_6 == 0) {
                v0_7 = 0;
            } else {
                v0_7 = v0_6.tvReset;
            }
            int v2_1 = this.resetDefaultLayoutParams;
            if ((v2_1 != 0) && (v0_7 != 0)) {
                v0_7.setLayoutParams(new sk0(v2_1));
            }
            if (v0_7 != 0) {
                v0_7.setVisibility(8);
            }
        }
        return;
    }

    public void onShow()
    {
        return;
    }

    public final void setConfirmText(String p1)
    {
        p1.getClass();
        this.confirmText = p1;
        android.widget.TextView v0_2 = ((com.yunke.module_call.databinding.WindowMessageBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvConfirm;
            if (v0_3 != null) {
                v0_3.setText(p1);
            }
        }
        return;
    }

    public final void setConfirmVisible(boolean p1)
    {
        android.widget.TextView v0_2 = ((com.yunke.module_call.databinding.WindowMessageBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvConfirm;
            if (v0_3 != null) {
                int v1_1;
                if (p1 == 0) {
                    v1_1 = 8;
                } else {
                    v1_1 = 0;
                }
                v0_3.setVisibility(v1_1);
            }
        }
        return;
    }

    public final void setContent(String p1)
    {
        p1.getClass();
        android.widget.TextView v0_2 = ((com.yunke.module_call.databinding.WindowMessageBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvContent;
            if (v0_3 != null) {
                v0_3.setText(p1);
            }
        }
        return;
    }

    public final void setCountDownTimer(int p8)
    {
        this.mainHandler.removeCallbacks(this.tickRunnable);
        this.count = -1;
        this.countDown = p8;
        long v0_5 = ((com.yunke.module_call.databinding.WindowMessageBinding) this.getMViewBinding());
        if (v0_5 != 0) {
            long v0_1 = v0_5.tvConfirm;
            if (v0_1 != 0) {
                String v1_1 = this.confirmText;
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append(v1_1);
                v2_1.append("(");
                v2_1.append(p8);
                v2_1.append("s)");
                v0_1.setText(v2_1.toString());
            }
        }
        StringBuilder v2_2 = this.getContext();
        v2_2.getClass();
        com.yunke.lib_common.util.AlarmEffectUtils.triggerAlarmEffect$default(com.yunke.lib_common.util.AlarmEffectUtils.INSTANCE, v2_2, 0, 2, 0);
        this.mainHandler.postDelayed(this.tickRunnable, 1000);
        return;
    }

    public void setListener()
    {
        android.widget.TextView v0_4 = ((com.yunke.module_call.databinding.WindowMessageBinding) this.getMViewBinding());
        if (v0_4 != null) {
            android.widget.TextView v0_5 = v0_4.tvConfirm;
            if (v0_5 != null) {
                v0_5.setOnClickListener(new vk2(this, 0));
            }
        }
        android.widget.TextView v0_2 = ((com.yunke.module_call.databinding.WindowMessageBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvReset;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new vk2(this, 1));
            }
        }
        return;
    }

    public final void setResetText(String p3)
    {
        p3.getClass();
        android.widget.TextView v0_1 = ((com.yunke.module_call.databinding.WindowMessageBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvReset;
            if (v0_2 != null) {
                v0_2.setVisibility(0);
            }
        }
        android.widget.TextView v2_2 = ((com.yunke.module_call.databinding.WindowMessageBinding) this.getMViewBinding());
        if (v2_2 != null) {
            android.widget.TextView v2_3 = v2_2.tvReset;
            if (v2_3 != null) {
                v2_3.setText(p3);
            }
        }
        return;
    }

    public final void setTitleText(String p1)
    {
        p1.getClass();
        android.widget.TextView v0_2 = ((com.yunke.module_call.databinding.WindowMessageBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvTitle;
            if (v0_3 != null) {
                v0_3.setText(p1);
            }
        }
        return;
    }
}
