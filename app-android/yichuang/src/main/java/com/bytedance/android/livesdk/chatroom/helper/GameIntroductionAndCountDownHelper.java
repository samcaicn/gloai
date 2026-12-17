package com.bytedance.android.livesdk.chatroom.helper;

import android.content.Context;
import android.view.View;
import com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener;
import com.bytedance.android.live.broadcast.api.model.InteractGameExtra;
import com.bytedance.android.live.broadcast.api.model.InteractItem;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.chatroom.ui.GameCountDownDialog;
import com.bytedance.android.livesdk.chatroom.ui.GameIntroductionDialog;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: GameIntroductionAndCountDownHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0006\u0010\u0016\u001a\u00020\u0015J\u0006\u0010\u0017\u001a\u00020\u0015J\b\u0010\u0018\u001a\u00020\u0015H\u0002R\u0010\u0010\f\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/helper/GameIntroductionAndCountDownHelper;", "", "context", "Landroid/content/Context;", "gameItem", "Lcom/bytedance/android/live/broadcast/api/model/InteractItem;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "introEndAction", "Ljava/lang/Runnable;", "countDownStartAction", "countDownCompleteAction", "allCompleteAction", "inviteMode", "", "(Landroid/content/Context;Lcom/bytedance/android/live/broadcast/api/model/InteractItem;Lcom/bytedance/ies/sdk/widgets/DataCenter;Ljava/lang/Runnable;Ljava/lang/Runnable;Ljava/lang/Runnable;Ljava/lang/Runnable;I)V", "countdownDialog", "Lcom/bytedance/android/livesdk/chatroom/ui/GameCountDownDialog;", "introDialog", "Lcom/bytedance/android/livesdk/chatroom/ui/GameIntroductionDialog;", "dismiss", "", "release", "show", "showCountDownDialog", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.f.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GameIntroductionAndCountDownHelper {
    public static final a a = new a(null);
    private GameIntroductionDialog b;
    private GameCountDownDialog c;
    private final int d;
    private final Context e;
    private final k f;
    private final com.bytedance.ies.sdk.widgets.a g;
    private Runnable h;
    private Runnable i;
    private Runnable j;
    private Runnable k;

    public GameIntroductionAndCountDownHelper(Context context, k kVar, com.bytedance.ies.sdk.widgets.a aVar, Runnable runnable, Runnable runnable2, Runnable runnable3, Runnable runnable4, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Runnable runnable5 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        Runnable runnable6 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite");
        Runnable runnable7 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable3, Runnable.class, "com.byted.broadcast.lite");
        Runnable runnable8 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable4, Runnable.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(kVar, "gameItem");
        l.d(aVar, "dataCenter");
        this.e = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.f = kVar;
        this.g = aVar;
        this.h = runnable5;
        this.i = runnable6;
        this.j = runnable7;
        this.k = runnable8;
        this.d = i;
    }

    public /* synthetic */ GameIntroductionAndCountDownHelper(Context context, k kVar, com.bytedance.ies.sdk.widgets.a aVar, Runnable runnable, Runnable runnable2, Runnable runnable3, Runnable runnable4, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), kVar, aVar, (i2 & 8) != 0 ? (Runnable) ZeusTransformUtils.preCheckCast((Object) null, Runnable.class, "com.byted.broadcast.lite") : (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"), (i2 & 16) != 0 ? (Runnable) ZeusTransformUtils.preCheckCast((Object) null, Runnable.class, "com.byted.broadcast.lite") : (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite"), (i2 & 32) != 0 ? (Runnable) ZeusTransformUtils.preCheckCast((Object) null, Runnable.class, "com.byted.broadcast.lite") : (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable3, Runnable.class, "com.byted.broadcast.lite"), (i2 & 64) != 0 ? (Runnable) ZeusTransformUtils.preCheckCast((Object) null, Runnable.class, "com.byted.broadcast.lite") : (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable4, Runnable.class, "com.byted.broadcast.lite"), (i2 & 128) != 0 ? 1 : i);
    }

    /* compiled from: GameIntroductionAndCountDownHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/helper/GameIntroductionAndCountDownHelper$Companion;", "", "()V", "MODE_INVITE_ACCEPT", "", "MODE_INVITE_SEND", "MODE_NORMAL", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.f.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final void a() {
        d();
        i a2 = this.f.a();
        boolean f = a2 != null ? a2.f() : false;
        i a3 = this.f.a();
        boolean z = (a3 != null ? a3.i() : 0) > 0;
        if (f) {
            ((p) ZeusTransformUtils.preCheckCast(e.a(p.class), p.class, "com.byted.broadcast.lite")).logGameIntroShow(0, this.f);
        } else {
            ((p) ZeusTransformUtils.preCheckCast(e.a(p.class), p.class, "com.byted.broadcast.lite")).logGameIntroShow(1, this.f);
        }
        if (z) {
            ((p) ZeusTransformUtils.preCheckCast(e.a(p.class), p.class, "com.byted.broadcast.lite")).logGameCountDown(0, this.f);
        } else {
            ((p) ZeusTransformUtils.preCheckCast(e.a(p.class), p.class, "com.byted.broadcast.lite")).logGameCountDown(1, this.f);
        }
        int i = this.d;
        if (i == 2) {
            if (f) {
                this.b = GameIntroductionDialog.a.a(this.e, this.f, this.g, (View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"), true);
                return;
            }
            Runnable runnable = this.k;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        if (i == 3) {
            if (z) {
                c();
                return;
            }
            Runnable runnable2 = this.k;
            if (runnable2 != null) {
                runnable2.run();
                return;
            }
            return;
        }
        if (f) {
            this.b = GameIntroductionDialog.a.a(GameIntroductionDialog.a, this.e, this.f, this.g, (View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(z), View.OnClickListener.class, "com.byted.broadcast.lite"), false, 16, null);
            return;
        }
        if (z) {
            c();
            return;
        }
        Runnable runnable3 = this.k;
        if (runnable3 != null) {
            runnable3.run();
        }
    }

    /* compiled from: GameIntroductionAndCountDownHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.f.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Runnable runnable = GameIntroductionAndCountDownHelper.this.h;
            if (runnable != null) {
                runnable.run();
            }
            Runnable runnable2 = GameIntroductionAndCountDownHelper.this.k;
            if (runnable2 != null) {
                runnable2.run();
            }
        }
    }

    /* compiled from: GameIntroductionAndCountDownHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.f.e$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements View.OnClickListener {
        final /* synthetic */ boolean b;

        c(boolean z) {
            this.b = z;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Runnable runnable = GameIntroductionAndCountDownHelper.this.h;
            if (runnable != null) {
                runnable.run();
            }
            if (this.b) {
                GameIntroductionAndCountDownHelper.this.c();
                return;
            }
            Runnable runnable2 = GameIntroductionAndCountDownHelper.this.k;
            if (runnable2 != null) {
                runnable2.run();
            }
        }
    }

    public final void b() {
        d();
        this.h = (Runnable) ZeusTransformUtils.preCheckCast((Object) null, Runnable.class, "com.byted.broadcast.lite");
        this.i = (Runnable) ZeusTransformUtils.preCheckCast((Object) null, Runnable.class, "com.byted.broadcast.lite");
        this.j = (Runnable) ZeusTransformUtils.preCheckCast((Object) null, Runnable.class, "com.byted.broadcast.lite");
        this.k = (Runnable) ZeusTransformUtils.preCheckCast((Object) null, Runnable.class, "com.byted.broadcast.lite");
    }

    /* compiled from: GameIntroductionAndCountDownHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/chatroom/helper/GameIntroductionAndCountDownHelper$showCountDownDialog$1$1", "Lcom/bytedance/android/livesdk/chatroom/ui/GameCountDownDialog$OnCountDownListener;", "onCountDownComplete", "", "onCountDownStart", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.f.e$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements GameCountDownDialog.b {
        d() {
        }

        @Override // com.bytedance.android.livesdk.chatroom.ui.GameCountDownDialog.b
        public void a() {
            Runnable runnable = GameIntroductionAndCountDownHelper.this.i;
            if (runnable != null) {
                runnable.run();
            }
        }

        @Override // com.bytedance.android.livesdk.chatroom.ui.GameCountDownDialog.b
        public void b() {
            Runnable runnable = GameIntroductionAndCountDownHelper.this.j;
            if (runnable != null) {
                runnable.run();
            }
            Runnable runnable2 = GameIntroductionAndCountDownHelper.this.k;
            if (runnable2 != null) {
                runnable2.run();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        i a2 = this.f.a();
        if (a2 != null) {
            this.c = GameCountDownDialog.a.a(this.e, a2.i(), a2.j(), (GameCountDownDialog.b) ZeusTransformUtils.preCheckCast(new d(), GameCountDownDialog.b.class, "com.byted.broadcast.lite"));
        }
    }

    private final void d() {
        GameCountDownDialog gameCountDownDialog = this.c;
        if (gameCountDownDialog != null) {
            gameCountDownDialog.dismiss();
        }
        GameIntroductionDialog gameIntroductionDialog = this.b;
        if (gameIntroductionDialog != null) {
            gameIntroductionDialog.dismiss();
        }
    }
}
