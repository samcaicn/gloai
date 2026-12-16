package com.bytedance.android.livesdk.action;

import android.text.TextUtils;
import com.bytedance.android.livesdk.action.BaseActionMethod;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ActionManager {
    private static ActionManager sInstance;
    private ActionHandler mActionHandler = new ActionHandler();

    private ActionManager() {
    }

    public static ActionManager getInstance() {
        if (sInstance == null) {
            synchronized (ActionManager.class) {
                if (sInstance == null) {
                    sInstance = new ActionManager();
                }
            }
        }
        return sInstance;
    }

    public void register(BaseActionMethod baseActionMethod) {
        if (baseActionMethod == null) {
            return;
        }
        this.mActionHandler.registerActionMethod(baseActionMethod);
    }

    public void unregister(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mActionHandler.unregisterAction(str);
    }

    public void action(String str) {
        actionCallback(str, null);
    }

    public void actionCallback(String str, BaseActionMethod.Callback callback) {
        try {
            this.mActionHandler.handleAction(str, (BaseActionMethod.Callback) ZeusTransformUtils.wrapperContextForParams(callback, BaseActionMethod.Callback.class, "com.byted.broadcast.lite"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clear() {
        this.mActionHandler.clear();
    }

    public boolean canHandle(String str) {
        return this.mActionHandler.canHandle(str);
    }
}
