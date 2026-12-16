package com.bytedance.android.livesdk.chatroom.room;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.Metadata;

/* compiled from: LiveZygoteEventHub.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0007R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0007R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0007R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0007R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0007R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0007R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0007R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0010¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0012R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\t0\u0010¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0012R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0007R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020'0\u0010¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0012R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\t0\u0010¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u0012R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u0007R\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u0007R\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u0007R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020\t0\u0010¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u0012R\u0017\u00109\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\u0007R\u0017\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\u0012R\u0017\u0010=\u001a\b\u0012\u0004\u0012\u00020'0\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\u0007R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020\t0\u0010¢\u0006\b\n\u0000\u001a\u0004\b@\u0010\u0012¨\u0006A"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/room/LiveZygoteEventHub;", "", "()V", "crashPopEvent", "Landroidx/lifecycle/MutableLiveData;", "", "getCrashPopEvent", "()Landroid/arch/lifecycle/MutableLiveData;", "endRoom", "", "getEndRoom", "enterFailed", "getEnterFailed", "exitPage", "getExitPage", "hideInteraction", "Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "getHideInteraction", "()Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "hideLoading", "getHideLoading", "initRoom", "getInitRoom", "interactionResume", "getInteractionResume", "isScrolling", "leaveForProfile", "getLeaveForProfile", "legacyPull", "getLegacyPull", "liveIllegal", "getLiveIllegal", "mediaGeneratingViewShowing", "getMediaGeneratingViewShowing", "mediaStartRender", "getMediaStartRender", "prePull", "getPrePull", "preShowInteraction", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getPreShowInteraction", "resetPlayer", "getResetPlayer", "roomScrolled", "getRoomScrolled", "showInteraction", "getShowInteraction", "showLiveEnd", "getShowLiveEnd", "showMediaVideoBackground", "getShowMediaVideoBackground", "startEnter", "getStartEnter", "startEnterRoomRequest", "getStartEnterRoomRequest", "startPull", "getStartPull", "tryShowLoading", "getTryShowLoading", "updateInteraction", "getUpdateInteraction", "updateRoom", "getUpdateRoom", "visible", "getVisible", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.room.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveZygoteEventHub {
    private final MutableLiveData<Boolean> A;
    private final com.bytedance.ies.sdk.widgets.e<Boolean> B;
    private final MutableLiveData<Boolean> a = new MutableLiveData<>();
    private final MutableLiveData<Room> b = new MutableLiveData<>();
    private final MutableLiveData<Boolean> c = new MutableLiveData<>();
    private final MutableLiveData<Object> d = new MutableLiveData<>();
    private final MutableLiveData<Boolean> e = new MutableLiveData<>();
    private final MutableLiveData<Boolean> f = new MutableLiveData<>();
    private final com.bytedance.ies.sdk.widgets.e<Boolean> g = new com.bytedance.ies.sdk.widgets.e<>();
    private final MutableLiveData<Boolean> h = new MutableLiveData<>();
    private final com.bytedance.ies.sdk.widgets.e<Room> i = new com.bytedance.ies.sdk.widgets.e<>();
    private final com.bytedance.ies.sdk.widgets.e<Room> j = new com.bytedance.ies.sdk.widgets.e<>();
    private final com.bytedance.ies.sdk.widgets.e<Boolean> k = new com.bytedance.ies.sdk.widgets.e<>();
    private final com.bytedance.ies.sdk.widgets.e<Object> l = new com.bytedance.ies.sdk.widgets.e<>();
    private final MutableLiveData<Boolean> m;
    private final MutableLiveData<Boolean> n;
    private final MutableLiveData<String> o;
    private final MutableLiveData<String> p;
    private final MutableLiveData<Boolean> q;
    private final MutableLiveData<Boolean> r;
    private final MutableLiveData<Boolean> s;
    private final MutableLiveData<Boolean> t;
    private final MutableLiveData<Boolean> u;
    private final com.bytedance.ies.sdk.widgets.e<Boolean> v;
    private final MutableLiveData<Boolean> w;
    private final com.bytedance.ies.sdk.widgets.e<Boolean> x;
    private final MutableLiveData<Boolean> y;
    private final MutableLiveData<Boolean> z;

    public LiveZygoteEventHub() {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.postValue(false);
        this.m = mutableLiveData;
        this.n = new MutableLiveData<>();
        this.o = new MutableLiveData<>();
        this.p = new MutableLiveData<>();
        this.q = new MutableLiveData<>();
        this.r = new MutableLiveData<>();
        this.s = new MutableLiveData<>();
        this.t = new MutableLiveData<>();
        this.u = new MutableLiveData<>();
        this.v = new com.bytedance.ies.sdk.widgets.e<>();
        this.w = new MutableLiveData<>();
        this.x = new com.bytedance.ies.sdk.widgets.e<>();
        this.y = new MutableLiveData<>();
        this.z = new MutableLiveData<>();
        this.A = new MutableLiveData<>();
        com.bytedance.ies.sdk.widgets.e<Boolean> eVar = new com.bytedance.ies.sdk.widgets.e<>();
        eVar.setValue(false);
        this.B = eVar;
    }

    public final MutableLiveData<Boolean> a() {
        return this.a;
    }

    public final MutableLiveData<Room> b() {
        return this.b;
    }

    public final MutableLiveData<Object> c() {
        return this.d;
    }

    public final MutableLiveData<Boolean> d() {
        return this.e;
    }

    public final MutableLiveData<Boolean> e() {
        return this.f;
    }

    public final com.bytedance.ies.sdk.widgets.e<Boolean> f() {
        return this.g;
    }

    public final MutableLiveData<Boolean> g() {
        return this.h;
    }

    public final com.bytedance.ies.sdk.widgets.e<Room> h() {
        return this.j;
    }

    public final com.bytedance.ies.sdk.widgets.e<Boolean> i() {
        return this.k;
    }

    public final com.bytedance.ies.sdk.widgets.e<Object> j() {
        return this.l;
    }

    public final MutableLiveData<Boolean> k() {
        return this.m;
    }

    public final MutableLiveData<Boolean> l() {
        return this.n;
    }

    public final MutableLiveData<String> m() {
        return this.o;
    }

    public final MutableLiveData<String> n() {
        return this.p;
    }

    public final MutableLiveData<Boolean> o() {
        return this.q;
    }

    public final MutableLiveData<Boolean> p() {
        return this.r;
    }

    public final MutableLiveData<Boolean> q() {
        return this.s;
    }

    public final MutableLiveData<Boolean> r() {
        return this.t;
    }

    public final MutableLiveData<Boolean> s() {
        return this.u;
    }

    public final com.bytedance.ies.sdk.widgets.e<Boolean> t() {
        return this.v;
    }

    public final MutableLiveData<Boolean> u() {
        return this.w;
    }

    public final com.bytedance.ies.sdk.widgets.e<Boolean> v() {
        return this.x;
    }

    public final MutableLiveData<Boolean> w() {
        return this.y;
    }

    public final MutableLiveData<Boolean> x() {
        return this.z;
    }

    public final MutableLiveData<Boolean> y() {
        return this.A;
    }
}
