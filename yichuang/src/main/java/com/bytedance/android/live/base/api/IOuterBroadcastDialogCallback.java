package com.bytedance.android.live.base.api;

import android.app.Activity;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IOuterBroadcastDialogCallback {
    boolean canAttach(Activity activity);

    void clickMore();

    void onCancel();

    void onClose();

    void onCreate(Map<String, String> map);

    void onError(int i, String str);

    void onEvent(int i);

    void onInternalError(int i, String str);
}
