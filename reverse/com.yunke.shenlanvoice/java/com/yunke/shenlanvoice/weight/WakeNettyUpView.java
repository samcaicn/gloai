package com.yunke.shenlanvoice.weight;
public class WakeNettyUpView {
    private static final String TAG = "WakeUpView";
    private static volatile com.yunke.shenlanvoice.weight.WakeNettyUpView sInstance;
    private static final Object sInstanceLock;
    private com.yunke.shenlanvoice.weight.WakeNettyUpView$CustomLinearLayout content;
    private android.content.Context context;
    private final android.os.Handler handler;
    private volatile boolean isShowing;
    private final android.view.WindowManager$LayoutParams wmParams;

    static WakeNettyUpView()
    {
        com.yunke.shenlanvoice.weight.WakeNettyUpView.sInstanceLock = new Object();
        return;
    }

    public WakeNettyUpView()
    {
        this.handler = new android.os.Handler(android.os.Looper.getMainLooper());
        android.view.WindowManager$LayoutParams v0_3 = new android.view.WindowManager$LayoutParams();
        this.wmParams = v0_3;
        v0_3.type = 2032;
        v0_3.format = 1;
        v0_3.flags = 808;
        v0_3.gravity = 51;
        v0_3.x = 0;
        v0_3.y = 0;
        v0_3.width = 10;
        v0_3.height = 10;
        try {
            if (android.os.Build$VERSION.SDK_INT >= 28) {
                v0_3.layoutInDisplayCutoutMode = 1;
            }
        } catch (Throwable) {
        }
        return;
    }

    private void dismiss()
    {
        if (this.isShowing) {
            try {
                this.getWm().removeView(this.content);
                String v5_0 = new String[2];
                v5_0[0] = "WakeUpView";
                v5_0[1] = new StringBuilder().append("dismiss: ").append(this.context).append(" ").append(this.wmParams.type).toString();
                com.yunke.shenlanvoice.http.YunKeLog.e(v5_0);
            } catch (String v5_1) {
                try {
                    String[] v2_0 = new String[2];
                    v2_0[0] = "WakeUpView";
                    v2_0[1] = new StringBuilder().append("dismiss cause error: ").append(v5_1.getMessage()).toString();
                    com.yunke.shenlanvoice.http.YunKeLog.e(v2_0);
                } catch (Throwable v0_6) {
                    this.isShowing = 0;
                    this.content = 0;
                    throw v0_6;
                }
            }
            this.isShowing = 0;
            this.content = 0;
            return;
        } else {
            return;
        }
    }

    public static com.yunke.shenlanvoice.weight.WakeNettyUpView getInstance()
    {
        if (com.yunke.shenlanvoice.weight.WakeNettyUpView.sInstance == null) {
            try {
                if (com.yunke.shenlanvoice.weight.WakeNettyUpView.sInstance == null) {
                    com.yunke.shenlanvoice.weight.WakeNettyUpView.sInstance = new com.yunke.shenlanvoice.weight.WakeNettyUpView();
                }
            } catch (com.yunke.shenlanvoice.weight.WakeNettyUpView v1_3) {
                throw v1_3;
            }
        }
        return com.yunke.shenlanvoice.weight.WakeNettyUpView.sInstance;
    }

    private android.view.WindowManager getWm()
    {
        return ((android.view.WindowManager) this.context.getSystemService("window"));
    }

    private void initView()
    {
        com.yunke.shenlanvoice.weight.WakeNettyUpView$CustomLinearLayout v0_1 = new com.yunke.shenlanvoice.weight.WakeNettyUpView$CustomLinearLayout(this, this.context);
        this.content = v0_1;
        v0_1.setBackgroundColor(0);
        return;
    }

    private void showWindow(android.content.Context p8, int p9)
    {
        if (this.isShowing) {
            if (this.wmParams.type != 2032) {
                this.dismiss();
            } else {
                com.yunke.shenlanvoice.http.YunKeLog.e(new String[] {"WakeUpView", "showWindow: current is accessibility window"}));
                return;
            }
        }
        this.context = p8;
        try {
            this.initView();
            this.wmParams.type = p9;
            this.wmParams.y = 0;
            this.getWm().addView(this.content, this.wmParams);
            this.isShowing = 1;
            String[] v4_3 = new String[2];
            v4_3[0] = "WakeUpView";
            v4_3[1] = new StringBuilder().append("showWindow: ").append(p8).append(" ").append(p9).toString();
            com.yunke.shenlanvoice.http.YunKeLog.e(v4_3);
        } catch (String v8_5) {
            String[] v9_1 = new String[2];
            v9_1[0] = "WakeUpView";
            v9_1[1] = new StringBuilder().append("showWindow cause error: ").append(v8_5.getMessage()).toString();
            com.yunke.shenlanvoice.http.YunKeLog.e(v9_1);
        }
        return;
    }

    public synthetic void lambda$show$0$WakeNettyUpView(android.content.Context p1, int p2)
    {
        this.showWindow(p1, p2);
        return;
    }

    public void show(android.content.Context p2, boolean p3, int p4)
    {
        this.handler.post(new com.yunke.shenlanvoice.weight.WakeNettyUpView$$ExternalSyntheticLambda0(this, p2, p4));
        return;
    }
}
