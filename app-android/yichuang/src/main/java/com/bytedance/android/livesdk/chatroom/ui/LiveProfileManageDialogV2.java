package com.bytedance.android.livesdk.chatroom.ui;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.viewpager.widget.PagerAdapter;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.chatroom.event.LiveEndEvent;
import com.bytedance.android.livesdk.chatroom.ui.LiveProfileManageViewPager;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;

/* compiled from: LiveProfileManageDialogV2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 '2\u00020\u0001:\u0002'(B=\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0002\u0010\fJ\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001eH\u0016J\b\u0010 \u001a\u00020\u001eH\u0016J\u0012\u0010!\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0014J\b\u0010$\u001a\u00020\u001eH\u0016J\b\u0010%\u001a\u00020\u001eH\u0016J\b\u0010&\u001a\u00020\u001eH\u0002R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006)"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileManageDialogV2;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mUser", "Lcom/bytedance/android/live/base/model/user/User;", "mShowManageList", "", "mIsVertical", "mShowAdminAction", "(Landroid/content/Context;Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Lcom/bytedance/android/live/base/model/user/User;ZZZ)V", "liveEndDisposable", "Lio/reactivex/disposables/Disposable;", "mFansChatDialogFragment", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "mIsViewValid", "mKeyboardShown", "mLayoutChangeListener", "Landroid/view/View$OnLayoutChangeListener;", "mRootView", "Landroid/view/View;", "mScreenHeightPixels", "", "manageClickCallback", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileManageDialogV2$ManageClickCallback;", "getManageClickCallback", "()Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileManageDialogV2$ManageClickCallback;", "cancel", "", "dismiss", "onAttachedToWindow", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDetachedFromWindow", "show", "showFansChatDialog", "Companion", "ManageClickCallback", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.x, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveProfileManageDialogV2 extends Dialog {
    public static final a a = new a(null);
    private View b;
    private boolean c;
    private boolean d;
    private final int e;
    private Disposable f;
    private final b g;
    private final View.OnLayoutChangeListener h;
    private final Room i;
    private final User j;
    private final boolean k;
    private final boolean l;
    private final boolean m;

    /* compiled from: LiveProfileManageDialogV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileManageDialogV2$ManageClickCallback;", "", "dismissDialog", "", "onClick", "clickType", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.x$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface b {
        void a();

        void a(int i);
    }

    public LiveProfileManageDialogV2(Context context, Room room, User user, boolean z, boolean z2) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), room, user, z, z2, false, 32, null);
    }

    /* compiled from: LiveProfileManageDialogV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/event/LiveEndEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.x$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Consumer<LiveEndEvent> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((LiveEndEvent) ZeusTransformUtils.preCheckCast(obj, LiveEndEvent.class, "com.byted.broadcast.lite"));
        }

        public final void a(LiveEndEvent liveEndEvent) {
            LiveProfileManageDialogV2.this.dismiss();
        }
    }

    public /* synthetic */ LiveProfileManageDialogV2(Context context, Room room, User user, boolean z, boolean z2, boolean z3, int i, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), room, user, z, z2, (i & 32) != 0 ? true : z3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveProfileManageDialogV2(android.content.Context r5, com.bytedance.android.livesdkapi.depend.model.live.Room r6, com.bytedance.android.live.base.model.user.User r7, boolean r8, boolean r9, boolean r10) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r5, r0)
            java.lang.String r0 = "style"
            if (r9 == 0) goto L18
            int r2 = com.byted.broadcast.lite.R.style.ttlive_LiveProfileDialog
            java.lang.String r3 = "ttlive_LiveProfileDialog"
            goto L1c
        L18:
            int r2 = com.byted.broadcast.lite.R.style.ttlive_LiveProfileDialog_Right
            java.lang.String r3 = "ttlive_LiveProfileDialog_Right"
        L1c:
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r0, r3)
            r4.<init>(r5, r0)
            r4.i = r6
            r4.j = r7
            r4.k = r8
            r4.l = r9
            r4.m = r10
            android.content.res.Resources r5 = com.volcengine.zeus.transform.ZeusTransformUtils.getResources(r5, r1)
            java.lang.String r6 = "context.resources"
            kotlin.jvm.internal.l.b(r5, r6)
            android.util.DisplayMetrics r5 = r5.getDisplayMetrics()
            int r5 = r5.heightPixels
            r4.e = r5
            com.bytedance.android.livesdk.chatroom.ui.x$d r5 = new com.bytedance.android.livesdk.chatroom.ui.x$d
            r5.<init>()
            java.lang.Class<com.bytedance.android.livesdk.chatroom.ui.x$b> r6 = com.bytedance.android.livesdk.chatroom.ui.LiveProfileManageDialogV2.b.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            com.bytedance.android.livesdk.chatroom.ui.x$b r5 = (com.bytedance.android.livesdk.chatroom.ui.LiveProfileManageDialogV2.b) r5
            r4.g = r5
            com.bytedance.android.livesdk.chatroom.ui.x$c r5 = new com.bytedance.android.livesdk.chatroom.ui.x$c
            r5.<init>()
            java.lang.Class<android.view.View$OnLayoutChangeListener> r6 = android.view.View.OnLayoutChangeListener.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            android.view.View$OnLayoutChangeListener r5 = (android.view.View.OnLayoutChangeListener) r5
            r4.h = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.LiveProfileManageDialogV2.<init>(android.content.Context, com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.android.live.base.model.user.User, boolean, boolean, boolean):void");
    }

    /* compiled from: LiveProfileManageDialogV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileManageDialogV2$Companion;", "", "()V", "CLICKTYPE_BACK", "", "CLICKTYPE_FANS_GROUP_LIST", "CLICKTYPE_KICK_OUT_LIST", "CLICKTYPE_LIVE_ADMIN_MANAGE", "CLICKTYPE_LIVE_MANAGE", "CLICKTYPE_MANAGER_LIST", "CLICKTYPE_MUTE_LIST", "CLICKTYPE_ROOM_PERMISSION", "HEIGHT_PERCENT", "", "LIVE_PROFILE_MANAGE_DIALOG_WIDTH_DP", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.x$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
        }
        View inflate = ZeusTransformUtils.inflate(getLayoutInflater(), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_live_profile_setting_holder, "layout", "ttlive_dialog_live_profile_setting_holder"), (ViewGroup) null, "com.byted.broadcast.lite");
        this.b = inflate;
        setContentView(inflate);
        if (window != null) {
            window.setLayout(-1, -1);
            if (this.l) {
                window.setSoftInputMode(18);
                window.getDecorView().addOnLayoutChangeListener(this.h);
            }
        }
        findViewById(ZeusTransformUtils.mapRes(R.id.setting_view_outter, "id", "setting_view_outter")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new f(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        LiveProfileManageViewPager liveProfileManageViewPager = (LiveProfileManageViewPager) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.setting_view_pager, "id", "setting_view_pager")), LiveProfileManageViewPager.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(liveProfileManageViewPager, "setting_view_pager");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context, "context");
        LayoutInflater layoutInflater = getLayoutInflater();
        kotlin.jvm.internal.l.b(layoutInflater, "layoutInflater");
        liveProfileManageViewPager.setAdapter((PagerAdapter) ZeusTransformUtils.preCheckCast(new LiveProfileManageViewPager.b(context, layoutInflater, this.g, this.i, this.j, this.k, this.m), PagerAdapter.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveProfileManageDialogV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.x$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveProfileManageDialogV2.this.dismiss();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c = true;
        this.f = com.bytedance.android.livesdk.ak.a.a().a(LiveEndEvent.class).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, "com.byted.broadcast.lite"));
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.c = false;
        super.onDetachedFromWindow();
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* compiled from: LiveProfileManageDialogV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/chatroom/ui/LiveProfileManageDialogV2$manageClickCallback$1", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileManageDialogV2$ManageClickCallback;", "dismissDialog", "", "onClick", "clickType", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.x$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements b {
        d() {
        }

        @Override // com.bytedance.android.livesdk.chatroom.ui.LiveProfileManageDialogV2.b
        public void a(int i) {
            if (i == 0) {
                ((LiveProfileManageViewPager) ZeusTransformUtils.preCheckCast(LiveProfileManageDialogV2.this.findViewById(ZeusTransformUtils.mapRes(R.id.setting_view_pager, "id", "setting_view_pager")), LiveProfileManageViewPager.class, "com.byted.broadcast.lite")).a(1);
                return;
            }
            if (i == 1) {
                ((LiveProfileManageViewPager) ZeusTransformUtils.preCheckCast(LiveProfileManageDialogV2.this.findViewById(ZeusTransformUtils.mapRes(R.id.setting_view_pager, "id", "setting_view_pager")), LiveProfileManageViewPager.class, "com.byted.broadcast.lite")).a(2);
                return;
            }
            if (i == 2) {
                ((LiveProfileManageViewPager) ZeusTransformUtils.preCheckCast(LiveProfileManageDialogV2.this.findViewById(ZeusTransformUtils.mapRes(R.id.setting_view_pager, "id", "setting_view_pager")), LiveProfileManageViewPager.class, "com.byted.broadcast.lite")).a(3);
                return;
            }
            if (i == 3) {
                ((LiveProfileManageViewPager) ZeusTransformUtils.preCheckCast(LiveProfileManageDialogV2.this.findViewById(ZeusTransformUtils.mapRes(R.id.setting_view_pager, "id", "setting_view_pager")), LiveProfileManageViewPager.class, "com.byted.broadcast.lite")).a();
                return;
            }
            if (i == 5) {
                ((LiveProfileManageViewPager) ZeusTransformUtils.preCheckCast(LiveProfileManageDialogV2.this.findViewById(ZeusTransformUtils.mapRes(R.id.setting_view_pager, "id", "setting_view_pager")), LiveProfileManageViewPager.class, "com.byted.broadcast.lite")).b();
            } else if (i == 6) {
                ((LiveProfileManageViewPager) ZeusTransformUtils.preCheckCast(LiveProfileManageDialogV2.this.findViewById(ZeusTransformUtils.mapRes(R.id.setting_view_pager, "id", "setting_view_pager")), LiveProfileManageViewPager.class, "com.byted.broadcast.lite")).c();
            } else {
                if (i != 7) {
                    return;
                }
                ((LiveProfileManageViewPager) ZeusTransformUtils.preCheckCast(LiveProfileManageDialogV2.this.findViewById(ZeusTransformUtils.mapRes(R.id.setting_view_pager, "id", "setting_view_pager")), LiveProfileManageViewPager.class, "com.byted.broadcast.lite")).d();
            }
        }

        @Override // com.bytedance.android.livesdk.chatroom.ui.LiveProfileManageDialogV2.b
        public void a() {
            LiveProfileManageDialogV2.this.dismiss();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        super.cancel();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (this.d) {
            Object systemService = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSystemService("input_method");
            if (systemService == null) {
                throw new kotlin.u("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            }
            InputMethodManager inputMethodManager = (InputMethodManager) ZeusTransformUtils.preCheckCast(systemService, InputMethodManager.class, "com.byted.broadcast.lite");
            View view = this.b;
            inputMethodManager.hideSoftInputFromWindow(view != null ? view.getWindowToken() : null, 0);
        }
        super.dismiss();
    }

    /* compiled from: LiveProfileManageDialogV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JP\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\fH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"com/bytedance/android/livesdk/chatroom/ui/LiveProfileManageDialogV2$mLayoutChangeListener$1", "Landroid/view/View$OnLayoutChangeListener;", "FLOAT", "", "getFLOAT", "()F", "thredshold", "onLayoutChange", "", v.a, "Landroid/view/View;", "left", "", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.x$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements View.OnLayoutChangeListener {
        private float b = -1.0f;
        private final float c = 0.75f;

        c() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            kotlin.jvm.internal.l.d(v, v.a);
            if (LiveProfileManageDialogV2.this.c) {
                if (this.b < 0) {
                    this.b = LiveProfileManageDialogV2.this.e * this.c;
                }
                if (bottom < this.b) {
                    if (LiveProfileManageDialogV2.this.d) {
                        return;
                    }
                    LiveProfileManageDialogV2.this.d = true;
                    LiveProfileManageViewPager.b d = ((LiveProfileManageViewPager) ZeusTransformUtils.preCheckCast(LiveProfileManageDialogV2.this.findViewById(ZeusTransformUtils.mapRes(R.id.setting_view_pager, "id", "setting_view_pager")), LiveProfileManageViewPager.class, "com.byted.broadcast.lite")).getD();
                    if (d != null) {
                        d.a(LiveProfileManageDialogV2.this.d);
                    }
                    ((LiveProfileManageViewPager) ZeusTransformUtils.preCheckCast(LiveProfileManageDialogV2.this.findViewById(ZeusTransformUtils.mapRes(R.id.setting_view_pager, "id", "setting_view_pager")), LiveProfileManageViewPager.class, "com.byted.broadcast.lite")).e();
                    return;
                }
                if (LiveProfileManageDialogV2.this.d) {
                    LiveProfileManageDialogV2.this.d = false;
                    LiveProfileManageViewPager.b d2 = ((LiveProfileManageViewPager) ZeusTransformUtils.preCheckCast(LiveProfileManageDialogV2.this.findViewById(ZeusTransformUtils.mapRes(R.id.setting_view_pager, "id", "setting_view_pager")), LiveProfileManageViewPager.class, "com.byted.broadcast.lite")).getD();
                    if (d2 != null) {
                        d2.a(LiveProfileManageDialogV2.this.d);
                    }
                    ((LiveProfileManageViewPager) ZeusTransformUtils.preCheckCast(LiveProfileManageDialogV2.this.findViewById(ZeusTransformUtils.mapRes(R.id.setting_view_pager, "id", "setting_view_pager")), LiveProfileManageViewPager.class, "com.byted.broadcast.lite")).e();
                }
            }
        }
    }
}
