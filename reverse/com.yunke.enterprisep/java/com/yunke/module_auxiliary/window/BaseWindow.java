package com.yunke.module_auxiliary.window;
public abstract class BaseWindow extends android.app.AlertDialog {
    private final String TAG;
    private android.view.WindowManager$LayoutParams mLayoutParams;
    private androidx.viewbinding.ViewBinding mViewBinding;
    private android.view.WindowManager mWindowManager;

    public BaseWindow(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.TAG = "BaseWindowLog";
        super.mViewBinding = super.getViewBinding();
        android.view.WindowManager v2_1 = p2.getSystemService("window");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1, "null cannot be cast to non-null type android.view.WindowManager");
        super.mWindowManager = ((android.view.WindowManager) v2_1);
        super.initData();
        super.setListener();
        return;
    }

    private final androidx.viewbinding.ViewBinding getViewBinding()
    {
        androidx.viewbinding.ViewBinding v0_5 = this.getClass().getGenericSuperclass();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_5, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        androidx.viewbinding.ViewBinding v0_1 = ((reflect.ParameterizedType) v0_5).getActualTypeArguments()[0];
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1, "null cannot be cast to non-null type java.lang.Class<VB of com.yunke.module_auxiliary.window.BaseWindow>");
        androidx.viewbinding.ViewBinding v0_2 = ((Class) v0_1);
        android.view.LayoutInflater v3_0 = new Class[1];
        v3_0[0] = android.view.LayoutInflater;
        androidx.viewbinding.ViewBinding v0_3 = v0_2.getMethod("inflate", v3_0);
        Object[] v2_2 = new Object[1];
        v2_2[0] = this.getLayoutInflater();
        androidx.viewbinding.ViewBinding v0_4 = v0_3.invoke(0, v2_2);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4, "null cannot be cast to non-null type VB of com.yunke.module_auxiliary.window.BaseWindow");
        return ((androidx.viewbinding.ViewBinding) v0_4);
    }

    public void dismiss()
    {
        try {
            android.view.View v1_0 = this.mViewBinding;
        } catch (android.view.WindowManager v0_4) {
            v0_4.printStackTrace();
            return;
        }
        if (v1_0 == null) {
            return;
        } else {
            android.view.View v1_1 = v1_0.getRoot();
            if (v1_1 == null) {
                return;
            } else {
                String v2 = this.TAG;
                boolean v3 = v1_1.isAttachedToWindow();
                StringBuilder v4_0 = new StringBuilder("dismiss  isAttachedToWindow=");
                v4_0.append(v3);
                com.yunke.module_auxiliary.util.LogUtil.i(v2, v4_0.toString());
                if (!v1_1.isAttachedToWindow()) {
                    return;
                } else {
                    this.onDismiss();
                    android.view.WindowManager v0_3 = this.mWindowManager;
                    if (v0_3 == null) {
                        return;
                    } else {
                        v0_3.removeView(v1_1);
                        return;
                    }
                }
            }
        }
    }

    public final android.view.WindowManager$LayoutParams getLayoutParams()
    {
        return this.mLayoutParams;
    }

    public final androidx.viewbinding.ViewBinding getMViewBinding()
    {
        return this.mViewBinding;
    }

    public final String getTAG()
    {
        return this.TAG;
    }

    public final android.view.WindowManager getWindowManager()
    {
        return this.mWindowManager;
    }

    public abstract void initData();

    public abstract void onDismiss();

    public abstract void onShow();

    public abstract void setListener();

    public final void setMViewBinding(androidx.viewbinding.ViewBinding p1)
    {
        this.mViewBinding = p1;
        return;
    }

    public final void setWindow(android.view.WindowManager$LayoutParams p1)
    {
        this.mLayoutParams = p1;
        return;
    }

    public void show()
    {
        try {
            android.view.View v1_0 = this.mViewBinding;
        } catch (android.view.WindowManager v0_9) {
            v0_9.printStackTrace();
            return;
        }
        if (v1_0 == null) {
            return;
        } else {
            android.view.View v1_1 = v1_0.getRoot();
            if (v1_1 == null) {
                return;
            } else {
                android.view.WindowManager$LayoutParams v2_2 = this.TAG;
                boolean v3 = v1_1.isAttachedToWindow();
                StringBuilder v4_0 = new StringBuilder("show  isAttachedToWindow=");
                v4_0.append(v3);
                com.yunke.module_auxiliary.util.LogUtil.i(v2_2, v4_0.toString());
                if (v1_1.isAttachedToWindow()) {
                    return;
                } else {
                    if (this.mLayoutParams == null) {
                        this.mLayoutParams = com.yunke.module_auxiliary.util.WindowManage.fullScreen();
                    }
                    if (v1_1.getParent() != null) {
                        android.view.WindowManager v0_6 = v1_1.getParent();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_6, "null cannot be cast to non-null type android.view.ViewGroup");
                        ((android.view.ViewGroup) v0_6).removeView(v1_1);
                    }
                    android.view.WindowManager v0_8 = this.mWindowManager;
                    if (v0_8 != null) {
                        v0_8.addView(v1_1, this.mLayoutParams);
                    }
                    this.onShow();
                    return;
                }
            }
        }
    }

    public final void updateWindowPosition(int p2, int p3)
    {
        android.view.WindowManager$LayoutParams v0 = this.mLayoutParams;
        if (v0 != null) {
            v0.x = p2;
            v0.y = p3;
            android.view.WindowManager v2_1 = this.mWindowManager;
            if (v2_1 != null) {
                int v3_1;
                int v3_2 = this.mViewBinding;
                if (v3_2 == 0) {
                    v3_1 = 0;
                } else {
                    v3_1 = v3_2.getRoot();
                }
                v2_1.updateViewLayout(v3_1, v0);
            }
        }
        return;
    }
}
