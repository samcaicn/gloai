package com.bytedance.android.live.liveinteract.chatroom.chatroom.d_;

import android.view.View;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.d_.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: ObserverViewManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private View f4670a;

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.ies.sdk.widgets.a f4671b;

    /* renamed from: c, reason: collision with root package name */
    private Set<a> f4672c = new HashSet();

    public b(com.bytedance.ies.sdk.widgets.a aVar, View view) {
        this.f4671b = aVar;
        this.f4670a = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(a aVar) {
        this.f4672c.add(aVar);
    }

    public <V extends View> a.C0112a<V> a(V v) {
        return new a.C0112a<>(this.f4671b, v, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <V extends View> a.C0112a<V> a(int i) {
        View view = this.f4670a;
        if (view == null) {
            throw new IllegalStateException("Unable to find view by id due to null root view.");
        }
        return a((b) view.findViewById(i));
    }

    public void a() {
        Iterator<a> it = this.f4672c.iterator();
        while (it.hasNext()) {
            ((a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite")).a();
        }
        this.f4672c.clear();
    }
}
