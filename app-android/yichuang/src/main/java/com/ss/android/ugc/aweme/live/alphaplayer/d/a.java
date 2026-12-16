package com.ss.android.ugc.aweme.live.alphaplayer.d;

import android.content.Context;
import android.view.Surface;
import com.ss.android.ugc.aweme.live.alphaplayer.d.a;
import com.ss.android.ugc.aweme.live.alphaplayer.d.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;

/* compiled from: AbsPlayer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a<T extends a> implements c<a<T>> {
    protected a<T> a;
    protected Context b;
    protected c.b<a<T>> c;

    /* renamed from: d, reason: collision with root package name */
    protected c.e<a<T>> f275d;

    /* renamed from: e, reason: collision with root package name */
    protected c.InterfaceC0012c<a<T>> f276e;

    /* renamed from: f, reason: collision with root package name */
    protected c.d<a<T>> f277f;

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.c
    public void a() throws Exception {
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.c
    public void a(Surface surface) {
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.c
    public void a(String str) throws IOException {
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.c
    public void a(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.c
    public void b() {
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.c
    public void b(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.c
    public void c() {
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.c
    public void d() {
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.c
    public void e() {
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.c
    public void f() {
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.c
    public void g() {
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.c
    public com.ss.android.ugc.aweme.live.alphaplayer.c.d h() throws Exception {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.c
    public boolean j() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.c
    public int k() {
        return 0;
    }

    public a() {
        this(null);
    }

    public a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.a = this;
        this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.c
    public void a(c.b<a<T>> bVar) {
        this.c = (c.b) ZeusTransformUtils.wrapperContextForParams(bVar, c.b.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.c
    public void a(c.e<a<T>> eVar) {
        this.f275d = (c.e) ZeusTransformUtils.wrapperContextForParams(eVar, c.e.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.c
    public void a(c.InterfaceC0012c<a<T>> interfaceC0012c) {
        this.f276e = (c.InterfaceC0012c) ZeusTransformUtils.wrapperContextForParams(interfaceC0012c, c.InterfaceC0012c.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.c
    public void a(c.d<a<T>> dVar) {
        this.f277f = (c.d) ZeusTransformUtils.wrapperContextForParams(dVar, c.d.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.c
    public String i() {
        return a.class.getSimpleName();
    }
}
