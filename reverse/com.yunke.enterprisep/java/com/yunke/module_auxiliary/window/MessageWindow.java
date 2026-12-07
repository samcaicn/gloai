package com.yunke.module_auxiliary.window;
public final class MessageWindow extends com.yunke.module_auxiliary.window.BaseWindow {
    private final com.yunke.module_auxiliary.window.MessageWindow$OnMessageListener mListener;

    public MessageWindow(android.content.Context p2, com.yunke.module_auxiliary.window.MessageWindow$OnMessageListener p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "mListener");
        super(p2);
        super.mListener = p3;
        return;
    }

    public static synthetic kotlin.Unit a(com.yunke.module_auxiliary.window.MessageWindow p0)
    {
        return com.yunke.module_auxiliary.window.MessageWindow.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit b(com.yunke.module_auxiliary.window.MessageWindow p0)
    {
        return com.yunke.module_auxiliary.window.MessageWindow.setListener$lambda$1(p0);
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.module_auxiliary.window.MessageWindow p0)
    {
        p0.dismiss();
        p0.mListener.onConfirm();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.module_auxiliary.window.MessageWindow p0)
    {
        p0.dismiss();
        p0.mListener.onReset();
        return kotlin.Unit.INSTANCE;
    }

    public final com.yunke.module_auxiliary.window.MessageWindow$OnMessageListener getMListener()
    {
        return this.mListener;
    }

    public void initData()
    {
        this.setWindow(com.yunke.module_auxiliary.util.WindowManage.translucent());
        return;
    }

    public void onDismiss()
    {
        android.widget.TextView v0_1 = ((com.yunke.module_auxiliary.databinding.WindowMessageBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvContent;
            if (v0_2 != null) {
                v0_2.setText("");
            }
        }
        return;
    }

    public void onShow()
    {
        return;
    }

    public final void setConfirmText(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        android.widget.TextView v0_2 = ((com.yunke.module_auxiliary.databinding.WindowMessageBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvConfirm;
            if (v0_3 != null) {
                v0_3.setText(p2);
            }
        }
        return;
    }

    public final void setContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        android.widget.TextView v0_2 = ((com.yunke.module_auxiliary.databinding.WindowMessageBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvContent;
            if (v0_3 != null) {
                v0_3.setText(p2);
            }
        }
        return;
    }

    public void setListener()
    {
        com.yunke.module_auxiliary.window.d v0_6;
        com.yunke.module_auxiliary.window.d v0_5 = ((com.yunke.module_auxiliary.databinding.WindowMessageBinding) this.getMViewBinding());
        android.widget.TextView v1 = 0;
        if (v0_5 == null) {
            v0_6 = 0;
        } else {
            v0_6 = v0_5.tvConfirm;
        }
        com.yunke.module_auxiliary.util.ViewClick.setOnTouchListener(v0_6, new com.yunke.module_auxiliary.window.d(this, 0));
        com.yunke.module_auxiliary.window.d v0_2 = ((com.yunke.module_auxiliary.databinding.WindowMessageBinding) this.getMViewBinding());
        if (v0_2 != null) {
            v1 = v0_2.tvReset;
        }
        com.yunke.module_auxiliary.util.ViewClick.setOnTouchListener(v1, new com.yunke.module_auxiliary.window.d(this, 1));
        return;
    }

    public final void setResetText(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        android.widget.TextView v0_5 = ((com.yunke.module_auxiliary.databinding.WindowMessageBinding) this.getMViewBinding());
        if (v0_5 != null) {
            android.widget.TextView v0_6 = v0_5.tvReset;
            if (v0_6 != null) {
                v0_6.setVisibility(0);
            }
        }
        android.widget.TextView v0_2 = ((com.yunke.module_auxiliary.databinding.WindowMessageBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvReset;
            if (v0_3 != null) {
                v0_3.setText(p3);
            }
        }
        return;
    }
}
