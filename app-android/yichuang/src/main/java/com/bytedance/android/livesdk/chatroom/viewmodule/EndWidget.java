package com.bytedance.android.livesdk.chatroom.viewmodule;

import com.byted.broadcast.lite.R;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class EndWidget extends LiveWidget {
    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_widget_end, "layout", "ttlive_widget_end");
    }

    public void onCreate() {
        super.onCreate();
        if (isViewValid()) {
            this.dataCenter.a("cmd_widget_loaded", new com.bytedance.android.livesdk.chatroom.model.j());
        }
    }

    public void onDestroy() {
        super.onDestroy();
    }
}
