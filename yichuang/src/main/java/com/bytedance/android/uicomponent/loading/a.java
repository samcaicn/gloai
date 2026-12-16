package com.bytedance.android.uicomponent.loading;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: UIProgressDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends ProgressDialog {
    private boolean a;
    private boolean b;
    private CharSequence c;
    private View d;
    private InterfaceC0033a e;
    private boolean f;

    /* compiled from: UIProgressDialog.java */
    /* renamed from: com.bytedance.android.uicomponent.loading.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface InterfaceC0033a {
        void a();
    }

    public a(Context context, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 3);
        this.a = true;
        this.f = false;
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(ZeusTransformUtils.mapRes(R.layout.uicomponent_layout_custom_progress_dialog, "layout", "uicomponent_layout_custom_progress_dialog"));
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.iv_close, "id", "iv_close"));
        this.d = findViewById;
        findViewById.setVisibility(this.f ? 0 : 8);
        this.d.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.uicomponent.loading.-$$Lambda$a$X2xePz2gyJWAHqFD0v3CqRN3jJw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.this.a(view);
            }
        });
        this.b = true;
        setMessage(this.c);
        setIndeterminate(false);
        setCanceledOnTouchOutside(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        dismiss();
    }

    @Override // android.app.ProgressDialog
    public void setProgress(int i) {
        super.setProgress(i);
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.progress, "id", "progress")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (textView != null) {
            textView.setText(i + "%");
        }
        CircularProgressView circularProgressView = (CircularProgressView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_loading, "id", "iv_loading")), CircularProgressView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (circularProgressView != null) {
            circularProgressView.setProgress(i);
        }
    }

    @Override // android.app.ProgressDialog
    public void setIndeterminate(boolean z) {
        super.setIndeterminate(z);
        if (this.b) {
            CircularProgressView circularProgressView = (CircularProgressView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_loading, "id", "iv_loading")), CircularProgressView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (circularProgressView != null) {
                circularProgressView.setIndeterminate(z);
            }
            ((TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.progress, "id", "progress")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setVisibility(z ? 4 : 0);
        }
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog
    public void setMessage(CharSequence charSequence) {
        TextView textView;
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.setMessage(charSequence2);
        if (this.b && (textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.message, "id", "message")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            textView.setText(charSequence2);
            textView.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        }
        this.c = charSequence2;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        final CircularProgressView circularProgressView = (CircularProgressView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_loading, "id", "iv_loading")), CircularProgressView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Runnable runnable = new Runnable() { // from class: com.bytedance.android.uicomponent.loading.-$$Lambda$a$rMdoIUnEz_AORY8PHkLaPv3TnCY
            @Override // java.lang.Runnable
            public final void run() {
                a.this.a(circularProgressView);
            }
        };
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else if (circularProgressView != null) {
            circularProgressView.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(CircularProgressView circularProgressView) {
        if (circularProgressView != null) {
            circularProgressView.c();
        }
        super.dismiss();
        InterfaceC0033a interfaceC0033a = this.e;
        if (interfaceC0033a != null) {
            interfaceC0033a.a();
        }
    }

    public static a a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a aVar = new a(context2, 3);
        aVar.setCancelable(false);
        aVar.setIndeterminate(false);
        aVar.setMax(100);
        if (ZeusTransformUtils.instanceOf(context2, Activity.class) && !((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isFinishing()) {
            aVar.show();
        }
        aVar.setMessage(str);
        aVar.a();
        return aVar;
    }

    public void a() {
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.progress, "id", "progress"));
        if (findViewById == null) {
            return;
        }
        if (this.a) {
            findViewById.setVisibility(0);
        } else {
            findViewById.setVisibility(4);
        }
    }

    public void a(boolean z) {
        View view;
        this.f = z;
        if (!this.b || (view = this.d) == null) {
            return;
        }
        view.setVisibility(z ? 0 : 8);
    }

    public void a(InterfaceC0033a interfaceC0033a) {
        this.e = (InterfaceC0033a) ZeusTransformUtils.wrapperContextForParams(interfaceC0033a, InterfaceC0033a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
