package com.bytedance.android.livesdk.feed.h;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ILiveRoomListProvider;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: LiveDetailHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c {
    public static ILiveRoomListProvider a(List<Room> list) {
        return new b((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }
}
