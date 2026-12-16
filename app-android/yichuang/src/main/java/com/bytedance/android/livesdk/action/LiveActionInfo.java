package com.bytedance.android.livesdk.action;

import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveActionInfo {
    private BaseActionMethod mActionMethod;
    private String mActionName;
    private ThreadMode mActionThread;

    public LiveActionInfo(BaseActionMethod baseActionMethod) {
        this.mActionMethod = baseActionMethod;
        ActionMethod actionMethod = (ActionMethod) ZeusTransformUtils.preCheckCast(baseActionMethod.getClass().getAnnotation(ActionMethod.class), ActionMethod.class, "com.byted.broadcast.lite");
        if (baseActionMethod == null) {
            throw new IllegalArgumentException("没有ActionMethod注解");
        }
        String value = actionMethod.value();
        this.mActionName = value;
        if (TextUtils.isEmpty(value)) {
            throw new IllegalArgumentException("action name can't be null");
        }
        this.mActionThread = actionMethod.thread();
    }

    public BaseActionMethod getActionMethod() {
        return this.mActionMethod;
    }

    public ThreadMode getActionThread() {
        return this.mActionThread;
    }

    public String getActionName() {
        return this.mActionName;
    }
}
