package com.bytedance.android.livesdkapi.depend.event;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class RobotVerifyEvent {
    private IActionAfterVerify action;
    private Exception mException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface IActionAfterVerify {
        void onVerifyCancel();

        void onVerifyFailed();

        void onVerifySuccess();
    }

    public Exception getException() {
        return this.mException;
    }

    public RobotVerifyEvent setException(Exception exc) {
        this.mException = exc;
        return this;
    }

    public IActionAfterVerify getAction() {
        return this.action;
    }

    public RobotVerifyEvent setAction(IActionAfterVerify iActionAfterVerify) {
        this.action = (IActionAfterVerify) ZeusTransformUtils.wrapperContextForParams(iActionAfterVerify, IActionAfterVerify.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }
}
