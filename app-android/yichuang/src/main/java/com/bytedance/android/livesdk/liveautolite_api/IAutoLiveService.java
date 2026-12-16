package com.bytedance.android.livesdk.liveautolite_api;

import android.view.ViewStub;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.ies.sdk.widgets.Widget;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IAutoLiveService extends IService {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface IRoomService {
        n.b getAutoToolbarBehavior(ViewStub viewStub);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface IStartService {
        String getAutoParams();

        Widget getLiveStartWidget();

        void inflateStartView(ViewStub viewStub);
    }

    IRoomService getRoomService();

    IStartService getStartService();
}
