package com.bytedance.android.livesdkapi.depend.antispam;

import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livesdkapi.depend.event.RobotVerifyEvent;
import com.bytedance.android.livesdkapi.depend.follow.OnVerifyResultListener;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IRobotVerifyHelper {
    String getVerifySource();

    void handleRobotVerifyEvent(RobotVerifyEvent robotVerifyEvent, FragmentManager fragmentManager);

    void handleRobotVerifyException(Exception exc, FragmentManager fragmentManager);

    void handleRobotVerifyException(Exception exc, FragmentManager fragmentManager, OnVerifyResultListener onVerifyResultListener);

    boolean isRobotVerifyException(Exception exc);

    void markSourceFromLive(String str, String str2);

    void markSourceFromVideo(String str, String str2);

    void setVerifySource(String str);

    void showCaptchaDialog(String str, String str2, FragmentManager fragmentManager, OnVerifyResultListener onVerifyResultListener);
}
