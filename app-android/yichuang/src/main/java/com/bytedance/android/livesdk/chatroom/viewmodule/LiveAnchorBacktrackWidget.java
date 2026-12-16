package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveAnchorBacktrackWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d> {
    private int a = 0;
    private IAnchorBacktrackService b;
    private Observer<Boolean> c;

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public void a(Object[] objArr) {
        this.c = new Observer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$LiveAnchorBacktrackWidget$_IxNNbg1peh-SUgXGLdEsa98mxE
            public final void onChanged(Object obj) {
                LiveAnchorBacktrackWidget.this.a((Boolean) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            e();
        }
    }

    public void b(Object[] objArr) {
        this.b = (IAnchorBacktrackService) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_backtrack_service", (Object) null), IAnchorBacktrackService.class, "com.byted.broadcast.lite");
        this.dataCenter.b("data_backtrack_state_changed", this);
        com.bytedance.android.livesdk.c.a().f().observe(this, this.c);
    }

    public void a_() {
        com.bytedance.android.livesdk.c.a().f().removeObserver(this.c);
        this.dataCenter.a(this);
        this.b = null;
        Dialog b = com.bytedance.android.livesdk.c.a().b("ANCHOR_BACKTRACK");
        if (b != null) {
            b.dismiss();
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        com.bytedance.android.livesdk.chatroom.backtrack.f fVar;
        if (dVar == null || !"data_backtrack_state_changed".equals(dVar.a()) || (fVar = (com.bytedance.android.livesdk.chatroom.backtrack.f) ZeusTransformUtils.preCheckCast(dVar.b(), com.bytedance.android.livesdk.chatroom.backtrack.f.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        IAnchorBacktrackService.State a = fVar.a();
        IAnchorBacktrackService.State b = fVar.b();
        this.a = 0;
        if (a == IAnchorBacktrackService.State.IDLE && b == IAnchorBacktrackService.State.BACKTRACK_DOING) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_backtrack_toast_begin, "string", "ttlive_anchor_backtrack_toast_begin"));
            this.a = 1;
            e();
            com.bytedance.android.livesdk.chatroom.backtrack.c.b(b(), c(), d());
            return;
        }
        if (a == IAnchorBacktrackService.State.BACKTRACK_DOING && b == IAnchorBacktrackService.State.BACKTRACK_DONE) {
            f();
            com.bytedance.android.livesdk.chatroom.backtrack.c.a(this.b.getDuration(), b(), c(), d());
            return;
        }
        if (a == IAnchorBacktrackService.State.BACKTRACK_DOING && b == IAnchorBacktrackService.State.IDLE) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_backtrack_toast_fail, "string", "ttlive_anchor_backtrack_toast_fail"));
            return;
        }
        if (a == IAnchorBacktrackService.State.BACKTRACK_DONE && b == IAnchorBacktrackService.State.DOWNLOAD) {
            this.a = 2;
            e();
            return;
        }
        if (a == IAnchorBacktrackService.State.DOWNLOAD && b == IAnchorBacktrackService.State.DONE) {
            String c = fVar.c();
            if (c != null) {
                ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(new File(c))));
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_backtrack_toast_download_success, "string", "ttlive_anchor_backtrack_toast_download_success"));
                com.bytedance.android.livesdk.chatroom.backtrack.c.a(true, this.b.getDuration(), b(), c(), d());
                return;
            }
            return;
        }
        if (a == IAnchorBacktrackService.State.DOWNLOAD && b == IAnchorBacktrackService.State.BACKTRACK_DONE) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_backtrack_toast_download_fail, "string", "ttlive_anchor_backtrack_toast_download_fail"));
            com.bytedance.android.livesdk.chatroom.backtrack.c.a(false, this.b.getDuration(), b(), c(), d());
            return;
        }
        if (a == IAnchorBacktrackService.State.BACKTRACK_DONE && b == IAnchorBacktrackService.State.SAVE_DRAFT) {
            this.a = 3;
            e();
        } else if (a == IAnchorBacktrackService.State.SAVE_DRAFT && b == IAnchorBacktrackService.State.DONE) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_backtrack_toast_save_draft_success, "string", "ttlive_anchor_backtrack_toast_save_draft_success"));
            com.bytedance.android.livesdk.chatroom.backtrack.c.b(true, this.b.getDuration(), b(), c(), d());
        } else if (a == IAnchorBacktrackService.State.SAVE_DRAFT && b == IAnchorBacktrackService.State.BACKTRACK_DONE) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_backtrack_toast_save_draft_fail, "string", "ttlive_anchor_backtrack_toast_save_draft_fail"));
            com.bytedance.android.livesdk.chatroom.backtrack.c.b(false, this.b.getDuration(), b(), c(), d());
        }
    }

    private String b() {
        return ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
    }

    private String c() {
        return String.valueOf(this.dataCenter.b("data_room_id", 0L));
    }

    private LiveMode d() {
        return (LiveMode) ZeusTransformUtils.preCheckCast(this.dataCenter.b("DATA_LIVE_MODE", LiveMode.VIDEO), LiveMode.class, "com.byted.broadcast.lite");
    }

    private void e() {
        if (this.a == 0 || com.bytedance.android.livesdk.c.a().d()) {
            return;
        }
        int i = this.a;
        if (i == 1) {
            this.dataCenter.a("cmd_anchor_backtrack_tip", new com.bytedance.android.livesdk.chatroom.backtrack.g(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_backtrack_tip_loading, "string", "ttlive_anchor_backtrack_tip_loading"))));
        } else if (i == 2) {
            this.dataCenter.a("cmd_anchor_backtrack_tip", new com.bytedance.android.livesdk.chatroom.backtrack.g(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_backtrack_tip_download, "string", "ttlive_anchor_backtrack_tip_download"))));
        } else if (i == 3) {
            this.dataCenter.a("cmd_anchor_backtrack_tip", new com.bytedance.android.livesdk.chatroom.backtrack.g(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_backtrack_tip_save_draft, "string", "ttlive_anchor_backtrack_tip_save_draft"))));
        }
        this.a = 0;
    }

    private void f() {
        if (com.bytedance.android.livesdk.c.a().b("ANCHOR_BACKTRACK") != null) {
            return;
        }
        Dialog b = com.bytedance.android.livesdk.c.a().b("MORE");
        if (b != null) {
            b.dismiss();
        }
        new com.bytedance.android.livesdk.chatroom.backtrack.h((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.dataCenter).show();
    }
}
