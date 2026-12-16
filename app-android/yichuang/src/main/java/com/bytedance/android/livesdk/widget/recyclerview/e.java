package com.bytedance.android.livesdk.widget.recyclerview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.view.ViewCompat;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: DefaultItemAnimator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e extends r {
    private static TimeInterpolator i;
    private ArrayList<LiveOuterRecyclerView.v> j = new ArrayList<>();
    private ArrayList<LiveOuterRecyclerView.v> k = new ArrayList<>();
    private ArrayList<b> l = new ArrayList<>();
    private ArrayList<a> m = new ArrayList<>();
    ArrayList<ArrayList<LiveOuterRecyclerView.v>> a = new ArrayList<>();
    ArrayList<ArrayList<b>> b = new ArrayList<>();
    ArrayList<ArrayList<a>> c = new ArrayList<>();
    ArrayList<LiveOuterRecyclerView.v> d = new ArrayList<>();
    ArrayList<LiveOuterRecyclerView.v> e = new ArrayList<>();
    ArrayList<LiveOuterRecyclerView.v> f = new ArrayList<>();
    ArrayList<LiveOuterRecyclerView.v> g = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DefaultItemAnimator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b {
        public LiveOuterRecyclerView.v a;
        public int b;
        public int c;
        public int d;
        public int e;

        b(LiveOuterRecyclerView.v vVar, int i, int i2, int i3, int i4) {
            this.a = vVar;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DefaultItemAnimator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        public LiveOuterRecyclerView.v a;
        public LiveOuterRecyclerView.v b;
        public int c;
        public int d;
        public int e;
        public int f;

        private a(LiveOuterRecyclerView.v vVar, LiveOuterRecyclerView.v vVar2) {
            this.a = vVar;
            this.b = vVar2;
        }

        a(LiveOuterRecyclerView.v vVar, LiveOuterRecyclerView.v vVar2, int i, int i2, int i3, int i4) {
            this(vVar, vVar2);
            this.c = i;
            this.d = i2;
            this.e = i3;
            this.f = i4;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.a + ", newHolder=" + this.b + ", fromX=" + this.c + ", fromY=" + this.d + ", toX=" + this.e + ", toY=" + this.f + '}';
        }
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.ItemAnimator
    public void a() {
        boolean z = !this.j.isEmpty();
        boolean z2 = !this.l.isEmpty();
        boolean z3 = !this.m.isEmpty();
        boolean z4 = !this.k.isEmpty();
        if (z || z2 || z4 || z3) {
            Iterator<LiveOuterRecyclerView.v> it = this.j.iterator();
            while (it.hasNext()) {
                u((LiveOuterRecyclerView.v) ZeusTransformUtils.preCheckCast(it.next(), LiveOuterRecyclerView.v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            this.j.clear();
            if (z2) {
                final ArrayList<b> arrayList = new ArrayList<>();
                arrayList.addAll(this.l);
                this.b.add(arrayList);
                this.l.clear();
                Runnable runnable = new Runnable() { // from class: com.bytedance.android.livesdk.widget.recyclerview.e.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            b bVar = (b) ZeusTransformUtils.preCheckCast(it2.next(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            e.this.b(bVar.a, bVar.b, bVar.c, bVar.d, bVar.e);
                        }
                        arrayList.clear();
                        e.this.b.remove(arrayList);
                    }
                };
                if (z) {
                    ViewCompat.postOnAnimationDelayed(((b) ZeusTransformUtils.preCheckCast(arrayList.get(0), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a.a, runnable, g());
                } else {
                    runnable.run();
                }
            }
            if (z3) {
                final ArrayList<a> arrayList2 = new ArrayList<>();
                arrayList2.addAll(this.m);
                this.c.add(arrayList2);
                this.m.clear();
                Runnable runnable2 = new Runnable() { // from class: com.bytedance.android.livesdk.widget.recyclerview.e.2
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            e.this.a((a) ZeusTransformUtils.preCheckCast(it2.next(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                        }
                        arrayList2.clear();
                        e.this.c.remove(arrayList2);
                    }
                };
                if (z) {
                    ViewCompat.postOnAnimationDelayed(((a) ZeusTransformUtils.preCheckCast(arrayList2.get(0), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a.a, runnable2, g());
                } else {
                    runnable2.run();
                }
            }
            if (z4) {
                final ArrayList<LiveOuterRecyclerView.v> arrayList3 = new ArrayList<>();
                arrayList3.addAll(this.k);
                this.a.add(arrayList3);
                this.k.clear();
                Runnable runnable3 = new Runnable() { // from class: com.bytedance.android.livesdk.widget.recyclerview.e.3
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            e.this.c((LiveOuterRecyclerView.v) ZeusTransformUtils.preCheckCast(it2.next(), LiveOuterRecyclerView.v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                        }
                        arrayList3.clear();
                        e.this.a.remove(arrayList3);
                    }
                };
                if (z || z2 || z3) {
                    ViewCompat.postOnAnimationDelayed(((LiveOuterRecyclerView.v) ZeusTransformUtils.preCheckCast(arrayList3.get(0), LiveOuterRecyclerView.v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a, runnable3, (z ? g() : 0L) + Math.max(z2 ? e() : 0L, z3 ? h() : 0L));
                } else {
                    runnable3.run();
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.r
    public boolean a(LiveOuterRecyclerView.v vVar) {
        v(vVar);
        this.j.add(vVar);
        return true;
    }

    private void u(final LiveOuterRecyclerView.v vVar) {
        final View view = vVar.a;
        final ViewPropertyAnimator animate = view.animate();
        this.f.add(vVar);
        animate.setDuration(g()).alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.widget.recyclerview.e.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                e.this.l(vVar);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                animate.setListener(null);
                view.setAlpha(1.0f);
                e.this.i(vVar);
                e.this.f.remove(vVar);
                e.this.c();
            }
        }).start();
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.r
    public boolean b(LiveOuterRecyclerView.v vVar) {
        v(vVar);
        vVar.a.setAlpha(0.0f);
        this.k.add(vVar);
        return true;
    }

    void c(final LiveOuterRecyclerView.v vVar) {
        final View view = vVar.a;
        final ViewPropertyAnimator animate = view.animate();
        this.d.add(vVar);
        animate.alpha(1.0f).setDuration(f()).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.widget.recyclerview.e.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                e.this.n(vVar);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                view.setAlpha(1.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                animate.setListener(null);
                e.this.k(vVar);
                e.this.d.remove(vVar);
                e.this.c();
            }
        }).start();
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.r
    public boolean a(LiveOuterRecyclerView.v vVar, int i2, int i3, int i4, int i5) {
        View view = vVar.a;
        int translationX = i2 + ((int) vVar.a.getTranslationX());
        int translationY = i3 + ((int) vVar.a.getTranslationY());
        v(vVar);
        int i6 = i4 - translationX;
        int i7 = i5 - translationY;
        if (i6 == 0 && i7 == 0) {
            j(vVar);
            return false;
        }
        if (i6 != 0) {
            view.setTranslationX(-i6);
        }
        if (i7 != 0) {
            view.setTranslationY(-i7);
        }
        this.l.add(new b(vVar, translationX, translationY, i4, i5));
        return true;
    }

    void b(final LiveOuterRecyclerView.v vVar, int i2, int i3, int i4, int i5) {
        final View view = vVar.a;
        final int i6 = i4 - i2;
        final int i7 = i5 - i3;
        if (i6 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i7 != 0) {
            view.animate().translationY(0.0f);
        }
        final ViewPropertyAnimator animate = view.animate();
        this.e.add(vVar);
        animate.setDuration(e()).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.widget.recyclerview.e.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                e.this.m(vVar);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                if (i6 != 0) {
                    view.setTranslationX(0.0f);
                }
                if (i7 != 0) {
                    view.setTranslationY(0.0f);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                animate.setListener(null);
                e.this.j(vVar);
                e.this.e.remove(vVar);
                e.this.c();
            }
        }).start();
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.r
    public boolean a(LiveOuterRecyclerView.v vVar, LiveOuterRecyclerView.v vVar2, int i2, int i3, int i4, int i5) {
        if (vVar == vVar2) {
            return a(vVar, i2, i3, i4, i5);
        }
        float translationX = vVar.a.getTranslationX();
        float translationY = vVar.a.getTranslationY();
        float alpha = vVar.a.getAlpha();
        v(vVar);
        int i6 = (int) ((i4 - i2) - translationX);
        int i7 = (int) ((i5 - i3) - translationY);
        vVar.a.setTranslationX(translationX);
        vVar.a.setTranslationY(translationY);
        vVar.a.setAlpha(alpha);
        if (vVar2 != null) {
            v(vVar2);
            vVar2.a.setTranslationX(-i6);
            vVar2.a.setTranslationY(-i7);
            vVar2.a.setAlpha(0.0f);
        }
        this.m.add(new a(vVar, vVar2, i2, i3, i4, i5));
        return true;
    }

    void a(final a aVar) {
        LiveOuterRecyclerView.v vVar = aVar.a;
        final View view = vVar == null ? null : vVar.a;
        LiveOuterRecyclerView.v vVar2 = aVar.b;
        final View view2 = vVar2 != null ? vVar2.a : null;
        if (view != null) {
            final ViewPropertyAnimator duration = view.animate().setDuration(h());
            this.g.add(aVar.a);
            duration.translationX(aVar.e - aVar.c);
            duration.translationY(aVar.f - aVar.d);
            duration.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.widget.recyclerview.e.7
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    e.this.b(aVar.a, true);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    duration.setListener(null);
                    view.setAlpha(1.0f);
                    view.setTranslationX(0.0f);
                    view.setTranslationY(0.0f);
                    e.this.a(aVar.a, true);
                    e.this.g.remove(aVar.a);
                    e.this.c();
                }
            }).start();
        }
        if (view2 != null) {
            final ViewPropertyAnimator animate = view2.animate();
            this.g.add(aVar.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(h()).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.widget.recyclerview.e.8
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    e.this.b(aVar.b, false);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    animate.setListener(null);
                    view2.setAlpha(1.0f);
                    view2.setTranslationX(0.0f);
                    view2.setTranslationY(0.0f);
                    e.this.a(aVar.b, false);
                    e.this.g.remove(aVar.b);
                    e.this.c();
                }
            }).start();
        }
    }

    private void a(List<a> list, LiveOuterRecyclerView.v vVar) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (int size = list2.size() - 1; size >= 0; size--) {
            a aVar = (a) ZeusTransformUtils.preCheckCast(list2.get(size), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (a(aVar, vVar) && aVar.a == null && aVar.b == null) {
                list2.remove(aVar);
            }
        }
    }

    private void b(a aVar) {
        if (aVar.a != null) {
            a(aVar, aVar.a);
        }
        if (aVar.b != null) {
            a(aVar, aVar.b);
        }
    }

    private boolean a(a aVar, LiveOuterRecyclerView.v vVar) {
        boolean z = false;
        if (aVar.b == vVar) {
            aVar.b = null;
        } else {
            if (aVar.a != vVar) {
                return false;
            }
            aVar.a = null;
            z = true;
        }
        vVar.a.setAlpha(1.0f);
        vVar.a.setTranslationX(0.0f);
        vVar.a.setTranslationY(0.0f);
        a(vVar, z);
        return true;
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.ItemAnimator
    public void d(LiveOuterRecyclerView.v vVar) {
        View view = vVar.a;
        view.animate().cancel();
        int size = this.l.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((b) ZeusTransformUtils.preCheckCast(this.l.get(size), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a == vVar) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                j(vVar);
                this.l.remove(size);
            }
        }
        a(this.m, vVar);
        if (this.j.remove(vVar)) {
            view.setAlpha(1.0f);
            i(vVar);
        }
        if (this.k.remove(vVar)) {
            view.setAlpha(1.0f);
            k(vVar);
        }
        for (int size2 = this.c.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList = (ArrayList) ZeusTransformUtils.preCheckCast(this.c.get(size2), ArrayList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            a(arrayList, vVar);
            if (arrayList.isEmpty()) {
                this.c.remove(size2);
            }
        }
        for (int size3 = this.b.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList2 = (ArrayList) ZeusTransformUtils.preCheckCast(this.b.get(size3), ArrayList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (((b) ZeusTransformUtils.preCheckCast(arrayList2.get(size4), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a == vVar) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    j(vVar);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.b.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.a.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList3 = (ArrayList) ZeusTransformUtils.preCheckCast(this.a.get(size5), ArrayList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (arrayList3.remove(vVar)) {
                view.setAlpha(1.0f);
                k(vVar);
                if (arrayList3.isEmpty()) {
                    this.a.remove(size5);
                }
            }
        }
        this.f.remove(vVar);
        this.d.remove(vVar);
        this.g.remove(vVar);
        this.e.remove(vVar);
        c();
    }

    private void v(LiveOuterRecyclerView.v vVar) {
        if (i == null) {
            i = new ValueAnimator().getInterpolator();
        }
        vVar.a.animate().setInterpolator(i);
        d(vVar);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.ItemAnimator
    public boolean b() {
        return (this.k.isEmpty() && this.m.isEmpty() && this.l.isEmpty() && this.j.isEmpty() && this.e.isEmpty() && this.f.isEmpty() && this.d.isEmpty() && this.g.isEmpty() && this.b.isEmpty() && this.a.isEmpty() && this.c.isEmpty()) ? false : true;
    }

    void c() {
        if (b()) {
            return;
        }
        i();
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.ItemAnimator
    public void d() {
        int size = this.l.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            b bVar = (b) ZeusTransformUtils.preCheckCast(this.l.get(size), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            View view = bVar.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            j(bVar.a);
            this.l.remove(size);
        }
        for (int size2 = this.j.size() - 1; size2 >= 0; size2--) {
            i((LiveOuterRecyclerView.v) ZeusTransformUtils.preCheckCast(this.j.get(size2), LiveOuterRecyclerView.v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.j.remove(size2);
        }
        int size3 = this.k.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            LiveOuterRecyclerView.v vVar = (LiveOuterRecyclerView.v) ZeusTransformUtils.preCheckCast(this.k.get(size3), LiveOuterRecyclerView.v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            vVar.a.setAlpha(1.0f);
            k(vVar);
            this.k.remove(size3);
        }
        for (int size4 = this.m.size() - 1; size4 >= 0; size4--) {
            b((a) ZeusTransformUtils.preCheckCast(this.m.get(size4), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        this.m.clear();
        if (b()) {
            for (int size5 = this.b.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList = (ArrayList) ZeusTransformUtils.preCheckCast(this.b.get(size5), ArrayList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    b bVar2 = (b) ZeusTransformUtils.preCheckCast(arrayList.get(size6), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    View view2 = bVar2.a.a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    j(bVar2.a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.b.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.a.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList2 = (ArrayList) ZeusTransformUtils.preCheckCast(this.a.get(size7), ArrayList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    LiveOuterRecyclerView.v vVar2 = (LiveOuterRecyclerView.v) ZeusTransformUtils.preCheckCast(arrayList2.get(size8), LiveOuterRecyclerView.v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    vVar2.a.setAlpha(1.0f);
                    k(vVar2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.a.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.c.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList3 = (ArrayList) ZeusTransformUtils.preCheckCast(this.c.get(size9), ArrayList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    b((a) ZeusTransformUtils.preCheckCast(arrayList3.get(size10), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    if (arrayList3.isEmpty()) {
                        this.c.remove(arrayList3);
                    }
                }
            }
            a(this.f);
            a(this.e);
            a(this.d);
            a(this.g);
            i();
        }
    }

    void a(List<LiveOuterRecyclerView.v> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (int size = list2.size() - 1; size >= 0; size--) {
            ((LiveOuterRecyclerView.v) ZeusTransformUtils.preCheckCast(list2.get(size), LiveOuterRecyclerView.v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a.animate().cancel();
        }
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.ItemAnimator
    public boolean a(LiveOuterRecyclerView.v vVar, List<Object> list) {
        List<Object> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return !list2.isEmpty() || super.a(vVar, list2);
    }
}
