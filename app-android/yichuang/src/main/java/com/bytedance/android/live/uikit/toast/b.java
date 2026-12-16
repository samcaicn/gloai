package com.bytedance.android.live.uikit.toast;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedList;
import java.util.Queue;

/* compiled from: CustomToastHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends Handler {
    private static b a;
    private final Queue<a> b;
    private boolean c;
    private int d;

    private b(Looper looper) {
        super(looper);
        this.c = false;
        this.d = 5;
        this.b = new LinkedList();
    }

    public static synchronized b a() {
        synchronized (b.class) {
            b bVar = a;
            if (bVar != null) {
                return bVar;
            }
            b bVar2 = new b(Looper.getMainLooper());
            a = bVar2;
            return bVar2;
        }
    }

    public void a(a aVar) {
        this.b.remove(aVar);
        while (this.b.contains(aVar)) {
            this.b.remove(aVar);
        }
    }

    public void b() {
        if (this.b.isEmpty()) {
            return;
        }
        a aVar = (a) ZeusTransformUtils.preCheckCast(this.b.peek(), a.class, "com.byted.broadcast.lite");
        if (aVar.j()) {
            aVar.e();
            this.b.poll();
            b();
        } else {
            if (aVar.d()) {
                return;
            }
            Message obtain = Message.obtain();
            obtain.what = 291;
            obtain.obj = aVar;
            sendMessage(obtain);
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        a aVar = (a) ZeusTransformUtils.preCheckCast(message.obj, a.class, "com.byted.broadcast.lite");
        int i = message.what;
        if (i == 291) {
            c(aVar);
        } else if (i == 1110) {
            b(aVar);
        } else {
            if (i != 1929) {
                return;
            }
            b();
        }
    }

    public void b(final a aVar) {
        if (!aVar.d() || aVar.j()) {
            aVar.e();
            this.c = false;
            this.b.remove(aVar);
            sendEmptyMessage(1929);
            return;
        }
        if (!this.b.contains(aVar)) {
            this.c = false;
            removeMessages(1110);
            sendEmptyMessage(1929);
        } else {
            AnimatorSet b = aVar.b();
            b.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.android.live.uikit.toast.b.1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    aVar.a(true);
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    aVar.a(false);
                    aVar.e();
                    b.this.c = false;
                    b.this.removeMessages(1110);
                    b.this.sendEmptyMessage(1929);
                }
            });
            b.start();
            this.b.poll();
        }
    }

    private void c(a aVar) {
        if (aVar.d()) {
            return;
        }
        aVar.i();
        this.c = true;
        aVar.a().start();
        Message obtain = Message.obtain();
        obtain.what = 1110;
        obtain.obj = aVar;
        sendMessageDelayed(obtain, aVar.c());
    }
}
