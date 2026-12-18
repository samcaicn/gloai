package com.bytedance.android.live.liveinteract.chatroom.chatroom.vm;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.rxutils.n;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.message.model.ce;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.a;
import com.ss.ugc.live.b.a.a_.b;
import com.ss.ugc.live.b.a.c_.d;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: MicRoomHostViewModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000eJ\u000e\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u0007J\b\u0010 \u001a\u00020\u001cH\u0014J\u0012\u0010!\u001a\u00020\u001c2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016R\u001d\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006$"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/vm/MicRoomHostViewModel;", "Lcom/bytedance/android/live/core/rxutils/RxViewModel;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "()V", "hostList", "Landroidx/lifecycle/MutableLiveData;", "", "", "getHostList", "()Landroid/arch/lifecycle/MutableLiveData;", "hostStats", "", "getHostStats", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "getMessageManager", "()Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "setMessageManager", "(Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;)V", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "initViewModel", "", "dataCenter", "isMicRoomHost", "uid", "onCleared", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.h.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class MicRoomHostViewModel extends n implements g {

    /* renamed from: a, reason: collision with root package name */
    private final MutableLiveData<Boolean> f4783a = new MutableLiveData<>();

    /* renamed from: b, reason: collision with root package name */
    private final MutableLiveData<List<String>> f4784b = new MutableLiveData<>();

    /* renamed from: c, reason: collision with root package name */
    private a f4785c;
    private d d;
    private Room e;

    public final MutableLiveData<Boolean> a() {
        return this.f4783a;
    }

    public final void a(a aVar) {
        OfficialChannelInfo officialChannelInfo;
        l.d(aVar, "dataCenter");
        this.f4785c = aVar;
        this.f4783a.setValue(false);
        this.f4784b.setValue(s.a());
        a aVar2 = this.f4785c;
        d dVar = aVar2 != null ? (d) ZeusTransformUtils.preCheckCast(aVar2.e("data_message_manager"), d.class, "com.byted.broadcast.lite") : null;
        this.d = dVar;
        if (dVar != null) {
            dVar.a(MessageType.OFFICIAL_CHANNEL_MESSAGE.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
        a aVar3 = this.f4785c;
        Room room = aVar3 != null ? (Room) ZeusTransformUtils.preCheckCast(aVar3.e("data_room"), Room.class, "com.byted.broadcast.lite") : null;
        this.e = room;
        if (room == null || (officialChannelInfo = room.officialChannelInfo) == null) {
            return;
        }
        this.f4783a.setValue(Boolean.valueOf(officialChannelInfo.hasHostPermission));
        this.f4784b.setValue(officialChannelInfo.hostUids);
        aVar.a("data_microom_host_stats", this.f4783a.getValue());
    }

    @Override // com.bytedance.android.live.core.rxutils.n, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        d dVar = this.d;
        if (dVar != null) {
            dVar.a((g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
    }

    public void onMessage(b bVar) {
        ce.a aVar;
        List<String> list;
        f user;
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (bVar2 == null) {
            return;
        }
        com.bytedance.android.live.user.IUserService bVar3 = (com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite");
        String b2 = (bVar3 == null || (user = bVar3.user()) == null) ? null : user.b();
        if (!ZeusTransformUtils.instanceOf(bVar2, ce.class) || ((ce) ZeusTransformUtils.preCheckCast(bVar2, ce.class, "com.byted.broadcast.lite")).a != 4 || (aVar = ((ce) ZeusTransformUtils.preCheckCast(bVar2, ce.class, "com.byted.broadcast.lite")).e) == null || (list = aVar.a) == null) {
            return;
        }
        this.f4783a.setValue(Boolean.valueOf(list.contains(b2)));
        this.f4784b.setValue(list);
        a aVar2 = this.f4785c;
        if (aVar2 != null) {
            aVar2.a("data_microom_host_stats", this.f4783a.getValue());
        }
    }

    public final boolean a(String str) {
        l.d(str, "uid");
        List list = (List) ZeusTransformUtils.preCheckCast(this.f4784b.getValue(), List.class, "com.byted.broadcast.lite");
        if (list != null) {
            return list.contains(str);
        }
        return false;
    }
}
