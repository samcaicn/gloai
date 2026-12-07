package com.yunke.lib_call.window;
public final class DialWindow extends com.yunke.lib_call.window.BaseWindow {
    private com.yunke.lib_call.window.DialWindow$OnClickListener mListener;

    public DialWindow(android.content.Context p1)
    {
        p1.getClass();
        super(p1);
        return;
    }

    public static synthetic void c(com.yunke.lib_call.window.DialWindow p0, android.view.View p1)
    {
        com.yunke.lib_call.window.DialWindow.setListener$lambda$0(p0, p1);
        return;
    }

    public static synthetic void d(com.yunke.lib_call.window.DialWindow p0, android.view.View p1)
    {
        com.yunke.lib_call.window.DialWindow.setListener$lambda$1(p0, p1);
        return;
    }

    private final void jumpAICall()
    {
        this.dismiss();
        com.yunke.lib_call.window.DialWindow$OnClickListener v0_1 = this.mListener;
        if (v0_1 != null) {
            v0_1.onClick();
        }
        return;
    }

    private static final void setListener$lambda$0(com.yunke.lib_call.window.DialWindow p0, android.view.View p1)
    {
        p0.jumpAICall();
        return;
    }

    private static final void setListener$lambda$1(com.yunke.lib_call.window.DialWindow p3, android.view.View p4)
    {
        q40.H(2, "action_call_end", 0, "ACTION_CALL_END=拨号窗口,手动点击");
        p3.dismiss();
        return;
    }

    public void initData()
    {
        return;
    }

    public void onDismiss()
    {
        return;
    }

    public void onShow()
    {
        return;
    }

    public final void setData(String p3, com.yunke.lib_call.window.DialWindow$OnClickListener p4)
    {
        p3.getClass();
        p4.getClass();
        this.mListener = p4;
        p4 = p70.a;
        String v4_1 = 0;
        tm2 v0_4 = p70.j(0);
        if (v0_4 != null) {
            v4_1 = v0_4.getCustomerName();
        }
        String v4_2 = y60.e(v4_1);
        if (p3.length() != 0) {
            tm2 v0_2 = ((com.yunke.module_call.databinding.WindowDialBinding) this.getMViewBinding());
            if (v0_2 != null) {
                tm2 v0_3 = v0_2.tvName;
                if (v0_3 != null) {
                    String v4_3 = tm2.L(v4_2);
                    if (v4_3.length() == 0) {
                        v4_3 = tm2.L(p3);
                    }
                    v0_3.setText(v4_3);
                }
            }
            String v4_5 = ((com.yunke.module_call.databinding.WindowDialBinding) this.getMViewBinding());
            if (v4_5 != null) {
                String v4_6 = v4_5.tvPhoneNum;
                if (v4_6 != null) {
                    v4_6.setText(tm2.L(p3));
                }
            }
            android.widget.TextView v2_2 = ((com.yunke.module_call.databinding.WindowDialBinding) this.getMViewBinding());
            if (v2_2 != null) {
                android.widget.TextView v2_3 = v2_2.tvRiskWarning;
                if (v2_3 != null) {
                    int v3_3;
                    if (!tm2.N()) {
                        v3_3 = 0;
                    } else {
                        v3_3 = 8;
                    }
                    v2_3.setVisibility(v3_3);
                }
            }
        }
        return;
    }

    public void setListener()
    {
        android.widget.TextView v0_4 = ((com.yunke.module_call.databinding.WindowDialBinding) this.getMViewBinding());
        if (v0_4 != null) {
            android.widget.TextView v0_5 = v0_4.tvBack;
            if (v0_5 != null) {
                v0_5.setOnClickListener(new g51(this, 0));
            }
        }
        android.widget.TextView v0_2 = ((com.yunke.module_call.databinding.WindowDialBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvHangUp;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new g51(this, 1));
            }
        }
        return;
    }
}
