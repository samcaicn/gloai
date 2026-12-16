package com.bytedance.android.live.liveinteract.chatroom.chatroom;

import androidx.lifecycle.Observer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: ToolbarAudioInteractBehavior.kt */
@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class f implements Observer {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Function1 f4768a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(Function1 function1) {
        this.f4768a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
    }

    @Override // androidx.lifecycle.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        l.b(this.f4768a.invoke(obj), "invoke(...)");
    }
}
