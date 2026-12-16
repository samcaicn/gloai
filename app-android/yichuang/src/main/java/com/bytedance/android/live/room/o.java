package com.bytedance.android.live.room;

import android.content.Context;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: IToolbarConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface o {
    void a(com.bytedance.ies.sdk.widgets.a aVar, Context context);

    void a(com.bytedance.ies.sdk.widgets.a aVar, List<ToolbarButton> list);

    void b(com.bytedance.ies.sdk.widgets.a aVar, List<ToolbarButton> list);

    void c(com.bytedance.ies.sdk.widgets.a aVar, List<ToolbarButton> list);

    void d(com.bytedance.ies.sdk.widgets.a aVar, List<ToolbarButton> list);

    /* compiled from: IToolbarConfig.java */
    /* renamed from: com.bytedance.android.live.room.o$-CC, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final /* synthetic */ class CC {
        public static void $default$d(o oVar, com.bytedance.ies.sdk.widgets.a aVar, List list) {
        }

        public static void $default$c(o _this, com.bytedance.ies.sdk.widgets.a aVar, List list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            list2.add(ToolbarButton.SWITCH_VIDEO_QUALITY);
            if (aVar != null) {
                Room room = (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite");
                if (room != null && room.isMediaRoom()) {
                    list2.add(ToolbarButton.BLOCK_MEDIA);
                } else if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_LAND_BOTTOM_DANMAKU_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    list2.add(ToolbarButton.BLOCK);
                }
            }
            ArrayList arrayList = new ArrayList();
            _this.b(aVar, arrayList);
            if (arrayList.size() > 0) {
                list2.add(ToolbarButton.MORE);
            }
            list2.add(ToolbarButton.SWITCH_SCREEN_ORIENTATION);
        }
    }
}
