package com.bytedance.android.livesdk.common;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: ViewModuleManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class h extends Fragment {
    private static final String a = "com.bytedance.android.livesdk.common.h";
    private Context b;
    private View c;
    private Bundle d;
    private List<b> e = new CopyOnWriteArrayList();
    private int f = 0;

    public static h a(Fragment fragment, View view, Bundle bundle) {
        return a(fragment.getChildFragmentManager(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(fragment.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), view, bundle);
    }

    private static h a(FragmentManager fragmentManager, Context context, View view, Bundle bundle) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        h hVar = new h();
        hVar.a(context2, view, bundle);
        fragmentManager.beginTransaction().add(hVar, a).commitNowAllowingStateLoss();
        return hVar;
    }

    private void a(Context context, View view, Bundle bundle) {
        this.b = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.c = view;
        this.d = bundle;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f = 1;
        Iterator<b> it = this.e.iterator();
        while (it.hasNext()) {
            ((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite")).a(this.b, this.c, this.d);
        }
    }

    public void onStart() {
        super.onStart();
        this.f = 2;
        Iterator<b> it = this.e.iterator();
        while (it.hasNext()) {
            ((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite")).a();
        }
    }

    public void onResume() {
        super.onResume();
        this.f = 3;
        Iterator<b> it = this.e.iterator();
        while (it.hasNext()) {
            ((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite")).b();
        }
    }

    public void onPause() {
        super.onPause();
        this.f = 4;
        Iterator<b> it = this.e.iterator();
        while (it.hasNext()) {
            ((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite")).c();
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Iterator<b> it = this.e.iterator();
        while (it.hasNext()) {
            ((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite")).a(bundle);
        }
    }

    public void onStop() {
        super.onStop();
        this.f = 5;
        Iterator<b> it = this.e.iterator();
        while (it.hasNext()) {
            ((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite")).d();
        }
    }

    public void onDestroy() {
        if (this.f == 6) {
            return;
        }
        this.f = 6;
        Iterator<b> it = this.e.iterator();
        while (it.hasNext()) {
            ((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite")).e();
        }
        this.e.clear();
        super.onDestroy();
    }
}
