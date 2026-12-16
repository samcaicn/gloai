package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.chatroom.view.VolumeControlView;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class VolumeWidget extends LiveRecyclableWidget implements View.OnClickListener {
    private VolumeControlView a;
    private AnimatorSet b;
    private AnimatorSet c;
    private AnimatorSet d;
    private VolumeControlView.a e;

    public void a_() {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public void a(Object[] objArr) {
        this.a = (VolumeControlView) ZeusTransformUtils.preCheckCast(this.containerView.findViewById(ZeusTransformUtils.mapRes(R.id.audio_view, "id", "audio_view")), VolumeControlView.class, "com.byted.broadcast.lite");
        this.e = new VolumeControlView.a() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.VolumeWidget.1
            @Override // com.bytedance.android.livesdk.chatroom.view.VolumeControlView.a
            public void a() {
                VolumeWidget.this.d();
            }

            @Override // com.bytedance.android.livesdk.chatroom.view.VolumeControlView.a
            public void b() {
                VolumeWidget.this.e();
            }
        };
    }

    public void a(com.bytedance.android.livesdk.q.a aVar) {
        if (aVar == null || this.a == null || aVar.a != 0) {
            return;
        }
        int i = aVar.b;
        if (i == 24) {
            c();
        } else {
            if (i != 25) {
                return;
            }
            b();
        }
    }

    private void b() {
        AnimatorSet animatorSet = new AnimatorSet();
        this.b = animatorSet;
        animatorSet.play(this.a.getShowVolumeAnim());
        this.b.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.VolumeWidget.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (VolumeWidget.this.a != null) {
                    VolumeWidget.this.a.a(false);
                }
            }
        });
        this.b.start();
    }

    private void c() {
        AnimatorSet animatorSet = new AnimatorSet();
        this.c = animatorSet;
        animatorSet.play(this.a.getShowVolumeAnim());
        this.c.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.VolumeWidget.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (VolumeWidget.this.isViewValid()) {
                    VolumeWidget.this.a.b(false);
                }
            }
        });
        this.c.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        AnimatorSet animatorSet = new AnimatorSet();
        this.d = animatorSet;
        animatorSet.play(this.a.getHideVolumeAnim());
        this.d.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.a.setAlpha(1.0f);
    }

    public void b(Object[] objArr) {
        VolumeControlView volumeControlView = this.a;
        if (volumeControlView == null) {
            return;
        }
        volumeControlView.setOnAudioControlViewHideListener(this.e);
        d();
        com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.livesdk.q.a.class).compose(getAutoUnbindTransformer()).subscribe(new Consumer<com.bytedance.android.livesdk.q.a>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.VolumeWidget.4
            public /* synthetic */ void accept(Object obj) throws Exception {
                a((com.bytedance.android.livesdk.q.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.q.a.class, "com.byted.broadcast.lite"));
            }

            public void a(com.bytedance.android.livesdk.q.a aVar) throws Exception {
                VolumeWidget.this.a(aVar);
            }
        });
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_volume_layout, "layout", "ttlive_volume_layout");
    }
}
