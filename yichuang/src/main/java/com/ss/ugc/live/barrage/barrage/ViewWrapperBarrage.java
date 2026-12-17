package com.ss.ugc.live.barrage.barrage;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import com.ss.ugc.live.barrage.cache.BitmapProvider;
import com.ss.ugc.live.barrage.util.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: ViewWrapperBarrage.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0019\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B!\b\u0017\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u000bB\u0017\b\u0014\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\fJq\u0010'\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2O\u0010\u0012\u001aK\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00180\u0013j\u0002`\u0019H\u0014J\u0006\u0010,\u001a\u00020\u0018J\b\u0010-\u001a\u00020\u0018H\u0016J\b\u0010.\u001a\u00020\u0018H\u0016J\b\u0010/\u001a\u00020\u0018H\u0016J\u0010\u0010/\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u0003H\u0007J\u0010\u0010/\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\nH\u0007R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011RW\u0010\u0012\u001aK\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00180\u0013j\u0002`\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u001b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR$\u0010\t\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n@DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R(\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003@DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u00060"}, d2 = {"Lcom/ss/ugc/live/barrage/barrage/ViewWrapperBarrage;", "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage;", "view", "Landroid/view/View;", "config", "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage$Config;", "(Landroid/view/View;Lcom/ss/ugc/live/barrage/barrage/AbsBarrage$Config;)V", "context", "Landroid/content/Context;", "id", "", "(Landroid/content/Context;ILcom/ss/ugc/live/barrage/barrage/AbsBarrage$Config;)V", "(Landroid/content/Context;Lcom/ss/ugc/live/barrage/barrage/AbsBarrage$Config;)V", "_bitmap", "Landroid/graphics/Bitmap;", "bitmap", "getBitmap", "()Landroid/graphics/Bitmap;", "bitmapListener", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "width", "height", "", "Lcom/ss/ugc/live/barrage/util/BitmapListener;", "<set-?>", "", "freezed", "getFreezed", "()Z", "getId", "()I", "setId", "(I)V", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "doConvertViewToBitmap", "bitmapProvider", "Lcom/ss/ugc/live/barrage/cache/BitmapProvider;", "executor", "Ljava/util/concurrent/Executor;", "freeze", "onHide", "onPrepare", "updateView", "barrage_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.ss.ugc.live.barrage.barrage.ViewWrapperBarrage, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class ViewWrapperBarrage extends AbsBarrage {
    private final Context a;

    /* renamed from: f, reason: collision with root package name */
    private final Function3<Bitmap, Integer, Integer, ab> f1245f;

    /* renamed from: g, reason: collision with root package name */
    private int f1246g;
    private View h;
    private boolean i;
    private Bitmap j;

    /* JADX WARN: Multi-variable type inference failed */
    public ViewWrapperBarrage(View view) {
        this(view, null, 2, 0 == true ? 1 : 0);
    }

    /* compiled from: ViewWrapperBarrage.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "bitmap", "Landroid/graphics/Bitmap;", "width", "", "height", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.a.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class a extends Lambda implements Function3<Bitmap, Integer, Integer, ab> {
        a() {
            super(3);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* synthetic */ ab invoke(Bitmap bitmap, Integer num, Integer num2) {
            a((Bitmap) ZeusTransformUtils.preCheckCast(bitmap, Bitmap.class, "com.byted.broadcast.lite"), ((Number) ZeusTransformUtils.preCheckCast(num, Number.class, "com.byted.broadcast.lite")).intValue(), ((Number) ZeusTransformUtils.preCheckCast(num2, Number.class, "com.byted.broadcast.lite")).intValue());
            return ab.a;
        }

        public final void a(Bitmap bitmap, int i, int i2) {
            l.d(bitmap, "bitmap");
            if (ViewWrapperBarrage.this.getK().compareTo((AbsBarrage.d) ZeusTransformUtils.preCheckCast(AbsBarrage.d.HIDDEN, Enum.class, "com.byted.broadcast.lite")) < 0) {
                ViewWrapperBarrage.this.j = bitmap;
                ViewWrapperBarrage.this.a(i, i2);
                ViewWrapperBarrage.this.a(true);
            } else {
                ViewWrapperBarrage.this.f1232d.bitmapProvider.a(bitmap);
            }
            if (ViewWrapperBarrage.this.getI()) {
                ViewWrapperBarrage.this.a((View) ZeusTransformUtils.preCheckCast(null, View.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public /* synthetic */ ViewWrapperBarrage(View view, AbsBarrage.Config config, int i, g gVar) {
        this(view, (i & 2) != 0 ? new AbsBarrage.Config(0, 0, 0, null, null, 31, null) : config);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewWrapperBarrage(View view, AbsBarrage.Config config) {
        super(config);
        l.d(view, "view");
        l.d(config, "config");
        this.f1245f = (Function3) ZeusTransformUtils.preCheckCast(new a(), Function3.class, "com.byted.broadcast.lite");
        this.f1246g = -1;
        this.h = view;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "view.context");
        this.a = ZeusTransformUtils.wrapperContext(context, "com.byted.broadcast.lite");
    }

    public final void a(View view) {
        this.h = view;
    }

    /* renamed from: r, reason: from getter */
    public final boolean getI() {
        return this.i;
    }

    public void s() {
        if (!this.i || this.j == null) {
            if (getK() == AbsBarrage.d.PREPARING || getK() == AbsBarrage.d.VISIBLE) {
                View view = this.h;
                if (view != null) {
                    b(view);
                    return;
                }
                ViewWrapperBarrage viewWrapperBarrage = (ViewWrapperBarrage) ZeusTransformUtils.preCheckCast(this, ViewWrapperBarrage.class, "com.byted.broadcast.lite");
                int i = viewWrapperBarrage.f1246g;
                if (i > 0) {
                    viewWrapperBarrage.a(i);
                }
            }
        }
    }

    public final void t() {
        this.i = true;
        if (this.j != null) {
            this.h = (View) ZeusTransformUtils.preCheckCast(null, View.class, "com.byted.broadcast.lite");
        }
        this.f1246g = -1;
    }

    @Deprecated(message = "Use non-arg updateView() instead")
    public final void a(int i) {
        if (!this.i || this.j == null) {
            this.f1246g = i;
            this.h = (View) ZeusTransformUtils.preCheckCast(null, View.class, "com.byted.broadcast.lite");
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.a), i, (ViewGroup) null, "com.byted.broadcast.lite");
            l.b(inflate, "LayoutInflater.from(context).inflate(id, null)");
            b(inflate);
        }
    }

    @Deprecated(message = "Use non-arg updateView() instead")
    public final void b(View view) {
        l.d(view, "view");
        if (!this.i || this.j == null) {
            this.h = view;
            this.f1246g = -1;
            if (getK() == AbsBarrage.d.PREPARING || getK() == AbsBarrage.d.VISIBLE) {
                a(view, this.f1232d.bitmapProvider, this.f1232d.workingExecutor, this.f1245f);
            }
        }
    }

    public void a(View view, BitmapProvider bitmapProvider, Executor executor, Function3<? super Bitmap, ? super Integer, ? super Integer, ab> function3) {
        BitmapProvider bitmapProvider2 = (BitmapProvider) ZeusTransformUtils.wrapperContextForParams(bitmapProvider, BitmapProvider.class, "com.byted.broadcast.lite");
        Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, "com.byted.broadcast.lite");
        Function3 bitmapListener = (Function3) ZeusTransformUtils.wrapperContextForParams(function3, Function3.class, "com.byted.broadcast.lite");
        l.d(view, "view");
        l.d(bitmapProvider2, "bitmapProvider");
        l.d(executor2, "executor");
        l.d(bitmapListener, "bitmapListener");
        this.f1232d.workingExecutor.execute((Runnable) ZeusTransformUtils.preCheckCast(new b.a(view, this.f1232d.bitmapProvider, bitmapListener), Runnable.class, "com.byted.broadcast.lite"));
    }

    @Override // com.ss.ugc.live.barrage.barrage.AbsBarrage
    /* renamed from: l, reason: from getter */
    public Bitmap getJ() {
        return this.j;
    }

    @Override // com.ss.ugc.live.barrage.barrage.AbsBarrage
    public void I_() {
        View view = this.h;
        if (view != null) {
            b(view);
            return;
        }
        ViewWrapperBarrage viewWrapperBarrage = (ViewWrapperBarrage) ZeusTransformUtils.preCheckCast(this, ViewWrapperBarrage.class, "com.byted.broadcast.lite");
        int i = viewWrapperBarrage.f1246g;
        if (i > 0) {
            viewWrapperBarrage.a(i);
        }
    }

    @Override // com.ss.ugc.live.barrage.barrage.AbsBarrage
    public void d() {
        Bitmap bitmap = this.j;
        if (bitmap != null) {
            this.f1232d.bitmapProvider.a(bitmap);
        }
    }
}
