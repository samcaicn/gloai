package com.bytedance.android.livesdk.floatview.datasource;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.ak.a;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.schema.interfaces.c;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.JumpToOtherRoomEvent;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: InnerFloatWindowKt.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0002\u001a\u0016\u0010\u0003\u001a\u00020\u0004*\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001\u001a\f\u0010\u0006\u001a\u00020\u0004*\u0004\u0018\u00010\u0002\u001a*\u0010\u0007\u001a\u00020\b*\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b0\f¨\u0006\r"}, d2 = {"getRoomData", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "Lcom/bytedance/android/livesdkapi/model/InnerContextEntity;", "isDataChanged", "", "curData", "jumpToRoom", "runAfterDataReady", "", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "action", "Lkotlin/Function1;", "livesdk_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class e {
    public static final void a(InnerContextEntity innerContextEntity, LifecycleOwner lifecycleOwner, Function1<? super Room, ab> function1) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(function12, "action");
        if (innerContextEntity == null || innerContextEntity.getDataSource() == null) {
            IService a = com.bytedance.android.live.m.e.a(m.class);
            l.b(a, "ServiceManager.getServic…IRoomService::class.java)");
            Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(a, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            if (currentRoom != null) {
                l.b(currentRoom, "room");
                function12.invoke(currentRoom);
                return;
            }
            return;
        }
        InnerContextEntity.FloatWindowDataSource dataSource = innerContextEntity.getDataSource();
        if (dataSource != null) {
            dataSource.runAfterDataReady(lifecycleOwner2, function12);
        }
    }

    public static final boolean a(InnerContextEntity innerContextEntity, Room room) {
        if (room == null || innerContextEntity == null) {
            return true;
        }
        if (innerContextEntity.getDataSource() == null) {
            l.b(com.bytedance.android.live.m.e.a(m.class), "ServiceManager.getServic…IRoomService::class.java)");
            return !l.a(((m) ZeusTransformUtils.preCheckCast(r6, m.class, "com.byted.broadcast.lite")).getCurrentRoom(), room);
        }
        if (!ZeusTransformUtils.instanceOf(innerContextEntity.getDataSource(), FetchRoomDataSource.class)) {
            return false;
        }
        long id = room.getId();
        InnerContextEntity.FloatWindowDataSource dataSource = innerContextEntity.getDataSource();
        if (!ZeusTransformUtils.instanceOf(dataSource, FetchRoomDataSource.class)) {
            dataSource = null;
        }
        FetchRoomDataSource fetchRoomDataSource = (FetchRoomDataSource) ZeusTransformUtils.preCheckCast(dataSource, FetchRoomDataSource.class, "com.byted.broadcast.lite");
        return fetchRoomDataSource == null || id != fetchRoomDataSource.getD();
    }

    public static final boolean a(InnerContextEntity innerContextEntity) {
        InnerContextEntity.FloatWindowDataSource dataSource;
        Room roomData;
        IService a = com.bytedance.android.live.m.e.a(m.class);
        l.b(a, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(a, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (innerContextEntity != null && (dataSource = innerContextEntity.getDataSource()) != null && (roomData = dataSource.getRoomData()) != null && roomData.getId() != 0) {
            long id = roomData.getId();
            if (currentRoom == null || id != currentRoom.getId()) {
                Bundle bundle = new Bundle();
                HashMap mobParams = innerContextEntity.getMobParams();
                if (mobParams != null) {
                    Iterator it = ((Map) ZeusTransformUtils.preCheckCast(mobParams, Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                        bundle.putString((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
                    }
                }
                if (currentRoom != null) {
                    Bundle buildRoomArgs = ArgumentsBuilder.buildRoomArgs(roomData);
                    buildRoomArgs.putAll(bundle);
                    l.b(buildRoomArgs, "ArgumentsBuilder.buildRo…utAll(logExtra)\n        }");
                    a.a().a(new JumpToOtherRoomEvent(roomData.getId(), buildRoomArgs));
                    return true;
                }
                Activity activity = ZeusTransformUtils.getActivity(innerContextEntity, "com.byted.broadcast.lite");
                if (activity != null) {
                    h.k().i().openRoom((Context) ZeusTransformUtils.preCheckCast(activity, Context.class, "com.byted.broadcast.lite"), new c.a().a(roomData.getId()).p(roomData.getRequestId()).q(roomData.getLog_pb()).s("order_center").e("live_product_card").a(bundle).a(roomData));
                    return true;
                }
            }
        }
        return false;
    }
}
