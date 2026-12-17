package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import android.content.Context;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.broadcast.api.model.LiveSoundEffectPopupEvent;
import com.bytedance.android.live.browser.jsbridge.event.OpenEffectPanelEvent;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.z;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;

/* compiled from: ToolbarBroadcastEffectBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0016J\u0012\u0010\u001d\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002J\u0012\u0010\u001d\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010 H\u0002J\u0018\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010#\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010$\u001a\u00020\u001bH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/ToolbarBroadcastEffectBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "TIP_X_OFFSET_DP", "", "TIP_Y_OFFSET_DP", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "mDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "mSoundEffectPopup", "Lcom/bytedance/android/livesdk/popup/LivePopup;", "mToolbarBroadcastEffectDialog", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/LiveToolbarMoreDialog;", "getMToolbarBroadcastEffectDialog", "()Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/LiveToolbarMoreDialog;", "mToolbarBroadcastEffectDialog$delegate", "Lkotlin/Lazy;", "rootView", "Landroid/view/View;", "toolbarList", "Ljava/util/ArrayList;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarButton;", "Lkotlin/collections/ArrayList;", "onClick", "", v.a, "onEvent", "event", "Lcom/bytedance/android/live/broadcast/api/model/LiveSoundEffectPopupEvent;", "Lcom/bytedance/android/live/browser/jsbridge/event/OpenEffectPanelEvent;", "onLoad", "view", "onUnload", "showBroadcastWindowPopup", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarBroadcastEffectBehavior implements n.b {
    private com.bytedance.ies.sdk.widgets.a a;
    private final ArrayList<ToolbarButton> b;
    private final g c;
    private View d;
    private CompositeDisposable e;
    private final int f;
    private final int g;
    private final Context h;

    private final z a() {
        return (z) ZeusTransformUtils.preCheckCast(this.c.a(), z.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(m mVar) {
    }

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

    /* compiled from: ToolbarBroadcastEffectBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/browser/jsbridge/event/OpenEffectPanelEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.j$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<i> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((i) ZeusTransformUtils.preCheckCast(obj, i.class, "com.byted.broadcast.lite"));
        }

        public final void a(i iVar) {
            ToolbarBroadcastEffectBehavior.this.a(iVar);
        }
    }

    /* compiled from: ToolbarBroadcastEffectBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/broadcast/api/model/LiveSoundEffectPopupEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.j$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<m> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((m) ZeusTransformUtils.preCheckCast(obj, m.class, "com.byted.broadcast.lite"));
        }

        public final void a(m mVar) {
            ToolbarBroadcastEffectBehavior.this.a(mVar);
        }
    }

    public ToolbarBroadcastEffectBehavior(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        this.h = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.b = new ArrayList<>();
        this.c = h.a((Function0) ZeusTransformUtils.preCheckCast(new a(), Function0.class, "com.byted.broadcast.lite"));
        this.e = new CompositeDisposable();
        this.f = 42;
        this.g = -4;
    }

    public static final /* synthetic */ com.bytedance.ies.sdk.widgets.a c(ToolbarBroadcastEffectBehavior toolbarBroadcastEffectBehavior) {
        com.bytedance.ies.sdk.widgets.a aVar = toolbarBroadcastEffectBehavior.a;
        if (aVar == null) {
            l.c("dataCenter");
        }
        return aVar;
    }

    /* compiled from: ToolbarBroadcastEffectBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/LiveToolbarMoreDialog;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.j$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends kotlin.jvm.internal.m implements Function0<z> {
        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z invoke() {
            z zVar = new z((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ToolbarBroadcastEffectBehavior.this.h, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (List) ZeusTransformUtils.preCheckCast(ToolbarBroadcastEffectBehavior.this.b, List.class, "com.byted.broadcast.lite"), an.a(ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_more_dialog_title_effect, "string", "ttlive_broadcast_more_dialog_title_effect")), false, true, LiveMode.VIDEO);
            zVar.a(ToolbarBroadcastEffectBehavior.c(ToolbarBroadcastEffectBehavior.this));
            return zVar;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        com.bytedance.android.livesdk.log.h.a().a("livesdk_anchor_decorate_click", new Object[]{Room.class, new s().a("live_take_detail")});
        if (!((Collection) ZeusTransformUtils.preCheckCast(this.b, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
            a().show();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        n.b.CC.$default$a(this, view, aVar);
        view.setId(ZeusTransformUtils.mapRes(R.id.ttlive_broadcast_toolbar_effect, "id", "ttlive_broadcast_toolbar_effect"));
        this.a = aVar;
        this.d = view;
        this.b.clear();
        this.b.addAll((Collection) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().f().c(aVar), Collection.class, "com.byted.broadcast.lite"));
        this.e.add(com.bytedance.android.livesdk.ak.a.a().a(i.class).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite")));
        this.e.add(com.bytedance.android.livesdk.ak.a.a().a(m.class).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite")));
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        if (a().isShowing()) {
            a().dismiss();
        }
        n.b.CC.$default$b(this, view, aVar);
        this.e.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(i iVar) {
        if (iVar != null) {
            View view = this.d;
            if (view == null) {
                l.c("rootView");
            }
            view.performClick();
            a().b(iVar.a());
        }
    }
}
