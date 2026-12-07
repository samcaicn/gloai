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

    static bridge synthetic void -$$Nest$mupdateTextView(com.yunke.enterprise.service.common.support.TopObserveManager p0, android.content.ComponentName p1)
    {
        p0.updateTextView(p1);
        return;
    }

    static TopObserveManager()
    {
        com.yunke.enterprise.service.common.support.TopObserveManager.INSTANCE = new com.yunke.enterprise.service.common.support.TopObserveManager$1();
        return;
    }

    public TopObserveManager()
    {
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
        this.mView.setOnTouchListener(new com.yunke.enterprise.service.common.support.TopObserveManager$$ExternalSyntheticLambda0(this));
        String v0_8 = new com.yunke.enterprise.service.common.support.TopObserveManager$$ExternalSyntheticLambda1(p5);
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
        this.mParams.width = -1;
        this.mParams.height = -2;
        this.mParams.flags = 2056;
        this.mParams.format = -3;
        this.mParams.gravity = 8388659;
        this.mParams.x = 0;
        if ((!com.yunke.enterprise.service.common.AppEnv.isXiaomi()) && ((!com.yunke.enterprise.service.common.AppEnv.isOppo()) && ((!com.yunke.enterprise.service.common.AppEnv.isRealMe()) && (!com.yunke.enterprise.service.common.AppEnv.isVivo())))) {
            this.mParams.y = 0;
            this.minY = 0;
        } else {
            boolean v0_11 = this.mParams;
            android.view.WindowManager$LayoutParams v3_2 = com.yunke.enterprise.service.common.ScreenUtils.getStatusBarHeight(p3);
            v0_11.y = v3_2;
            this.minY = v3_2;
        }
        com.elvishew.xlog.XLog$Log.i("TopObserveManager", "initWindow success");
        return;
    }

    static synthetic boolean lambda$initView$4(android.content.Context p6, android.view.View p7)
    {
        if ((p7 instanceof android.widget.TextView)) {
            try {
                String v7_1 = ((android.widget.TextView) p7).getText().toString();
                ((android.content.ClipboardManager) p6.getSystemService("clipboard")).setPrimaryClip(android.content.ClipData.newPlainText("最上层包名", v7_1));
                android.widget.Toast.makeText(p6, new StringBuilder("已复制: ").append(v7_1).toString(), 0).show();
                com.elvishew.xlog.XLog$Log.i("TopObserveManager", new StringBuilder("onLongClick success: ").append(v7_1).toString());
                return 1;
            } catch (Exception v6_7) {
                com.elvishew.xlog.XLog$Log.e("TopObserveManager", new StringBuilder("onLongClick err: ").append(v6_7).toString(), v6_7);
                return 0;
            }
        } else {
            return 0;
        }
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

    private void stopObserve(android.content.Context p3)
    {
        try {
            if (this.mParams != null) {
                if (this.mWindowManager != null) {
                    com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(new com.yunke.enterprise.service.common.support.TopObserveManager$$ExternalSyntheticLambda2(this, p3));
                    return;
                } else {
                    com.elvishew.xlog.XLog$Log.e("TopObserveManager", "stopObserve mWindowManager is null");
                    return;
                }
            } else {
                com.elvishew.xlog.XLog$Log.e("TopObserveManager", "stopObserve already dismiss");
                return;
            }
        } catch (String v3_2) {
            throw v3_2;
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

    private void updateTextView(android.content.ComponentName p2)
    {
        if (p2 != null) {
            com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(new com.yunke.enterprise.service.common.support.TopObserveManager$$ExternalSyntheticLambda3(this, p2));
            return;
        } else {
            return;
        }
    }

    synthetic boolean lambda$initView$3$com-yunke-enterprise-service-common-support-TopObserveManager(android.view.View p4, android.view.MotionEvent p5)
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
                        com.elvishew.xlog.XLog$Log.e("TopObserveManager", new StringBuilder("mView onTouch err: ").append(v4_11).toString(), v4_11);
                    }
                    return 1;
                } else {
                    return 0;
                }
            }
        }
    }

    synthetic void lambda$startObserve$0$com-yunke-enterprise-service-common-support-TopObserveManager(android.content.Context p5)
    {
        try {
            this.initWindow(p5);
            this.initView(p5);
            this.mWindowManager.addView(this.mView, this.mParams);
            this.registerObserver(p5);
            com.elvishew.xlog.XLog$Log.i("TopObserveManager", "startObserve success");
            return;
        } catch (int v5_1) {
            com.elvishew.xlog.XLog$Log.e("TopObserveManager", new StringBuilder("startObserve err: ").append(v5_1).toString(), v5_1);
            this.mWindowManager = 0;
            this.mView = 0;
            this.mParams = 0;
            return;
        }
    }

    synthetic void lambda$stopObserve$1$com-yunke-enterprise-service-common-support-TopObserveManager(android.content.Context p5)
    {
        try {
            this.unregisterObserver(p5);
            this.mWindowManager.removeView(this.mView);
            this.mWindowManager = 0;
            this.mView = 0;
            this.mParams = 0;
            com.elvishew.xlog.XLog$Log.i("TopObserveManager", "stopObserve success");
            return;
        } catch (Exception v5_1) {
            com.elvishew.xlog.XLog$Log.e("TopObserveManager", new StringBuilder("stopObserve err: ").append(v5_1).toString(), v5_1);
            this.mWindowManager = 0;
            this.mView = 0;
            this.mParams = 0;
            return;
        }
    }

    synthetic void lambda$updateTextView$2$com-yunke-enterprise-service-common-support-TopObserveManager(android.content.ComponentName p3)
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
                    com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(new com.yunke.enterprise.service.common.support.TopObserveManager$$ExternalSyntheticLambda4(this, p4));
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
