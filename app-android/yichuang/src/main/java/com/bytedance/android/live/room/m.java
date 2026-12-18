package com.bytedance.android.live.room;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IAnimatedButtonController;
import com.bytedance.android.livesdkapi.ILiveOntologyInfoManager;
import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.sti.IShortTermIndicatorManager;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import java.util.HashMap;

/* compiled from: IRoomService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface m extends ILiveRoomService {
    com.bytedance.android.livesdk.schema.interfaces.b actionHandler();

    IAnimatedButtonController getAnimatedButtonController();

    IAnimatedButtonController getAnimatedButtonController(long j, long j2);

    ICalendarManager getCalendarManager(Context context);

    com.bytedance.android.live.room.b_.a getCrossRoomGift();

    IEnterConfigManager getEnterConfigManager();

    ILiveOntologyInfoManager getLiveOntologyRecord();

    IShortTermIndicatorManager getShortTermIndicatorManager(com.bytedance.ies.sdk.widgets.a aVar);

    HashMap<String, Class<? extends LiveRecyclableWidget>> getWidgetPool();

    void gotoLiveByProfile(Activity activity, com.bytedance.ies.sdk.widgets.a aVar, String str, long j, long j2);

    boolean handleSchema(Context context, Uri uri);

    boolean isClearRecord();

    boolean isRecording();

    k messageManagerHelper();

    l roomManager();

    com.bytedance.android.live.room.b_.a setCrossRoomGift(com.bytedance.android.live.room.b_.a aVar);

    com.bytedance.android.livesdk.share.a share();

    p toolbarManagerHelper();
}
