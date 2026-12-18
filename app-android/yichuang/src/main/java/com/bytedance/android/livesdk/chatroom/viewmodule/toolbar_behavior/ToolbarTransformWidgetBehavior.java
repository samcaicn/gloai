package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.ba;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.utils.LiveAdUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBroadcastStatus;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.event.m;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Single;
import io.reactivex.SingleConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.x;
import kotlin.t;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: ToolbarTransformWidgetBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010 \u001a\u00020!H\u0002J\u0010\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020$H\u0002J\u0012\u0010%\u001a\u00020!2\b\u0010&\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010'\u001a\u00020!2\b\u0010(\u001a\u0004\u0018\u00010\u0018H\u0016J\u0010\u0010)\u001a\u00020!2\u0006\u0010*\u001a\u00020\u0013H\u0002J\u0018\u0010+\u001a\u00020!2\u0006\u0010,\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0012\u0010-\u001a\u00020!2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\u0018\u00100\u001a\u00020!2\u0006\u0010,\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u00101\u001a\u00020!H\u0002R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/ToolbarTransformWidgetBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "context", "Landroid/content/Context;", "isFold", "", "(Landroid/content/Context;Z)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "disposable", "Lio/reactivex/disposables/CompositeDisposable;", "event", "Lcom/bytedance/android/livesdk/event/TransformWidgetOperationEvent;", "()Z", "setFold", "(Z)V", "itemView", "Landroid/view/View;", "mMessageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "redDot", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "transformWidgetPopup", "Lcom/bytedance/android/livesdk/popup/LivePopup;", "dismissTransformWidgetPopup", "", "logAd", "eventName", "", "onChanged", "kvData", "onClick", v.a, "onEvent", "transformWidgetOperationEvent", "onLoad", "view", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onUnload", "showTransformWidgetPopup", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.ag, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarTransformWidgetBehavior implements Observer<com.bytedance.ies.sdk.widgets.d>, n.b, g {
    private Room a;
    private com.bytedance.ies.sdk.widgets.a b;
    private View c;
    private View d;
    private com.bytedance.android.livesdk.popup.c e;
    private CompositeDisposable f;
    private m g;
    private com.ss.ugc.live.b.a.c_.d h;
    private Context i;
    private boolean j;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        n.b.CC.$default$a(this, aVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
        n.b.CC.$default$a(this, newToolbarModel);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(boolean z) {
        n.b.CC.$default$b(this, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarTransformWidgetBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "time", "", "accept", "(Ljava/lang/Long;)V", "com/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/ToolbarTransformWidgetBehavior$onChanged$2$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.ag$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T> implements Consumer<Long> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            ToolbarTransformWidgetBehavior.this.a();
        }
    }

    /* compiled from: ToolbarTransformWidgetBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0015\u0010\u0002\u001a\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "Lcom/bytedance/android/livesdk/event/TransformWidgetOperationEvent;", "Lkotlin/ParameterName;", "name", "transformWidgetOperationEvent", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.ag$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final /* synthetic */ class c extends j implements Function1<m, ab> {
        c(ToolbarTransformWidgetBehavior toolbarTransformWidgetBehavior) {
            super(1, toolbarTransformWidgetBehavior);
        }

        public final String getName() {
            return "onEvent";
        }

        public final kotlin.c.d getOwner() {
            return x.b(ToolbarTransformWidgetBehavior.class);
        }

        public final String getSignature() {
            return "onEvent(Lcom/bytedance/android/livesdk/event/TransformWidgetOperationEvent;)V";
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((m) ZeusTransformUtils.preCheckCast(obj, m.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(m mVar) {
            l.d(mVar, "p1");
            ((ToolbarTransformWidgetBehavior) ZeusTransformUtils.preCheckCast(this.receiver, ToolbarTransformWidgetBehavior.class, "com.byted.broadcast.lite")).a(mVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarTransformWidgetBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "time", "", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.ag$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<Long> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            ToolbarTransformWidgetBehavior.this.b();
        }
    }

    public ToolbarTransformWidgetBehavior(Context context, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        this.i = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.j = z;
        this.g = new m(0);
    }

    /* renamed from: getContext, reason: from getter */
    public final Context getI() {
        return this.i;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        SettingKey<String> settingKey = LiveSettingKeys.LIVE_ANCHOR_CARD_LIST;
        l.b(settingKey, "LiveSettingKeys.LIVE_ANCHOR_CARD_LIST");
        String str = (String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite");
        IService a2 = com.bytedance.android.live.m.e.a(IHostApp.class);
        l.b(a2, "ServiceManager.getService(IHostApp::class.java)");
        if (ZeusTransformUtils.instanceOf((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((IHostApp) ZeusTransformUtils.preCheckCast(a2, IHostApp.class, "com.byted.broadcast.lite")).getCurrentActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), FragmentActivity.class) && str != null) {
            if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment a3 = ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).buildWebDialog(str).c((int) an.e(an.b())).d(484).f(8).e(0).g(80).h(-1).f(true).a();
                if (ZeusTransformUtils.instanceOf(this.i, FragmentActivity.class)) {
                    LiveDialogFragment.Companion companion = LiveDialogFragment.INSTANCE;
                    Context context = this.i;
                    if (context == null) {
                        throw new u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
                    }
                    companion.a((FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite"), (DialogFragment) ZeusTransformUtils.preCheckCast(a3, DialogFragment.class, "com.byted.broadcast.lite"));
                }
                a3.setOnDismissListener((DialogInterface.OnDismissListener) ZeusTransformUtils.preCheckCast(new b(), DialogInterface.OnDismissListener.class, "com.byted.broadcast.lite"));
                a("live_icon_click");
            }
        }
        if (this.j) {
            return;
        }
        h a4 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
        l.b(a4, "ServiceManager.getServic….java).user().currentUser");
        String id = a4.getId();
        l.b(id, "secId");
        com.bytedance.android.livesdk.ao.c<Boolean> d2 = LiveAdUtils.d(id);
        if (d2 != null) {
            d2.setValue(false);
        }
        View view = this.d;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* compiled from: ToolbarTransformWidgetBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onDismiss"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.ag$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements DialogInterface.OnDismissListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            com.bytedance.ies.sdk.widgets.a aVar = ToolbarTransformWidgetBehavior.this.b;
            ToolbarBroadcastStatus toolbarBroadcastStatus = aVar != null ? (ToolbarBroadcastStatus) ZeusTransformUtils.preCheckCast(aVar.b("data_live_mini_app_commerce_status", new ToolbarBroadcastStatus()), ToolbarBroadcastStatus.class, "com.byted.broadcast.lite") : null;
            if (ToolbarTransformWidgetBehavior.this.g.getType() == 1 || ToolbarTransformWidgetBehavior.this.g.getType() == 3 || ToolbarTransformWidgetBehavior.this.g.getType() == 4) {
                if (toolbarBroadcastStatus != null) {
                    toolbarBroadcastStatus.f(true);
                }
            } else if (ToolbarTransformWidgetBehavior.this.g.getType() == 2 && toolbarBroadcastStatus != null) {
                toolbarBroadcastStatus.f(false);
            }
            com.bytedance.ies.sdk.widgets.a aVar2 = ToolbarTransformWidgetBehavior.this.b;
            if (aVar2 != null) {
                aVar2.a("data_live_mini_app_commerce_status", toolbarBroadcastStatus);
            }
            if (ToolbarTransformWidgetBehavior.this.g.getType() == 2) {
                com.bytedance.android.livesdk.ak.a.a().a(new ba());
            }
            ToolbarTransformWidgetBehavior.this.g.a(0);
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        ToolbarBroadcastStatus toolbarBroadcastStatus;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (bVar2 != null) {
            if (!(bVar2.getIntType() == MessageType.COMMERCE_MESSAGE.getIntType() && ZeusTransformUtils.instanceOf(bVar2, com.bytedance.android.livesdk.message.model.v.class))) {
                bVar2 = null;
            }
            if (bVar2 != null) {
                if (bVar2 != null) {
                    com.bytedance.android.livesdk.message.model.v vVar = (com.bytedance.android.livesdk.message.model.v) ZeusTransformUtils.preCheckCast(bVar2, com.bytedance.android.livesdk.message.model.v.class, "com.byted.broadcast.lite");
                    if (vVar != null) {
                        long j = vVar.a;
                        if (j == 3) {
                            com.bytedance.ies.sdk.widgets.a aVar = this.b;
                            if (l.a(aVar != null ? (Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite") : null, true)) {
                                com.bytedance.ies.sdk.widgets.a aVar2 = this.b;
                                toolbarBroadcastStatus = aVar2 != null ? (ToolbarBroadcastStatus) ZeusTransformUtils.preCheckCast(aVar2.b("data_live_mini_app_commerce_status", new ToolbarBroadcastStatus()), ToolbarBroadcastStatus.class, "com.byted.broadcast.lite") : null;
                                if (toolbarBroadcastStatus != null) {
                                    toolbarBroadcastStatus.c(true);
                                }
                                com.bytedance.ies.sdk.widgets.a aVar3 = this.b;
                                if (aVar3 != null) {
                                    aVar3.a("data_live_mini_app_commerce_status", toolbarBroadcastStatus);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (j == 5) {
                            com.bytedance.ies.sdk.widgets.a aVar4 = this.b;
                            if (l.a(aVar4 != null ? (Boolean) ZeusTransformUtils.preCheckCast(aVar4.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite") : null, true)) {
                                com.bytedance.ies.sdk.widgets.a aVar5 = this.b;
                                toolbarBroadcastStatus = aVar5 != null ? (ToolbarBroadcastStatus) ZeusTransformUtils.preCheckCast(aVar5.b("data_live_mini_app_commerce_status", new ToolbarBroadcastStatus()), ToolbarBroadcastStatus.class, "com.byted.broadcast.lite") : null;
                                if (toolbarBroadcastStatus != null) {
                                    toolbarBroadcastStatus.c(false);
                                }
                                if (toolbarBroadcastStatus != null) {
                                    toolbarBroadcastStatus.f(false);
                                }
                                com.bytedance.ies.sdk.widgets.a aVar6 = this.b;
                                if (aVar6 != null) {
                                    aVar6.a("data_live_mini_app_commerce_status", toolbarBroadcastStatus);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.CommerceMessage");
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        View view2;
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        n.b.CC.$default$a(this, view, aVar);
        this.c = view;
        ToolbarBroadcastStatus toolbarBroadcastStatus = (ToolbarBroadcastStatus) ZeusTransformUtils.preCheckCast(aVar.b("data_live_mini_app_commerce_status", new ToolbarBroadcastStatus()), ToolbarBroadcastStatus.class, "com.byted.broadcast.lite");
        View view3 = this.c;
        if (view3 != null) {
            view3.setVisibility(toolbarBroadcastStatus.getD() ? 0 : 8);
        }
        this.f = new CompositeDisposable();
        if (!this.j) {
            this.d = view.findViewById(ZeusTransformUtils.mapRes(R.id.view_red_dot, "id", "view_red_dot"));
            h a2 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
            l.b(a2, "ServiceManager.getServic….java).user().currentUser");
            String id = a2.getId();
            if (id == null) {
                id = "";
            }
            com.bytedance.android.livesdk.ao.c<Boolean> d2 = LiveAdUtils.d(id);
            if (l.a(d2 != null ? (Boolean) ZeusTransformUtils.preCheckCast(d2.getValue(), Boolean.class, "com.byted.broadcast.lite") : null, true) && (view2 = this.d) != null) {
                view2.setVisibility(0);
            }
        }
        this.a = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        this.b = aVar;
        aVar.a("data_live_mini_app_commerce_status", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"), true);
        CompositeDisposable compositeDisposable = this.f;
        if (compositeDisposable != null) {
            compositeDisposable.add(com.bytedance.android.livesdk.ak.a.a().a(m.class).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new ah((Function1) ZeusTransformUtils.preCheckCast(new c((ToolbarTransformWidgetBehavior) ZeusTransformUtils.preCheckCast(this, ToolbarTransformWidgetBehavior.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite")), Consumer.class, "com.byted.broadcast.lite")));
        }
        if (this.j) {
            a("live_icon_show");
        }
        com.ss.ugc.live.b.a.c_.d dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(aVar.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
        this.h = dVar;
        if (dVar != null) {
            dVar.a(MessageType.COMMERCE_MESSAGE.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() {
        h a2 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
        l.b(a2, "ServiceManager.getServic….java).user().currentUser");
        String id = a2.getId();
        l.b(id, "secId");
        com.bytedance.android.livesdk.ao.c<Boolean> b2 = LiveAdUtils.b(id);
        if (l.a(b2 != null ? (Boolean) ZeusTransformUtils.preCheckCast(b2.getValue(), Boolean.class, "com.byted.broadcast.lite") : null, true)) {
            return;
        }
        com.bytedance.android.livesdk.ao.c<Boolean> f = LiveAdUtils.f(id);
        if (l.a(f != null ? (Boolean) ZeusTransformUtils.preCheckCast(glide.getValue(), Boolean.class, "com.byted.broadcast.lite") : null, true)) {
            return;
        }
        com.bytedance.android.livesdk.ao.c<Boolean> b3 = LiveAdUtils.b(id);
        if (b3 != null) {
            b3.setValue(true);
        }
        CompositeDisposable compositeDisposable = this.f;
        if (compositeDisposable != null) {
            compositeDisposable.add(((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as((SingleConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(this.i, FragmentActivity.class, "com.byted.broadcast.lite")), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite")));
        }
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.i), ZeusTransformUtils.mapRes(R.layout.ttlive_view_transform_widget_tip, "layout", "ttlive_view_transform_widget_tip"), (ViewGroup) null, "com.byted.broadcast.lite");
        inflate.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_content, "id", "tv_content"));
        if (findViewById == null) {
            throw new u("null cannot be cast to non-null type android.widget.TextView");
        }
        ((TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_increase_click_widget_tip, "string", "ttlive_increase_click_widget_tip"));
        com.bytedance.android.livesdk.popup.c cVar = (com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.popup.c.b(this.i).b(inflate), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).d(true), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).c(true), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).c(), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite");
        this.e = cVar;
        if (cVar != null) {
            View view = this.c;
            if (view == null) {
                l.a();
            }
            cVar.a(view, 1, 0, 0, -4);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarTransformWidgetBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", v.a, "Landroid/view/View;", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.ag$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ToolbarTransformWidgetBehavior.this.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        com.bytedance.android.livesdk.popup.c cVar;
        com.bytedance.android.livesdk.popup.c cVar2 = this.e;
        if (cVar2 == null || cVar2 == null || !cVar2.i() || (cVar = this.e) == null) {
            return;
        }
        cVar.j();
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        ToolbarBroadcastStatus toolbarBroadcastStatus;
        CompositeDisposable compositeDisposable;
        View view;
        String a2 = dVar != null ? dVar.a() : null;
        if (a2 != null && a2.hashCode() == 919040494 && a2.equals("data_live_mini_app_commerce_status") && (toolbarBroadcastStatus = (ToolbarBroadcastStatus) ZeusTransformUtils.preCheckCast(dVar.b(), ToolbarBroadcastStatus.class, "com.byted.broadcast.lite")) != null) {
            com.bytedance.ies.sdk.widgets.a aVar = this.b;
            ToolbarBroadcastStatus toolbarBroadcastStatus2 = l.a(aVar != null ? (Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite") : null, true) ? toolbarBroadcastStatus : null;
            if (toolbarBroadcastStatus2 != null) {
                if (toolbarBroadcastStatus2.getD()) {
                    if (this.j) {
                        if (toolbarBroadcastStatus2.c() == 1) {
                            View view2 = this.c;
                            if (view2 != null) {
                                view2.setVisibility(0);
                            }
                            View view3 = this.c;
                            if (view3 != null) {
                                view3.setAlpha(1.0f);
                                return;
                            }
                            return;
                        }
                        View view4 = this.c;
                        if (view4 != null) {
                            view4.setVisibility(0);
                        }
                        View view5 = this.c;
                        if (view5 != null) {
                            view5.setAlpha(0.5f);
                            return;
                        }
                        return;
                    }
                    if (toolbarBroadcastStatus2.b() == 1) {
                        if (!this.j && toolbarBroadcastStatus2.getG() && (view = this.c) != null && view.getVisibility() == 8) {
                            a("live_icon_show");
                        }
                        if (!this.j && (compositeDisposable = this.f) != null) {
                            compositeDisposable.add(((ac) ZeusTransformUtils.preCheckCast(Single.timer(1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as((SingleConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(this.i, FragmentActivity.class, "com.byted.broadcast.lite")), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite")));
                        }
                        View view6 = this.c;
                        if (view6 != null) {
                            view6.setAlpha(1.0f);
                        }
                        View view7 = this.c;
                        if (view7 != null) {
                            view7.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    View view8 = this.c;
                    if (view8 != null) {
                        view8.setVisibility(8);
                        return;
                    }
                    return;
                }
                View view9 = this.c;
                if (view9 != null) {
                    view9.setVisibility(8);
                }
            }
        }
    }

    private final void a(String str) {
        kotlin.n[] nVarArr = new kotlin.n[4];
        nVarArr[0] = t.a("tag", "live_ad");
        nVarArr[1] = t.a("refer", "icon");
        JSONObject jSONObject = new JSONObject();
        Room room = this.a;
        jSONObject.put("anchor_id", room != null ? room.getOwnerUserId() : null);
        Room room2 = this.a;
        jSONObject.put(DefaultLivePlayerActivity.ROOM_ID, room2 != null ? Long.valueOf(room2.getId()) : null);
        jSONObject.put("room_type", "anchor");
        jSONObject.put("live_position", this.j ? "more_buttons" : "toolbar");
        nVarArr[2] = t.a("ad_extra_data", jSONObject.toString());
        nVarArr[3] = t.a("is_ad_live_event", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        ((IHostLog) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostLog.class), IHostLog.class, "com.byted.broadcast.lite")).logV3(str, ak.a(nVarArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(m mVar) {
        com.bytedance.ies.sdk.widgets.a aVar = this.b;
        if (l.a(aVar != null ? (Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite") : null, true)) {
            this.g.a(mVar.getType());
            if (mVar.getType() == 3) {
                h a2 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
                l.b(a2, "ServiceManager.getServic….java).user().currentUser");
                String id = a2.getId();
                l.b(id, "secId");
                com.bytedance.android.livesdk.ao.c<Boolean> f = LiveAdUtils.f(id);
                if (f != null) {
                    glide.setValue(true);
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        n.b.CC.$default$b(this, view, aVar);
        com.ss.ugc.live.b.a.c_.d dVar = this.h;
        if (dVar != null) {
            dVar.a((g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
    }
}
