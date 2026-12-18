package com.bytedance.android.livesdk.ad;

import android.app.Activity;
import android.app.FragmentManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.uikit.dialog.b;
import com.bytedance.android.livesdk.ad.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PermissionsRequest.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f {
    private com.bytedance.android.livesdk.ad.b a;

    static /* synthetic */ void a(f fVar, com.bytedance.android.livesdk.ad.b_.f fVar2, com.bytedance.android.livesdk.ad.b_.e eVar, Runnable runnable, com.bytedance.android.livesdk.ad.b_.b bVar, com.bytedance.android.livesdk.ad.b_.b bVar2, Runnable runnable2, String[] strArr) {
        fVar.a((com.bytedance.android.livesdk.ad.b_.f) ZeusTransformUtils.wrapperContextForParams(fVar2, com.bytedance.android.livesdk.ad.b_.f.class, "com.byted.broadcast.lite"), (com.bytedance.android.livesdk.ad.b_.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.android.livesdk.ad.b_.e.class, "com.byted.broadcast.lite"), (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"), (com.bytedance.android.livesdk.ad.b_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.ad.b_.b.class, "com.byted.broadcast.lite"), (com.bytedance.android.livesdk.ad.b_.b) ZeusTransformUtils.wrapperContextForParams(bVar2, com.bytedance.android.livesdk.ad.b_.b.class, "com.byted.broadcast.lite"), (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite"), strArr);
    }

    private f(Activity activity) {
        this.a = b((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"));
    }

    private void a(com.bytedance.android.livesdk.ad.b_.f fVar, com.bytedance.android.livesdk.ad.b_.e eVar, Runnable runnable, com.bytedance.android.livesdk.ad.b_.b bVar, com.bytedance.android.livesdk.ad.b_.b bVar2, Runnable runnable2, String... strArr) {
        this.a.requestPermissions((com.bytedance.android.livesdk.ad.b_.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.bytedance.android.livesdk.ad.b_.f.class, "com.byted.broadcast.lite"), (com.bytedance.android.livesdk.ad.b_.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.android.livesdk.ad.b_.e.class, "com.byted.broadcast.lite"), (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"), (com.bytedance.android.livesdk.ad.b_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.ad.b_.b.class, "com.byted.broadcast.lite"), (com.bytedance.android.livesdk.ad.b_.b) ZeusTransformUtils.wrapperContextForParams(bVar2, com.bytedance.android.livesdk.ad.b_.b.class, "com.byted.broadcast.lite"), (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite"), strArr);
    }

    private com.bytedance.android.livesdk.ad.b b(Activity activity) {
        FragmentManager fragmentManager = ((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite")).getFragmentManager();
        com.bytedance.android.livesdk.ad.b bVar = (com.bytedance.android.livesdk.ad.b) ZeusTransformUtils.preCheckCast(fragmentManager.findFragmentByTag("LivePermissionsRequest"), com.bytedance.android.livesdk.ad.b_.class, "com.byted.broadcast.lite");
        if (bVar != null) {
            return bVar;
        }
        com.bytedance.android.livesdk.ad.b bVar2 = new com.bytedance.android.livesdk.ad.b();
        fragmentManager.beginTransaction().add(bVar2, "LivePermissionsRequest").commitAllowingStateLoss();
        fragmentManager.executePendingTransactions();
        return bVar2;
    }

    public static b a(Activity activity) {
        return new b((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: PermissionsRequest.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class b {
        Activity a;
        com.bytedance.android.livesdk.ad.b_.b b;
        com.bytedance.android.livesdk.ad.b_.b c;
        Runnable d;
        Runnable e;
        private boolean f;

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void b() {
        }

        public b(Activity activity) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            this.b = new c();
            this.c = new d();
            this.d = new Runnable() { // from class: com.bytedance.android.livesdk.ad.-$$Lambda$f$b$7CCK3nj6D-l8IME4l-2rw11yLgc
                @Override // java.lang.Runnable
                public final void run() {
                    glide.b_.b();
                }
            };
            this.e = new Runnable() { // from class: com.bytedance.android.livesdk.ad.-$$Lambda$f$b$Z10ySAgqEocoDyXv7JzBitHevlw
                @Override // java.lang.Runnable
                public final void run() {
                    glide.b_.a();
                }
            };
            this.f = true;
            this.a = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
        }

        public b a(Runnable runnable) {
            this.d = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
            return this;
        }

        public b b(Runnable runnable) {
            this.e = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
            return this;
        }

        public void a(com.bytedance.android.livesdk.ad.b_.f fVar, String... strArr) {
            a((com.bytedance.android.livesdk.ad.b_.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.bytedance.android.livesdk.ad.b_.f.class, "com.byted.broadcast.lite"), null, strArr);
        }

        public void a(com.bytedance.android.livesdk.ad.b_.f fVar, com.bytedance.android.livesdk.ad.b_.e eVar, final String... strArr) {
            final com.bytedance.android.livesdk.ad.b_.f fVar2 = (com.bytedance.android.livesdk.ad.b_.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.bytedance.android.livesdk.ad.b_.f.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.ad.b_.e eVar2 = (com.bytedance.android.livesdk.ad.b_.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.android.livesdk.ad.b_.e.class, "com.byted.broadcast.lite");
            Activity activity = this.a;
            if (activity == null || activity.isFinishing()) {
                return;
            }
            try {
                glide.a(new f(this.a), fVar2, eVar2, this.d, this.b, this.c, this.e, strArr);
            } catch (Exception e) {
                if (ZeusTransformUtils.instanceOf(e, IllegalStateException.class) && this.f) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.android.livesdk.ad.-$$Lambda$f$b$CG-Ot3H21U7v3x_H7jA4aqNH3Jk
                        @Override // java.lang.Runnable
                        public final void run() {
                            glide.b_.this.b(fVar2, strArr);
                        }
                    });
                    this.f = false;
                    com.bytedance.android.live.core.b_.a.e("LivePermissionsRequest", "try request in handler post");
                }
                com.bytedance.android.live.core.b_.a.e("LivePermissionsRequest", e.toString());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(com.bytedance.android.livesdk.ad.b_.f fVar, String[] strArr) {
            a((com.bytedance.android.livesdk.ad.b_.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.bytedance.android.livesdk.ad.b_.f.class, "com.byted.broadcast.lite"), strArr);
        }
    }

    /* compiled from: PermissionsRequest.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class c implements com.bytedance.android.livesdk.ad.b_.b {
        @Override // com.bytedance.android.livesdk.ad.b_.b
        public void a(Activity activity, com.bytedance.android.livesdk.ad.b_.c cVar, String[] strArr, String[] strArr2) {
            ((com.bytedance.android.livesdk.ad.b_.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.android.livesdk.ad.b_.c.class, "com.byted.broadcast.lite")).a();
        }
    }

    /* compiled from: PermissionsRequest.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static abstract class a implements com.bytedance.android.livesdk.ad.b_.b {
        public abstract String a(Activity activity, String... strArr);

        public void a() {
        }

        public abstract String b(Activity activity, String... strArr);

        public void b() {
        }

        public void c() {
        }

        public String a(Activity activity) {
            return ((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_ok, "string", "ttlive_ok"));
        }

        public String b(Activity activity) {
            return ((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"));
        }

        @Override // com.bytedance.android.livesdk.ad.b_.b
        public final void a(Activity activity, com.bytedance.android.livesdk.ad.b_.c cVar, String[] strArr, String[] strArr2) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            final com.bytedance.android.livesdk.ad.b_.c cVar2 = (com.bytedance.android.livesdk.ad.b_.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.android.livesdk.ad.b_.c.class, "com.byted.broadcast.lite");
            new b.a(activity2).a(b(activity2, strArr)).b(a(activity2, strArr)).a(a(activity2), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.ad.-$$Lambda$f$a$3IjzzkK9n732EC2ycfNacJ-9Yac
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    glide.a_.this.a(cVar2, dialogInterface, i);
                }
            }).b(b(activity2), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.ad.-$$Lambda$f$a$hkA4HPuEyoqQlb3fJbt9pT9_40A
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    glide.a_.a(dialogInterface, i);
                }
            }).a(new DialogInterface.OnKeyListener() { // from class: com.bytedance.android.livesdk.ad.-$$Lambda$f$a$ucbrRFCNURLIHwAJBidQnut847o
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    boolean a;
                    a = glide.a_.a(dialogInterface, i, keyEvent);
                    return a;
                }
            }).a(false).a(new DialogInterface.OnCancelListener() { // from class: com.bytedance.android.livesdk.ad.-$$Lambda$f$a$yGWk-REbNCZrMDPCgp38IedQk8Y
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    glide.a_.this.a(cVar2, dialogInterface);
                }
            }).b();
            a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(com.bytedance.android.livesdk.ad.b_.c cVar, DialogInterface dialogInterface, int i) {
            com.bytedance.android.livesdk.ad.b_.c cVar2 = (com.bytedance.android.livesdk.ad.b_.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.android.livesdk.ad.b_.c.class, "com.byted.broadcast.lite");
            cVar2.a();
            b();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(DialogInterface dialogInterface, int i) {
            ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).cancel();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            if (i != 4) {
                return false;
            }
            if (keyEvent.getAction() == 1) {
                dialogInterface2.cancel();
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(com.bytedance.android.livesdk.ad.b_.c cVar, DialogInterface dialogInterface) {
            com.bytedance.android.livesdk.ad.b_.c cVar2 = (com.bytedance.android.livesdk.ad.b_.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.android.livesdk.ad.b_.c.class, "com.byted.broadcast.lite");
            cVar2.b();
            c();
        }
    }

    /* compiled from: PermissionsRequest.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class d extends a {
        @Override // com.bytedance.android.livesdk.ad.f.a
        public String b(Activity activity, String... strArr) {
            return ((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_permissions_dialog_title, "string", "ttlive_permissions_dialog_title"));
        }

        @Override // com.bytedance.android.livesdk.ad.f.a
        public String a(Activity activity, String... strArr) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            return activity2.getString(ZeusTransformUtils.mapRes(R.string.ttlive_permissions_dialog_neverask_message, "string", "ttlive_permissions_dialog_neverask_message"), new Object[]{com.bytedance.android.livesdk.ad.d.a((Context) activity2, strArr)});
        }

        @Override // com.bytedance.android.livesdk.ad.f.a
        public String a(Activity activity) {
            return ((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_setting, "string", "ttlive_setting"));
        }
    }
}
