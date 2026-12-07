package com.yunke.module_base.view.dialog;
public abstract class BaseDialog extends android.app.AlertDialog {
    private androidx.viewbinding.ViewBinding mViewBinding;
    private Integer themeResId;

    public BaseDialog(android.content.Context p2)
    {
        p2.getClass();
        this(p2, 0);
        return;
    }

    public BaseDialog(android.content.Context p1, int p2)
    {
        p1.getClass();
        super(p1, p2);
        super.themeResId = Integer.valueOf(p2);
        return;
    }

    public static synthetic void a(android.view.View p0, com.yunke.module_base.view.dialog.BaseDialog p1, int p2)
    {
        com.yunke.module_base.view.dialog.BaseDialog.applyBottomSystemBarInset$lambda$1(p0, p1, p2);
        return;
    }

    private final void applyBottomSystemBarInset()
    {
        android.view.View v0 = this.getInsetContentView();
        if (v0 != null) {
            int v1 = v0.getPaddingBottom();
            cx4.u(v0, new jn(v0, this, v1));
            v0.post(new ln(v0, this, v1, 0));
            ax4.c(v0);
            return;
        } else {
            return;
        }
    }

    private static final void applyBottomSystemBarInset$applyInset(com.yunke.module_base.view.dialog.BaseDialog p1, android.view.View p2, int p3, r15 p4)
    {
        int v4_1;
        if (p4 == 0) {
            v4_1 = 0;
        } else {
            int v4_4 = p4.a.g(7);
            if (v4_4 == 0) {
            } else {
                v4_1 = v4_4.d;
            }
        }
        if (v4_1 <= 0) {
            v4_1 = p1.getNavigationBarHeight();
        }
        p2.setPadding(p2.getPaddingLeft(), p2.getPaddingTop(), p2.getPaddingRight(), (p3 + v4_1));
        return;
    }

    private static final r15 applyBottomSystemBarInset$lambda$0(com.yunke.module_base.view.dialog.BaseDialog p0, android.view.View p1, int p2, android.view.View p3, r15 p4)
    {
        p3.getClass();
        p4.getClass();
        com.yunke.module_base.view.dialog.BaseDialog.applyBottomSystemBarInset$applyInset(p0, p1, p2, p4);
        return p4;
    }

    private static final void applyBottomSystemBarInset$lambda$1(android.view.View p1, com.yunke.module_base.view.dialog.BaseDialog p2, int p3)
    {
        com.yunke.module_base.view.dialog.BaseDialog.applyBottomSystemBarInset$applyInset(p2, p1, p3, dx4.a(p1));
        return;
    }

    public static synthetic r15 b(com.yunke.module_base.view.dialog.BaseDialog p0, android.view.View p1, int p2, android.view.View p3, r15 p4)
    {
        return com.yunke.module_base.view.dialog.BaseDialog.applyBottomSystemBarInset$lambda$0(p0, p1, p2, p3, p4);
    }

    private final int getNavigationBarHeight()
    {
        int v4_3 = this.getContext().getResources();
        int v0_4 = v4_3.getIdentifier("config_showNavigationBar", "bool", "android");
        if ((v0_4 != 0) && (v4_3.getBoolean(v0_4))) {
            int v0_2 = v4_3.getIdentifier("navigation_bar_height", "dimen", "android");
            if (v0_2 != 0) {
                return v4_3.getDimensionPixelSize(v0_2);
            }
        }
        return 0;
    }

    private final androidx.viewbinding.ViewBinding getViewBinding()
    {
        reflect.Method v0_3 = this.getClass().getGenericSuperclass();
        v0_3.getClass();
        reflect.Method v0_6 = ((reflect.ParameterizedType) v0_3).getActualTypeArguments()[0];
        v0_6.getClass();
        androidx.viewbinding.ViewBinding v3_3 = ((Class) v0_6).getMethod("inflate", new Class[] {android.view.LayoutInflater})).invoke(0, new Object[] {this.getLayoutInflater()}));
        v3_3.getClass();
        return ((androidx.viewbinding.ViewBinding) v3_3);
    }

    public android.view.View getInsetContentView()
    {
        android.view.View v0_0 = this.getMViewBinding();
        if (v0_0 != null) {
            android.view.View v0_1 = v0_0.getRoot();
            if (v0_1 != null) {
                android.view.View v5_3 = this.getContext().getResources().getIdentifier("contentLayout", "id", this.getContext().getPackageName());
                if (v5_3 != null) {
                    return v0_1.findViewById(v5_3);
                }
            }
        }
        return 0;
    }

    public androidx.viewbinding.ViewBinding getMViewBinding()
    {
        return this.mViewBinding;
    }

    public abstract void initData();

    public void onBackPressed()
    {
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        int v2_4 = this.getWindow();
        if (v2_4 != 0) {
            v2_4.setBackgroundDrawableResource(17170445);
        }
        int v2_7 = this.getWindow();
        if (v2_7 != 0) {
            v2_7.clearFlags(131072);
        }
        this.setCanceledOnTouchOutside(1);
        this.setMViewBinding(this.getViewBinding());
        int v2_3 = this.getMViewBinding();
        v2_3.getClass();
        this.setContentView(v2_3.getRoot());
        int v0_0 = this.themeResId;
        if ((v0_0 != 0) && (com.yunke.module_base.R$style.FullScreenDialogTheme == v0_0.intValue())) {
            this.setupFullScreenWindow();
        }
        this.initData();
        return;
    }

    public void setMViewBinding(androidx.viewbinding.ViewBinding p1)
    {
        this.mViewBinding = p1;
        return;
    }

    public final void setWindow()
    {
        super.show();
        android.view.Window v0 = this.getWindow();
        if (v0 != null) {
            int v1_0;
            int v1_1 = this.getWindow();
            if (v1_1 == 0) {
                v1_0 = 0;
            } else {
                v1_0 = v1_1.getAttributes();
                if (v1_0 == 0) {
                } else {
                    v1_0.width = ((com.yunke.lib_common.util.DisplayUtil.getWidth(this.getContext()) * 300) / 375);
                }
            }
            v0.setAttributes(v1_0);
        }
        return;
    }

    public final void setupFullScreenWindow()
    {
        android.view.Window v0 = this.getWindow();
        if (v0 != null) {
            if (android.os.Build$VERSION.SDK_INT < 30) {
                int v1_4 = v0.getDecorView();
                v1_4.setSystemUiVisibility((v1_4.getSystemUiVisibility() | 1792));
            } else {
                z05.a(v0, 0);
            }
            v0.setBackgroundDrawableResource(17170445);
            v0.setStatusBarColor(0);
            v0.setNavigationBarColor(0);
            v0.addFlags(512);
            int v1_2 = v0.getAttributes();
            if (v1_2 == 0) {
                v1_2 = 0;
            } else {
                v1_2.width = -1;
                v1_2.height = -1;
            }
            v0.setAttributes(v1_2);
        }
        this.applyBottomSystemBarInset();
        return;
    }
}
