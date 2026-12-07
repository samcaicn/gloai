package com.yunke.enterprise.service.common.support;
public class TopObserveManager {
    private static final com.yunke.enterprise.service.common.Singleton INSTANCE = None;
    private static final String TAG = "TopObserveManager";
    private float initialTouchX;
    private float initialTouchY;
    private int initialY;
    private com.yunke.enterprise.service.common.usage.YkUsageObserver$CompObserver mCompObserver;
    private android.view.WindowManager$LayoutParams mParams;
    private android.widget.TextView mTopClassText;
    private android.widget.TextView mTopPkgText;
    private android.view.View mView;
    private android.view.WindowManager mWindowManager;
    private int minY;
    private int screenHight;

    public static TopObserveManager()
    {
        com.yunke.enterprise.service.common.support.TopObserveManager.INSTANCE = new com.yunke.enterprise.service.common.support.TopObserveManager$1();
        return;
    }

    public TopObserveManager()
    {
        return;
    }

    public static synthetic void a(com.yunke.enterprise.service.common.support.TopObserveManager p0, android.content.Context p1)
    {
        p0.lambda$startObserve$0(p1);
        return;
    }

    public static synthetic void b(com.yunke.enterprise.service.common.support.TopObserveManager p0, android.content.ComponentName p1)
    {
        p0.lambda$updateTextView$2(p1);
        return;
    }

    public static synthetic boolean c(android.content.Context p0, android.view.View p1)
    {
        return com.yunke.enterprise.service.common.support.TopObserveManager.lambda$initView$4(p0, p1);
    }

    public static synthetic void d(com.yunke.enterprise.service.common.support.TopObserveManager p0, android.content.Context p1)
    {
        p0.lambda$stopObserve$1(p1);
        return;
    }

    public static synthetic boolean e(com.yunke.enterprise.service.common.support.TopObserveManager p0, android.view.View p1, android.view.MotionEvent p2)
    {
        return p0.lambda$initView$3(p1, p2);
    }

    public static bridge synthetic void f(com.yunke.enterprise.service.common.support.TopObserveManager p0, android.content.ComponentName p1)
    {
        p0.updateTextView(p1);
        return;
    }

    public static com.yunke.enterprise.service.common.support.TopObserveManager getInstance()
    {
        return ((com.yunke.enterprise.service.common.support.TopObserveManager) com.yunke.enterprise.service.common.support.TopObserveManager.INSTANCE.get());
    }

    private void initView(android.content.Context p5)
    {
        String v0_10 = android.view.LayoutInflater.from(p5).inflate(com.yunke.enterprise.service.common.R$layout.top_observe_float_view, new android.widget.FrameLayout(p5), 0);
        this.mView = v0_10;
        this.mTopPkgText = ((android.widget.TextView) v0_10.findViewById(com.yunke.enterprise.service.common.R$id.tv_top_observe_pkg));
        this.mTopClassText = ((android.widget.TextView) this.mView.findViewById(com.yunke.enterprise.service.common.R$id.tv_top_observe_class));
        this.mView.setOnTouchListener(new com.valence.safe.keyboard.d(this, 1));
        String v0_8 = new com.yunke.enterprise.service.common.support.a(p5, 0);
        this.mTopPkgText.setOnLongClickListener(v0_8);
        this.mTopClassText.setOnLongClickListener(v0_8);
        com.elvishew.xlog.XLog$Log.i("TopObserveManager", "initView success");
        return;
    }

