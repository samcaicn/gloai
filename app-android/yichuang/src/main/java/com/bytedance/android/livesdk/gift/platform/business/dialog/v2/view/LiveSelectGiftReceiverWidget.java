package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.b;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.GiftUserListFragment;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.jvm.functions.Function0;
import kotlin.u;

/* compiled from: LiveSelectGiftReceiverWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 <2\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u00032\u00020\u0005:\u0001<B\r\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001dH\u0002J\b\u0010\u001f\u001a\u00020\nH\u0016J\u0012\u0010 \u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\u0018\u0010#\u001a\u00020\u001d2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\fH\u0016J\u0012\u0010%\u001a\u00020\u001d2\b\u0010&\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010'\u001a\u00020\u001d2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u001f\u0010*\u001a\u00020\u001d2\u0010\u0010+\u001a\f\u0012\u0006\b\u0001\u0012\u00020-\u0018\u00010,H\u0016¢\u0006\u0002\u0010.J\u0018\u0010/\u001a\u00020\u001d2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\fH\u0016J\u001f\u00100\u001a\u00020\u001d2\u0010\u0010+\u001a\f\u0012\u0006\b\u0001\u0012\u00020-\u0018\u00010,H\u0016¢\u0006\u0002\u0010.J\u0018\u00101\u001a\u00020\u001d2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0016J\u0018\u00102\u001a\u00020\u001d2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0016J\b\u00103\u001a\u00020\u001dH\u0016J\u001a\u00104\u001a\u00020\u001d2\u0006\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u000108H\u0016J \u00109\u001a\u00020\u001d2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010:\u001a\u00020\nH\u0016J\b\u0010;\u001a\u00020\u001dH\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006="}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveSelectGiftReceiverWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Landroid/view/View$OnClickListener;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "Lcom/bytedance/android/live/liveinteract/plantform/base/IAnchorUserInfoCenter$Callback;", "viewModel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;)V", "NAME_MAX_LEN", "", "mAnchorList", "", "Lcom/bytedance/android/live/liveinteract/multianchor/model/AnchorLinkUser;", "mCurrentUser", "Lcom/bytedance/android/live/base/model/user/User;", "mGiftUserListFragment", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/GiftUserListFragment;", "mLinkPlayerInfoList", "", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "mUserAvatarView", "Landroid/widget/ImageView;", "mUserInfoList", "mUserNameView", "Landroid/widget/TextView;", "getViewModel", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "changeAnchorPosition", "", "checkDismissDialog", "getLayoutId", "handleStateChange", "state", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftDialogState;", "onApplicantListChanged", "list", "onChanged", "t", "onClick", v.a, "Landroid/view/View;", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onInviteeListChanged", "onLoad", "onOnlineAndWaitingListChanged", "onOnlineListChanged", "onUnload", "onUserLeaved", "userId", "", "interactId", "", "onWaitingListChanged", "totalCount", "updateCurrentUserInfo", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveSelectGiftReceiverWidget extends LiveRecyclableWidget implements View.OnClickListener, Observer<com.bytedance.ies.sdk.widgets.d>, b.InterfaceC0003b {
    public static final a a = new a(null);
    private final int b;
    private User c;
    private ImageView d;
    private GiftUserListFragment e;
    private TextView f;
    private List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> g;
    private List<User> h;
    private List<com.bytedance.android.live.liveinteract.multianchor.g.e> i;
    private final r j;

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e eVar) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.b.InterfaceC0003b
    public void a(List<com.bytedance.android.live.liveinteract.multianchor.g.e> list, int i) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.b.InterfaceC0003b
    public void b(List<User> list) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.b.InterfaceC0003b
    public void c(List<com.bytedance.android.live.liveinteract.multianchor.g.e> list) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.b.InterfaceC0003b
    public void e(List<User> list) {
    }

    /* compiled from: LiveSelectGiftReceiverWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function0<ab> {
        b() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            LiveSelectGiftReceiverWidget.this.c();
            com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.p(false, false, false, 7, null), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
            User f = LiveSelectGiftReceiverWidget.this.getJ().f();
            kotlin.jvm.internal.l.b(f, "viewModel.toUser");
            com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.a(f), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveSelectGiftReceiverWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftDialogState;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Observer<com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e> {
        c() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e eVar) {
            LiveSelectGiftReceiverWidget.this.a(eVar);
        }
    }

    /* renamed from: b, reason: from getter */
    public final r getJ() {
        return this.j;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveSelectGiftReceiverWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveSelectGiftReceiverWidget$Companion;", "", "()V", "AUDIO_LINK_MIC_SEND", "", "NORMAL_SEND_TO_ANCHOR", "SCENE_DEFAULT", "SEND_TO_PK_ANCHOR", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public void a(Object[] objArr) {
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.user_avatar, "id", "user_avatar"));
        kotlin.jvm.internal.l.b(findViewById, "findViewById(R.id.user_avatar)");
        this.d = (ImageView) ZeusTransformUtils.preCheckCast(findViewById, ImageView.class, "com.byted.broadcast.lite");
        this.f = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.user_name, "id", "user_name")), TextView.class, "com.byted.broadcast.lite");
        this.containerView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).addMultiAnchorLinkedListListener((b.InterfaceC0003b) ZeusTransformUtils.preCheckCast(this, b.InterfaceC0003b.class, "com.byted.broadcast.lite"));
    }

    public void b(Object[] objArr) {
        List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> list;
        this.j.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer<com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e>) ZeusTransformUtils.preCheckCast(new c(), Observer.class, "com.byted.broadcast.lite"));
        c();
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar == null || (list = (List) ZeusTransformUtils.preCheckCast(aVar.b("data_online_changed_list", this.g), List.class, "com.byted.broadcast.lite")) == null) {
            list = this.g;
        }
        this.g = list;
        this.dataCenter.b("data_online_changed_list", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        IService a2 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        List<com.bytedance.android.live.liveinteract.multianchor.g.e> multiAnchorLink = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getMultiAnchorLink();
        kotlin.jvm.internal.l.b(multiAnchorLink, "ServiceManager.getServic…ass.java).multiAnchorLink");
        this.i = multiAnchorLink;
        d();
    }

    public void a_() {
        Integer num;
        this.j.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
        this.dataCenter.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        int i = 0;
        if (aVar != null && (num = (Integer) ZeusTransformUtils.preCheckCast(aVar.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")) != null) {
            i = num.intValue();
        }
        if (com.bytedance.android.live.liveinteract.api.l.b(i, 4)) {
            return;
        }
        GiftManager inst = GiftManager.inst();
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(this.h, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable, 10)), Collection.class, "com.byted.broadcast.lite");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(Long.valueOf(((User) ZeusTransformUtils.preCheckCast(it.next(), User.class, "com.byted.broadcast.lite")).getLiveRoomId()));
        }
        inst.updateAnchorGiftList((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Integer num;
        GiftUserListFragment giftUserListFragment = this.e;
        if (giftUserListFragment == null || !giftUserListFragment.isShowing()) {
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            int i = 0;
            if (aVar != null && (num = (Integer) ZeusTransformUtils.preCheckCast(aVar.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")) != null) {
                i = num.intValue();
            }
            GiftUserListFragment.a aVar2 = GiftUserListFragment.a;
            r rVar = this.j;
            Context context = this.context;
            kotlin.jvm.internal.l.b(context, "context");
            GiftUserListFragment a2 = aVar2.a(rVar, context, this.g, this.h, i, (Function0) ZeusTransformUtils.preCheckCast(new b(), Function0.class, "com.byted.broadcast.lite"));
            this.e = a2;
            if (a2 != null) {
                Context context2 = this.context;
                if (context2 == null) {
                    throw new u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
                }
                a2.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(context2, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "GiftUserListFragment");
            }
            Room room = this.dataCenter != null ? (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
            String changeMode2String = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).changeMode2String(i);
            if (!com.bytedance.android.live.liveinteract.api.l.b(i, 4)) {
                GiftManager inst = GiftManager.inst();
                Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(this.h, Iterable.class, "com.byted.broadcast.lite");
                Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable, 10)), Collection.class, "com.byted.broadcast.lite");
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    collection.add(Long.valueOf(((User) ZeusTransformUtils.preCheckCast(it.next(), User.class, "com.byted.broadcast.lite")).getLiveRoomId()));
                }
                inst.updateAnchorGiftList((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"));
            }
            User f = this.j.f();
            kotlin.jvm.internal.l.b(f, "viewModel.toUser");
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.c.a(f.getId(), this.g.size(), room, changeMode2String);
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_select_gift_receiver_widget, "layout", "ttlive_dialog_select_gift_receiver_widget");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        User f = this.j.f();
        this.c = f;
        if ((f != null ? f.getAvatarThumb() : null) != null) {
            ImageView imageView = this.d;
            if (imageView == null) {
                kotlin.jvm.internal.l.c("mUserAvatarView");
            }
            User user = this.c;
            ImageModel avatarThumb = user != null ? user.getAvatarThumb() : null;
            ImageView imageView2 = this.d;
            if (imageView2 == null) {
                kotlin.jvm.internal.l.c("mUserAvatarView");
            }
            int width = imageView2.getWidth();
            ImageView imageView3 = this.d;
            if (imageView3 == null) {
                kotlin.jvm.internal.l.c("mUserAvatarView");
            }
            com.bytedance.android.livesdk.chatroom.utils.l.b(imageView, avatarThumb, width, imageView3.getHeight(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
        } else {
            ImageView imageView4 = this.d;
            if (imageView4 == null) {
                kotlin.jvm.internal.l.c("mUserAvatarView");
            }
            com.bytedance.android.livesdk.chatroom.utils.l.a(imageView4, ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
        }
        User user2 = this.c;
        String nickName = user2 != null ? user2.getNickName() : null;
        int length = nickName != null ? nickName.length() : 0;
        int i = this.b;
        if (length >= i) {
            nickName = kotlin.jvm.internal.l.a((String) ZeusTransformUtils.preCheckCast(nickName != null ? nickName.subSequence(0, i) : null, String.class, "com.byted.broadcast.lite"), "...");
        }
        TextView textView = this.f;
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(nickName, CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (kotlin.jvm.internal.l.a(dVar != null ? dVar.a() : null, "data_online_changed_list")) {
            List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> list = (List) ZeusTransformUtils.preCheckCast(dVar.b(), List.class, "com.byted.broadcast.lite");
            if (list == null) {
                list = this.g;
            }
            this.g = list;
        }
    }

    private final void d() {
        if (this.dataCenter != null) {
        }
        List list = com.bytedance.android.live.linkpk.c.h().ba;
        if (list != null) {
            this.h.clear();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                Iterator<com.bytedance.android.live.liveinteract.multianchor.g.e> it2 = this.i.iterator();
                while (it2.hasNext()) {
                    com.bytedance.android.live.liveinteract.multianchor.g.e eVar = (com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite");
                    if (kotlin.jvm.internal.l.a(str, eVar.b())) {
                        List<User> list2 = this.h;
                        User a2 = eVar.a();
                        kotlin.jvm.internal.l.b(a2, "j.user");
                        list2.add(a2);
                    }
                }
            }
            if (this.h.size() == 4) {
                User user = (User) ZeusTransformUtils.preCheckCast(this.h.get(2), User.class, "com.byted.broadcast.lite");
                List<User> list3 = this.h;
                list3.set(2, list3.get(3));
                this.h.set(3, user);
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.b.InterfaceC0003b
    public void a(List<com.bytedance.android.live.liveinteract.multianchor.g.e> list) {
        List<com.bytedance.android.live.liveinteract.multianchor.g.e> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 != null) {
            this.i = list2;
        }
        d();
    }
}
