package com.bytedance.android.livesdk.ad;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.SparseArrayCompat;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PermissionFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends Fragment {
    SparseArrayCompat<a> a = new SparseArrayCompat<>();
    SparseArrayCompat<a> b = new SparseArrayCompat<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    public void requestPermissions(com.bytedance.android.livesdk.ad.b_.f fVar, com.bytedance.android.livesdk.ad.b_.e eVar, Runnable runnable, com.bytedance.android.livesdk.ad.b_.b bVar, com.bytedance.android.livesdk.ad.b_.b bVar2, Runnable runnable2, String... strArr) {
        com.bytedance.android.livesdk.ad.b_.f fVar2 = (com.bytedance.android.livesdk.ad.b_.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.bytedance.android.livesdk.ad.b_.f.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.ad.b_.e eVar2 = (com.bytedance.android.livesdk.ad.b_.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.android.livesdk.ad.b_.e.class, "com.byted.broadcast.lite");
        Runnable runnable3 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.ad.b_.b bVar3 = (com.bytedance.android.livesdk.ad.b_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.ad.b_.b.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.ad.b_.b bVar4 = (com.bytedance.android.livesdk.ad.b_.b) ZeusTransformUtils.wrapperContextForParams(bVar2, com.bytedance.android.livesdk.ad.b_.b.class, "com.byted.broadcast.lite");
        Runnable runnable4 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite");
        Log.d("PermissionFragment", "requestPermissions: ");
        a aVar = new a(strArr, runnable3, fVar2, eVar2, bVar3, runnable4, bVar4);
        String[] a2 = d.a(ZeusTransformUtils.getActivity(this, "com.byted.broadcast.lite"), aVar.b());
        if (a2.length == 0) {
            aVar.a(false);
            return;
        }
        aVar.a(a2);
        aVar.e();
        if (Build.VERSION.SDK_INT < 23 || com.bytedance.android.livesdk.ad.c.e.c().a()) {
            c(aVar);
        } else {
            a(aVar);
        }
    }

    private void a(final a aVar) {
        aVar.a(ZeusTransformUtils.getActivity(this, "com.byted.broadcast.lite"), new com.bytedance.android.livesdk.ad.b_.c() { // from class: com.bytedance.android.livesdk.ad.b_.1
            @Override // com.bytedance.android.livesdk.ad.b_.c
            public void a() {
                b.this.b(aVar);
            }

            @Override // com.bytedance.android.livesdk.ad.b_.c
            public void b() {
                aVar.f();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(a aVar) {
        int c = aVar.c();
        Log.d("PermissionFragment", "doRequestPermissions: requestCode = " + c);
        this.a.put(c, aVar);
        ZeusTransformUtils.requestPermissions(this, aVar.a(), c, "com.byted.broadcast.lite");
    }

    @Override // android.app.Fragment
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        Log.d("PermissionFragment", "onRequestPermissionsResult: requestCode = " + i);
        super.onRequestPermissionsResult(i, strArr, iArr);
        a aVar = (a) ZeusTransformUtils.preCheckCast(this.a.get(i), a.class, "com.byted.broadcast.lite");
        this.a.remove(i);
        if (aVar != null) {
            a(strArr, iArr, aVar);
        }
    }

    private void a(String[] strArr, int[] iArr, a aVar) {
        if (d.a(ZeusTransformUtils.getActivity(this, "com.byted.broadcast.lite"), strArr, iArr)) {
            aVar.a(true);
            return;
        }
        if (d.b(ZeusTransformUtils.getActivity(this, "com.byted.broadcast.lite"), strArr)) {
            aVar.f();
            return;
        }
        if (!a(ZeusTransformUtils.getActivity(this, "com.byted.broadcast.lite"), a(ZeusTransformUtils.getActivity(this, "com.byted.broadcast.lite"))) && !a(ZeusTransformUtils.getActivity(this, "com.byted.broadcast.lite"), b(ZeusTransformUtils.getActivity(this, "com.byted.broadcast.lite"))) && !a(ZeusTransformUtils.getActivity(this, "com.byted.broadcast.lite"), c(ZeusTransformUtils.getActivity(this, "com.byted.broadcast.lite")))) {
            Log.d("PermissionFragment", "afterPermissionRequest: AppSettingIntent is not avaliable.");
            aVar.f();
        } else {
            aVar.a(d.a(ZeusTransformUtils.getActivity(this, "com.byted.broadcast.lite"), aVar.b()));
            c(aVar);
        }
    }

    private void c(final a aVar) {
        aVar.b(ZeusTransformUtils.getActivity(this, "com.byted.broadcast.lite"), new com.bytedance.android.livesdk.ad.b_.c() { // from class: com.bytedance.android.livesdk.ad.b_.2
            @Override // com.bytedance.android.livesdk.ad.b_.c
            public void a() {
                b.this.d(aVar);
                aVar.g();
            }

            @Override // com.bytedance.android.livesdk.ad.b_.c
            public void b() {
                aVar.f();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(a aVar) {
        a(aVar, aVar.d());
    }

    private void a(a aVar, int i) {
        try {
            if (a(ZeusTransformUtils.getActivity(this, "com.byted.broadcast.lite"), a(ZeusTransformUtils.getActivity(this, "com.byted.broadcast.lite")))) {
                ZeusTransformUtils.startActivityForResult(this, a(ZeusTransformUtils.getActivity(this, "com.byted.broadcast.lite")), i, "com.byted.broadcast.lite");
                this.b.put(i, aVar);
            } else {
                b(aVar, i);
            }
        } catch (Exception unused) {
            b(aVar, i);
            Log.e("PermissionFragment", "go to origin setting error");
        }
    }

    private void b(a aVar, int i) {
        try {
            if (a(ZeusTransformUtils.getActivity(this, "com.byted.broadcast.lite"), b(ZeusTransformUtils.getActivity(this, "com.byted.broadcast.lite")))) {
                ZeusTransformUtils.startActivityForResult(this, b(ZeusTransformUtils.getActivity(this, "com.byted.broadcast.lite")), i, "com.byted.broadcast.lite");
                this.b.put(i, aVar);
            } else {
                c(aVar, i);
            }
        } catch (Exception unused) {
            c(aVar, i);
            Log.e("PermissionFragment", "go to app info error");
        }
    }

    private void c(a aVar, int i) {
        try {
            ZeusTransformUtils.startActivityForResult(this, c(ZeusTransformUtils.getActivity(this, "com.byted.broadcast.lite")), i, "com.byted.broadcast.lite");
            this.b.put(i, aVar);
        } catch (Exception unused) {
            Log.e("PermissionFragment", "go to origin setting error");
        }
    }

    @Override // android.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        a aVar = (a) ZeusTransformUtils.preCheckCast(this.b.get(i), a.class, "com.byted.broadcast.lite");
        this.b.remove(i);
        if (aVar == null || !d.b((Context) ZeusTransformUtils.getActivity(this, "com.byted.broadcast.lite"), aVar.b())) {
            return;
        }
        aVar.a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PermissionFragment.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {
        Runnable a;
        Runnable b;
        private String[] c;
        private String[] d;
        private com.bytedance.android.livesdk.ad.b_.f e;
        private com.bytedance.android.livesdk.ad.b_.e f;
        private com.bytedance.android.livesdk.ad.b_.b g;
        private com.bytedance.android.livesdk.ad.b_.b h;

        a(String[] strArr, Runnable runnable, com.bytedance.android.livesdk.ad.b_.f fVar, com.bytedance.android.livesdk.ad.b_.e eVar, com.bytedance.android.livesdk.ad.b_.b bVar, Runnable runnable2, com.bytedance.android.livesdk.ad.b_.b bVar2) {
            Runnable runnable3 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.ad.b_.f fVar2 = (com.bytedance.android.livesdk.ad.b_.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.bytedance.android.livesdk.ad.b_.f.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.ad.b_.e eVar2 = (com.bytedance.android.livesdk.ad.b_.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.android.livesdk.ad.b_.e.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.ad.b_.b bVar3 = (com.bytedance.android.livesdk.ad.b_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.ad.b_.b.class, "com.byted.broadcast.lite");
            Runnable runnable4 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.ad.b_.b bVar4 = (com.bytedance.android.livesdk.ad.b_.b) ZeusTransformUtils.wrapperContextForParams(bVar2, com.bytedance.android.livesdk.ad.b_.b.class, "com.byted.broadcast.lite");
            this.c = strArr;
            this.a = runnable3;
            this.b = runnable4;
            this.e = fVar2;
            this.f = eVar2;
            this.g = bVar3;
            this.h = bVar4;
            this.d = new String[0];
        }

        public void a(String[] strArr) {
            this.d = strArr;
        }

        public String[] a() {
            return this.d;
        }

        public String[] b() {
            return this.c;
        }

        public int c() {
            return com.bytedance.android.livesdk.ad.a_.a(this.c) & 65535;
        }

        public int d() {
            return (com.bytedance.android.livesdk.ad.a_.a(this.c) & (-65536)) >>> 16;
        }

        public void e() {
            this.a.run();
            e.a().c(this.c, this.d);
        }

        public void a(boolean z) {
            this.e.a(this.c);
            e.a().a(this.c);
            if (z) {
                this.b.run();
                e.a().b(this.c, this.d);
            }
        }

        public void f() {
            this.e.b(this.c);
            e.a().a(this.c, this.d);
        }

        public void g() {
            com.bytedance.android.livesdk.ad.b_.e eVar = this.f;
            if (eVar != null) {
                eVar.a();
            }
        }

        public void a(Activity activity, com.bytedance.android.livesdk.ad.b_.c cVar) {
            this.g.a((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), (com.bytedance.android.livesdk.ad.b_.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.android.livesdk.ad.b_.c.class, "com.byted.broadcast.lite"), this.c, this.d);
        }

        public void b(Activity activity, com.bytedance.android.livesdk.ad.b_.c cVar) {
            this.h.a((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), (com.bytedance.android.livesdk.ad.b_.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.android.livesdk.ad.b_.c.class, "com.byted.broadcast.lite"), this.c, this.d);
        }
    }

    private static Intent a(Context context) {
        return com.bytedance.android.livesdk.ad.c.e.c().a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    private static Intent b(Context context) {
        return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getPackageName()));
    }

    private static Intent c(Context context) {
        return new Intent("android.settings.APPLICATION_SETTINGS");
    }

    private static boolean a(Context context, Intent intent) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ResolveInfo resolveActivity = context2.getPackageManager().resolveActivity(intent, 65536);
        if (resolveActivity == null || resolveActivity.activityInfo == null || resolveActivity.activityInfo.name.toLowerCase().contains("resolver")) {
            return false;
        }
        String str = resolveActivity.activityInfo.permission;
        return TextUtils.isEmpty(str) || context2.checkCallingOrSelfPermission(str) == 0;
    }
}
