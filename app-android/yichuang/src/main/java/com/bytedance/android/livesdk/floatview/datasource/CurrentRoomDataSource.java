package com.bytedance.android.livesdk.floatview.datasource;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: CurrentRoomDataSource.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J&\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u000bH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/floatview/datasource/CurrentRoomDataSource;", "Lcom/bytedance/android/livesdkapi/model/InnerContextEntity$FloatWindowDataSource;", "()V", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoomData", "runAfterDataReady", "", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "action", "Lkotlin/Function1;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.floatview.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CurrentRoomDataSource implements InnerContextEntity.FloatWindowDataSource {
    private final Room a;

    public CurrentRoomDataSource() {
        IService a = e.a(m.class);
        l.b(a, "ServiceManager.getServic…IRoomService::class.java)");
        this.a = ((m) ZeusTransformUtils.preCheckCast(a, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
    }

    /* renamed from: getRoomData, reason: from getter */
    public Room getA() {
        return this.a;
    }

    public void runAfterDataReady(LifecycleOwner lifecycleOwner, Function1<? super Room, ab> action) {
        Function1 function1 = (Function1) ZeusTransformUtils.wrapperContextForParams(action, Function1.class, "com.byted.broadcast.lite");
        l.d(function1, "action");
        Room room = this.a;
        if (room != null) {
            function1.invoke(room);
        }
    }
}
