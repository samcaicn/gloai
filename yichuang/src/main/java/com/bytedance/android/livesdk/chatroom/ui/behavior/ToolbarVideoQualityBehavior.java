package com.bytedance.android.livesdk.chatroom.ui.behavior;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.livesdk.chatroom.event.ac;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.ui.LandscapeSwitchVideoQualityDialog;
import com.bytedance.android.livesdk.chatroom.ui.event.LandscapeSideDialogOnDismissEvent;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.base.Observer;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: ToolbarVideoQualityBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000e\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0005J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0016H\u0016J\u000e\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0018\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010 \u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/behavior/ToolbarVideoQualityBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "context", "Landroid/content/Context;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "isScreenPortrait", "", "onClickListener", "Landroid/view/View$OnClickListener;", "(Landroid/content/Context;Lcom/bytedance/android/livesdkapi/depend/model/live/Room;ZLandroid/view/View$OnClickListener;)V", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "mIsInRoomInteract", "mLinkPlayerStateObserver", "Lcom/bytedance/android/livesdkapi/base/Observer;", "", "rxbusDisposable", "Lio/reactivex/disposables/Disposable;", "switchVideoQualityDialog", "Landroid/app/Dialog;", "view", "Landroid/view/View;", "canSwitchQuality", "room", "onClick", "", v.a, "onEvent", "event", "Lcom/bytedance/android/livesdk/chatroom/event/LiveSwitchVideoQualityEvent;", "onLoad", "onUnload", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarVideoQualityBehavior implements n.b {
    private View a;
    private Dialog b;
    private Disposable c;
    private com.bytedance.ies.sdk.widgets.a d;
    private Observer<Integer> e;
    private boolean f;
    private final Context g;
    private final Room h;
    private final View.OnClickListener i;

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

    /* compiled from: ToolbarVideoQualityBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "liveSwitchVideoQualityEvent", "Lcom/bytedance/android/livesdk/chatroom/event/LiveSwitchVideoQualityEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.a.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<ac> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((ac) ZeusTransformUtils.preCheckCast(obj, ac.class, "com.byted.broadcast.lite"));
        }

        public final void a(ac acVar) {
            ToolbarVideoQualityBehavior toolbarVideoQualityBehavior = ToolbarVideoQualityBehavior.this;
            l.b(acVar, "liveSwitchVideoQualityEvent");
            toolbarVideoQualityBehavior.a(acVar);
        }
    }

    /* compiled from: ToolbarVideoQualityBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "state", "", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.a.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Observer<Integer> {
        c() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
        }

        public final void a(Integer num) {
            if (num == null) {
                return;
            }
            if (num.intValue() == 0) {
                ToolbarVideoQualityBehavior.this.f = false;
                ToolbarVideoQualityBehavior.a(ToolbarVideoQualityBehavior.this).setAlpha(1.0f);
            } else {
                ToolbarVideoQualityBehavior.this.f = true;
                ToolbarVideoQualityBehavior.a(ToolbarVideoQualityBehavior.this).setAlpha(0.2f);
            }
        }
    }

    public ToolbarVideoQualityBehavior(Context context, Room room, boolean z, View.OnClickListener onClickListener) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(room, "mRoom");
        l.d(onClickListener2, "onClickListener");
        this.g = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.h = room;
        this.i = onClickListener2;
    }

    public static final /* synthetic */ View a(ToolbarVideoQualityBehavior toolbarVideoQualityBehavior) {
        View view = toolbarVideoQualityBehavior.a;
        if (view == null) {
            l.c("view");
        }
        return view;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        String str;
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        this.a = view;
        this.d = aVar;
        if (view == null) {
            l.c("view");
        }
        if (ZeusTransformUtils.instanceOf(view, TextView.class) && a(this.h)) {
            Disposable disposable = this.c;
            if (disposable != null) {
                if (disposable.isDisposed()) {
                    disposable = null;
                }
                if (disposable != null) {
                    disposable.dispose();
                }
            }
            this.c = com.bytedance.android.livesdk.ak.a.a().a(ac.class).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"));
            View view2 = this.a;
            if (view2 == null) {
                l.c("view");
            }
            if (view2 == null) {
                throw new u("null cannot be cast to non-null type android.widget.TextView");
            }
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view2, TextView.class, "com.byted.broadcast.lite");
            LiveCoreSDKData.Quality b2 = AudienceVideoResolutionManager.b();
            if (b2 == null || (str = b2.name) == null) {
                return;
            }
            if (kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
                if (this.h.isMultiPullDataValid()) {
                    StreamUrl streamUrl = this.h.getStreamUrl();
                    l.b(streamUrl, "mRoom.streamUrl");
                    str = streamUrl.getMultiStreamDefaultQualityName();
                } else {
                    StreamUrl streamUrl2 = this.h.getStreamUrl();
                    l.b(streamUrl2, "mRoom.streamUrl");
                    str = streamUrl2.getDefaultQuality();
                }
            }
            textView.setVisibility(0);
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
            this.e = (Observer) ZeusTransformUtils.preCheckCast(new c(), Observer.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().b(this.e);
            return;
        }
        View view3 = this.a;
        if (view3 == null) {
            l.c("view");
        }
        view3.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (this.f) {
            return;
        }
        this.i.onClick(v);
        if (this.b == null) {
            this.b = (Dialog) ZeusTransformUtils.preCheckCast(new LandscapeSwitchVideoQualityDialog(this.g, this.h, this.d), Dialog.class, "com.byted.broadcast.lite");
        }
        Dialog dialog = this.b;
        if (dialog != null) {
            dialog.setOnDismissListener((DialogInterface.OnDismissListener) ZeusTransformUtils.preCheckCast(a.a, DialogInterface.OnDismissListener.class, "com.byted.broadcast.lite"));
        }
        Dialog dialog2 = this.b;
        if (dialog2 != null) {
            if (dialog2.isShowing()) {
                dialog2 = null;
            }
            if (dialog2 != null) {
                dialog2.show();
            }
        }
        AudienceVideoResolutionManager.f();
    }

    /* compiled from: ToolbarVideoQualityBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onDismiss"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements DialogInterface.OnDismissListener {
        public static final a a = new a();

        a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            com.bytedance.android.livesdk.ak.a.a().a(new LandscapeSideDialogOnDismissEvent());
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        Dialog dialog = this.b;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.b = (Dialog) ZeusTransformUtils.preCheckCast((Object) null, Dialog.class, "com.byted.broadcast.lite");
        this.d = (com.bytedance.ies.sdk.widgets.a) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.ies.sdk.widgets.a.class, "com.byted.broadcast.lite");
        Disposable disposable = this.c;
        if (disposable != null) {
            Disposable disposable2 = disposable.isDisposed() ? null : disposable;
            if (disposable2 != null) {
                disposable2.dispose();
            }
        }
        Observer<Integer> observer = this.e;
        if (observer != null) {
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(observer);
        }
    }

    public final void a(ac acVar) {
        CharSequence charSequence;
        l.d(acVar, "event");
        View view = this.a;
        if (view == null) {
            l.c("view");
        }
        if (!ZeusTransformUtils.instanceOf(view, TextView.class)) {
            view = null;
        }
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view, TextView.class, "com.byted.broadcast.lite");
        if (textView != null) {
            if (acVar.d != null) {
                charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(acVar.d.name, CharSequence.class, "com.byted.broadcast.lite");
            } else {
                charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(acVar.a, CharSequence.class, "com.byted.broadcast.lite");
            }
            textView.setText(charSequence);
        }
    }

    public final boolean a(Room room) {
        l.d(room, "room");
        if (room.isMultiPullDataValid()) {
            StreamUrl streamUrl = room.getStreamUrl();
            l.b(streamUrl, "room.streamUrl");
            if (streamUrl.getQualityList().size() <= 1) {
                return false;
            }
        } else {
            StreamUrl streamUrl2 = room.getStreamUrl();
            l.b(streamUrl2, "room.streamUrl");
            if (streamUrl2.getQualities().size() <= 1) {
                return false;
            }
        }
        return true;
    }
}
