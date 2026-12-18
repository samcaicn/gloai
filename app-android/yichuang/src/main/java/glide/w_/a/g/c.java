package glide.w_.a.g;

import android.os.Build;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.six.common.permission.PermissionsFragment;
import com.six.common.pop.PermissionsTipPop;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: PermissionsChecker.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class c {
    public WeakReference<AppCompatActivity> a;
    public PermissionsFragment b;

    /* compiled from: PermissionsChecker.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ d a;
        public final /* synthetic */ String[] b;

        public a(d dVar, String[] strArr) {
            this.a = dVar;
            this.b = strArr;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c.this.b.a(this.a, this.b);
        }
    }

    public c(AppCompatActivity appCompatActivity) {
        WeakReference<AppCompatActivity> weakReference = new WeakReference<>(appCompatActivity);
        this.a = weakReference;
        this.b = e(weakReference.get());
    }

    public void b(d dVar, String... strArr) {
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 23 && strArr != null && strArr.length > 0) {
            for (String str : strArr) {
                if (!b.c(str)) {
                    arrayList.add(str);
                }
            }
        }
        if (arrayList.size() <= 0) {
            this.b.a(dVar, strArr);
            return;
        }
        PermissionsTipPop permissionsTipPop = new PermissionsTipPop(this.a.get());
        permissionsTipPop.f0(arrayList);
        permissionsTipPop.g0(new a(dVar, strArr));
        permissionsTipPop.a0();
    }

    public void c(d dVar, String... strArr) {
        this.b.a(dVar, strArr);
    }

    public final PermissionsFragment d(AppCompatActivity appCompatActivity) {
        return (PermissionsFragment) appCompatActivity.getSupportFragmentManager().findFragmentByTag("PermissionsFragment");
    }

    public final PermissionsFragment e(AppCompatActivity appCompatActivity) {
        PermissionsFragment d = d(appCompatActivity);
        if (!(d == null)) {
            return d;
        }
        PermissionsFragment permissionsFragment = new PermissionsFragment();
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        supportFragmentManager.beginTransaction().add(permissionsFragment, "PermissionsFragment").commitAllowingStateLoss();
        supportFragmentManager.executePendingTransactions();
        return permissionsFragment;
    }
}
