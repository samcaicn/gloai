package com.bytedance.android.livesdk.chatroom.presenter;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: WidgetPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class n<T extends com.bytedance.android.livesdk.chatroom.viewmodule.j> extends com.bytedance.ies.a.b<T> {
    private com.bytedance.android.live.core.rxutils.f a;
    protected com.bytedance.ies.sdk.widgets.a c;
    protected com.ss.ugc.live.b.a.c_.d d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a((n<T>) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), com.bytedance.android.livesdk.chatroom.viewmodule.j.class, "com.byted.broadcast.lite"));
    }

    public void a(T t) {
        com.bytedance.android.livesdk.chatroom.viewmodule.j jVar = (com.bytedance.android.livesdk.chatroom.viewmodule.j) ZeusTransformUtils.wrapperContextForParams(t, com.bytedance.android.livesdk.chatroom.viewmodule.j.class, "com.byted.broadcast.lite");
        super.attachView(jVar);
        if (jVar != null) {
            com.bytedance.ies.sdk.widgets.a dataCenter = jVar.getDataCenter();
            this.c = dataCenter;
            if (dataCenter != null) {
                this.d = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(dataCenter.e("data_message_manager"), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
            }
        }
    }

    public void detachView() {
        com.ss.ugc.live.b.a.c_.d dVar;
        if (ZeusTransformUtils.instanceOf(this, com.ss.ugc.live.b.a.c_.g.class) && (dVar = this.d) != null) {
            dVar.a((com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
        this.c = null;
        super.detachView();
    }

    public <D> com.bytedance.android.live.core.rxutils.autodispose.f<D> q() {
        return com.bytedance.android.live.core.rxutils.autodispose.d.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(getViewInterface(), LifecycleOwner.class, "com.byted.broadcast.lite"));
    }

    public <D> com.bytedance.android.live.core.rxutils.autodispose.f<D> r() {
        if (this.a == null) {
            this.a = new com.bytedance.android.live.core.rxutils.f();
        }
        return com.bytedance.android.live.core.rxutils.autodispose.d.a(com.bytedance.android.live.core.rxutils.autodispose.a_.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(getViewInterface(), LifecycleOwner.class, "com.byted.broadcast.lite"), Lifecycle.Event.ON_DESTROY), this.a);
    }

    public <D> com.bytedance.android.live.core.rxutils.autodispose.f<D> s() {
        if (this.a == null) {
            this.a = new com.bytedance.android.live.core.rxutils.f();
        }
        return com.bytedance.android.live.core.rxutils.autodispose.d.a(com.bytedance.android.live.core.rxutils.autodispose.a_.a((LifecycleOwner) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((com.bytedance.android.livesdk.chatroom.viewmodule.j) ZeusTransformUtils.preCheckCast(getViewInterface(), com.bytedance.android.livesdk.chatroom.viewmodule.j.class, "com.byted.broadcast.lite")).getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LifecycleOwner.class, "com.byted.broadcast.lite"), Lifecycle.Event.ON_DESTROY), this.a);
    }

    public String b() {
        return getClass().getName();
    }

    public final void a(Throwable th) {
        com.bytedance.android.live.core.b_.a.a(6, b(), th.getStackTrace());
    }
}
