package com.bytedance.android.livesdk.action;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.livesdk.action.BaseActionMethod;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ActionHandler {
    public static final String ACTION_CALLBACK = "action_callback";
    private Map<String, LiveActionInfo> mMethodMap = new ConcurrentHashMap();
    private boolean isDebug = false;
    private List<LiveActionInfo> mCurrentAction = new ArrayList();

    public void registerActionMethod(BaseActionMethod baseActionMethod) {
        if (baseActionMethod == null) {
            return;
        }
        LiveActionInfo liveActionInfo = new LiveActionInfo(baseActionMethod);
        DebugUtils.i(liveActionInfo.getActionName() + " register " + baseActionMethod.toString());
        this.mMethodMap.put(liveActionInfo.getActionName(), new LiveActionInfo(baseActionMethod));
    }

    public void unregisterAction(String str) {
        LiveActionInfo liveActionInfo = (LiveActionInfo) ZeusTransformUtils.preCheckCast(this.mMethodMap.remove(str), LiveActionInfo.class, "com.byted.broadcast.lite");
        if (liveActionInfo == null || liveActionInfo.getActionMethod() == null) {
            return;
        }
        DebugUtils.i(liveActionInfo.getActionName() + " unregister");
        liveActionInfo.getActionMethod().terminate();
    }

    public void handleAction(String str) throws Exception {
        handleAction(str, null);
    }

    public void handleAction(String str, BaseActionMethod.Callback callback) throws Exception {
        BaseActionMethod.Callback callback2 = (BaseActionMethod.Callback) ZeusTransformUtils.wrapperContextForParams(callback, BaseActionMethod.Callback.class, "com.byted.broadcast.lite");
        if (str == null) {
            if (this.isDebug) {
                throw new Exception("action can not be null");
            }
            return;
        }
        if (TextUtils.isEmpty(str)) {
            if (this.isDebug) {
                throw new Exception("action name can not be null");
            }
            return;
        }
        Uri parse = Uri.parse(str);
        if (parse == null) {
            return;
        }
        LiveActionInfo liveActionInfo = (LiveActionInfo) ZeusTransformUtils.preCheckCast(this.mMethodMap.get(parse.getHost()), LiveActionInfo.class, "com.byted.broadcast.lite");
        if (liveActionInfo == null) {
            if (this.isDebug) {
                throw new Exception("can't find action");
            }
            return;
        }
        String queryParameter = parse.getQueryParameter(ACTION_CALLBACK);
        if (callback2 == null && !TextUtils.isEmpty(str)) {
            callback2 = new DefaultActionCallback(queryParameter);
        }
        this.mCurrentAction.add(liveActionInfo);
        BaseActionMethod actionMethod = liveActionInfo.getActionMethod();
        if (callback2 == null) {
            actionMethod.invokeWithCallback(str, null);
            this.mCurrentAction.remove(liveActionInfo);
        } else {
            actionMethod.invokeWithCallback(str, new CallbackWrapper(this, callback2, liveActionInfo) { // from class: com.bytedance.android.livesdk.action.ActionHandler.1
                final /* synthetic */ ActionHandler this$0;
                final /* synthetic */ LiveActionInfo val$actionInfo;

                /* JADX WARN: Illegal instructions before constructor call */
                {
                    /*
                        r2 = this;
                        java.lang.Class<com.bytedance.android.livesdk.action.BaseActionMethod$Callback> r0 = com.bytedance.android.livesdk.action.BaseActionMethod.Callback.class
                        java.lang.String r1 = "com.byted.broadcast.lite"
                        java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                        com.bytedance.android.livesdk.action.BaseActionMethod$Callback r4 = (com.bytedance.android.livesdk.action.BaseActionMethod.Callback) r4
                        r2.this$0 = r3
                        r2.val$actionInfo = r5
                        r2.<init>(r4)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.action.ActionHandler.AnonymousClass1.<init>(com.bytedance.android.livesdk.action.ActionHandler, com.bytedance.android.livesdk.action.BaseActionMethod$Callback, com.bytedance.android.livesdk.action.LiveActionInfo):void");
                }

                @Override // com.bytedance.android.livesdk.action.CallbackWrapper
                void onFinish() {
                    this.this$0.mCurrentAction.remove(this.val$actionInfo);
                }
            });
        }
    }

    public void clear() {
        Iterator<LiveActionInfo> it = this.mCurrentAction.iterator();
        while (it.hasNext()) {
            ((LiveActionInfo) ZeusTransformUtils.preCheckCast(it.next(), LiveActionInfo.class, "com.byted.broadcast.lite")).getActionMethod().terminate();
        }
        this.mCurrentAction.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class DefaultActionCallback implements BaseActionMethod.Callback<Object> {
        private String mCallbackString;

        @Override // com.bytedance.android.livesdk.action.BaseActionMethod.Callback
        public void onFail(Throwable th) {
        }

        public DefaultActionCallback(String str) {
            this.mCallbackString = str;
        }

        @Override // com.bytedance.android.livesdk.action.BaseActionMethod.Callback
        public void onSuccess(Object obj) {
            if (TextUtils.isEmpty(this.mCallbackString)) {
                try {
                    ActionHandler.this.handleAction(this.mCallbackString);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public boolean canHandle(String str) {
        Uri parse;
        return (str == null || TextUtils.isEmpty(str) || (parse = Uri.parse(str)) == null || ((LiveActionInfo) ZeusTransformUtils.preCheckCast(this.mMethodMap.get(parse.getHost()), LiveActionInfo.class, "com.byted.broadcast.lite")) == null) ? false : true;
    }
}
