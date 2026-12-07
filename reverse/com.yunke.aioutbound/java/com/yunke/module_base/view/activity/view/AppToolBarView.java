package com.yunke.module_base.view.activity.view;
public final class AppToolBarView extends androidx.constraintlayout.widget.ConstraintLayout {
    private android.content.Context mContext;
    private com.yunke.module_base.databinding.AppTitleLayoutBinding viewBinding;

    public AppToolBarView(android.content.Context p2)
    {
        p2.getClass();
        this(p2, 0);
        return;
    }

    public AppToolBarView(android.content.Context p2, android.util.AttributeSet p3)
    {
        p2.getClass();
        this(p2, p3, 0);
        return;
    }

    public AppToolBarView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        p1.getClass();
        super(p1, p2, p3);
        super.mContext = p1;
        super.init(p1, p2, p3);
        return;
    }

    private final void init(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        this.viewBinding = com.yunke.module_base.databinding.AppTitleLayoutBinding.bind(android.view.LayoutInflater.from(p1).inflate(com.yunke.module_base.R$layout.app_title_layout, this));
        return;
    }

    public static synthetic void setMenuText$default(com.yunke.module_base.view.activity.view.AppToolBarView p1, String p2, Integer p3, Integer p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        p1.setMenuText(p2, p3, p4);
        return;
    }

    public final void setAddListener(com.yunke.lib_common.listener.OnClickAnimatorListener p1)
    {
        p1.getClass();
        android.widget.ImageButton v0_1 = this.viewBinding;
        if (v0_1 != null) {
            android.widget.ImageButton v0_2 = v0_1.ibAdd;
            if (v0_2 != null) {
                v0_2.setOnTouchListener(p1);
            }
        }
        return;
    }

    public final void setAddResource(Integer p1)
    {
        android.widget.ImageButton v0_1 = this.viewBinding;
        if (p1 != 0) {
            if (v0_1 != null) {
                android.widget.ImageButton v0_2 = v0_1.ibAdd;
                if (v0_2 != null) {
                    v0_2.setImageResource(p1.intValue());
                }
            }
        } else {
            if (v0_1 != null) {
                android.widget.ImageButton v0_3 = v0_1.ibAdd;
                if (v0_3 != null) {
                    v0_3.setVisibility(8);
                    return;
                }
            }
        }
        return;
    }

    public final void setBackListener(com.yunke.lib_common.listener.OnClickAnimatorListener p1)
    {
        p1.getClass();
        android.widget.ImageButton v0_1 = this.viewBinding;
        if (v0_1 != null) {
            android.widget.ImageButton v0_2 = v0_1.ibBack;
            if (v0_2 != null) {
                v0_2.setOnTouchListener(p1);
            }
        }
        return;
    }

    public final void setBackVisibility(int p1)
    {
        android.widget.ImageButton v0_1 = this.viewBinding;
        if (v0_1 != null) {
            android.widget.ImageButton v0_2 = v0_1.ibBack;
            if (v0_2 != null) {
                v0_2.setVisibility(p1);
            }
        }
        return;
    }

    public final void setMenuEndIcon(Integer p2)
    {
        android.widget.TextView v1_1 = this.viewBinding;
        if (v1_1 != null) {
            android.widget.TextView v1_2 = v1_1.tvMenu;
            if (v1_2 != null) {
                int v2_1;
                if (p2 == 0) {
                    v2_1 = 0;
                } else {
                    v2_1 = p2.intValue();
                }
                v1_2.setCompoundDrawablesWithIntrinsicBounds(0, 0, v2_1, 0);
            }
        }
        return;
    }

    public final void setMenuLayoutVisibility(int p1)
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = this.viewBinding;
        if (v0_1 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_2 = v0_1.clMenu;
            if (v0_2 != null) {
                v0_2.setVisibility(p1);
            }
        }
        return;
    }

    public final void setMenuListener(com.yunke.lib_common.listener.OnClickAnimatorListener p1)
    {
        p1.getClass();
        android.widget.TextView v0_1 = this.viewBinding;
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvMenu;
            if (v0_2 != null) {
                v0_2.setOnTouchListener(p1);
            }
        }
        return;
    }

    public final void setMenuText(String p3, Integer p4, Integer p5)
    {
        p3.getClass();
        android.content.Context v0_0 = this.viewBinding;
        if (v0_0 != null) {
            android.content.Context v0_4 = v0_0.tvMenu;
            if (v0_4 != null) {
                v0_4.setVisibility(0);
            }
        }
        android.content.Context v0_5 = this.viewBinding;
        if (v0_5 != null) {
            android.content.Context v0_6 = v0_5.clMenu;
            if (v0_6 != null) {
                v0_6.setVisibility(8);
            }
        }
        if (p4 != null) {
            android.content.Context v0_1 = this.viewBinding;
            if (v0_1 != null) {
                android.content.Context v0_2 = v0_1.tvMenu;
                if (v0_2 != null) {
                    v0_2.setTextColor(fn0.a(this.mContext, p4.intValue()));
                }
            }
        }
        if (p5 != null) {
            android.widget.TextView v4_3 = this.viewBinding;
            if (v4_3 != null) {
                android.widget.TextView v4_4 = v4_3.tvMenu;
                if (v4_4 != null) {
                    v4_4.setBackground(en0.b(this.mContext, p5.intValue()));
                }
            }
        }
        android.widget.TextView v2_1 = this.viewBinding;
        if (v2_1 != null) {
            android.widget.TextView v2_2 = v2_1.tvMenu;
            if (v2_2 != null) {
                v2_2.setText(p3);
            }
        }
        return;
    }

    public final void setSettingListener(com.yunke.lib_common.listener.OnClickAnimatorListener p1)
    {
        p1.getClass();
        android.widget.ImageButton v0_1 = this.viewBinding;
        if (v0_1 != null) {
            android.widget.ImageButton v0_2 = v0_1.ibSetting;
            if (v0_2 != null) {
                v0_2.setOnTouchListener(p1);
            }
        }
        return;
    }

    public final void setSettingResource(Integer p3)
    {
        android.widget.ImageButton v0_0 = this.viewBinding;
        if (p3 != 0) {
            if (v0_0 != null) {
                android.widget.ImageButton v0_1 = v0_0.ibSetting;
                if (v0_1 != null) {
                    v0_1.setVisibility(0);
                }
            }
            android.widget.ImageButton v2_2 = this.viewBinding;
            if (v2_2 != null) {
                android.widget.ImageButton v2_3 = v2_2.ibSetting;
                if (v2_3 != null) {
                    v2_3.setImageResource(p3.intValue());
                }
            }
        } else {
            if (v0_0 != null) {
                android.widget.ImageButton v2_1 = v0_0.ibSetting;
                if (v2_1 != null) {
                    v2_1.setVisibility(8);
                    return;
                }
            }
        }
        return;
    }

    public final void setTitleText(String p2)
    {
        p2.getClass();
        this.setTitleText(p2, 0);
        return;
    }

    public final void setTitleText(String p3, Integer p4)
    {
        p3.getClass();
        if (p4 != 0) {
            android.widget.TextView v0_0 = this.viewBinding;
            if (v0_0 != null) {
                android.widget.TextView v0_1 = v0_0.tvTitle;
                if (v0_1 != null) {
                    v0_1.setTextColor(fn0.a(this.mContext, p4.intValue()));
                }
            }
        }
        android.widget.TextView v2_1 = this.viewBinding;
        if (v2_1 != null) {
            android.widget.TextView v2_2 = v2_1.tvTitle;
            if (v2_2 != null) {
                v2_2.setText(p3);
            }
        }
        return;
    }
}