    private void initWindow(android.content.Context p3)
    {
        boolean v0_1 = new android.view.WindowManager$LayoutParams();
        this.mParams = v0_1;
        if (!(p3 instanceof android.accessibilityservice.AccessibilityService)) {
            v0_1.type = 2038;
        } else {
            v0_1.type = 2032;
        }
        v0_1.width = -1;
        v0_1.height = -2;
        v0_1.flags = 2056;
        v0_1.format = -3;
        v0_1.gravity = 8388659;
        v0_1.x = 0;
        if ((!com.yunke.enterprise.service.common.AppEnv.isXiaomi()) && ((!com.yunke.enterprise.service.common.AppEnv.isOppo()) && ((!com.yunke.enterprise.service.common.AppEnv.isRealMe()) && (!com.yunke.enterprise.service.common.AppEnv.isVivo())))) {
            this.mParams.y = 0;
            this.minY = 0;
        } else {
            boolean v0_6 = this.mParams;
            android.view.WindowManager$LayoutParams v3_2 = com.yunke.enterprise.service.common.ScreenUtils.getStatusBarHeight(p3);
            v0_6.y = v3_2;
            this.minY = v3_2;
        }
        com.elvishew.xlog.XLog$Log.i("TopObserveManager", "initWindow success");
        return;
    }

    private synthetic boolean lambda$initView$3(android.view.View p4, android.view.MotionEvent p5)
    {
        String v0_0 = p5.getAction();
        if (v0_0 == null) {
            this.initialY = this.mParams.y;
            this.initialTouchX = p5.getRawX();
            this.initialTouchY = p5.getRawY();
            return 1;
        } else {
            if (v0_0 == 1) {
                String v0_1 = p5.getRawX();
                String v5_1 = p5.getRawY();
                if ((Math.abs((v0_1 - this.initialTouchX)) < 1092616192) && (Math.abs((v5_1 - this.initialTouchY)) < 1092616192)) {
                    p4.performClick();
                }
                return 1;
            } else {
                if (v0_0 == 2) {
                    String v5_7 = (this.initialY + ((int) (p5.getRawY() - this.initialTouchY)));
                    Exception v4_7 = this.minY;
                    if (v5_7 >= v4_7) {
                        this.mParams.y = Math.min(v5_7, this.screenHight);
                    } else {
                        this.mParams.y = v4_7;
                    }
                    try {
                        this.mWindowManager.updateViewLayout(this.mView, this.mParams);
                    } catch (Exception v4_11) {
                        String v5_12 = new StringBuilder("mView onTouch err: ");
                        v5_12.append(v4_11);
                        com.elvishew.xlog.XLog$Log.e("TopObserveManager", v5_12.toString(), v4_11);
                    }
                    return 1;
                } else {
                    return 0;
                }
            }
        }
    }

    private static synthetic boolean lambda$initView$4(android.content.Context p6, android.view.View p7)
    {
        if ((p7 instanceof android.widget.TextView)) {
            try {
                String v7_1 = ((android.widget.TextView) p7).getText().toString();
                ((android.content.ClipboardManager) p6.getSystemService("clipboard")).setPrimaryClip(android.content.ClipData.newPlainText("最上层包名", v7_1));
                StringBuilder v3_4 = new StringBuilder("已复制: ");
                v3_4.append(v7_1);
                android.widget.Toast.makeText(p6, v3_4.toString(), 0).show();
                Exception v6_3 = new StringBuilder("onLongClick success: ");
                v6_3.append(v7_1);
                com.elvishew.xlog.XLog$Log.i("TopObserveManager", v6_3.toString());
                return 1;
            } catch (Exception v6_6) {
                String v7_3 = new StringBuilder("onLongClick err: ");
                v7_3.append(v6_6);
                com.elvishew.xlog.XLog$Log.e("TopObserveManager", v7_3.toString(), v6_6);
                return 0;
            }
        } else {
            return 0;
        }
    }

    private synthetic void lambda$startObserve$0(android.content.Context p5)
    {
        try {
            this.initWindow(p5);
            this.initView(p5);
            this.mWindowManager.addView(this.mView, this.mParams);
            this.registerObserver(p5);
            com.elvishew.xlog.XLog$Log.i("TopObserveManager", "startObserve success");
        } catch (int v5_1) {
            String v1_1 = new StringBuilder("startObserve err: ");
            v1_1.append(v5_1);
            com.elvishew.xlog.XLog$Log.e("TopObserveManager", v1_1.toString(), v5_1);
            this.mWindowManager = 0;
            this.mView = 0;
            this.mParams = 0;
        }
        return;
    }

