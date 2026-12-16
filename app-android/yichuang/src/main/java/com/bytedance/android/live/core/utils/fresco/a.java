package com.bytedance.android.live.core.utils.fresco;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.facebook.drawee.d.q;
import com.facebook.drawee.e.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: FrescoLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {
    private e A;
    private List<Drawable> B;
    private Drawable C;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;
    private boolean H;

    /* renamed from: a, reason: collision with root package name */
    private Context f3658a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f3659b;

    /* renamed from: c, reason: collision with root package name */
    private ViewOnAttachStateChangeListenerC0103a f3660c;
    private com.facebook.drawee.view.b<com.facebook.drawee.g.b> d;
    private com.facebook.imagepipeline.k.d e;
    private com.facebook.drawee.b.e f;
    private Uri g;
    private Uri h;
    private ImageModel i;
    private com.facebook.imagepipeline.common.d j;
    private float k;
    private boolean l;
    private boolean m;
    private int n;
    private Drawable o;
    private Drawable p;
    private Drawable q;
    private Drawable r;
    private Drawable s;
    private q.b t;
    private q.b u;
    private q.b v;
    private q.b w;
    private q.b x;
    private PointF y;
    private ColorFilter z;

    /* compiled from: FrescoLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b {
        void a(b bVar);
    }

    private a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.m = false;
        this.f3658a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.f3660c = null;
        this.k = 0.0f;
        this.l = true;
        this.n = 300;
        this.o = null;
        this.t = com.facebook.drawee.e.b.a;
        this.p = null;
        this.u = com.facebook.drawee.e.b.a;
        this.q = null;
        this.v = com.facebook.drawee.e.b.a;
        this.r = null;
        this.w = com.facebook.drawee.e.b.a;
        this.x = com.facebook.drawee.e.b.b;
        this.y = null;
        this.z = null;
        this.s = null;
        this.B = null;
        this.C = null;
        this.A = null;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = false;
        this.e = null;
        this.f = null;
        this.d = null;
    }

    public static a a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            throw new IllegalArgumentException("appContext == null");
        }
        return new a(context2);
    }

    public a a(Uri uri) {
        this.g = uri;
        return this;
    }

    public a a(String str) {
        return a(Uri.parse(str));
    }

    public a a(int i) {
        return a(new Uri.Builder().scheme("res").path(String.valueOf(i)).build());
    }

    public a a(ImageModel imageModel) {
        this.i = imageModel;
        return this;
    }

    public a a(Drawable drawable) {
        this.o = drawable;
        return this;
    }

    public a b(int i) {
        return a(ZeusTransformUtils.getResources(this.f3658a, "com.byted.broadcast.lite").getDrawable(i));
    }

    public a a(ImageView.ScaleType scaleType) {
        this.x = a(scaleType, com.facebook.drawee.e.b.b);
        return this;
    }

    public a c(int i) {
        if (this.A == null) {
            this.A = new e();
        }
        this.A.a(i);
        return this;
    }

    public a a(int i, float f) {
        if (this.A == null) {
            this.A = new e();
        }
        this.A.a(i, f);
        return this;
    }

    public a a() {
        if (this.A == null) {
            this.A = new e();
        }
        this.A.a(true);
        return this;
    }

    public a a(int i, int i2) {
        this.j = new com.facebook.imagepipeline.common.d(i, i2);
        return this;
    }

    public a d(int i) {
        this.n = i;
        return this;
    }

    public a a(boolean z) {
        this.E = z;
        return this;
    }

    @Deprecated
    public a a(com.facebook.drawee.b.e eVar) {
        this.f = (com.facebook.drawee.b.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.facebook.drawee.b.e.class, "com.byted.broadcast.lite");
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x02cd A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(android.widget.ImageView r8) {
        /*
            Method dump skipped, instructions count: 736
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.utils.fresco.a.a(android.widget.ImageView):void");
    }

    private static boolean a(View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            return view.isAttachedToWindow();
        }
        return view.getWindowToken() != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FrescoLoader.java */
    /* renamed from: com.bytedance.android.live.core.utils.fresco.a$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3661a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f3661a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3661a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3661a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3661a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3661a[ImageView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3661a[ImageView.ScaleType.FIT_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3661a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3661a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private static q.b a(ImageView.ScaleType scaleType, q.b bVar) {
        q.b bVar2 = (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, "com.byted.broadcast.lite");
        switch (AnonymousClass1.f3661a[scaleType.ordinal()]) {
            case 1:
                return q.b.e;
            case 2:
                return q.b.g;
            case 3:
                return q.b.f;
            case 4:
                return q.b.c;
            case 5:
                return q.b.b;
            case 6:
                return q.b.d;
            case 7:
                return q.b.a;
            case 8:
                return q.b.h;
            default:
                return bVar2;
        }
    }

    private static com.facebook.imagepipeline.k.b[] a(Uri uri, ImageModel imageModel, com.facebook.imagepipeline.common.d dVar, com.facebook.imagepipeline.k.d dVar2) {
        com.facebook.imagepipeline.k.d dVar3 = (com.facebook.imagepipeline.k.d) ZeusTransformUtils.wrapperContextForParams(dVar2, com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite");
        if (uri == null && (imageModel == null || Lists.isEmpty(imageModel.getUrls()))) {
            return new com.facebook.imagepipeline.k.b[0];
        }
        ArrayList arrayList = new ArrayList();
        com.facebook.imagepipeline.k.b a2 = a(uri, dVar);
        if (a2 != null) {
            arrayList.add(a2);
        }
        if (imageModel != null && !Lists.isEmpty(imageModel.getUrls())) {
            c cVar = new c();
            Iterator<String> it = imageModel.getUrls().iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                if (!StringUtils.isEmpty(str)) {
                    com.facebook.imagepipeline.k.c a3 = com.facebook.imagepipeline.k.c.a(Uri.parse(str));
                    if (dVar3 != null) {
                        a3.a(dVar3);
                    }
                    if (dVar != null) {
                        a3.a(dVar);
                    }
                    cVar.a(a3);
                    arrayList.add(a3.s());
                }
            }
        }
        return arrayList.size() == 0 ? new com.facebook.imagepipeline.k.b[0] : (com.facebook.imagepipeline.k.b[]) arrayList.toArray(new com.facebook.imagepipeline.k.b[arrayList.size()]);
    }

    private static com.facebook.imagepipeline.k.b a(Uri uri, com.facebook.imagepipeline.common.d dVar) {
        if (uri == null) {
            return null;
        }
        com.facebook.imagepipeline.k.c a2 = com.facebook.imagepipeline.k.c.a(uri);
        if (dVar != null) {
            a2.a(dVar);
        }
        return a2.s();
    }

    /* compiled from: FrescoLoader.java */
    /* renamed from: com.bytedance.android.live.core.utils.fresco.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private class ViewOnAttachStateChangeListenerC0103a implements View.OnAttachStateChangeListener, View.OnTouchListener, b {
        @Override // com.bytedance.android.live.core.utils.fresco.a.b
        public void a(b bVar) {
        }

        private ViewOnAttachStateChangeListenerC0103a() {
        }

        /* synthetic */ ViewOnAttachStateChangeListenerC0103a(a aVar, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            if (a.this.d != null) {
                a.this.d.b();
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (a.this.d != null) {
                a.this.d.d();
            }
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return a.this.d != null && a.this.d.a(motionEvent);
        }
    }
}
