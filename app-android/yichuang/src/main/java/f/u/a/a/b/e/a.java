package f.u.a.a.b.e;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import f.u.a.a.b.a.e;

/* compiled from: DesignUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {

    /* compiled from: DesignUtil.java */
    /* renamed from: f.u.a.a.b.e.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class C0225a implements AppBarLayout.OnOffsetChangedListener {
        public final /* synthetic */ f.u.a.a.b.c.a a;

        public C0225a(f.u.a.a.b.c.a aVar) {
            this.a = aVar;
        }

        public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
            this.a.i(i >= 0, appBarLayout.getTotalScrollRange() + i <= 0);
        }
    }

    public static void a(View view, e eVar, f.u.a.a.b.c.a aVar) {
        try {
            if (view instanceof CoordinatorLayout) {
                eVar.d().a(false);
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    AppBarLayout childAt = viewGroup.getChildAt(childCount);
                    if (childAt instanceof AppBarLayout) {
                        childAt.addOnOffsetChangedListener(new C0225a(aVar));
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