    private synthetic void lambda$stopObserve$1(android.content.Context p5)
    {
        try {
            this.unregisterObserver(p5);
            this.mWindowManager.removeView(this.mView);
            this.mWindowManager = 0;
            this.mView = 0;
            this.mParams = 0;
            com.elvishew.xlog.XLog$Log.i("TopObserveManager", "stopObserve success");
        } catch (Exception v5_1) {
            String v2_1 = new StringBuilder("stopObserve err: ");
            v2_1.append(v5_1);
            com.elvishew.xlog.XLog$Log.e("TopObserveManager", v2_1.toString(), v5_1);
            this.mWindowManager = 0;
            this.mView = 0;
            this.mParams = 0;
        }
        return;
    }

    private synthetic void lambda$updateTextView$2(android.content.ComponentName p3)
    {
        android.widget.TextView v0_0 = this.mTopPkgText;
        if (v0_0 != null) {
            v0_0.setText(p3.getPackageName());
        }
        android.widget.TextView v0_1 = this.mTopClassText;
        if (v0_1 != null) {
            v0_1.setText(p3.getClassName());
        }
        return;
    }

    private void registerObserver(android.content.Context p2)
    {
        if (this.mCompObserver == null) {
            this.mCompObserver = new com.yunke.enterprise.service.common.support.TopObserveManager$2(this);
            com.yunke.enterprise.service.common.usage.YkUsageObservable.getInstance(p2).register(this.mCompObserver);
            com.elvishew.xlog.XLog$Log.i("TopObserveManager", "registerObserver success");
            return;
        } else {
            return;
        }
    }

    private void stopObserve(android.content.Context p4)
    {
        try {
            if (this.mParams != null) {
                if (this.mWindowManager != null) {
                    com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(new com.yunke.enterprise.service.common.support.b(this, p4, 0));
                    return;
                } else {
                    com.elvishew.xlog.XLog$Log.e("TopObserveManager", "stopObserve mWindowManager is null");
                    return;
                }
            } else {
                com.elvishew.xlog.XLog$Log.e("TopObserveManager", "stopObserve already dismiss");
                return;
            }
        } catch (String v4_3) {
            throw v4_3;
        }
    }

    private void unregisterObserver(android.content.Context p2)
    {
        if (this.mCompObserver != null) {
            com.yunke.enterprise.service.common.usage.YkUsageObservable.getInstance(p2).unregister(this.mCompObserver);
            this.mCompObserver = 0;
            com.elvishew.xlog.XLog$Log.i("TopObserveManager", "unregisterObserver success");
            return;
        } else {
            return;
        }
    }

    private void updateTextView(android.content.ComponentName p3)
    {
        if (p3 != null) {
            com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(new androidx.constraintlayout.motion.widget.a(this, p3, 21));
            return;
        } else {
            return;
        }
    }

    public void startObserve(android.content.Context p4)
    {
        try {
            if (p4 != null) {
                if (this.mParams == null) {
                    if (this.mWindowManager == null) {
                        this.mWindowManager = ((android.view.WindowManager) p4.getSystemService("window"));
                    }
                    if (this.screenHight <= 0) {
                        this.screenHight = com.yunke.enterprise.service.common.ScreenUtils.getScreenHeight(p4);
                    }
                    com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(new com.yunke.enterprise.service.common.support.b(this, p4, 1));
                    return;
                } else {
                    com.elvishew.xlog.XLog$Log.i("TopObserveManager", "startObserve already show");
                    this.stopObserve(p4);
                    return;
                }
            } else {
                com.elvishew.xlog.XLog$Log.e("TopObserveManager", "startObserve: context is null");
                return;
            }
        } catch (Throwable v4_2) {
            throw v4_2;
        }
    }
}
