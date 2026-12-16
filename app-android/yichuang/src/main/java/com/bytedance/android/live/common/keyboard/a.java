package com.bytedance.android.live.common.keyboard;

import android.content.Context;
import android.graphics.Point;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import com.bytedance.android.live.core.utils.ah;
import com.bytedance.android.livesdk.utils.bs;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: KeyBoardObservable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f3277a = "a";

    /* renamed from: b, reason: collision with root package name */
    private int f3278b;

    /* renamed from: c, reason: collision with root package name */
    private int f3279c;
    private int d = 0;
    private List<b> e;
    private boolean f;

    public void a(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (this.e == null) {
            this.e = new ArrayList();
        }
        this.e.add(bVar2);
    }

    public void b(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        List<b> list = this.e;
        if (list != null) {
            list.remove(bVar2);
        }
    }

    public void a(Context context, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        int size = View.MeasureSpec.getSize(i);
        long currentTimeMillis = System.currentTimeMillis();
        if (b(context2, size)) {
            return;
        }
        Log.e("wupanjie", "adaptiveVivo use time: " + (System.currentTimeMillis() - currentTimeMillis));
        int i2 = this.f3279c;
        if (i2 == 0) {
            this.f3279c = size;
            if (this.d == 0) {
                this.d = size;
                return;
            }
            return;
        }
        if (size > this.d) {
            this.d = size;
        }
        if (i2 == size) {
            return;
        }
        int i3 = this.d - size;
        this.f3279c = size;
        if (i3 > bs.b(context2, 80.0f)) {
            this.f = true;
        } else {
            this.f = false;
        }
        a(this.f, Math.abs(i3));
    }

    private void a(boolean z, int i) {
        List<b> list = this.e;
        if (list != null) {
            Iterator<b> it = list.iterator();
            while (it.hasNext()) {
                ((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite")).a(z, i);
            }
        }
    }

    private boolean b(Context context, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (!ah.a().booleanValue()) {
            return false;
        }
        int a2 = a(context2);
        Log.d(f3277a, "height: " + i + "  screenHeight:" + a2);
        return i > a2 || a(a2);
    }

    private int a(Context context) {
        WindowManager windowManager = (WindowManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getSystemService("window"), WindowManager.class, "com.byted.broadcast.lite");
        Point point = new Point();
        windowManager.getDefaultDisplay().getSize(point);
        return point.y;
    }

    private boolean a(int i) {
        int i2 = this.f3278b;
        if (i2 != 0) {
            return i2 != i;
        }
        this.f3278b = i;
        return false;
    }
}
