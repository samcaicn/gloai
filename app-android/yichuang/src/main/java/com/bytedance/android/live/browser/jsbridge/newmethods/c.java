package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import androidx.appcompat.app.AlertDialog;
import com.byted.broadcast.lite.R;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AlertMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c extends com.bytedance.ies.web.jsbridge2.e<a, b> {

    /* renamed from: a, reason: collision with root package name */
    private AlertDialog f2976a;

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(a aVar, com.bytedance.ies.web.jsbridge2.g gVar) {
        AlertDialog.Builder builder = new AlertDialog.Builder((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        builder.setMessage(aVar.f2978b);
        if (!TextUtils.isEmpty(aVar.f2977a)) {
            builder.setTitle(aVar.f2977a);
        }
        builder.setPositiveButton(TextUtils.isEmpty(aVar.f2979c) ? com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_ok, "string", "ttlive_ok")) : aVar.f2979c, new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.browser.jsbridge.newmethods.-$$Lambda$c$0r3isuSUJ_ROquH9UQq4PtJxQ2I
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                c.this.b(dialogInterface, i);
            }
        });
        if (aVar.d) {
            builder.setNegativeButton(TextUtils.isEmpty(aVar.e) ? com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel")) : aVar.e, new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.browser.jsbridge.newmethods.-$$Lambda$c$ltOYQteCvNarnEC2y7l_-UKgERY
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    c.this.a(dialogInterface, i);
                }
            });
        }
        AlertDialog create = builder.create();
        this.f2976a = create;
        create.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(DialogInterface dialogInterface, int i) {
        DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
        if (dialogInterface2 != null) {
            dialogInterface2.dismiss();
        }
        finishWithResult(new b(true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface, int i) {
        DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
        if (dialogInterface2 != null) {
            dialogInterface2.dismiss();
        }
        finishWithResult(new b(false));
    }

    public void onTerminate() {
        AlertDialog alertDialog = this.f2976a;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.f2976a = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AlertMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("title")
        String f2977a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("content")
        String f2978b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("confirmText")
        String f2979c;

        @SerializedName("showCancel")
        boolean d;

        @SerializedName("cancelText")
        String e;

        a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AlertMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("data")
        a f2980a;

        private b(boolean z) {
            this.f2980a = new a(z);
        }

        /* compiled from: AlertMethod.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class a {

            /* renamed from: a, reason: collision with root package name */
            @SerializedName("confirm")
            boolean f2981a;

            /* renamed from: b, reason: collision with root package name */
            @SerializedName("cancel")
            boolean f2982b;

            a(boolean z) {
                this.f2981a = z;
                this.f2982b = !z;
            }
        }
    }
}
