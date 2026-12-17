package com.bytedance.android.live.liveinteract.plantform.base;

import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: ILinkInternalService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface g {
    void b(int i);

    void b(String str);

    void c();

    void c(int i);

    boolean c(String str);

    boolean f(int i);

    @Nullable
    LiveWidget g(int i);

    void h(int i);

    int k();

    @Nullable
    a l();

    void m();

    LiveDialogFragment n();

    void o();

    boolean p();

    LiveDialogFragment q();

    /* compiled from: ILinkInternalService.java */
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.a.g$-CC, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final /* synthetic */ class CC {
        public static g s() {
            com.bytedance.live.datacontext.DataContext a = j.a("ILinkInternalService");
            if (ZeusTransformUtils.instanceOf(a, LinkInternalServiceContext.class)) {
                return (g) ZeusTransformUtils.preCheckCast(((LinkInternalServiceContext) ZeusTransformUtils.preCheckCast(a, LinkInternalServiceContext.class, "com.byted.broadcast.lite")).a().c(), g.class, "com.byted.broadcast.lite");
            }
            return null;
        }
    }
}
