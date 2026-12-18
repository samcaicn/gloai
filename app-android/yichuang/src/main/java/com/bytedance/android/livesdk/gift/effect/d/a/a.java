package com.bytedance.android.livesdk.gift.effect.d.a_;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayDeque;
import java.util.Queue;

/* compiled from: VideoGiftPanelAnimManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    private Queue<AnimatorSet> a;
    private boolean b = false;
    private AnimatorListenerAdapter c = new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.gift.effect.d.a_.a.1
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.c();
        }
    };

    public void a(AnimatorSet animatorSet) {
        if (this.a == null) {
            this.a = new ArrayDeque();
        }
        if (animatorSet == null) {
            return;
        }
        if (!this.a.contains(animatorSet)) {
            animatorSet.addListener(this.c);
            this.a.add(animatorSet);
        }
        b();
    }

    private void b() {
        Queue<AnimatorSet> queue = this.a;
        if (queue == null || queue.size() < 1 || this.b) {
            return;
        }
        this.b = true;
        ((AnimatorSet) ZeusTransformUtils.preCheckCast(this.a.poll(), AnimatorSet.class, "com.byted.broadcast.lite")).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.b = false;
        b();
    }

    public void a() {
        this.a = null;
        this.b = false;
    }
}
