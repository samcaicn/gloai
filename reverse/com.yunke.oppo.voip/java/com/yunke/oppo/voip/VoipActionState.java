package com.yunke.oppo.voip;
public class VoipActionState {
    public static final String TAG = "VoIP广播接收器:VoipActionStack";
    private static com.yunke.oppo.voip.VoipActionState instance;
    private long finalEndTaskMills;
    private android.content.Context mContext;
    private final Runnable mEndTask;
    public final java.util.concurrent.atomic.AtomicInteger mStartCount;
    private final java.util.concurrent.atomic.AtomicBoolean mState;
    private com.yunke.enterprise.service.common.scheduler.YkHandlerThread mThread;
    private com.yunke.oppo.voip.VoipActionState$VoipActionStackCallback mVoipActionStackCallback;

    private VoipActionState()
    {
        this.mStartCount = new java.util.concurrent.atomic.AtomicInteger();
        this.mState = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.mEndTask = new com.yunke.oppo.voip.VoipActionState$1(this);
        return;
    }

    static synthetic java.util.concurrent.atomic.AtomicBoolean access$000(com.yunke.oppo.voip.VoipActionState p0)
    {
        return p0.mState;
    }

    static synthetic android.content.Context access$100(com.yunke.oppo.voip.VoipActionState p0)
    {
        return p0.mContext;
    }

    static synthetic com.yunke.oppo.voip.VoipActionState$VoipActionStackCallback access$200(com.yunke.oppo.voip.VoipActionState p0)
    {
        return p0.mVoipActionStackCallback;
    }

    static synthetic void access$300(com.yunke.oppo.voip.VoipActionState p0, android.content.Context p1, boolean p2, long p3)
    {
        p0.addVoiceCallStateInner(p1, p2, p3);
        return;
    }

    private void addVoiceCallStateInner(android.content.Context p12, boolean p13, long p14)
    {
        com.elvishew.xlog.XLog$Log.d("VoIP广播接收器:VoipActionStack", new StringBuilder("addVoiceCallState: ").append(p13).append(" ").append(p14).toString());
        if (p13 == null) {
            if (this.mStartCount.get() > 0) {
                com.elvishew.xlog.XLog$Log.d("VoIP广播接收器:VoipActionStack", new StringBuilder("减少计数: ").append(this.mStartCount.decrementAndGet()).toString());
                this.mThread.removeCallbacks(this.mEndTask);
                this.mThread.postDelayed(this.mEndTask, java.util.concurrent.TimeUnit.SECONDS.toMillis(1));
                return;
            } else {
                com.elvishew.xlog.XLog$Log.d("VoIP广播接收器:VoipActionStack", "异常停止！！！");
                return;
            }
        } else {
            com.yunke.oppo.voip.VoipActionState$VoipActionStackCallback v13_14 = this.mStartCount.incrementAndGet();
            com.elvishew.xlog.XLog$Log.d("VoIP广播接收器:VoipActionStack", new StringBuilder("增加计数: ").append(v13_14).toString());
            this.mThread.removeCallbacks(this.mEndTask);
            long v5 = 0;
            if (v13_14 == 1) {
                try {
                    this.finalEndTaskMills = (System.currentTimeMillis() + java.util.concurrent.TimeUnit.HOURS.toMillis(3));
                    com.elvishew.xlog.XLog$Log.d("VoIP广播接收器:VoipActionStack", new StringBuilder("开始-记录延迟最大挂断时间: ").append(this.finalEndTaskMills).toString());
                } catch (String v12_22) {
                    com.yunke.oppo.voip.VoipActionState$VoipActionStackCallback v13_28 = System.currentTimeMillis();
                    long v0_4 = this.finalEndTaskMills;
                    if (v0_4 > v13_28) {
                        v5 = (v0_4 - v13_28);
                    }
                    this.mThread.postDelayed(this.mEndTask, v5);
                    com.elvishew.xlog.XLog$Log.d("VoIP广播接收器:VoipActionStack", new StringBuilder("超时挂断任务延迟执行 时间: ").append(v5).toString());
                    throw v12_22;
                }
                if (!this.mState.get()) {
                    com.elvishew.xlog.XLog$Log.d("VoIP广播接收器:VoipActionStack", new StringBuilder("开始: ").append(p14).toString());
                    this.mState.set(1);
                    if (this.shouldRecording(p12)) {
                        this.mVoipActionStackCallback.onStart(p12, p14);
                    }
                } else {
                    String v12_7 = System.currentTimeMillis();
                    Runnable v14_3 = this.finalEndTaskMills;
                    if (v14_3 > v12_7) {
                        v5 = (v14_3 - v12_7);
                    }
                    this.mThread.postDelayed(this.mEndTask, v5);
                    com.elvishew.xlog.XLog$Log.d("VoIP广播接收器:VoipActionStack", new StringBuilder("超时挂断任务延迟执行 时间: ").append(v5).toString());
                    return;
                }
            }
            String v12_1 = System.currentTimeMillis();
            Runnable v14_2 = this.finalEndTaskMills;
            if (v14_2 > v12_1) {
                v5 = (v14_2 - v12_1);
            }
            this.mThread.postDelayed(this.mEndTask, v5);
            com.elvishew.xlog.XLog$Log.d("VoIP广播接收器:VoipActionStack", new StringBuilder("超时挂断任务延迟执行 时间: ").append(v5).toString());
            return;
        }
    }

