package com.yunke.auxiliary.window;
public final class MessageWindow extends com.yunke.auxiliary.window.BaseWindow {
    private final com.yunke.auxiliary.window.MessageWindow$OnMessageListener mListener;

    public static synthetic kotlin.Unit $r8$lambda$J5AKnHZVdtOKwXgHWRwVSTvfSxg(com.yunke.auxiliary.window.MessageWindow p0)
    {
        return com.yunke.auxiliary.window.MessageWindow.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit $r8$lambda$UkNK4lQdVdNb1Yg46p7hbWNEx7o(com.yunke.auxiliary.window.MessageWindow p0)
    {
        return com.yunke.auxiliary.window.MessageWindow.setListener$lambda$1(p0);
    }

    public MessageWindow(android.content.Context p2, com.yunke.auxiliary.window.MessageWindow$OnMessageListener p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "mListener");
        super(p2);
        super.mListener = p3;
        return;
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.auxiliary.window.MessageWindow p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.dismiss();
        p1.mListener.onConfirm();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.auxiliary.window.MessageWindow p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.dismiss();
        p1.mListener.onReset();
        return kotlin.Unit.INSTANCE;
    }

    public final com.yunke.auxiliary.window.MessageWindow$OnMessageListener getMListener()
    {
        return this.mListener;
    }

    public void initData()
    {
        this.setWindow(com.yunke.auxiliary.util.WindowManage.translucent());
        return;
    }

    public void onDismiss()
    {
        android.widget.TextView v0_1 = ((com.yunke.auxiliary.databinding.WindowMessageBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvContent;
            if (v0_2 != null) {
                v0_2.setText(((CharSequence) ""));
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
        android.widget.TextView v0_2 = ((com.yunke.auxiliary.databinding.WindowMessageBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvConfirm;
            if (v0_3 != null) {
                v0_3.setText(((CharSequence) p2));
            }
        }
        return;
    }

    public final void setContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        android.widget.TextView v0_2 = ((com.yunke.auxiliary.databinding.WindowMessageBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvContent;
            if (v0_3 != null) {
                v0_3.setText(((CharSequence) p2));
            }
        }
        return;
    }

    public void setListener()
    {
        com.yunke.auxiliary.window.MessageWindow$$ExternalSyntheticLambda1 v0_6;
        com.yunke.auxiliary.window.MessageWindow$$ExternalSyntheticLambda1 v0_5 = ((com.yunke.auxiliary.databinding.WindowMessageBinding) this.getMViewBinding());
        android.view.View v1_0 = 0;
        if (v0_5 == null) {
            v0_6 = 0;
        } else {
            v0_6 = v0_5.tvConfirm;
        }
        com.yunke.auxiliary.util.ViewClick.setOnTouchListener(((android.view.View) v0_6), new com.yunke.auxiliary.window.MessageWindow$$ExternalSyntheticLambda0(this));
        com.yunke.auxiliary.window.MessageWindow$$ExternalSyntheticLambda1 v0_2 = ((com.yunke.auxiliary.databinding.WindowMessageBinding) this.getMViewBinding());
        if (v0_2 != null) {
            v1_0 = v0_2.tvReset;
        }
        com.yunke.auxiliary.util.ViewClick.setOnTouchListener(((android.view.View) v1_0), new com.yunke.auxiliary.window.MessageWindow$$ExternalSyntheticLambda1(this));
        return;
    }

    public final void setResetText(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        android.widget.TextView v0_5 = ((com.yunke.auxiliary.databinding.WindowMessageBinding) this.getMViewBinding());
        if (v0_5 != null) {
            android.widget.TextView v0_6 = v0_5.tvReset;
            if (v0_6 != null) {
                v0_6.setVisibility(0);
            }
        }
        android.widget.TextView v0_2 = ((com.yunke.auxiliary.databinding.WindowMessageBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvReset;
            if (v0_3 != null) {
                v0_3.setText(((CharSequence) p3));
            }
        }
        return;
    }
}
