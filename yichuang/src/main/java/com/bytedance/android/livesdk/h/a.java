package com.bytedance.android.livesdk.LiveDialogFragment;

import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdk.chatroom.api.BanTalkApi;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;

/* compiled from: BanTalkPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    private b a;
    private c b;

    public void a(b bVar) {
        this.a = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
    }

    public void a(c cVar) {
        this.b = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
    }

    public void a(final boolean z, long j, String str) {
        BanTalkApi banTalkApi = (BanTalkApi) ZeusTransformUtils.preCheckCast(h.k().b().a(BanTalkApi.class), BanTalkApi.class, "com.byted.broadcast.lite");
        if (z) {
            banTalkApi.silence(j, str).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.LiveDialogFragment.-$$Lambda$a$j69IxrzexlckidzwUWgokiFOADs
                public final void accept(Object obj) {
                    a.this.c(z, (d) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.LiveDialogFragment.-$$Lambda$a$bSauDZBadhHmY2CtiELyaic5-zE
                public final void accept(Object obj) {
                    a.this.c(z, (Throwable) obj);
                }
            });
        } else {
            banTalkApi.unsilence(j, str).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.LiveDialogFragment.-$$Lambda$a$Wv8Rx8dLtrjjxyreecbfJi0h8yo
                public final void accept(Object obj) {
                    a.this.b(z, (d) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.LiveDialogFragment.-$$Lambda$a$s5BSTJx6bYSsgl8nJYQj-OUGjgU
                public final void accept(Object obj) {
                    a.this.b(z, (Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(boolean z, d dVar) throws Exception {
        this.a.a(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(boolean z, Throwable th) throws Exception {
        this.a.b(z, (Exception) ZeusTransformUtils.preCheckCast(th, Exception.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(boolean z, d dVar) throws Exception {
        this.a.a(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(boolean z, Throwable th) throws Exception {
        this.a.b(z, (Exception) ZeusTransformUtils.preCheckCast(th, Exception.class, "com.byted.broadcast.lite"));
    }

    public void a(final boolean z, long j) {
        ((BanTalkApi) ZeusTransformUtils.preCheckCast(h.k().b().a(BanTalkApi.class), BanTalkApi.class, "com.byted.broadcast.lite")).silenceAnonymousUser(j, z).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.LiveDialogFragment.-$$Lambda$a$kh9UsFUiwXffIy-9pOhfUOSHmz8
            public final void accept(Object obj) {
                a.this.a(z, (d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.LiveDialogFragment.-$$Lambda$a$hSGMxZ3aiQojyvErUDiPAN2p_sg
            public final void accept(Object obj) {
                a.this.a(z, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, d dVar) throws Exception {
        c cVar = this.b;
        if (cVar != null) {
            cVar.b(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, Throwable th) throws Exception {
        c cVar = this.b;
        if (cVar != null) {
            cVar.a(z, (Exception) ZeusTransformUtils.preCheckCast(th, Exception.class, "com.byted.broadcast.lite"));
        }
    }
}
