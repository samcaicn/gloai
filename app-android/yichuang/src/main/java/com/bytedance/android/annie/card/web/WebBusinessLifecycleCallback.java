package com.bytedance.android.annie.card.web;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.webkit.GeolocationPermissions;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: WebBusinessLifecycleCallback.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\b\u001a\u00020\tH\u0016J\u001c\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/annie/card/web/WebBusinessLifecycleCallback;", "Lcom/bytedance/android/annie/card/web/WebLifecycleCallback;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "geoDlg", "Ljava/lang/ref/WeakReference;", "Landroid/app/AlertDialog;", "onGeolocationPermissionsHidePrompt", "", "onGeolocationPermissionsShowPrompt", "origin", "", "callback", "Landroid/webkit/GeolocationPermissions$Callback;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.card.web.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class WebBusinessLifecycleCallback extends WebLifecycleCallback {

    /* renamed from: b, reason: collision with root package name */
    private WeakReference<AlertDialog> f1369b;

    /* renamed from: c, reason: collision with root package name */
    private final Context f1370c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebBusinessLifecycleCallback(Context context) {
        super(null, 1, null);
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        this.f1370c = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.annie.card.web.WebLifecycleCallback
    public void l() {
        AlertDialog alertDialog;
        super.l();
        WeakReference<AlertDialog> weakReference = this.f1369b;
        if (weakReference == null || (alertDialog = (AlertDialog) ZeusTransformUtils.preCheckCast(weakReference.get(), AlertDialog.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        l.b(alertDialog, "it");
        if (!alertDialog.isShowing()) {
            alertDialog = null;
        }
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    @Override // com.bytedance.android.annie.card.web.WebLifecycleCallback
    public void a(String str, GeolocationPermissions.Callback callback) {
        AlertDialog alertDialog;
        GeolocationPermissions.Callback callback2 = (GeolocationPermissions.Callback) ZeusTransformUtils.wrapperContextForParams(callback, GeolocationPermissions.Callback.class, "com.byted.broadcast.lite");
        super.a(str, callback2);
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        WeakReference<AlertDialog> weakReference = this.f1369b;
        if (weakReference != null && (alertDialog = (AlertDialog) ZeusTransformUtils.preCheckCast(weakReference.get(), AlertDialog.class, "com.byted.broadcast.lite")) != null) {
            l.b(alertDialog, "it");
            if (!alertDialog.isShowing()) {
                alertDialog = null;
            }
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f1370c);
        builder.setTitle(ZeusTransformUtils.mapRes(R.string.annie_geo_dlg_title, "string", "annie_geo_dlg_title"));
        builder.setMessage((CharSequence) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(builder.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.annie_geo_dlg_message, "string", "annie_geo_dlg_message"), str), CharSequence.class, "com.byted.broadcast.lite"));
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new a(str, callback2), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
        builder.setNegativeButton(ZeusTransformUtils.mapRes(R.string.annie_geo_dlg_disallow, "string", "annie_geo_dlg_disallow"), onClickListener);
        builder.setPositiveButton(ZeusTransformUtils.mapRes(R.string.annie_geo_dlg_allow, "string", "annie_geo_dlg_allow"), onClickListener);
        builder.setCancelable(false);
        this.f1369b = new WeakReference<>(builder.show());
    }

    /* compiled from: WebBusinessLifecycleCallback.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "which", "", "onClick", "com/bytedance/android/annie/card/web/WebBusinessLifecycleCallback$onGeolocationPermissionsShowPrompt$builder$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.web.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f1371a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ GeolocationPermissions.Callback f1372b;

        a(String str, GeolocationPermissions.Callback callback) {
            GeolocationPermissions.Callback callback2 = (GeolocationPermissions.Callback) ZeusTransformUtils.wrapperContextForParams(callback, GeolocationPermissions.Callback.class, "com.byted.broadcast.lite");
            this.f1371a = str;
            this.f1372b = callback2;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            l.d(dialogInterface2, "dialog");
            if (i == -2) {
                GeolocationPermissions.Callback callback = this.f1372b;
                if (callback != null) {
                    callback.invoke(this.f1371a, false, false);
                }
                dialogInterface2.dismiss();
                return;
            }
            if (i == -1) {
                GeolocationPermissions.Callback callback2 = this.f1372b;
                if (callback2 != null) {
                    callback2.invoke(this.f1371a, true, true);
                }
                dialogInterface2.dismiss();
            }
        }
    }
}
