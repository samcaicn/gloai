package glide.g_.a.k;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.app.FragmentManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.collection.ArrayMap;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.manager.RequestManagerFragment;
import com.bumptech.glide.manager.SupportRequestManagerFragment;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* compiled from: RequestManagerRetriever.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class k implements Handler.Callback {
    public static final b i = new a();
    public volatile glide.g_.a.f a;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f1262d;

    /* renamed from: e, reason: collision with root package name */
    public final b f1263e;

    @VisibleForTesting
    public final Map<FragmentManager, RequestManagerFragment> b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    @VisibleForTesting
    public final Map<androidx.fragment.app.FragmentManager, SupportRequestManagerFragment> f1261c = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayMap<View, Fragment> f1264f = new ArrayMap<>();
    public final ArrayMap<View, android.app.Fragment> g = new ArrayMap<>();
    public final Bundle h = new Bundle();

    /* compiled from: RequestManagerRetriever.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements b {
        @Override // glide.g_.a.k.k.b
        @NonNull
        public glide.g_.a.f a(@NonNull glide.g_.a.b bVar, @NonNull h hVar, @NonNull l lVar, @NonNull Context context) {
            return new glide.g_.a.f(bVar, hVar, lVar, context);
        }
    }

    /* compiled from: RequestManagerRetriever.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface b {
        @NonNull
        glide.g_.a.f a(@NonNull glide.g_.a.b bVar, @NonNull h hVar, @NonNull l lVar, @NonNull Context context);
    }

    public k(@Nullable b bVar) {
        this.f1263e = bVar == null ? i : bVar;
        this.f1262d = new Handler(Looper.getMainLooper(), this);
    }

    @TargetApi(17)
    public static void a(@NonNull Activity activity) {
        if (Build.VERSION.SDK_INT >= 17 && activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    @Nullable
    public static Activity b(@NonNull Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return b(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static void e(@Nullable Collection<Fragment> collection, @NonNull Map<View, Fragment> map) {
        if (collection == null) {
            return;
        }
        for (Fragment fragment : collection) {
            if (fragment != null && fragment.getView() != null) {
                map.put(fragment.getView(), fragment);
                e(fragment.getChildFragmentManager().getFragments(), map);
            }
        }
    }

    public static boolean t(Context context) {
        Activity b2 = b(context);
        return b2 == null || !b2.isFinishing();
    }

    @TargetApi(26)
    @Deprecated
    public final void c(@NonNull FragmentManager fragmentManager, @NonNull ArrayMap<View, android.app.Fragment> arrayMap) {
        if (Build.VERSION.SDK_INT >= 26) {
            for (android.app.Fragment fragment : fragmentManager.getFragments()) {
                if (fragment.getView() != null) {
                    arrayMap.put(fragment.getView(), fragment);
                    c(fragment.getChildFragmentManager(), arrayMap);
                }
            }
            return;
        }
        d(fragmentManager, arrayMap);
    }

    @Deprecated
    public final void d(@NonNull FragmentManager fragmentManager, @NonNull ArrayMap<View, android.app.Fragment> arrayMap) {
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            this.h.putInt("key", i2);
            android.app.Fragment fragment = null;
            try {
                fragment = fragmentManager.getFragment(this.h, "key");
            } catch (Exception unused) {
            }
            if (fragment == null) {
                return;
            }
            if (fragment.getView() != null) {
                arrayMap.put(fragment.getView(), fragment);
                if (Build.VERSION.SDK_INT >= 17) {
                    c(fragment.getChildFragmentManager(), arrayMap);
                }
            }
            i2 = i3;
        }
    }

    @Nullable
    @Deprecated
    public final android.app.Fragment f(@NonNull View view, @NonNull Activity activity) {
        this.g.clear();
        c(activity.getFragmentManager(), this.g);
        View findViewById = activity.findViewById(R.id.content);
        android.app.Fragment fragment = null;
        while (!view.equals(findViewById) && (fragment = (android.app.Fragment) this.g.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.g.clear();
        return fragment;
    }

    @Nullable
    public final Fragment g(@NonNull View view, @NonNull FragmentActivity fragmentActivity) {
        this.f1264f.clear();
        e(fragmentActivity.getSupportFragmentManager().getFragments(), this.f1264f);
        View findViewById = fragmentActivity.findViewById(R.id.content);
        Fragment fragment = null;
        while (!view.equals(findViewById) && (fragment = (Fragment) this.f1264f.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f1264f.clear();
        return fragment;
    }

    @NonNull
    @Deprecated
    public final glide.g_.a.f h(@NonNull Context context, @NonNull FragmentManager fragmentManager, @Nullable android.app.Fragment fragment, boolean z) {
        RequestManagerFragment q = q(fragmentManager, fragment, z);
        glide.g_.a.f e2 = q.e();
        if (e2 != null) {
            return e2;
        }
        glide.g_.a.f a2 = this.f1263e.a(glide.g_.a.b.c(context), q.c(), q.f(), context);
        q.k(a2);
        return a2;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        androidx.fragment.app.FragmentManager fragmentManager;
        SupportRequestManagerFragment remove;
        androidx.fragment.app.FragmentManager fragmentManager2;
        int i2 = message.what;
        SupportRequestManagerFragment supportRequestManagerFragment = null;
        boolean z = true;
        if (i2 == 1) {
            fragmentManager = (FragmentManager) message.obj;
            remove = this.b.remove(fragmentManager);
        } else if (i2 == 2) {
            fragmentManager = (androidx.fragment.app.FragmentManager) message.obj;
            remove = this.f1261c.remove(fragmentManager);
        } else {
            z = false;
            fragmentManager2 = null;
            if (z && supportRequestManagerFragment == null && Log.isLoggable("RMRetriever", 5)) {
                Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + fragmentManager2);
            }
            return z;
        }
        androidx.fragment.app.FragmentManager fragmentManager3 = fragmentManager;
        supportRequestManagerFragment = remove;
        fragmentManager2 = fragmentManager3;
        if (z) {
            Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + fragmentManager2);
        }
        return z;
    }

    @NonNull
    public glide.g_.a.f i(@NonNull Activity activity) {
        if (glide.g_.a.p.j.p()) {
            return k(activity.getApplicationContext());
        }
        a(activity);
        return h(activity, activity.getFragmentManager(), null, t(activity));
    }

    @NonNull
    @TargetApi(17)
    @Deprecated
    public glide.g_.a.f j(@NonNull android.app.Fragment fragment) {
        if (fragment.getActivity() != null) {
            if (!glide.g_.a.p.j.p() && Build.VERSION.SDK_INT >= 17) {
                return h(fragment.getActivity(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
            }
            return k(fragment.getActivity().getApplicationContext());
        }
        throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
    }

    @NonNull
    public glide.g_.a.f k(@NonNull Context context) {
        if (context != null) {
            if (glide.g_.a.p.j.q() && !(context instanceof Application)) {
                if (context instanceof FragmentActivity) {
                    return n((FragmentActivity) context);
                }
                if (context instanceof Activity) {
                    return i((Activity) context);
                }
                if (context instanceof ContextWrapper) {
                    ContextWrapper contextWrapper = (ContextWrapper) context;
                    if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                        return k(contextWrapper.getBaseContext());
                    }
                }
            }
            return o(context);
        }
        throw new IllegalArgumentException("You cannot start a load on a null Context");
    }

    @NonNull
    public glide.g_.a.f l(@NonNull View view) {
        if (glide.g_.a.p.j.p()) {
            return k(view.getContext().getApplicationContext());
        }
        glide.g_.a.p.i.d(view);
        glide.g_.a.p.i.e(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity b2 = b(view.getContext());
        if (b2 == null) {
            return k(view.getContext().getApplicationContext());
        }
        if (b2 instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) b2;
            Fragment g = g(view, fragmentActivity);
            return g != null ? m(g) : n(fragmentActivity);
        }
        android.app.Fragment f2 = f(view, b2);
        if (f2 == null) {
            return i(b2);
        }
        return j(f2);
    }

    @NonNull
    public glide.g_.a.f m(@NonNull Fragment fragment) {
        glide.g_.a.p.i.e(fragment.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (glide.g_.a.p.j.p()) {
            return k(fragment.getContext().getApplicationContext());
        }
        return u(fragment.getContext(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
    }

    @NonNull
    public glide.g_.a.f n(@NonNull FragmentActivity fragmentActivity) {
        if (glide.g_.a.p.j.p()) {
            return k(fragmentActivity.getApplicationContext());
        }
        a(fragmentActivity);
        return u(fragmentActivity, fragmentActivity.getSupportFragmentManager(), null, t(fragmentActivity));
    }

    @NonNull
    public final glide.g_.a.f o(@NonNull Context context) {
        if (this.a == null) {
            synchronized (this) {
                if (this.a == null) {
                    this.a = this.f1263e.a(glide.g_.a.b.c(context.getApplicationContext()), new glide.g_.a.k.b(), new g(), context.getApplicationContext());
                }
            }
        }
        return this.a;
    }

    @NonNull
    @Deprecated
    public RequestManagerFragment p(Activity activity) {
        return q(activity.getFragmentManager(), null, t(activity));
    }

    @NonNull
    public final RequestManagerFragment q(@NonNull FragmentManager fragmentManager, @Nullable android.app.Fragment fragment, boolean z) {
        RequestManagerFragment findFragmentByTag = fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (findFragmentByTag == null && (findFragmentByTag = this.b.get(fragmentManager)) == null) {
            findFragmentByTag = new RequestManagerFragment();
            findFragmentByTag.j(fragment);
            if (z) {
                findFragmentByTag.c().d();
            }
            this.b.put(fragmentManager, findFragmentByTag);
            fragmentManager.beginTransaction().add((android.app.Fragment) findFragmentByTag, "com.bumptech.glide.manager").commitAllowingStateLoss();
            this.f1262d.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return findFragmentByTag;
    }

    @NonNull
    public SupportRequestManagerFragment r(Context context, androidx.fragment.app.FragmentManager fragmentManager) {
        return s(fragmentManager, null, t(context));
    }

    @NonNull
    public final SupportRequestManagerFragment s(@NonNull androidx.fragment.app.FragmentManager fragmentManager, @Nullable Fragment fragment, boolean z) {
        SupportRequestManagerFragment findFragmentByTag = fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (findFragmentByTag == null && (findFragmentByTag = this.f1261c.get(fragmentManager)) == null) {
            findFragmentByTag = new SupportRequestManagerFragment();
            findFragmentByTag.k(fragment);
            if (z) {
                findFragmentByTag.c().d();
            }
            this.f1261c.put(fragmentManager, findFragmentByTag);
            fragmentManager.beginTransaction().add(findFragmentByTag, "com.bumptech.glide.manager").commitAllowingStateLoss();
            this.f1262d.obtainMessage(2, fragmentManager).sendToTarget();
        }
        return findFragmentByTag;
    }

    @NonNull
    public final glide.g_.a.f u(@NonNull Context context, @NonNull androidx.fragment.app.FragmentManager fragmentManager, @Nullable Fragment fragment, boolean z) {
        SupportRequestManagerFragment s = s(fragmentManager, fragment, z);
        glide.g_.a.f e2 = s.e();
        if (e2 != null) {
            return e2;
        }
        glide.g_.a.f a2 = this.f1263e.a(glide.g_.a.b.c(context), s.c(), s.f(), context);
        s.l(a2);
        return a2;
    }
}
