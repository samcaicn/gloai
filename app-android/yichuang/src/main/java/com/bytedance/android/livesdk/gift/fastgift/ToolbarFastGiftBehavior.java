package com.bytedance.android.livesdk.gift.fastgift;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.HideMvpPunishCommand;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconGrayCommand;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.ShowMvpPunishCommand;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: ToolbarFastGiftBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J \u0010\u0014\u001a\u00020\u00112\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u0016H\u0002J\u0012\u0010\u0018\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\tH\u0016J\u0018\u0010 \u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\tH\u0016J(\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\u0013H\u0002R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/bytedance/android/livesdk/gift/fastgift/ToolbarFastGiftBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "setContext", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "mvpPopup", "Lcom/bytedance/android/livesdk/popup/LivePopup;", "parentView", "Landroid/view/View;", "popupDisposable", "Lio/reactivex/disposables/Disposable;", "handleVisibility", "", "visibility", "", "logBubbleShow", "extra", "", "", "onClick", v.a, "onCommand", IHostShare.ShareType.COMMAND, "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/AbsToolbarCommand;", "onLoad", "view", "dataCenter", "onUnload", "showPopup", "", "builder", "Landroid/text/SpannableStringBuilder;", "resId", "showArrow", "displayTime", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.fastgift.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarFastGiftBehavior implements n.b {
    private View a;
    private com.bytedance.android.livesdk.popup.c b;
    private Disposable c;
    private com.bytedance.ies.sdk.widgets.a d;
    private Context e;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
        n.b.CC.$default$a(this, newToolbarModel);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(boolean z) {
        n.b.CC.$default$b(this, z);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarFastGiftBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V", "com/bytedance/android/livesdk/gift/fastgift/ToolbarFastGiftBehavior$showPopup$1$1$1", "com/bytedance/android/livesdk/gift/fastgift/ToolbarFastGiftBehavior$$special$$inlined$apply$lambda$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T> implements Consumer<Long> {
        final /* synthetic */ TextView a;
        final /* synthetic */ com.bytedance.android.livesdk.popup.c b;
        final /* synthetic */ ToolbarFastGiftBehavior c;
        final /* synthetic */ SpannableStringBuilder d;
        final /* synthetic */ boolean e;
        final /* synthetic */ int f;

        a(TextView textView, com.bytedance.android.livesdk.popup.c cVar, ToolbarFastGiftBehavior toolbarFastGiftBehavior, SpannableStringBuilder spannableStringBuilder, boolean z, int i) {
            this.a = textView;
            this.b = cVar;
            this.c = toolbarFastGiftBehavior;
            this.d = spannableStringBuilder;
            this.e = z;
            this.f = i;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            com.bytedance.android.livesdk.popup.c cVar = this.c.b;
            if (cVar != null) {
                cVar.j();
            }
        }
    }

    public ToolbarFastGiftBehavior(Context context) {
        this.e = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    /* renamed from: getContext, reason: from getter */
    public final Context getE() {
        return this.e;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        View view2;
        RoomAuthStatus roomAuthStatus;
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        this.a = view;
        this.d = aVar;
        Room room = aVar != null ? (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
        boolean z = (room == null || (roomAuthStatus = room.mRoomAuthStatus) == null || !roomAuthStatus.enableGift) ? false : true;
        if (room != null && room.isMediaRoom()) {
            if (!z) {
                View view3 = this.a;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
            } else {
                GiftManager inst = GiftManager.inst();
                l.b(inst, "GiftManager.inst()");
                if (inst.getFastGift() != null && c.a(this.d)) {
                    View view4 = this.a;
                    if (view4 != null) {
                        view4.setVisibility(0);
                    }
                } else {
                    View view5 = this.a;
                    if (view5 != null) {
                        view5.setVisibility(8);
                    }
                }
            }
        }
        if (this.e != null) {
            if (!ZeusTransformUtils.instanceOf(view, FastGiftViewV2.class)) {
                view = null;
            }
            FastGiftViewV2 fastGiftViewV2 = (FastGiftViewV2) ZeusTransformUtils.preCheckCast(view, FastGiftViewV2.class, "com.byted.broadcast.lite");
            if (fastGiftViewV2 != null) {
                fastGiftViewV2.a(aVar);
            }
            GiftManager inst2 = GiftManager.inst();
            l.b(inst2, "GiftManager.inst()");
            if (inst2.getFastGift() != null || (view2 = this.a) == null) {
                return;
            }
            view2.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        com.bytedance.android.livesdk.popup.c cVar = this.b;
        if (cVar != null) {
            cVar.j();
        }
        this.b = (com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite");
        this.e = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast((Object) null, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        Boolean bool;
        RoomAuthStatus roomAuthStatus;
        l.d(aVar, IHostShare.ShareType.COMMAND);
        com.bytedance.ies.sdk.widgets.a aVar2 = this.d;
        Room room = aVar2 != null ? (Room) ZeusTransformUtils.preCheckCast(aVar2.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
        boolean z = (room == null || (roomAuthStatus = room.mRoomAuthStatus) == null || !roomAuthStatus.enableGift) ? false : true;
        if (room != null && room.isMediaRoom()) {
            if (!z) {
                View view = this.a;
                if (view != null) {
                    view.setVisibility(8);
                    return;
                }
                return;
            }
            GiftManager inst = GiftManager.inst();
            l.b(inst, "GiftManager.inst()");
            if (inst.getFastGift() != null && c.a(this.d)) {
                View view2 = this.a;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
            } else {
                View view3 = this.a;
                if (view3 != null) {
                    view3.setVisibility(8);
                    return;
                }
                return;
            }
        }
        com.bytedance.ies.sdk.widgets.a aVar3 = this.d;
        if ((aVar3 == null || (bool = (Boolean) ZeusTransformUtils.preCheckCast(aVar3.b("data_has_air_drop_gift", false), Boolean.class, "com.byted.broadcast.lite")) == null) ? false : bool.booleanValue()) {
            View view4 = this.a;
            if (view4 != null) {
                view4.setVisibility(8);
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.l.class)) {
            a(((com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.l) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.l.class, "com.byted.broadcast.lite")).a());
            return;
        }
        if (ZeusTransformUtils.instanceOf(aVar, ShowMvpPunishCommand.class)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_mvp_punish_gift_progress, "string", "ttlive_pk_mvp_punish_gift_progress"), new Object[]{Integer.valueOf(((ShowMvpPunishCommand) ZeusTransformUtils.preCheckCast(aVar, ShowMvpPunishCommand.class, "com.byted.broadcast.lite")).getCurrentCount()), Integer.valueOf(((ShowMvpPunishCommand) ZeusTransformUtils.preCheckCast(aVar, ShowMvpPunishCommand.class, "com.byted.broadcast.lite")).getTargetCount())}), CharSequence.class, "com.byted.broadcast.lite"));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#ffc95c")), 0, String.valueOf(((ShowMvpPunishCommand) ZeusTransformUtils.preCheckCast(aVar, ShowMvpPunishCommand.class, "com.byted.broadcast.lite")).getCurrentCount()).length(), 33);
            a(spannableStringBuilder, ZeusTransformUtils.mapRes(R.layout.ttlive_popup_pk_mvp_toolbar, "layout", "ttlive_popup_pk_mvp_toolbar"), false, -1);
            return;
        }
        if (ZeusTransformUtils.instanceOf(aVar, HideMvpPunishCommand.class)) {
            com.bytedance.android.livesdk.popup.c cVar = this.b;
            if (cVar != null) {
                cVar.j();
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(aVar, IconBubbleCommand.class)) {
            if (a(new SpannableStringBuilder((CharSequence) ZeusTransformUtils.preCheckCast(((IconBubbleCommand) ZeusTransformUtils.preCheckCast(aVar, IconBubbleCommand.class, "com.byted.broadcast.lite")).getB(), CharSequence.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_gift_white_popup, "layout", "ttlive_view_gift_white_popup"), true, ((IconBubbleCommand) ZeusTransformUtils.preCheckCast(aVar, IconBubbleCommand.class, "com.byted.broadcast.lite")).getDuration())) {
                a(((IconBubbleCommand) ZeusTransformUtils.preCheckCast(aVar, IconBubbleCommand.class, "com.byted.broadcast.lite")).i());
            }
        } else if (ZeusTransformUtils.instanceOf(aVar, IconGrayCommand.class)) {
            View view5 = this.a;
            FastGiftViewV2 fastGiftViewV2 = (FastGiftViewV2) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(view5, FastGiftViewV2.class) ? view5 : null, FastGiftViewV2.class, "com.byted.broadcast.lite");
            if (fastGiftViewV2 != null) {
                fastGiftViewV2.a(((IconGrayCommand) ZeusTransformUtils.preCheckCast(aVar, IconGrayCommand.class, "com.byted.broadcast.lite")).getGray());
            }
        }
    }

    private final void a(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map map3 = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        if (map2 != null) {
            String str = (String) ZeusTransformUtils.preCheckCast(map2.get("message_type"), String.class, "com.byted.broadcast.lite");
            if (str == null) {
                str = "";
            }
            map3.put("message_type", str);
            String str2 = (String) ZeusTransformUtils.preCheckCast(map2.get("ploy_id"), String.class, "com.byted.broadcast.lite");
            map3.put("ploy_id", str2 != null ? str2 : "");
        }
        String b = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
        l.b(b, "ServiceManager.getServic…ava).user().currentUserId");
        map3.put("user_id", b);
        com.bytedance.android.livesdk.log.h.a().a("commonguide_popup_show", map3, new Object[]{Room.class});
    }

    private final boolean a(SpannableStringBuilder spannableStringBuilder, int i, boolean z, int i2) {
        com.bytedance.android.livesdk.popup.c cVar;
        View view = this.a;
        int i3 = 0;
        if (view != null) {
            if ((view != null ? view.getParent() : null) != null) {
                com.bytedance.android.livesdk.popup.c cVar2 = this.b;
                if (cVar2 != null && cVar2 != null && cVar2.i() && (cVar = this.b) != null) {
                    cVar.j();
                }
                com.bytedance.android.livesdk.popup.c cVar3 = (com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.popup.c.b(this.e).a(i), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).d(true), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).c(), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite");
                this.b = cVar3;
                if (cVar3 != null) {
                    TextView textView = (TextView) ZeusTransformUtils.preCheckCast(cVar3.g().findViewById(ZeusTransformUtils.mapRes(R.id.tv_content, "id", "tv_content")), TextView.class, "com.byted.broadcast.lite");
                    if (textView != null) {
                        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(spannableStringBuilder, CharSequence.class, "com.byted.broadcast.lite"));
                    }
                    View view2 = this.a;
                    if (view2 != null) {
                        if (z) {
                            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                            if (textView != null) {
                                textView.measure(makeMeasureSpec, makeMeasureSpec2);
                            }
                            int measuredWidth = textView != null ? textView.getMeasuredWidth() : 0;
                            if (ZeusTransformUtils.instanceOf(view2.getParent(), ViewGroup.class)) {
                                ViewParent parent = view2.getParent();
                                if (parent == null) {
                                    throw new u("null cannot be cast to non-null type android.view.ViewGroup");
                                }
                                ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite");
                                int i4 = -1;
                                int childCount = viewGroup.getChildCount();
                                for (int indexOfChild = viewGroup.indexOfChild(view2); indexOfChild < childCount; indexOfChild++) {
                                    View childAt = viewGroup.getChildAt(indexOfChild);
                                    if (childAt != null && childAt.getVisibility() == 0) {
                                        i4++;
                                    }
                                }
                                i3 = an.a((i4 * 44) + 18);
                            }
                            if (measuredWidth > i3 * 2) {
                                View g = cVar3.g();
                                View findViewById = g != null ? g.findViewById(ZeusTransformUtils.mapRes(R.id.iv_arrow, "id", "iv_arrow")) : null;
                                ViewGroup.LayoutParams layoutParams = findViewById != null ? findViewById.getLayoutParams() : null;
                                if (ZeusTransformUtils.instanceOf(layoutParams, LinearLayout.LayoutParams.class)) {
                                    ((LinearLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, LinearLayout.LayoutParams.class, "com.byted.broadcast.lite")).gravity = 8388613;
                                    int a2 = i3 - an.a(18.0f);
                                    UIUtils.updateLayoutMargin(findViewById, -3, -3, i3 - an.a(6.0f), -3);
                                    cVar3.a(view2, 1, 4, a2, an.a(-2.0f));
                                }
                            } else {
                                cVar3.a(view2, 1, 0, 0, an.a(-2.0f));
                            }
                        } else {
                            cVar3.a(view2, 1, 0, 0, an.a(-2.0f));
                        }
                        if (i2 > 0) {
                            this.c = Observable.timer(i2, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(textView, cVar3, this, spannableStringBuilder, z, i2), Consumer.class, "com.byted.broadcast.lite"));
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    private final void a(int i) {
        View view;
        if (i == 8 || i == 4) {
            com.bytedance.android.livesdk.popup.c cVar = this.b;
            if (cVar != null) {
                cVar.j();
                return;
            }
            return;
        }
        GiftManager inst = GiftManager.inst();
        l.b(inst, "GiftManager.inst()");
        if ((inst.getFastGift() == null || !c.a(this.d)) && (view = this.a) != null) {
            view.setVisibility(8);
        }
    }
}
