package com.six.common.permission;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import glide.w_.a.g.b;
import glide.w_.a.g.d;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PermissionsFragment extends Fragment {
    public d a;
    public List<String> b = new ArrayList();

    public void a(d dVar, String... strArr) {
        if (this.b == null) {
            return;
        }
        this.a = dVar;
        if (Build.VERSION.SDK_INT < 23) {
            dVar.c();
            return;
        }
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.b.clear();
        for (String str : strArr) {
            if (!b.c(str)) {
                arrayList.add(str);
            } else if (!this.b.contains(str)) {
                this.b.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            this.a.c();
        } else {
            requestPermissions((String[]) arrayList.toArray(new String[0]), 1);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
    }

    public void onDestroy() {
        this.a = null;
        this.b = null;
        super.onDestroy();
        System.gc();
    }

    @SuppressLint({"NewApi"})
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 1 && iArr.length > 0) {
            ArrayList<String> arrayList = new ArrayList();
            for (int i2 = 0; i2 < iArr.length; i2++) {
                int i3 = iArr[i2];
                String str = strArr[i2];
                if (i3 != 0) {
                    if (!arrayList.contains(str)) {
                        arrayList.add(str);
                    }
                } else if (!this.b.contains(str)) {
                    this.b.add(str);
                }
            }
            if (arrayList.isEmpty()) {
                d dVar = this.a;
                if (dVar != null) {
                    dVar.c();
                    return;
                }
                return;
            }
            d dVar2 = this.a;
            if (dVar2 != null) {
                dVar2.d(arrayList);
                this.a.b(this.b);
                List<String> arrayList2 = new ArrayList<>();
                for (String str2 : arrayList) {
                    if (getActivity() != null && !ActivityCompat.shouldShowRequestPermissionRationale(getActivity(), str2) && !arrayList2.contains(str2)) {
                        arrayList2.add(str2);
                    }
                }
                if (arrayList2.size() > 0) {
                    this.a.a(arrayList2);
                }
            }
        }
    }
}
