package com.bytedance.android.livesdk.feed.openui.view;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.live.DislikeResult;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.chatroom.event.w;
import com.bytedance.android.livesdk.feed.dislike.DislikeApi;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: TTDislikeDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u008e\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012#\u0010\u000b\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f\u0012:\u0010\u0010\u001a6\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0004\u0012\u0015\u0012\u0013\u0018\u00010\u0012¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0011¢\u0006\u0002\u0010\u0014J\u001c\u0010+\u001a\u00020\u000f2\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010,\u001a\u0004\u0018\u00010\nH\u0002J\b\u0010-\u001a\u00020.H\u0002J\b\u0010/\u001a\u00020\u000fH\u0002J\b\u00100\u001a\u00020\u000fH\u0002J\b\u00101\u001a\u00020\u000fH\u0002J\u0012\u00102\u001a\u00020\u000f2\b\u00103\u001a\u0004\u0018\u000104H\u0014J\u0010\u00105\u001a\u00020\u000f2\u0006\u00106\u001a\u00020#H\u0016J\b\u00107\u001a\u00020\u000fH\u0016J\u0018\u00108\u001a\u00020\u000f2\u0006\u00109\u001a\u00020.2\u0006\u0010:\u001a\u00020.H\u0002J\u0010\u0010;\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020#H\u0002R\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eRB\u0010\u0010\u001a6\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0004\u0012\u0015\u0012\u0013\u0018\u00010\u0012¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R+\u0010\u000b\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u000f\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*¨\u0006="}, d2 = {"Lcom/bytedance/android/livesdk/feed/openui/view/TTDislikeDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "enterFromMerge", "", "enterMethod", "targetView", "Landroid/view/View;", "successCallback", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "", "errorCallback", "Lkotlin/Function2;", "", "error", "(Landroid/content/Context;Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Ljava/lang/String;Ljava/lang/String;Landroid/view/View;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "dislikeApi", "Lcom/bytedance/android/livesdk/feed/dislike/DislikeApi;", "getDislikeApi", "()Lcom/bytedance/android/livesdk/feed/dislike/DislikeApi;", "dislikeApi$delegate", "Lkotlin/Lazy;", "dispose", "Lio/reactivex/disposables/Disposable;", "getEnterFromMerge", "()Ljava/lang/String;", "getEnterMethod", "mEnterTime", "", "mHasAdjustPos", "", "mRootView", "mSecondaryLayout", "Landroid/view/ViewGroup;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getTargetView", "()Landroid/view/View;", "adjustDialogPosition", "anchor", "getHeight", "", "initItemView", "isWindowFocusChangeDone", "logDialogShow", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onWindowFocusChanged", "hasFocus", "show", "showAt", "x", "y", "toggle", "isAbove", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.openui.view.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class TTDislikeDialog extends Dialog {
    private View a;
    private long b;
    private Disposable c;
    private final g d;
    private boolean e;
    private final Room f;
    private final String g;
    private final String h;
    private final View i;
    private final Function1<Room, ab> j;
    private final Function2<Room, Throwable, ab> k;

    /* JADX INFO: Access modifiers changed from: private */
    public final DislikeApi d() {
        return (DislikeApi) ZeusTransformUtils.preCheckCast(this.d.a(), DislikeApi.class, "com.byted.broadcast.lite");
    }

    public static final /* synthetic */ void a(TTDislikeDialog tTDislikeDialog, Disposable disposable) {
        tTDislikeDialog.c = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
    }

    /* renamed from: a, reason: from getter */
    public final Room getF() {
        return this.f;
    }

    /* renamed from: b, reason: from getter */
    public final String getG() {
        return this.g;
    }

    /* renamed from: c, reason: from getter */
    public final String getH() {
        return this.h;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TTDislikeDialog(android.content.Context r5, com.bytedance.android.livesdkapi.depend.model.live.Room r6, java.lang.String r7, java.lang.String r8, android.view.View r9, kotlin.jvm.functions.Function1<? super com.bytedance.android.livesdkapi.depend.model.live.Room, kotlin.ab> r10, kotlin.jvm.functions.Function2<? super com.bytedance.android.livesdkapi.depend.model.live.Room, ? super java.lang.Throwable, kotlin.ab> r11) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.Class<kotlin.jvm.functions.Function1> r0 = kotlin.jvm.functions.Function1.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r10, r0, r1)
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            java.lang.Class<kotlin.jvm.functions.Function2> r0 = kotlin.jvm.functions.Function2.class
            java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r11, r0, r1)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r5, r0)
            java.lang.String r0 = "room"
            kotlin.jvm.internal.l.d(r6, r0)
            java.lang.String r0 = "enterFromMerge"
            kotlin.jvm.internal.l.d(r7, r0)
            java.lang.String r0 = "enterMethod"
            kotlin.jvm.internal.l.d(r8, r0)
            java.lang.String r0 = "targetView"
            kotlin.jvm.internal.l.d(r9, r0)
            int r0 = com.byted.broadcast.lite.R.style.ttlive_dislike_center_dialog
            java.lang.String r2 = "style"
            java.lang.String r3 = "ttlive_dislike_center_dialog"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            r4.<init>(r5, r0)
            r4.f = r6
            r4.g = r7
            r4.h = r8
            r4.i = r9
            r4.j = r10
            r4.k = r11
            com.bytedance.android.livesdk.feed.openui.view.e$a r5 = com.bytedance.android.livesdk.feed.openui.view.TTDislikeDialog.a.a
            java.lang.Class<kotlin.jvm.functions.Function0> r6 = kotlin.jvm.functions.Function0.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            kotlin.g r5 = kotlin.h.a(r5)
            r4.d = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.openui.view.TTDislikeDialog.<init>(android.content.Context, com.bytedance.android.livesdkapi.depend.model.live.Room, java.lang.String, java.lang.String, android.view.View, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2):void");
    }

    /* compiled from: TTDislikeDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/feed/dislike/DislikeApi;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.view.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends m implements Function0<DislikeApi> {
        public static final a a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DislikeApi invoke() {
            return (DislikeApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(DislikeApi.class), DislikeApi.class, "com.byted.broadcast.lite");
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        View decorView;
        try {
            Window window = getWindow();
            if (window != null) {
                window.setGravity(17);
            }
            Window window2 = getWindow();
            if (window2 != null) {
                window2.addFlags(Integer.MIN_VALUE);
            }
            Window window3 = getWindow();
            if (window3 != null && (decorView = window3.getDecorView()) != null) {
                decorView.setPadding(0, 0, 0, 0);
            }
            Window window4 = getWindow();
            WindowManager.LayoutParams attributes = window4 != null ? window4.getAttributes() : null;
            if (attributes != null) {
                attributes.width = -1;
            }
            if (attributes != null) {
                attributes.height = -1;
            }
            Window window5 = getWindow();
            if (window5 != null) {
                window5.setAttributes(attributes);
            }
        } catch (Exception e) {
            Logger.e(e.getMessage());
        }
        super.onCreate(savedInstanceState);
        setContentView(ZeusTransformUtils.mapRes(R.layout.ttlive_feed_dislike_dialog, "layout", "ttlive_feed_dislike_dialog"));
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.root, "id", "root"));
        l.b(findViewById, "findViewById(R.id.root)");
        this.a = findViewById;
        this.b = System.currentTimeMillis();
        e();
        h();
        View view = this.a;
        if (view == null) {
            l.c("mRootView");
        }
        view.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: TTDislikeDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.view.e$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TTDislikeDialog.this.dismiss();
            com.bytedance.android.livesdk.ak.a.a().a(new w());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TTDislikeDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.view.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Disposable disposable;
            String str;
            Observable compose;
            Disposable disposable2 = TTDislikeDialog.this.c;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            TTDislikeDialog tTDislikeDialog = TTDislikeDialog.this;
            DislikeApi d = tTDislikeDialog.d();
            if (d != null) {
                long id = TTDislikeDialog.this.getF().getId();
                User owner = TTDislikeDialog.this.getF().getOwner();
                if (owner == null || (str = owner.getId()) == null) {
                    str = "";
                }
                Observable<com.bytedance.android.live.network.response.d<DislikeResult>> dislikeRoomForDouyin = d.dislikeRoomForDouyin(id, str, TTDislikeDialog.this.getF().getRequestId(), "", TTDislikeDialog.this.getG(), TTDislikeDialog.this.getH(), 1);
                if (dislikeRoomForDouyin != null && (compose = dislikeRoomForDouyin.compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite"))) != null) {
                    disposable = compose.subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<com.bytedance.android.live.network.response.d<DislikeResult>>() { // from class: com.bytedance.android.livesdk.feed.openui.view.e.b.1
                        public /* synthetic */ void accept(Object obj) {
                            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
                        }

                        public final void a(com.bytedance.android.live.network.response.d<DislikeResult> dVar) {
                            TTDislikeDialog.this.dismiss();
                            Function1 function1 = TTDislikeDialog.this.j;
                            if (function1 != null) {
                                function1.invoke(TTDislikeDialog.this.getF());
                            }
                        }
                    }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.livesdk.feed.openui.view.e.b.2
                        public /* synthetic */ void accept(Object obj) {
                            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
                        }

                        public final void a(Throwable th) {
                            Function2 function2 = TTDislikeDialog.this.k;
                            if (function2 != null) {
                                function2.invoke(TTDislikeDialog.this.getF(), th);
                            }
                            TTDislikeDialog.this.dismiss();
                        }
                    }, Consumer.class, "com.byted.broadcast.lite"));
                    TTDislikeDialog.a(tTDislikeDialog, disposable);
                }
            }
            disposable = null;
            TTDislikeDialog.a(tTDislikeDialog, disposable);
        }
    }

    private final void e() {
        ((RelativeLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.dislike_layout, "id", "dislike_layout")), RelativeLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        f();
    }

    private final void f() {
        if (this.e) {
            return;
        }
        a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.i);
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
    }

    private final void a(Context context, View view) {
        int height;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (view == null || context2 == null) {
            return;
        }
        this.e = true;
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        UIUtils.getScreenWidth(context2);
        int screenHeight = UIUtils.getScreenHeight(context2);
        int statusBarHeight = UIUtils.getStatusBarHeight(context2);
        int width = ((view.getWidth() + view.getPaddingLeft()) - view.getPaddingRight()) / 2;
        int i = iArr[0];
        an.a(14.0f);
        int height2 = (screenHeight - iArr[1]) - view.getHeight();
        int i2 = iArr[1] - statusBarHeight;
        int g = g();
        if (height2 > i2) {
            a(true);
            height = ((iArr[1] - (view.getHeight() / 2)) - statusBarHeight) + view.getHeight();
        } else {
            a(false);
            height = ((iArr[1] + (view.getHeight() / 2)) - g) - statusBarHeight;
        }
        a(0, height);
    }

    private final int g() {
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.content_view, "id", "content_view")), LinearLayout.class, "com.byted.broadcast.lite");
        l.b(linearLayout, "content_view");
        return linearLayout.getMeasuredHeight();
    }

    private final void a(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = ((LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.content_view, "id", "content_view")), LinearLayout.class, "com.byted.broadcast.lite")).getLayoutParams();
        if (layoutParams == null) {
            throw new u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.content_view, "id", "content_view")), LinearLayout.class, "com.byted.broadcast.lite");
        l.b(linearLayout, "content_view");
        linearLayout.setY(i2 + marginLayoutParams.topMargin);
    }

    private final void a(boolean z) {
        UIUtils.setViewVisibility(findViewById(ZeusTransformUtils.mapRes(R.id.ic_down_arrow, "id", "ic_down_arrow")), z ? 8 : 0);
        ((LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.content_view, "id", "content_view")), LinearLayout.class, "com.byted.broadcast.lite")).invalidate();
    }

    private final void h() {
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("layer_show_page", "live_detail");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_page", "live_detail");
        h.a().a("livesdk_click_trans_layer", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{s.class, Room.class});
    }
}