    public static com.yunke.oppo.voip.VoipActionState getInstance()
    {
        if (com.yunke.oppo.voip.VoipActionState.instance == null) {
            try {
                if (com.yunke.oppo.voip.VoipActionState.instance == null) {
                    com.yunke.oppo.voip.VoipActionState.instance = new com.yunke.oppo.voip.VoipActionState();
                }
            } catch (com.yunke.oppo.voip.VoipActionState v1_3) {
                throw v1_3;
            }
        }
        return com.yunke.oppo.voip.VoipActionState.instance;
    }

    public void addVoiceCallState(android.content.Context p7, boolean p8, long p9)
    {
        com.yunke.oppo.voip.VoipActionState$2 v0_1 = new com.yunke.oppo.voip.VoipActionState$2(this, p7, p8, p9);
        if (android.os.Looper.myLooper() != android.os.Looper.getMainLooper()) {
            this.mThread.post(v0_1);
            return;
        } else {
            v0_1.run();
            return;
        }
    }

    public void setContext(android.content.Context p2, com.yunke.oppo.voip.VoipActionState$VoipActionStackCallback p3)
    {
        if (this.mContext == null) {
            this.mVoipActionStackCallback = p3;
            this.mThread = new com.yunke.enterprise.service.common.scheduler.YkHandlerThread("VoIP广播接收器:VoipActionStack");
            this.mContext = p2;
        }
        return;
    }

    public boolean shouldRecording(android.content.Context p6)
    {
        try {
            if (android.os.Build$VERSION.SDK_INT >= 29) {
                int v6_2 = ((android.media.AudioManager) p6.getSystemService("audio")).getActiveRecordingConfigurations().iterator();
                while (v6_2.hasNext()) {
                    int v2_5 = ((android.media.AudioRecordingConfiguration) v6_2.next()).getAudioSource();
                    com.elvishew.xlog.XLog$Log.e("VoIP广播接收器:VoipActionStack", new StringBuilder().append("shouldRecording: ").append(v2_5).toString());
                    if ((v2_5 == 1) || (v2_5 == 5)) {
                        return 0;
                    }
                }
            }
        } catch (int v6_3) {
            com.elvishew.xlog.XLog$Log.e("VoIP广播接收器:VoipActionStack", "shouldRecording cause error: ", v6_3);
        }
        return 1;
    }
}
