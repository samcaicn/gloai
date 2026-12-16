package com.bytedance.android.livesdk.action.instance;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdk.action.ActionManager;
import com.bytedance.android.livesdk.action.ActionMethod;
import com.bytedance.android.livesdk.action.BaseActionMethod;
import com.bytedance.common.utility.Lists;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@ActionMethod("webcast_inroom_actions")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class MultiAction extends BaseActionMethod<Void> {
    final String ACTION_KEY = "actions";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class ActionItem {

        @SerializedName("next_actions")
        public List<String> nextActions;

        @SerializedName("schema")
        public String schema;
    }

    @Override // com.bytedance.android.livesdk.action.BaseActionMethod
    public void onTerminate() {
    }

    @Override // com.bytedance.android.livesdk.action.BaseActionMethod
    public void invoke(Map<String, Object> map) throws Exception {
        List list = (List) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(String.valueOf(((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite")).get("actions")), new TypeToken<List<ActionItem>>() { // from class: com.bytedance.android.livesdk.action.instance.MultiAction.1
        }.getType()), List.class, "com.byted.broadcast.lite");
        if (Lists.isEmpty(list)) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ActionItem actionItem = (ActionItem) ZeusTransformUtils.preCheckCast(it.next(), ActionItem.class, "com.byted.broadcast.lite");
            ActionManager.getInstance().actionCallback(actionItem.schema, new BaseActionMethod.Callback(this, actionItem.nextActions) { // from class: com.bytedance.android.livesdk.action.instance.MultiAction.2
                final /* synthetic */ MultiAction this$0;
                final /* synthetic */ List val$nextActions;

                @Override // com.bytedance.android.livesdk.action.BaseActionMethod.Callback
                public void onFail(Throwable th) {
                }

                {
                    List list2 = (List) ZeusTransformUtils.wrapperContextForParams(r4, List.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.val$nextActions = list2;
                }

                @Override // com.bytedance.android.livesdk.action.BaseActionMethod.Callback
                public void onSuccess(Object obj) {
                    Iterator it2 = this.val$nextActions.iterator();
                    while (it2.hasNext()) {
                        ActionManager.getInstance().action((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, "com.byted.broadcast.lite"));
                    }
                }
            });
        }
        finishWithResult(null);
    }
}
