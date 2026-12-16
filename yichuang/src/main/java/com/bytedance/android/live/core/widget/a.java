package com.bytedance.android.live.core.widget;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.common.utility.collection.WeakContainer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;

/* compiled from: BaseDialogFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends com.bytedance.android.live.a {

    /* renamed from: a, reason: collision with root package name */
    private DialogInterface.OnDismissListener f3744a;

    /* renamed from: b, reason: collision with root package name */
    private WeakContainer<com.bytedance.android.live.uikit.a.b> f3745b = new WeakContainer<>();

    /* renamed from: c, reason: collision with root package name */
    protected boolean f3746c;
    protected boolean d;
    protected boolean e;

    public boolean b() {
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f3746c = false;
        this.d = false;
        this.e = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.d = true;
        getDialog().setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.bytedance.android.live.core.widget.-$$Lambda$a$AsAShb7znz6WaiFAt_B0sZ22u8Q
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                boolean a2;
                a2 = a.this.a(dialogInterface, i, keyEvent);
                return a2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (4 == i && 1 == keyEvent.getAction()) {
            return b();
        }
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle != null) {
            bundle.putBoolean("WORKAROUND_FOR_BUG_19917_KEY", true);
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f3746c = true;
        if (this.f3745b.isEmpty()) {
            return;
        }
        Iterator it = this.f3745b.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.uikit.a.b bVar = (com.bytedance.android.live.uikit.a.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.uikit.a.b.class, "com.byted.broadcast.lite");
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (this.f3745b.isEmpty()) {
            return;
        }
        Iterator it = this.f3745b.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.uikit.a.b bVar = (com.bytedance.android.live.uikit.a.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.uikit.a.b.class, "com.byted.broadcast.lite");
            if (bVar != null) {
                bVar.b();
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.f3746c = false;
        if (this.f3745b.isEmpty()) {
            return;
        }
        Iterator it = this.f3745b.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.uikit.a.b bVar = (com.bytedance.android.live.uikit.a.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.uikit.a.b.class, "com.byted.broadcast.lite");
            if (bVar != null) {
                bVar.c();
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.d = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.d = false;
        this.e = true;
        if (this.f3745b.isEmpty()) {
            return;
        }
        Iterator it = this.f3745b.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.uikit.a.b bVar = (com.bytedance.android.live.uikit.a.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.uikit.a.b.class, "com.byted.broadcast.lite");
            if (bVar != null) {
                bVar.d();
            }
        }
        this.f3745b.clear();
    }

    public boolean a() {
        return this.f3746c;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite"));
        try {
            dismiss();
        } catch (IllegalStateException unused) {
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
        super.onDismiss(dialogInterface2);
        DialogInterface.OnDismissListener onDismissListener = this.f3744a;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface2);
        }
    }

    @Override // com.bytedance.android.live.a, androidx.fragment.app.DialogFragment
    public int show(FragmentTransaction fragmentTransaction, String str) {
        return super.show(fragmentTransaction, str);
    }

    @Override // com.bytedance.android.live.a, androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }

    @Override // com.bytedance.android.live.a, androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager fragmentManager, String str) {
        super.showNow(fragmentManager, str);
    }
}
