package glide.w_.a.g;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.six.common.pop.PermissionsPop;
import java.util.Iterator;
import java.util.List;

/* compiled from: PermissionsListenerAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class e implements d {

    /* compiled from: PermissionsListenerAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.w_.a.i.b.a {
        public a() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            e.this.e();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    @Override // glide.w_.a.g.d
    public void a(List<String> list) {
        PermissionsPop permissionsPop = new PermissionsPop(glide.w_.a.b.c.i().j());
        permissionsPop.f0(list);
        permissionsPop.g0(new a());
        permissionsPop.a0();
    }

    @Override // glide.w_.a.g.d
    public void b(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            glide.w_.a.m.a.c("onPartAgree" + it.next());
        }
    }

    @Override // glide.w_.a.g.d
    public void d(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            glide.w_.a.m.a.c("deniedPermission" + it.next());
        }
    }

    public void e() {
        Activity j = glide.w_.a.b.c.i().j();
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", j.getPackageName(), null));
        j.startActivity(intent);
    }
}
