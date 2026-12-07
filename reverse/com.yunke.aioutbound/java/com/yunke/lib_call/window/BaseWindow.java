package com.yunke.lib_call.window;
public abstract class BaseWindow extends android.app.AlertDialog {
    private final String TAG;
    private volatile boolean mAddedToWindow;
    private android.view.WindowManager$LayoutParams mLayoutParams;
    private androidx.viewbinding.ViewBinding mViewBinding;
    private android.view.WindowManager mWindowManager;

    public BaseWindow(android.content.Context p2)
    {
        p2.getClass();
        super(p2);
        super.TAG = "BaseWindowLog";
        super.mViewBinding = super.getViewBinding();
        android.view.WindowManager v2_2 = p2.getSystemService("window");
        v2_2.getClass();
        super.mWindowManager = ((android.view.WindowManager) v2_2);
        super.initData();
        super.setListener();
        return;
    }

    public static synthetic void a(com.yunke.lib_call.window.BaseWindow p0)
    {
        com.yunke.lib_call.window.BaseWindow.dismiss$lambda$0(p0);
        return;
    }

    public static synthetic void b(com.yunke.lib_call.window.BaseWindow p0)
    {
        com.yunke.lib_call.window.BaseWindow.show$lambda$0(p0);
        return;
    }

    private static final void dismiss$lambda$0(com.yunke.lib_call.window.BaseWindow p0)
    {
        p0.dismiss();
        return;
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

    private final void logSlowWindowOp(String p3, long p4)
    {
        long v0_1 = (android.os.SystemClock.elapsedRealtime() - p4);
        if (v0_1 >= 50) {
            String v4_3 = this.TAG;
            String v2_1 = this.getClass().getSimpleName();
            StringBuilder v5_1 = new StringBuilder();
            v5_1.append(p3);
            v5_1.append(" 耗时 ");
            v5_1.append(v0_1);
            v5_1.append("ms ");
            ec4.t(v5_1, v2_1, v4_3);
        }
        return;
    }

    private static final void show$lambda$0(com.yunke.lib_call.window.BaseWindow p0)
    {
        p0.show();
        return;
    }

    public void dismiss()
    {
        int v6_0 = 1;
        if (kotlin.jvm.internal.Intrinsics.areEqual(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
            try {
                android.view.View v7_0 = this.mViewBinding;
            } catch (String v0_2) {
                this.mAddedToWindow = 0;
                throw v0_2;
            }
            if (v7_0 != null) {
                android.view.View v7_1 = v7_0.getRoot();
                if (v7_1 != null) {
                    android.view.ViewGroup v8_2 = this.TAG;
                    String v9_3 = this.mAddedToWindow;
                    int v10_3 = v7_1.isAttachedToWindow();
                    String v11_1 = new StringBuilder("dismiss  added=");
                    v11_1.append(v9_3);
                    v11_1.append(" isAttachedToWindow=");
                    v11_1.append(v10_3);
                    com.yunke.lib_common.util.LogUtil.i(v8_2, v11_1.toString());
                    try {
                        this.onDismiss();
                    } catch (String v4_4) {
                        android.view.ViewGroup v8_3 = this.TAG;
                        String v4_5 = v4_4.getMessage();
                        String v9_5 = new StringBuilder("dismiss onDismiss() 异常，继续执行窗口移除: ");
                        v9_5.append(v4_5);
                        com.yunke.lib_common.util.LogUtil.e(v8_3, v9_5.toString());
                    }
                    if ((this.mAddedToWindow) || (v7_1.getParent() != null)) {
                        boolean v3_6 = android.os.SystemClock.elapsedRealtime();
                        android.view.ViewGroup v8_1 = 0;
                        String v9_7;
                        String v9_6 = this.mWindowManager;
                        if (v9_6 == null) {
                            v9_7 = 0;
                        } else {
                            v9_6.removeView(v7_1);
                            v9_7 = kotlin.Unit.INSTANCE;
                        }
                        String v9_10 = kotlin.Result.constructor-impl(v9_7);
                        int v10_2;
                        if (!kotlin.Result.isSuccess-impl(v9_10)) {
                            v10_2 = 0;
                        } else {
                            v10_2 = 1;
                        }
                        String v9_11 = kotlin.Result.exceptionOrNull-impl(v9_10);
                        if (v9_11 != null) {
                            String v11_2 = this.TAG;
                            String v9_12 = v9_11.getMessage();
                            StringBuilder v12_1 = new StringBuilder("dismiss removeView 失败: ");
                            v12_1.append(v9_12);
                            com.yunke.lib_common.util.LogUtil.e(v11_2, v12_1.toString());
                            String v2_8;
                            String v2_7 = this.mWindowManager;
                            if (v2_7 == null) {
                                v2_8 = 0;
                            } else {
                                v2_7.removeViewImmediate(v7_1);
                                v2_8 = kotlin.Unit.INSTANCE;
                            }
                            String v2_11 = kotlin.Result.constructor-impl(v2_8);
                            if (!kotlin.Result.isSuccess-impl(v2_11)) {
                                v6_0 = v10_2;
                            } else {
                            }
                            String v2_0 = kotlin.Result.exceptionOrNull-impl(v2_11);
                            if (v2_0 != null) {
                                String v9_2 = this.TAG;
                                String v2_1 = v2_0.getMessage();
                                int v10_1 = new StringBuilder("dismiss removeViewImmediate 也失败: ");
                                v10_1.append(v2_1);
                                com.yunke.lib_common.util.LogUtil.e(v9_2, v10_1.toString());
                            }
                            v10_2 = v6_0;
                        }
                        this.logSlowWindowOp("removeView", v3_6);
                        if (v10_2 == 0) {
                            String v1_3 = v7_1.getParent();
                            if ((v1_3 instanceof android.view.ViewGroup)) {
                                v8_1 = ((android.view.ViewGroup) v1_3);
                            }
                            if (v8_1 != null) {
                                v8_1.removeView(v7_1);
                            }
                            com.yunke.lib_common.util.LogUtil.e(this.TAG, "dismiss: 视图可能未从 WindowManager 移除，已尝试 parent.removeView");
                        }
                    } else {
                        if (v7_1.isAttachedToWindow()) {
                        }
                    }
                    this.mAddedToWindow = 0;
                    this.mAddedToWindow = 0;
                    return;
                } else {
                }
            }
            this.mAddedToWindow = 0;
            return;
        } else {
            new android.os.Handler(android.os.Looper.getMainLooper()).post(new mo(this, 1));
            return;
        }
    }

    public final androidx.viewbinding.ViewBinding getMViewBinding()
    {
        return this.mViewBinding;
    }

    public final android.view.View getRootView()
    {
        int v0_1 = this.mViewBinding;
        if (v0_1 == 0) {
            return 0;
        } else {
            return v0_1.getRoot();
        }
    }

    public final String getTAG()
    {
        return this.TAG;
    }

    public abstract void initData();

    public final boolean isActuallyAttached()
    {
        int v2_1 = this.mViewBinding;
        if (v2_1 != 0) {
            int v2_4 = v2_1.getRoot();
            if (v2_4 != 0) {
                if ((!v2_4.isAttachedToWindow()) && (v2_4.getParent() == null)) {
                    return 0;
                } else {
                    return 1;
                }
            }
        }
        return 0;
    }

    public boolean isShowing()
    {
        return this.mAddedToWindow;
    }

    public final boolean isViewAttachedToWindow()
    {
        android.view.View v0_0 = this.mViewBinding;
        if (v0_0 != null) {
            android.view.View v0_1 = v0_0.getRoot();
            if (v0_1 != null) {
                if ((!this.mAddedToWindow) && ((v0_1.getParent() == null) && (!v0_1.isAttachedToWindow()))) {
                    return 0;
                } else {
                    return 1;
                }
            }
        }
        return 0;
    }

    public final void markNotAdded()
    {
        this.mAddedToWindow = 0;
        return;
    }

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
        android.view.WindowManager$LayoutParams v2_0 = 0;
        if (kotlin.jvm.internal.Intrinsics.areEqual(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
            String v3_0 = this.mViewBinding;
            if (v3_0 != null) {
                String v3_1 = v3_0.getRoot();
                if (v3_1 != null) {
                    long v4_2;
                    if (v3_1.getParent() != null) {
                        v4_2 = 1;
                    } else {
                        if (!v3_1.isAttachedToWindow()) {
                            v4_2 = 0;
                        } else {
                        }
                    }
                    if ((this.mAddedToWindow) && (v4_2 == 0)) {
                        com.yunke.lib_common.util.LogUtil.w(this.TAG, "窗口已被系统移除，重新添加");
                        this.mAddedToWindow = 0;
                    }
                    if ((this.mAddedToWindow) || (v4_2 != 0)) {
                        v2_0 = 1;
                    }
                    long v4_3 = this.TAG;
                    boolean v5_3 = v3_1.isAttachedToWindow();
                    StringBuilder v6_2 = new StringBuilder("show  alreadyAdded=");
                    v6_2.append(v2_0);
                    v6_2.append(" isAttachedToWindow=");
                    v6_2.append(v5_3);
                    com.yunke.lib_common.util.LogUtil.i(v4_3, v6_2.toString());
                    if (v2_0 == null) {
                        if (this.mLayoutParams == null) {
                            this.mLayoutParams = com.yunke.lib_call.window.WindowManage.INSTANCE.fullScreen();
                        }
                        if (v3_1.getParent() != null) {
                            String v0_8;
                            String v0_7 = v3_1.getParent();
                            if (!(v0_7 instanceof android.view.ViewGroup)) {
                                v0_8 = 0;
                            } else {
                                v0_8 = ((android.view.ViewGroup) v0_7);
                            }
                            if (v0_8 != null) {
                                v0_8.removeView(v3_1);
                            }
                        }
                        long v4_4 = android.os.SystemClock.elapsedRealtime();
                        String v0_9 = this.mWindowManager;
                        if (v0_9 != null) {
                            v0_9.addView(v3_1, this.mLayoutParams);
                        }
                        this.logSlowWindowOp("addView", v4_4);
                        this.mAddedToWindow = 1;
                        this.onShow();
                    } else {
                        this.onShow();
                        return;
                    }
                } else {
                }
            }
            return;
        } else {
            new android.os.Handler(android.os.Looper.getMainLooper()).post(new mo(this, 0));
            return;
        }
    }

    public final void updateWindowLayout()
    {
        String v0_0 = this.mViewBinding;
        if (v0_0 != null) {
            String v0_4 = v0_0.getRoot();
            if (v0_4 != null) {
                String v1_1 = this.mLayoutParams;
                if ((v1_1 != null) && ((this.mAddedToWindow) || (v0_4.getParent() != null))) {
                    long v2_1 = android.os.SystemClock.elapsedRealtime();
                    android.view.WindowManager v4 = this.mWindowManager;
                    if (v4 != null) {
                        v4.updateViewLayout(v0_4, v1_1);
                    }
                    this.logSlowWindowOp("updateViewLayout", v2_1);
                    return;
                }
            }
        }
        return;
    }

    public final android.view.WindowManager$LayoutParams windowLayoutParams()
    {
        return this.mLayoutParams;
    }
}
