package com.bytedance.android.live.textmessage.foldstrategy.a;

import android.animation.Animator;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: IFoldUIState.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface a {
    void a(Animator.AnimatorListener animatorListener);

    void a(boolean z);

    boolean a();

    int b();

    /* compiled from: IFoldUIState.java */
    /* renamed from: com.bytedance.android.live.textmessage.c.a.a$-CC, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final /* synthetic */ class CC {
        public static a c() {
            return new a() { // from class: com.bytedance.android.live.textmessage.c.a.a.1
                Animator.AnimatorListener a;

                @Override // com.bytedance.android.live.textmessage.foldstrategy.a.a
                public boolean a() {
                    return false;
                }

                @Override // com.bytedance.android.live.textmessage.foldstrategy.a.a
                public int b() {
                    return 0;
                }

                @Override // com.bytedance.android.live.textmessage.foldstrategy.a.a
                public void a(boolean z) {
                    Animator.AnimatorListener animatorListener = this.a;
                    if (animatorListener != null) {
                        animatorListener.onAnimationEnd(null);
                    }
                }

                @Override // com.bytedance.android.live.textmessage.foldstrategy.a.a
                public void a(Animator.AnimatorListener animatorListener) {
                    this.a = (Animator.AnimatorListener) ZeusTransformUtils.wrapperContextForParams(animatorListener, Animator.AnimatorListener.class, "com.byted.broadcast.lite");
                }
            };
        }
    }
}
