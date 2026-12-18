package com.hjq.permissions;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Intent;
import android.os.Bundle;
import android.util.SparseBooleanArray;
import glide.o_.a.c;
import glide.o_.a.d;
import java.util.ArrayList;
import java.util.List;

@SuppressLint({"ValidFragment"})
@TargetApi(23)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class PermissionFragment extends Fragment {
    public static SparseBooleanArray d = new SparseBooleanArray();
    public boolean a;
    public boolean b;
    public glide.o_.a.a c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.o_.a.a {
        public final /* synthetic */ ArrayList a;

        public a(ArrayList arrayList) {
            this.a = arrayList;
        }

        @Override // glide.o_.a.a
        public void a(List<String> list, boolean z) {
            PermissionFragment.this.requestPermissions((String[]) this.a.toArray(new String[r4.size() - 1]), PermissionFragment.this.getArguments().getInt("request_code"));
        }

        @Override // glide.o_.a.a
        public void b(List<String> list, boolean z) {
            if (z && PermissionFragment.this.isAdded()) {
                PermissionFragment.this.requestPermissions((String[]) this.a.toArray(new String[r4.size() - 1]), PermissionFragment.this.getArguments().getInt("request_code"));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (PermissionFragment.this.isAdded()) {
                PermissionFragment.this.d();
            }
        }
    }

    public PermissionFragment() {
    }

    public static void a(FragmentManager fragmentManager, Fragment fragment) {
        fragmentManager.beginTransaction().add(fragment, fragment.toString()).commitAllowingStateLoss();
    }

    public static void b(Activity activity, ArrayList<String> arrayList, glide.o_.a.a aVar) {
        int j;
        PermissionFragment permissionFragment = new PermissionFragment(aVar);
        Bundle bundle = new Bundle();
        do {
            j = d.j();
        } while (d.get(j));
        d.put(j, true);
        bundle.putInt("request_code", j);
        bundle.putStringArrayList("permission_group", arrayList);
        permissionFragment.setArguments(bundle);
        permissionFragment.setRetainInstance(true);
        a(activity.getFragmentManager(), permissionFragment);
    }

    public static void c(FragmentManager fragmentManager, Fragment fragment) {
        fragmentManager.beginTransaction().remove(fragment).commitAllowingStateLoss();
    }

    public void d() {
        ArrayList<String> stringArrayList = getArguments().getStringArrayList("permission_group");
        if (stringArrayList == null || stringArrayList.size() == 0) {
            return;
        }
        ArrayList arrayList = null;
        if (d.r() && stringArrayList.contains("android.permission.ACCESS_BACKGROUND_LOCATION")) {
            arrayList = new ArrayList();
            if (stringArrayList.contains("android.permission.ACCESS_COARSE_LOCATION") && !d.w(getActivity(), "android.permission.ACCESS_COARSE_LOCATION")) {
                arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
            }
            if (stringArrayList.contains("android.permission.ACCESS_FINE_LOCATION") && !d.w(getActivity(), "android.permission.ACCESS_FINE_LOCATION")) {
                arrayList.add("android.permission.ACCESS_FINE_LOCATION");
            }
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            b(getActivity(), arrayList, new a(stringArrayList));
        } else {
            requestPermissions((String[]) stringArrayList.toArray(new String[stringArrayList.size() - 1]), getArguments().getInt("request_code"));
        }
    }

    public void e() {
        ArrayList<String> stringArrayList = getArguments().getStringArrayList("permission_group");
        boolean z = true;
        boolean z2 = false;
        if (d.d(stringArrayList)) {
            if (stringArrayList.contains("android.permission.MANAGE_EXTERNAL_STORAGE") && !d.o(getActivity()) && d.r()) {
                startActivityForResult(c.f(getActivity()), getArguments().getInt("request_code"));
                z2 = true;
            }
            if (stringArrayList.contains("android.permission.REQUEST_INSTALL_PACKAGES") && !d.l(getActivity())) {
                startActivityForResult(c.b(getActivity()), getArguments().getInt("request_code"));
                z2 = true;
            }
            if (stringArrayList.contains("android.permission.SYSTEM_ALERT_WINDOW") && !d.p(getActivity())) {
                startActivityForResult(c.g(getActivity()), getArguments().getInt("request_code"));
                z2 = true;
            }
            if (stringArrayList.contains("android.permission.ACCESS_NOTIFICATION_POLICY") && !d.m(getActivity())) {
                startActivityForResult(c.c(getActivity()), getArguments().getInt("request_code"));
                z2 = true;
            }
            if (!stringArrayList.contains("android.permission.WRITE_SETTINGS") || d.n(getActivity())) {
                z = z2;
            } else {
                startActivityForResult(c.d(getActivity()), getArguments().getInt("request_code"));
            }
        } else {
            z = false;
        }
        if (z) {
            return;
        }
        d();
    }

    @Override // android.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.b || i != getArguments().getInt("request_code")) {
            return;
        }
        this.b = true;
        getActivity().getWindow().getDecorView().postDelayed(new b(), 300L);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.c = null;
    }

    @Override // android.app.Fragment
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i != getArguments().getInt("request_code")) {
            return;
        }
        glide.o_.a.a aVar = this.c;
        this.c = null;
        if (aVar == null) {
            return;
        }
        for (int i2 = 0; i2 < strArr.length; i2++) {
            String str = strArr[i2];
            if (d.A(str)) {
                iArr[i2] = d.i(getActivity(), str);
            } else if (d.r() && "android.permission.ACCESS_BACKGROUND_LOCATION".equals(str)) {
                iArr[i2] = d.i(getActivity(), str);
            } else if (!d.q() && ("android.permission.ACCESS_BACKGROUND_LOCATION".equals(str) || "android.permission.ACTIVITY_RECOGNITION".equals(str) || "android.permission.ACCESS_MEDIA_LOCATION".equals(str))) {
                iArr[i2] = d.i(getActivity(), str);
            } else if (!d.u() && ("android.permission.ANSWER_PHONE_CALLS".equals(str) || "android.permission.READ_PHONE_NUMBERS".equals(str))) {
                iArr[i2] = d.i(getActivity(), str);
            }
        }
        d.delete(i);
        c(getFragmentManager(), this);
        List<String> g = d.g(strArr, iArr);
        if (g.size() == strArr.length) {
            aVar.b(g, true);
            return;
        }
        List<String> f2 = d.f(strArr, iArr);
        aVar.a(f2, d.z(getActivity(), f2));
        if (g.isEmpty()) {
            return;
        }
        aVar.b(g, false);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.a) {
            return;
        }
        this.a = true;
        if (this.c == null) {
            c(getFragmentManager(), this);
        } else {
            e();
        }
    }

    public PermissionFragment(glide.o_.a.a aVar) {
        this.c = aVar;
    }
}
