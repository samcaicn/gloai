package com.bytedance.android.livesdk.floatwindow;

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: LiveFloatWindowManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class g {
    private static Map<String, b> a = new HashMap();
    private static String b = "live_default_window";

    public static void a(String str) {
        a.remove(str);
    }

    public static b b(String str) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        return (b) ZeusTransformUtils.preCheckCast(a.get(str), b.class, "com.byted.broadcast.lite");
    }

    public static a a(Context context) {
        return new a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveFloatWindowManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {
        Context a;
        View b;
        int c;
        int d;
        int e;
        int f;
        int g;
        int h;
        boolean i;
        int j;
        int k;
        int l;
        int m;
        int n;
        long o;
        TimeInterpolator p;
        String q;
        boolean r;
        d s;
        boolean t;
        long u;
        TimeInterpolator v;
        boolean w;

        private a() {
            this.d = -2;
            this.e = -2;
            this.f = 8388659;
            this.i = true;
            this.j = 3;
            this.o = 300L;
            this.q = g.b;
            this.t = false;
        }

        a(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.d = -2;
            this.e = -2;
            this.f = 8388659;
            this.i = true;
            this.j = 3;
            this.o = 300L;
            this.q = g.b;
            this.t = false;
            this.a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        public a a(View view) {
            this.b = view;
            return this;
        }

        public a a(int i) {
            this.d = i;
            return this;
        }

        public a b(int i) {
            this.e = i;
            return this;
        }

        public a c(int i) {
            this.j = i;
            return this;
        }

        public a a(int i, int i2) {
            this.k = i;
            this.l = i2;
            return this;
        }

        public a a(boolean z) {
            this.t = z;
            return this;
        }

        public a a(long j, TimeInterpolator timeInterpolator) {
            TimeInterpolator timeInterpolator2 = (TimeInterpolator) ZeusTransformUtils.wrapperContextForParams(timeInterpolator, TimeInterpolator.class, "com.byted.broadcast.lite");
            this.o = j;
            this.p = timeInterpolator2;
            return this;
        }

        public a a(String str) {
            this.q = str;
            return this;
        }

        public a b(boolean z) {
            this.r = z;
            return this;
        }

        public a a(d dVar) {
            this.s = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
            return this;
        }

        public void a(Activity activity) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            if (g.a.containsKey(this.q)) {
                Logger.e("LiveFloatWindowManager", "Float window has been added!");
                return;
            }
            View view = this.b;
            if (view == null && this.c == 0) {
                Logger.e("LiveFloatWindowManager", "view can not be null!");
                return;
            }
            if (view == null) {
                this.b = ZeusTransformUtils.inflate((LayoutInflater) ZeusTransformUtils.preCheckCast(this.a.getSystemService("layout_inflater"), LayoutInflater.class, "com.byted.broadcast.lite"), this.c, (ViewGroup) null, "com.byted.broadcast.lite");
            }
            g.a.put(this.q, new f(this, activity2));
        }
    }
}
