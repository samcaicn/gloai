package com.android.ttcjpaysdk.base.utils;

import com.android.ttcjpaysdk.base.timer.CJPayTimer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayCountDownTimeUtil {
    private static CJPayCountDownTimeUtil instance = new CJPayCountDownTimeUtil();
    private Map<String, CJPayTimer> countDownTimerMap = new HashMap();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnTickListener {
        void notContain();

        void onFinish();

        void onTick(long j);
    }

    private CJPayCountDownTimeUtil() {
    }

    public static CJPayCountDownTimeUtil getInstance() {
        return instance;
    }

    public CJPayTimer putCountDownTimer(String str, long j, long j2, OnTickListener onTickListener) {
        OnTickListener onTickListener2 = (OnTickListener) ZeusTransformUtils.wrapperContextForParams(onTickListener, OnTickListener.class, "com.byted.broadcast.lite");
        CJPayTimer cJPayTimer = new CJPayTimer(j, j2);
        this.countDownTimerMap.put(str, cJPayTimer);
        cJPayTimer.start();
        cJPayTimer.setTickListener(new CJPayTimer.TickListener(this, onTickListener2, str) { // from class: com.android.ttcjpaysdk.base.utils.CJPayCountDownTimeUtil.1
            final /* synthetic */ CJPayCountDownTimeUtil this$0;
            final /* synthetic */ String val$key;
            final /* synthetic */ OnTickListener val$onTickListener;

            {
                OnTickListener onTickListener3 = (OnTickListener) ZeusTransformUtils.wrapperContextForParams(onTickListener2, OnTickListener.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.val$onTickListener = onTickListener3;
                this.val$key = str;
            }

            @Override // com.android.ttcjpaysdk.base.timer.CJPayTimer.TickListener
            public void tick(long j3) {
                this.val$onTickListener.onTick(j3);
            }

            @Override // com.android.ttcjpaysdk.base.timer.CJPayTimer.TickListener
            public void onFinish() {
                this.this$0.countDownTimerMap.remove(this.val$key);
                this.val$onTickListener.onFinish();
            }
        });
        return cJPayTimer;
    }

    public boolean checkCountDownTimer(String str, OnTickListener onTickListener) {
        boolean z;
        OnTickListener onTickListener2 = (OnTickListener) ZeusTransformUtils.wrapperContextForParams(onTickListener, OnTickListener.class, "com.byted.broadcast.lite");
        if (this.countDownTimerMap.containsKey(str)) {
            z = true;
            if (onTickListener2 != null) {
                ((CJPayTimer) ZeusTransformUtils.preCheckCast(this.countDownTimerMap.get(str), CJPayTimer.class, "com.byted.broadcast.lite")).setTickListener(new CJPayTimer.TickListener(this, onTickListener2, str) { // from class: com.android.ttcjpaysdk.base.utils.CJPayCountDownTimeUtil.2
                    final /* synthetic */ CJPayCountDownTimeUtil this$0;
                    final /* synthetic */ String val$key;
                    final /* synthetic */ OnTickListener val$onTickListener;

                    {
                        OnTickListener onTickListener3 = (OnTickListener) ZeusTransformUtils.wrapperContextForParams(onTickListener2, OnTickListener.class, "com.byted.broadcast.lite");
                        this.this$0 = this;
                        this.val$onTickListener = onTickListener3;
                        this.val$key = str;
                    }

                    @Override // com.android.ttcjpaysdk.base.timer.CJPayTimer.TickListener
                    public void tick(long j) {
                        this.val$onTickListener.onTick(j);
                    }

                    @Override // com.android.ttcjpaysdk.base.timer.CJPayTimer.TickListener
                    public void onFinish() {
                        this.this$0.countDownTimerMap.remove(this.val$key);
                        this.val$onTickListener.onFinish();
                    }
                });
            }
        } else {
            z = false;
            if (onTickListener2 != null) {
                onTickListener2.notContain();
            }
        }
        return z;
    }

    public void cancel(String str) {
        if (this.countDownTimerMap.containsKey(str)) {
            ((CJPayTimer) ZeusTransformUtils.preCheckCast(this.countDownTimerMap.get(str), CJPayTimer.class, "com.byted.broadcast.lite")).cancel();
            this.countDownTimerMap.remove(str);
        }
    }
}
