package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic;

import android.content.Context;
import android.util.Log;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBroadcastStatus;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarDataManager;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.setting.ToolbarDynamicConfig;
import com.bytedance.android.livesdk.d.mvvm.Property;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.en;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.LiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.ToolbarComponentData;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.live.datacontext.IConstantNullable;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: BottomToolbarViewModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 62\u00020\u00012\u00020\u0002:\u00016B\u0017\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0003J,\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00142\u001a\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020$\u0012\u0006\u0012\u0004\u0018\u00010%\u0012\u0004\u0012\u00020 0#H\u0002J\u0010\u0010&\u001a\u00020 2\u0006\u0010'\u001a\u00020(H\u0002J\b\u0010)\u001a\u00020 H\u0014J\u0012\u0010*\u001a\u00020 2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u0006\u0010-\u001a\u00020 J\u000e\u0010.\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0014J\u0010\u0010/\u001a\u00020 2\u0006\u00100\u001a\u000201H\u0002J\b\u00102\u001a\u00020 H\u0002J\u0010\u00103\u001a\u00020 2\u0006\u00104\u001a\u00020\u0014H\u0002J\u001a\u00105\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010%H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000e\u0010\u0010R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/BottomToolbarViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "context", "Landroid/content/Context;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Landroid/content/Context;Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "cd", "Lio/reactivex/disposables/CompositeDisposable;", "componentConfigManager", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/ComponentConfigManager;", "dataManager", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarDataManager;", "isAnchor", "", "()Z", "isAnchor$delegate", "Lkotlin/Lazy;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "toolbarOperateManager", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/ToolbarOperateManager;", "checkToolbarDataAndAddMini", "Lcom/bytedance/android/livesdkapi/depend/model/live/ToolbarComponentData;", "toolbarData", "", "createButtonModel", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;", "constant", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants;", "doubleCheckToolbarData", "", "room", "onSuccess", "Lkotlin/Function2;", "", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveToolbarData;", "logMsgDebugInfo", "msg", "Lcom/bytedance/android/livesdk/message/model/ToolBarControlMessage;", "onCleared", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onRoomUiDestory", "onRoomUiLoadFinished", "onToolbarEvent", "event", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarDataManager$AbsToolbarEvent;", "registerPlaceHold", "updateCommerceData", "it", "updateToolbarDataInRoom", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BottomToolbarViewModel extends ViewModel implements com.ss.ugc.live.b.a.c_.g {
    public static final a a = new a(null);
    private Room b;
    private final kotlin.g c;
    private NewToolbarDataManager d;
    private CompositeDisposable e;
    private final ComponentConfigManager f;
    private final ToolbarOperateManager g;
    private Context h;
    private final com.bytedance.ies.sdk.widgets.a i;

    /* compiled from: BottomToolbarViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.a$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class AnonymousClass1 extends m implements Function1<com.ss.ugc.live.b.a.c_.d, ab> {
        AnonymousClass1() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(obj, com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(com.ss.ugc.live.b.a.c_.d dVar) {
            com.ss.ugc.live.b.a.c_.d dVar2 = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
            l.d(dVar2, "it");
            dVar2.a(MessageType.TOOLBAR_CONTROL_MESSAGE.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(BottomToolbarViewModel.this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BottomToolbarViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<com.bytedance.android.live.network.response.d<Room>> {
        final /* synthetic */ BottomToolbarViewModel a;
        final /* synthetic */ Room b;
        final /* synthetic */ Function2 c;

        b(BottomToolbarViewModel bottomToolbarViewModel, Room room, Function2 function2) {
            Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
            this.a = bottomToolbarViewModel;
            this.b = room;
            this.c = function22;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Room> dVar) {
            Room room;
            if (dVar == null || (room = (Room) ZeusTransformUtils.preCheckCast(dVar.data, Room.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            this.a.b(room);
            this.a.a(this.b, room.toolbarData);
            this.c.invoke("Double check Success", room.toolbarData);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BottomToolbarViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<Throwable> {
        final /* synthetic */ Function2 a;
        final /* synthetic */ Room b;

        c(Function2 function2, Room room) {
            this.a = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
            this.b = room;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.android.live.core.b_.a.c("NewToolbarLog", "Double Check Toolbar Data Error: " + th);
            this.a.invoke("Double Check Error", this.b.toolbarData);
        }
    }

    /* compiled from: BottomToolbarViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarDataManager$AbsToolbarEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Consumer<NewToolbarDataManager.a> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((NewToolbarDataManager.a) ZeusTransformUtils.preCheckCast(obj, NewToolbarDataManager.a.class, "com.byted.broadcast.lite"));
        }

        public final void a(NewToolbarDataManager.a aVar) {
            if (aVar != null) {
                BottomToolbarViewModel.this.a(aVar);
            }
        }
    }

    /* compiled from: BottomToolbarViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f<T> implements Consumer<Throwable> {
        public static final f a = new f();

        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            if (com.bytedance.android.livesdk.utils.k.a()) {
                l.b(th, "it");
                throw th;
            }
            com.bytedance.android.live.core.b_.a.e("NewToolbarLog", "Action Event Crash.");
        }
    }

    /* compiled from: BottomToolbarViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarDataManager$AbsToolbarEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g<T> implements Consumer<NewToolbarDataManager.a> {
        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((NewToolbarDataManager.a) ZeusTransformUtils.preCheckCast(obj, NewToolbarDataManager.a.class, "com.byted.broadcast.lite"));
        }

        public final void a(NewToolbarDataManager.a aVar) {
            if (aVar != null) {
                BottomToolbarViewModel.this.a(aVar);
            }
        }
    }

    /* compiled from: BottomToolbarViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "from", "", "toolbarData", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveToolbarData;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.a$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h extends m implements Function2<String, LiveToolbarData, ab> {
        h() {
            super(2);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"), (LiveToolbarData) ZeusTransformUtils.preCheckCast(obj2, LiveToolbarData.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(String str, LiveToolbarData liveToolbarData) {
            List list;
            l.d(str, "from");
            com.bytedance.android.live.core.b_.a.c("NewToolbarLog", "init toolbar data by " + str);
            if (liveToolbarData == null || (list = liveToolbarData.toolbarDataList) == null) {
                list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            }
            l.b(list, "toolbarData?.toolbarDataList?: mutableListOf()");
            ToolbarComponentData a = BottomToolbarViewModel.a(BottomToolbarViewModel.this, list);
            if (a != null) {
                list.add(a);
            }
            if (liveToolbarData != null) {
                liveToolbarData.toolbarDataList = list;
            }
            NewToolbarDataManager newToolbarDataManager = BottomToolbarViewModel.this.d;
            if (newToolbarDataManager != null) {
                newToolbarDataManager.a(liveToolbarData);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BottomToolbarViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;", "invoke", "com/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/BottomToolbarViewModel$onToolbarEvent$2$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.a$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i extends m implements Function1<NewToolbarModel, ab> {
        final /* synthetic */ NewToolbarDataManager.a b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(NewToolbarDataManager.a aVar) {
            super(1);
            this.b = aVar;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((NewToolbarModel) ZeusTransformUtils.preCheckCast(obj, NewToolbarModel.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(NewToolbarModel newToolbarModel) {
            l.d(newToolbarModel, "it");
            BottomToolbarViewModel.this.g.b(((NewToolbarDataManager.b) ZeusTransformUtils.preCheckCast(this.b, NewToolbarDataManager.b.class, "com.byted.broadcast.lite")).getB());
            BottomToolbarViewModel.this.g.c(((NewToolbarDataManager.b) ZeusTransformUtils.preCheckCast(this.b, NewToolbarDataManager.b.class, "com.byted.broadcast.lite")).getB());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BottomToolbarViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.a$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j extends m implements Function1<NewToolbarModel, ab> {
        j() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((NewToolbarModel) ZeusTransformUtils.preCheckCast(obj, NewToolbarModel.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(NewToolbarModel newToolbarModel) {
            l.d(newToolbarModel, "it");
            BottomToolbarViewModel.this.g.c(newToolbarModel);
            BottomToolbarViewModel.this.g.b(newToolbarModel);
        }
    }

    public static final /* synthetic */ ToolbarComponentData a(BottomToolbarViewModel bottomToolbarViewModel, List list) {
        return bottomToolbarViewModel.a((List<ToolbarComponentData>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    public BottomToolbarViewModel(Context context, com.bytedance.ies.sdk.widgets.a aVar) {
        r<com.ss.ugc.live.b.a.c_.d> i2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(aVar, "dataCenter");
        this.h = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.i = aVar;
        this.c = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new d(), Function0.class, "com.byted.broadcast.lite"));
        this.e = new CompositeDisposable();
        this.f = new ComponentConfigManager();
        this.g = new ToolbarOperateManager(aVar);
        ToolbarComponentCheckManager.a.a();
        RoomContext a2 = RoomContext.a.a(RoomContext.b, aVar, 0L, 2, null);
        if (a2 != null && (i2 = a2.i()) != null) {
            i2.a((Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function1.class, "com.byted.broadcast.lite"));
        }
        SettingKey<Boolean> settingKey = LiveConfigSettingKeys.TOOLBAR_CHANGE_REGISTER_PLACEHOLD_TIME;
        l.b(settingKey, "LiveConfigSettingKeys.TO…E_REGISTER_PLACEHOLD_TIME");
        if (!((Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            a();
        }
        com.bytedance.android.live.core.b_.a.c("NewToolbarLog", "ViewModel init finish");
    }

    /* compiled from: BottomToolbarViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends m implements Function0<Boolean> {
        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return (Boolean) ZeusTransformUtils.preCheckCast(BottomToolbarViewModel.this.i.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: BottomToolbarViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/BottomToolbarViewModel$Companion;", "", "()V", "getViewModel", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/BottomToolbarViewModel;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final BottomToolbarViewModel a(com.bytedance.ies.sdk.widgets.a aVar) {
            r<ViewModel> E;
            if (aVar == null) {
                return null;
            }
            RoomContext a = RoomContext.a.a(RoomContext.b, aVar, 0L, 2, null);
            ViewModel viewModel = (a == null || (E = a.E()) == null) ? null : (ViewModel) ZeusTransformUtils.preCheckCast(E.c(), ViewModel.class, "com.byted.broadcast.lite");
            return (BottomToolbarViewModel) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(viewModel, BottomToolbarViewModel.class) ? viewModel : null, BottomToolbarViewModel.class, "com.byted.broadcast.lite");
        }
    }

    private final void a() {
        ToolbarComponentCheckManager.a.a((NewToolbarButtonConstants) ZeusTransformUtils.preCheckCast(NewToolbarButtonConstants.CommerceCart.INSTANCE, NewToolbarButtonConstants.class, "com.byted.broadcast.lite"));
    }

    public void onCleared() {
        super.onCleared();
        this.e.dispose();
        this.h = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast((Object) null, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        com.bytedance.android.live.core.b_.a.c("NewToolbarLog", "vm clear finish this is :" + hashCode());
    }

    public final void a(Room room) {
        Property<NewToolbarDataManager.a> a2;
        Disposable subscribe;
        Property<NewToolbarDataManager.a> a3;
        Disposable subscribe2;
        l.d(room, "room");
        Log.i("NewToolbarLog", "onRoomEnter");
        SettingKey<Boolean> settingKey = LiveConfigSettingKeys.TOOLBAR_CHANGE_REGISTER_PLACEHOLD_TIME;
        l.b(settingKey, "LiveConfigSettingKeys.TO…E_REGISTER_PLACEHOLD_TIME");
        Object value = settingKey.getValue();
        l.b(value, "LiveConfigSettingKeys.TO…STER_PLACEHOLD_TIME.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            a();
        }
        this.b = room;
        if (!this.e.isDisposed()) {
            this.e.dispose();
        }
        this.e = new CompositeDisposable();
        this.d = new NewToolbarDataManager(this.i);
        ComponentConfigManager componentConfigManager = this.f;
        com.bytedance.ies.sdk.widgets.a aVar = this.i;
        Context context = this.h;
        if (context == null) {
            context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "ResUtil.getContext()");
        }
        componentConfigManager.a(aVar, context, this.e);
        this.g.a(this.f);
        SettingKey<Boolean> settingKey2 = LiveConfigSettingKeys.LIVE_TOOLBAR_ADD_RX_CRASH_UPLOAD;
        l.b(settingKey2, "LiveConfigSettingKeys.LI…OLBAR_ADD_RX_CRASH_UPLOAD");
        Object value2 = settingKey2.getValue();
        l.b(value2, "LiveConfigSettingKeys.LI…ADD_RX_CRASH_UPLOAD.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            NewToolbarDataManager newToolbarDataManager = this.d;
            if (newToolbarDataManager != null && (a3 = newToolbarDataManager.a()) != null && (subscribe2 = a3.subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(glide.a, Consumer.class, "com.byted.broadcast.lite"))) != null) {
                com.bytedance.android.live.core.rxutils.k.a(subscribe2, this.e);
            }
        } else {
            NewToolbarDataManager newToolbarDataManager2 = this.d;
            if (newToolbarDataManager2 != null && (a2 = newToolbarDataManager2.a()) != null && (subscribe = a2.subscribe((Consumer) ZeusTransformUtils.preCheckCast(new g(), Consumer.class, "com.byted.broadcast.lite"))) != null) {
                com.bytedance.android.live.core.rxutils.k.a(subscribe, this.e);
            }
        }
        a(room, (Function2<? super String, ? super LiveToolbarData, ab>) ZeusTransformUtils.preCheckCast(new h(), Function2.class, "com.byted.broadcast.lite"));
    }

    private final ToolbarComponentData a(List<ToolbarComponentData> list) {
        Object obj;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (com.bytedance.android.live.core.utils.l.b(this.i, false, 1, (Object) null) && ((ToolbarBroadcastStatus) ZeusTransformUtils.preCheckCast(this.i.b("data_live_mini_app_commerce_status", new ToolbarBroadcastStatus()), ToolbarBroadcastStatus.class, "com.byted.broadcast.lite")).getB()) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.i.a((ToolbarComponentData) ZeusTransformUtils.preCheckCast(obj, ToolbarComponentData.class, "com.byted.broadcast.lite"), false).getB() == 3) {
                    break;
                }
            }
            if (((ToolbarComponentData) ZeusTransformUtils.preCheckCast(obj, ToolbarComponentData.class, "com.byted.broadcast.lite")) == null) {
                ToolbarComponentData toolbarComponentData = new ToolbarComponentData();
                toolbarComponentData.id = 3;
                toolbarComponentData.name = ToolbarButton.MINI_APP.name();
                toolbarComponentData.operate = 6;
                toolbarComponentData.showType = 1;
                return toolbarComponentData;
            }
        }
        return null;
    }

    private final void a(Room room, Function2<? super String, ? super LiveToolbarData, ab> function2) {
        RoomRetrofitApi roomRetrofitApi;
        Observable<com.bytedance.android.live.network.response.d<Room>> roomInfoByScene;
        Observable observeOn;
        Observable subscribeOn;
        Disposable subscribe;
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        if (!(room.roomCart != null) && room.hasCommerceGoods) {
            com.bytedance.android.live.network.b b2 = com.bytedance.android.livesdk.al.h.k().b();
            if (b2 == null || (roomRetrofitApi = (RoomRetrofitApi) ZeusTransformUtils.preCheckCast(b2.a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")) == null || (roomInfoByScene = roomRetrofitApi.getRoomInfoByScene(room.getId(), "room_toolbar")) == null || (observeOn = roomInfoByScene.observeOn(AndroidSchedulers.mainThread())) == null || (subscribeOn = observeOn.subscribeOn(Schedulers.io())) == null || (subscribe = subscribeOn.subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(this, room, function22), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new c(function22, room), Consumer.class, "com.byted.broadcast.lite"))) == null) {
                return;
            }
            com.bytedance.android.live.core.rxutils.k.a(subscribe, this.e);
            return;
        }
        function22.invoke("Direct Load", room.toolbarData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Room room, LiveToolbarData liveToolbarData) {
        w<Room> a2;
        Room room2;
        if (liveToolbarData != null) {
            room.toolbarData = liveToolbarData;
            RoomContext a3 = RoomContext.a.a(RoomContext.b, this.i, 0L, 2, null);
            if (a3 == null || (a2 = a3.a()) == null || (room2 = (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            room2.toolbarData = liveToolbarData;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Room room) {
        w<Room> a2;
        Room room2;
        w<Room> a3;
        Room room3;
        RoomContext a4 = RoomContext.a.a(RoomContext.b, this.i, 0L, 2, null);
        if (a4 != null && (a3 = a4.a()) != null && (room3 = (Room) ZeusTransformUtils.preCheckCast(a3.a(), Room.class, "com.byted.broadcast.lite")) != null) {
            room3.roomCart = room.roomCart;
        }
        RoomContext a5 = RoomContext.a.a(RoomContext.b, this.i, 0L, 2, null);
        if (a5 == null || (a2 = a5.a()) == null || (room2 = (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        room2.hasCommerceGoods = room.hasCommerceGoods;
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        NewToolbarDataManager newToolbarDataManager;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        Log.e("NewToolbarLog", String.valueOf(bVar2));
        if (ZeusTransformUtils.instanceOf(bVar2, en.class)) {
            if (com.bytedance.android.livesdk.utils.k.a() || ToolbarDynamicConfig.a()) {
                a((en) ZeusTransformUtils.preCheckCast(bVar2, en.class, "com.byted.broadcast.lite"));
            }
            if ((com.bytedance.android.live.core.utils.l.b(this.i, false, 1, (Object) null) && ((en) ZeusTransformUtils.preCheckCast(bVar2, en.class, "com.byted.broadcast.lite")).b == 2 && ((en) ZeusTransformUtils.preCheckCast(bVar2, en.class, "com.byted.broadcast.lite")).a == 3) || (newToolbarDataManager = this.d) == null) {
                return;
            }
            newToolbarDataManager.a((en) ZeusTransformUtils.preCheckCast(bVar2, en.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(NewToolbarDataManager.a aVar) {
        if (ZeusTransformUtils.instanceOf(aVar, NewToolbarDataManager.b.class)) {
            StringBuilder sb = new StringBuilder();
            sb.append("onToolbarEvent:");
            NewToolbarModel a2 = ((NewToolbarDataManager.b) ZeusTransformUtils.preCheckCast(aVar, NewToolbarDataManager.b.class, "com.byted.broadcast.lite")).getA();
            sb.append(a2 != null ? a2.toString() : null);
            sb.append("-");
            sb.append(((NewToolbarDataManager.b) ZeusTransformUtils.preCheckCast(aVar, NewToolbarDataManager.b.class, "com.byted.broadcast.lite")).getB().toString());
            sb.append("-");
            sb.append(aVar.getA());
            sb.append("-");
            sb.append(aVar.getB());
            Log.i("NewToolbarLog", sb.toString());
            switch (aVar.getA()) {
                case 1:
                    this.g.a("up", ((NewToolbarDataManager.b) ZeusTransformUtils.preCheckCast(aVar, NewToolbarDataManager.b.class, "com.byted.broadcast.lite")).getB(), (Function1) ZeusTransformUtils.preCheckCast(new j(), Function1.class, "com.byted.broadcast.lite"));
                    return;
                case 2:
                    this.g.d(((NewToolbarDataManager.b) ZeusTransformUtils.preCheckCast(aVar, NewToolbarDataManager.b.class, "com.byted.broadcast.lite")).getB());
                    this.g.a(((NewToolbarDataManager.b) ZeusTransformUtils.preCheckCast(aVar, NewToolbarDataManager.b.class, "com.byted.broadcast.lite")).getB());
                    return;
                case 3:
                    this.g.d(((NewToolbarDataManager.b) ZeusTransformUtils.preCheckCast(aVar, NewToolbarDataManager.b.class, "com.byted.broadcast.lite")).getB());
                    return;
                case 4:
                    this.g.d(((NewToolbarDataManager.b) ZeusTransformUtils.preCheckCast(aVar, NewToolbarDataManager.b.class, "com.byted.broadcast.lite")).getB());
                    this.g.b(((NewToolbarDataManager.b) ZeusTransformUtils.preCheckCast(aVar, NewToolbarDataManager.b.class, "com.byted.broadcast.lite")).getB());
                    return;
                case 5:
                    this.g.a(((NewToolbarDataManager.b) ZeusTransformUtils.preCheckCast(aVar, NewToolbarDataManager.b.class, "com.byted.broadcast.lite")).getB(), aVar.getB());
                    return;
                case 6:
                    if (((NewToolbarDataManager.b) ZeusTransformUtils.preCheckCast(aVar, NewToolbarDataManager.b.class, "com.byted.broadcast.lite")).getA() != null) {
                        this.g.d(((NewToolbarDataManager.b) ZeusTransformUtils.preCheckCast(aVar, NewToolbarDataManager.b.class, "com.byted.broadcast.lite")).getA());
                        this.g.a(((NewToolbarDataManager.b) ZeusTransformUtils.preCheckCast(aVar, NewToolbarDataManager.b.class, "com.byted.broadcast.lite")).getA());
                        this.g.a("switch", ((NewToolbarDataManager.b) ZeusTransformUtils.preCheckCast(aVar, NewToolbarDataManager.b.class, "com.byted.broadcast.lite")).getB(), (Function1) ZeusTransformUtils.preCheckCast(new i(aVar), Function1.class, "com.byted.broadcast.lite"));
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
        if (ZeusTransformUtils.instanceOf(aVar, NewToolbarDataManager.c.class)) {
            com.bytedance.android.live.core.b_.a.c("NewToolbarLog", "onToolbarEvent:" + aVar.getA() + "-" + aVar.getB());
            int a3 = aVar.getA();
            if (a3 == 100) {
                this.g.a(((NewToolbarDataManager.c) ZeusTransformUtils.preCheckCast(aVar, NewToolbarDataManager.c.class, "com.byted.broadcast.lite")).c());
            } else {
                if (a3 != 101) {
                    return;
                }
                this.g.b(((NewToolbarDataManager.c) ZeusTransformUtils.preCheckCast(aVar, NewToolbarDataManager.c.class, "com.byted.broadcast.lite")).c());
            }
        }
    }

    private final void a(en enVar) {
        String str;
        String str2;
        String str3;
        StringBuilder sb = new StringBuilder("Receive msg:");
        sb.append(enVar.a);
        sb.append(" ");
        sb.append(enVar.d);
        sb.append(" ");
        int i2 = enVar.b;
        if (i2 == 1) {
            str = "UP";
        } else if (i2 == 2) {
            str = "DOWN";
        } else if (i2 == 3) {
            str = "HasPermission";
        } else if (i2 == 4) {
            str = "NoPermission";
        } else if (i2 != 5) {
            str = "unknown action：" + String.valueOf(enVar.b);
        } else {
            str = "UPDATE";
        }
        sb.append(str);
        sb.append(" ");
        int i3 = enVar.c;
        if (i3 != 0) {
            str2 = i3 != 1 ? String.valueOf(enVar.c) : "toMore";
        } else {
            str2 = "toToolbar";
        }
        sb.append(str2);
        sb.append(" ");
        CommonMessageData commonMessageData = enVar.baseMessage;
        if (commonMessageData == null || (str3 = commonMessageData.logId) == null) {
            str3 = "";
        }
        sb.append(str3);
        if (com.bytedance.android.livesdk.utils.k.a()) {
            sb.append(" ");
            sb.append(enVar.g);
        }
        com.bytedance.android.live.core.b_.a.c("NewToolbarLog", sb.toString());
        Log.i("NewToolbarLog", sb.toString());
    }
}
