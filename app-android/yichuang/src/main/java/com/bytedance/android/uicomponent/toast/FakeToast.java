package com.bytedance.android.uicomponent.toast;

import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;
import com.byted.broadcast.lite.R;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.common.utility.ICustomToast;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: FakeToast.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0010\u001a\u00020\u0011H\u0002J\u0006\u0010\u0012\u001a\u00020\u0011R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/uicomponent/toast/FakeToast;", "", "context", "Landroid/content/Context;", "view", "Landroid/view/View;", Api.KEY_DURATION, "", "(Landroid/content/Context;Landroid/view/View;I)V", "mDuration", "mHandler", "Landroid/os/Handler;", "mHideToastTask", "Ljava/lang/Runnable;", "mPopup", "Landroid/app/Dialog;", "hidePopupToast", "", "show", "Companion", "uicomponent_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.uicomponent.c.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class FakeToast {
    public static final a a = new a(null);
    private static int f = 2000;
    private static int g = ICustomToast.LENGTH_LONG;
    private final Handler b;
    private final int c;
    private Dialog d;
    private final Runnable e;

    public FakeToast(Context context, View view, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        l.d(view, "view");
        this.b = new Handler();
        this.c = i;
        this.d = new Dialog(context2, ZeusTransformUtils.mapRes(R.style.uicomponent_fake_toast_dialog, "style", "uicomponent_fake_toast_dialog"));
        this.e = (Runnable) ZeusTransformUtils.preCheckCast(new b(), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d.setContentView(view);
        Window window = this.d.getWindow();
        if (window != null) {
            window.addFlags(8);
            window.addFlags(32);
            window.addFlags(16);
            window.setLayout(-2, -2);
            window.setGravity(17);
        }
    }

    /* compiled from: FakeToast.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/bytedance/android/uicomponent/toast/FakeToast$Companion;", "", "()V", "LENGTH_LONG", "", "getLENGTH_LONG", "()I", "setLENGTH_LONG", "(I)V", "LENGTH_SHORT", "getLENGTH_SHORT", "setLENGTH_SHORT", "uicomponent_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.uicomponent.c.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final int a() {
            return FakeToast.f;
        }
    }

    /* compiled from: FakeToast.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.uicomponent.c.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FakeToast.this.c();
        }
    }

    public final void a() {
        this.b.postDelayed(this.e, this.c);
        this.d.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        try {
            if (this.d.isShowing()) {
                this.d.dismiss();
            }
        } catch (Exception unused) {
        }
    }
}
