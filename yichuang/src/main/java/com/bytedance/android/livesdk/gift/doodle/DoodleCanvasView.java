package com.bytedance.android.livesdk.gift.doodle;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.collection.LongSparseArray;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.r;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdk.config.ak;
import com.bytedance.android.livesdk.gift.doodle.view.DoodleGiftView;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Stack;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class DoodleCanvasView extends View {
    private int a;
    private Paint b;
    private List<g> c;
    private LongSparseArray<Bitmap> d;
    private int e;
    private long f;
    private int g;
    private ImageModel h;
    private int i;
    private DoodleGiftView j;
    private int k;
    private boolean l;
    private Stack<Integer> m;
    private int n;
    private boolean o;
    private a p;
    private Runnable q;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a(List<g> list, int i, int i2, int i3);
    }

    public DoodleCanvasView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    public DoodleCanvasView(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), i);
        this.m = new Stack<>();
        this.n = 0;
        this.o = false;
        this.q = new Runnable() { // from class: com.bytedance.android.livesdk.gift.doodle.DoodleCanvasView.1
            @Override // java.lang.Runnable
            public void run() {
                DoodleCanvasView.this.o = false;
            }
        };
        d();
    }

    private void d() {
        Paint paint = new Paint();
        this.b = paint;
        paint.setAntiAlias(true);
        this.b.setStyle(Paint.Style.FILL);
        this.c = new ArrayList();
        this.d = new LongSparseArray<>();
        this.e = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 40.0f);
        this.a = ((Integer) ZeusTransformUtils.preCheckCast(ak.F.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.k = Color.parseColor("#51000000");
    }

    public void setDoodleCanvasBackground(int i) {
        this.k = i;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.drawColor(this.k);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f == 0) {
            com.bytedance.android.live.core.b_.a.e("DoodleCanvasView", "doodle gift id invalid, skip doodle.");
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            a(new g((int) motionEvent.getX(), (int) motionEvent.getY(), this.f, this.g));
            a aVar = this.p;
            if (aVar != null) {
                aVar.a(this.c, getWidth(), getHeight(), this.i);
            }
            com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.gift.a_.a(this.c.size(), this.i));
            e();
        } else if (action == 1) {
            f();
            a aVar2 = this.p;
            if (aVar2 != null) {
                aVar2.a(this.c, getWidth(), getHeight(), this.i);
            }
            com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.gift.a_.a(this.c.size(), this.i));
        } else if (action == 2) {
            if (this.c.size() <= 0) {
                a(new g((int) motionEvent.getX(), (int) motionEvent.getY(), this.f, this.g));
                a aVar3 = this.p;
                if (aVar3 != null) {
                    aVar3.a(this.c, getWidth(), getHeight(), this.i);
                }
                com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.gift.a_.a(this.c.size(), this.i));
                return true;
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            List<g> list = this.c;
            int a2 = ((g) ZeusTransformUtils.preCheckCast(list.get(list.size() - 1), g.class, "com.byted.broadcast.lite")).a();
            List<g> list2 = this.c;
            int b = ((g) ZeusTransformUtils.preCheckCast(list2.get(list2.size() - 1), g.class, "com.byted.broadcast.lite")).b();
            int a3 = a(a2, b, x, y);
            int i = this.e;
            if (a3 > i) {
                int round = Math.round(a3 / i);
                int i2 = y - b;
                int i3 = x - a2;
                double atan = Math.atan(Math.abs(i2) / Math.abs(i3));
                int cos = (int) (this.e * Math.cos(atan));
                int sin = (int) (this.e * Math.sin(atan));
                for (int i4 = 1; i4 <= round; i4++) {
                    a(new g(i3 > 0 ? (cos * i4) + a2 : a2 - (cos * i4), i2 > 0 ? (sin * i4) + b : b - (sin * i4), this.f, this.g));
                }
                a aVar4 = this.p;
                if (aVar4 != null) {
                    aVar4.a(this.c, getWidth(), getHeight(), this.i);
                }
                com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.gift.a_.a(this.c.size(), this.i));
            }
        }
        return true;
    }

    private int a(int i, int i2, int i3, int i4) {
        return (int) Math.pow(Math.pow(i3 - i, 2.0d) + Math.pow(i4 - i2, 2.0d), 0.5d);
    }

    private void a(g gVar) {
        if (gVar == null || this.j == null) {
            return;
        }
        if (this.c.size() >= this.a) {
            if (this.o) {
                return;
            }
            au.a(r.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_gift_doodle_count_enough, "string", "ttlive_gift_doodle_count_enough")), new Object[]{Integer.valueOf(this.a)}));
            postDelayed(this.q, 3000L);
            this.o = true;
            return;
        }
        this.c.add(gVar);
        this.i += this.g;
        String imageFilePath = ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).getImageFilePath(this.h);
        if (TextUtils.isEmpty(imageFilePath)) {
            return;
        }
        this.j.a(gVar.a(), gVar.b(), imageFilePath);
    }

    public void a() {
        List<g> list = this.c;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.c.clear();
        this.i = 0;
        DoodleGiftView doodleGiftView = this.j;
        if (doodleGiftView != null) {
            doodleGiftView.c();
        }
    }

    public void b() {
        if (c()) {
            int min = Math.min(((Integer) ZeusTransformUtils.preCheckCast(this.m.pop(), Integer.class, "com.byted.broadcast.lite")).intValue(), this.c.size());
            int i = 0;
            for (int i2 = 0; i2 < min; i2++) {
                int size = this.c.size() - 1;
                i += ((g) ZeusTransformUtils.preCheckCast(this.c.get(size), g.class, "com.byted.broadcast.lite")).d();
                this.c.remove(size);
                DoodleGiftView doodleGiftView = this.j;
                if (doodleGiftView != null) {
                    doodleGiftView.b();
                }
            }
            this.n = this.c.size();
            this.i -= i;
            a aVar = this.p;
            if (aVar != null) {
                aVar.a(this.c, getWidth(), getHeight(), this.i);
            }
            com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.gift.a_.a(this.c.size(), this.i));
        }
    }

    public boolean c() {
        return !Lists.isEmpty(this.m);
    }

    public void a(long j, int i, ImageModel imageModel) {
        this.f = j;
        this.g = i;
        this.h = imageModel;
    }

    private void e() {
        if (this.l) {
            return;
        }
        this.l = true;
        if (d.e()) {
            HashMap hashMap = new HashMap();
            hashMap.put("user_id", ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
            com.bytedance.android.livesdk.log.h.a().a("livesdk_graffitistatus_click", hashMap, new Object[]{Room.class, new s()});
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LongSparseArray<Bitmap> longSparseArray = this.d;
        if (longSparseArray != null) {
            longSparseArray.clear();
        }
        removeCallbacks(this.q);
    }

    private void f() {
        if (this.n >= this.c.size()) {
            return;
        }
        this.m.push(Integer.valueOf(this.c.size() - this.n));
        this.n = this.c.size();
    }

    public List<g> getMoveActions() {
        return this.c;
    }

    public int getTotalCostDiamondCount() {
        return this.i;
    }

    public void setDrawDoodleGiftView(DoodleGiftView doodleGiftView) {
        this.j = doodleGiftView;
        if (doodleGiftView != null) {
            doodleGiftView.a(DoodleGiftView.a.draw);
        }
    }

    public void setDoodleCanvasListener(a aVar) {
        this.p = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }
}
