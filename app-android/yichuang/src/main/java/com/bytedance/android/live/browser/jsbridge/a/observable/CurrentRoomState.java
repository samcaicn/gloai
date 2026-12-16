package com.bytedance.android.live.browser.jsbridge.a.observable;

import androidx.lifecycle.Observer;
import com.bytedance.android.annie.api.d.subscribe.BaseDataObsProvider;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.a;
import com.bytedance.ies.sdk.widgets.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: CurrentRoomState.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003B\u0011\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\n\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u000e\u001a\u00020\fH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/annie_state/observable/CurrentRoomState;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "Lcom/bytedance/android/annie/api/data/subscribe/BaseDataObsProvider;", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "currentValue", "key", "", "onChanged", "", "kvData", "onRelease", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.a.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CurrentRoomState extends BaseDataObsProvider<Room> implements Observer<d> {

    /* renamed from: b, reason: collision with root package name */
    private final a f2514b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CurrentRoomState() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.jsbridge.a.observable.CurrentRoomState.<init>():void");
    }

    @Override // androidx.lifecycle.Observer
    public /* synthetic */ void onChanged(d dVar) {
        a((d) ZeusTransformUtils.preCheckCast(dVar, d.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ CurrentRoomState(a aVar, int i, g gVar) {
        this((i & 1) != 0 ? (a) ZeusTransformUtils.preCheckCast((Object) null, a.class, "com.byted.broadcast.lite") : aVar);
    }

    public CurrentRoomState(a aVar) {
        this.f2514b = aVar;
        if (aVar != null) {
            aVar.b("data_room", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
    }

    public void a(d dVar) {
        b((CurrentRoomState) (dVar != null ? (Room) ZeusTransformUtils.preCheckCast(dVar.b(), Room.class, "com.byted.broadcast.lite") : null));
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public String c_() {
        return IStateObservingService.d.CURRENT_ROOM.getI();
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Room d() {
        Room room;
        a aVar = this.f2514b;
        if (aVar != null && (room = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite")) != null) {
            return room;
        }
        IService a2 = e.a(m.class);
        l.b(a2, "ServiceManager.getServic…ice::class.java\n        )");
        return ((m) ZeusTransformUtils.preCheckCast(a2, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataObservableProvider
    public void e() {
        a aVar = this.f2514b;
        if (aVar != null) {
            aVar.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
    }
}
