package com.yunke.aioutbound.view.window;
public final class VersionDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static com.yunke.aioutbound.view.window.VersionDialog e;
    public com.yunke.module_api.bean.WHBAppVersionBean a;
    public boolean b;
    public boolean c;
    public jw4 d;

    public VersionDialog(android.content.Context p1)
    {
        p1.getClass();
        super(p1);
        return;
    }

    public static String c(String p2)
    {
        if ((p2 != null) && (p2.length() != 0)) {
            if (!kotlin.text.StringsKt.V(p2, "V")) {
                return "V".concat(p2);
            } else {
                return p2;
            }
        } else {
            return "";
        }
    }

    public final void d()
    {
        boolean v0_0 = com.yunke.aioutbound.view.window.VersionDialog.e;
        if ((!v0_0) || (v0_0.isShowing() != 1)) {
            com.yunke.aioutbound.view.window.VersionDialog.e = this;
            this.show();
            return;
        } else {
            return;
        }
    }

    public final void e(com.yunke.module_api.bean.WHBAppVersionBean p5)
    {
        p5.getClass();
        this.a = p5;
        this.b = 0;
        this.c = 0;
        int v1_13 = ((com.yunke.aioutbound.databinding.DialogVersionBinding) this.getMViewBinding());
        if (v1_13 != 0) {
            int v1_14 = v1_13.tvContent;
            if (v1_14 != 0) {
                String v2_0 = p5.getDesc();
                if (v2_0 == null) {
                    v2_0 = "";
                }
                v1_14.setText(v2_0);
            }
        }
        int v1_0 = p5.getTitle();
        if ((v1_0 != 0) && (v1_0.length() != 0)) {
            int v1_3 = ((com.yunke.aioutbound.databinding.DialogVersionBinding) this.getMViewBinding());
            if (v1_3 != 0) {
                int v1_4 = v1_3.tvTips;
                if (v1_4 != 0) {
                    v1_4.setText(p5.getTitle());
                }
            }
        }
        int v1_6 = ((com.yunke.aioutbound.databinding.DialogVersionBinding) this.getMViewBinding());
        if (v1_6 != 0) {
            int v1_7 = v1_6.tvVersionOld;
            if (v1_7 != 0) {
                android.content.Context v3 = this.getContext();
                v3.getClass();
                v1_7.setText(com.yunke.aioutbound.view.window.VersionDialog.c(com.yunke.lib_common.util.AppUtil.INSTANCE.getVersionName(v3)));
            }
        }
        int v1_9 = ((com.yunke.aioutbound.databinding.DialogVersionBinding) this.getMViewBinding());
        if (v1_9 != 0) {
            int v1_10 = v1_9.tvVersionNew;
            if (v1_10 != 0) {
                v1_10.setText(com.yunke.aioutbound.view.window.VersionDialog.c(p5.getVersionName()));
            }
        }
        android.widget.Button v5_1 = p5.getForce();
        if ((v5_1 == null) || (v5_1.intValue() != 1)) {
            android.widget.Button v5_7 = ((com.yunke.aioutbound.databinding.DialogVersionBinding) this.getMViewBinding());
            if (v5_7 != null) {
                android.widget.Button v5_8 = v5_7.btCancel;
                if (v5_8 != null) {
                    v5_8.setVisibility(0);
                }
            }
            android.widget.TextView v4_5 = ((com.yunke.aioutbound.databinding.DialogVersionBinding) this.getMViewBinding());
            if (v4_5 != null) {
                android.widget.TextView v4_6 = v4_5.tvIgnoreVersion;
                if (v4_6 != null) {
                    v4_6.setVisibility(0);
                }
            }
        } else {
            android.widget.Button v5_4 = ((com.yunke.aioutbound.databinding.DialogVersionBinding) this.getMViewBinding());
            if (v5_4 != null) {
                android.widget.Button v5_5 = v5_4.btCancel;
                if (v5_5 != null) {
                    v5_5.setVisibility(8);
                }
            }
            android.widget.TextView v4_2 = ((com.yunke.aioutbound.databinding.DialogVersionBinding) this.getMViewBinding());
            if (v4_2 != null) {
                android.widget.TextView v4_3 = v4_2.tvIgnoreVersion;
                if (v4_3 != null) {
                    v4_3.setVisibility(8);
                    return;
                }
            }
        }
        return;
    }

    public final void initData()
    {
        this.setCancelable(0);
        this.setCanceledOnTouchOutside(0);
        this.setOnDismissListener(new dx(this, 10));
        iw4 v1_11 = ((com.yunke.aioutbound.databinding.DialogVersionBinding) this.getMViewBinding());
        if (v1_11 != null) {
            iw4 v1_0 = v1_11.tvIgnoreVersion;
            if (v1_0 != null) {
                int v2_3;
                int v2_1 = ((com.yunke.aioutbound.databinding.DialogVersionBinding) this.getMViewBinding());
                if (v2_1 == 0) {
                    v2_3 = 0;
                } else {
                    int v2_2 = v2_1.tvIgnoreVersion;
                    if (v2_2 == 0) {
                    } else {
                        v2_3 = v2_2.getPaintFlags();
                    }
                }
                v1_0.setPaintFlags((v2_3 | 8));
            }
        }
        iw4 v1_2 = ((com.yunke.aioutbound.databinding.DialogVersionBinding) this.getMViewBinding());
        if (v1_2 != null) {
            iw4 v1_3 = v1_2.btCancel;
            if (v1_3 != null) {
                v1_3.setOnClickListener(new iw4(this, 0));
            }
        }
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.DialogVersionBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.btConfirm;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new iw4(this, 1));
            }
        }
        android.widget.TextView v0_5 = ((com.yunke.aioutbound.databinding.DialogVersionBinding) this.getMViewBinding());
        if (v0_5 != null) {
            android.widget.TextView v0_6 = v0_5.tvIgnoreVersion;
            if (v0_6 != null) {
                v0_6.setOnClickListener(new iw4(this, 2));
            }
        }
        return;
    }
}
