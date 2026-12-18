package com.bytedance.android.live.pushstream.a;

import android.content.Context;
import android.view.SurfaceView;
import com.bytedance.android.live.pushstream.a.c;
import com.ss.avframework.livestreamv2.d_.e;
import com.ss.avframework.livestreamv2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: CameraCapture3.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends a implements e.c, e.e, e.d, e.f {
    private com.bytedance.android.live.pushstream.a.a_.a b;
    private Context c;
    private c.a d;
    private com.bytedance.android.live.pushstream.b e;
    private com.ss.avframework.livestreamv2.d_.e f;

    public b(SurfaceView surfaceView, com.bytedance.android.live.pushstream.b bVar) {
        this.e = (com.bytedance.android.live.pushstream.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.pushstream.b.class, "com.byted.broadcast.lite");
        this.c = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(surfaceView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.e.a(surfaceView);
        this.e.a((e.d) this);
        com.ss.avframework.livestreamv2.d_.e e = this.e.e();
        this.f = e;
        e.c(true);
        this.f.a(this);
        this.f.a(this);
        this.b = new d(this.f);
        this.e.b();
        this.e.a((e.f) this);
    }

    public void a(int i, int i2, Exception exc) {
        c.a aVar = this.d;
        if (aVar != null) {
            aVar.a(i, i2, null);
        }
    }

    public void a(int i, int i2, int i3, String str) {
        if (i == 2139095041) {
            c.a aVar = this.d;
            if (aVar != null) {
                aVar.b(1, i2, str);
                return;
            }
            return;
        }
        if (this.a != null) {
            this.a.a(i, i2, i3, str);
        }
    }
}
