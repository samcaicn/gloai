package com.bytedance.android.livesdk.gift.platform.core;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.api.LinkRankApi;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.ui.LinkGuestSendGiftView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.rank.IRankService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: GiftAnchorTicketWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u0012\u001a\u00020\u0010H\u0002J\u001f\u0010\u0013\u001a\u00020\u00102\u0010\u0010\u0014\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0016\u0018\u00010\u0015H\u0016¢\u0006\u0002\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00102\u0010\u0010\u0014\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0016\u0018\u00010\u0015H\u0016¢\u0006\u0002\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u00102\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0002J\b\u0010\u001d\u001a\u00020\u0010H\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/core/GiftAnchorTicketWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "guestSendGiftView", "Lcom/bytedance/android/live/ui/LinkGuestSendGiftView;", "mDialog", "Landroidx/fragment/app/DialogFragment;", "mDisposable", "Lio/reactivex/disposables/Disposable;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getLayoutId", "", "onChanged", "", "t", "onGuestRankClick", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onOnlineListChanged", "list", "", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "onUnload", "preCheck", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftAnchorTicketWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d> {
    private Disposable a;
    private LinkGuestSendGiftView b;
    private Room c;
    private DialogFragment d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftAnchorTicketWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/rank/model/LinkerRankListResponse;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.rank.model.e>> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.rank.model.e> dVar) {
            User user;
            DialogFragment dialogFragment;
            Dialog dialog;
            if ((dVar != null ? (com.bytedance.android.livesdk.rank.model.e) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.rank.model.e.class, "com.byted.broadcast.lite") : null) != null) {
                DialogFragment dialogFragment2 = GiftAnchorTicketWidget.this.d;
                if ((dialogFragment2 != null ? dialogFragment2.getDialog() : null) == null || !((dialogFragment = GiftAnchorTicketWidget.this.d) == null || (dialog = dialogFragment.getDialog()) == null || dialog.isShowing())) {
                    GiftAnchorTicketWidget giftAnchorTicketWidget = GiftAnchorTicketWidget.this;
                    IRankService iRankService = (IRankService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRankService.class), IRankService.class, "com.byted.broadcast.lite");
                    Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(GiftAnchorTicketWidget.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    if (context != null) {
                        Activity activity = (Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
                        com.bytedance.ies.sdk.widgets.a aVar = GiftAnchorTicketWidget.this.dataCenter;
                        com.bytedance.android.livesdk.rank.model.e eVar = (com.bytedance.android.livesdk.rank.model.e) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.rank.model.e.class, "com.byted.broadcast.lite");
                        if (eVar == null) {
                            eVar = new com.bytedance.android.livesdk.rank.model.e();
                        }
                        Room room = GiftAnchorTicketWidget.this.c;
                        if (room == null || (user = room.getOwner()) == null) {
                            user = new User();
                        }
                        giftAnchorTicketWidget.d = iRankService.getLinkerRankDialog(activity, aVar, eVar, user);
                        DialogFragment dialogFragment3 = GiftAnchorTicketWidget.this.d;
                        if (dialogFragment3 != null) {
                            Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(GiftAnchorTicketWidget.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                            if (context2 == null) {
                                throw new u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
                            }
                            dialogFragment3.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(context2, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "LinerRankDialog");
                            return;
                        }
                        return;
                    }
                    throw new u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftAnchorTicketWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "error", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<Throwable> {
        public static final b a = new b();

        b() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public void a(Object[] objArr) {
        View findViewById = this.containerView.findViewById(ZeusTransformUtils.mapRes(R.id.online_fans_ticket_count, "id", "online_fans_ticket_count"));
        l.b(findViewById, "containerView.findViewBy…online_fans_ticket_count)");
        this.b = (LinkGuestSendGiftView) ZeusTransformUtils.preCheckCast(findViewById, LinkGuestSendGiftView.class, "com.byted.broadcast.lite");
    }

    public void b(Object[] objArr) {
        IService a2 = com.bytedance.android.live.m.e.a(m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        this.c = ((m) ZeusTransformUtils.preCheckCast(a2, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (!b()) {
            LinkGuestSendGiftView linkGuestSendGiftView = this.b;
            if (linkGuestSendGiftView == null) {
                l.c("guestSendGiftView");
            }
            linkGuestSendGiftView.a();
        }
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_big_party_support_send_gift_to_linker", false), Boolean.class, "com.byted.broadcast.lite");
        LinkGuestSendGiftView linkGuestSendGiftView2 = this.b;
        if (linkGuestSendGiftView2 == null) {
            l.c("guestSendGiftView");
        }
        l.b(bool, "isOpenSendGift");
        linkGuestSendGiftView2.setAllowSendGift(bool.booleanValue());
        this.dataCenter.b("data_online_changed_list", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        this.dataCenter.a("data_big_party_support_send_gift_to_linker", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        a((List<? extends com.bytedance.android.live.liveinteract.plantform.model.d>) ZeusTransformUtils.preCheckCast((ArrayList) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_online_changed_list", new ArrayList()), ArrayList.class, "com.byted.broadcast.lite"), List.class, "com.byted.broadcast.lite"));
        this.containerView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: GiftAnchorTicketWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            GiftAnchorTicketWidget.this.c();
        }
    }

    private final boolean b() {
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite");
        l.b(num, "mode");
        return com.bytedance.android.live.liveinteract.api.l.b(num.intValue(), 32);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        Room room;
        User owner;
        User owner2;
        Disposable disposable = this.a;
        if ((disposable == null || disposable.isDisposed()) && (room = this.c) != null) {
            String str = null;
            if ((room != null ? room.getOwner() : null) == null) {
                return;
            }
            LinkRankApi linkRankApi = (LinkRankApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkRankApi.class), LinkRankApi.class, "com.byted.broadcast.lite");
            Room room2 = this.c;
            long id = room2 != null ? room2.getId() : 0L;
            Room room3 = this.c;
            String id2 = (room3 == null || (owner2 = room3.getOwner()) == null) ? null : owner2.getId();
            Room room4 = this.c;
            if (room4 != null && (owner = room4.getOwner()) != null) {
                str = owner.getId();
            }
            this.a = linkRankApi.getLinkerRankList(id, id2, str, 5).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(b.a, Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    public void a_() {
        Dialog dialog;
        DialogFragment dialogFragment;
        Disposable disposable;
        this.dataCenter.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        Disposable disposable2 = this.a;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.a) != null) {
            disposable.dispose();
        }
        DialogFragment dialogFragment2 = this.d;
        if (dialogFragment2 != null && (dialog = dialogFragment2.getDialog()) != null && dialog.isShowing() && (dialogFragment = this.d) != null) {
            dialogFragment.dismissAllowingStateLoss();
        }
        this.d = (DialogFragment) ZeusTransformUtils.preCheckCast((Object) null, DialogFragment.class, "com.byted.broadcast.lite");
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_base_anchor_ticket_widget, "layout", "ttlive_base_anchor_ticket_widget");
    }

    private final void a(List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> list) {
        String str;
        User owner;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null) {
            return;
        }
        if (!b()) {
            LinkGuestSendGiftView linkGuestSendGiftView = this.b;
            if (linkGuestSendGiftView == null) {
                l.c("guestSendGiftView");
            }
            linkGuestSendGiftView.a();
            return;
        }
        if (list2.isEmpty()) {
            LinkGuestSendGiftView linkGuestSendGiftView2 = this.b;
            if (linkGuestSendGiftView2 == null) {
                l.c("guestSendGiftView");
            }
            linkGuestSendGiftView2.a();
            return;
        }
        Room room = this.c;
        if ((room != null ? room.getStreamType() : null) == LiveMode.AUDIO) {
            LinkGuestSendGiftView linkGuestSendGiftView3 = this.b;
            if (linkGuestSendGiftView3 == null) {
                l.c("guestSendGiftView");
            }
            linkGuestSendGiftView3.a();
            return;
        }
        Room room2 = this.c;
        if (room2 == null || (owner = room2.getOwner()) == null || (str = owner.getId()) == null) {
            str = "";
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            User a2 = dVar.a();
            l.b(a2, "i.user");
            if (l.a(a2.getId(), str)) {
                LinkGuestSendGiftView linkGuestSendGiftView4 = this.b;
                if (linkGuestSendGiftView4 == null) {
                    l.c("guestSendGiftView");
                }
                linkGuestSendGiftView4.a(dVar.c());
                return;
            }
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        boolean z;
        if (l.a(dVar != null ? dVar.a() : null, "data_online_changed_list")) {
            a((List<? extends com.bytedance.android.live.liveinteract.plantform.model.d>) ZeusTransformUtils.preCheckCast(dVar.b(), List.class, "com.byted.broadcast.lite"));
            return;
        }
        if (l.a("data_big_party_support_send_gift_to_linker", dVar != null ? dVar.a() : null) && b()) {
            if (dVar.b() != null) {
                Object b2 = dVar.b();
                if (b2 == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Boolean");
                }
                z = ((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            } else {
                z = false;
            }
            LinkGuestSendGiftView linkGuestSendGiftView = this.b;
            if (linkGuestSendGiftView == null) {
                l.c("guestSendGiftView");
            }
            linkGuestSendGiftView.setAllowSendGift(z);
        }
    }
}
