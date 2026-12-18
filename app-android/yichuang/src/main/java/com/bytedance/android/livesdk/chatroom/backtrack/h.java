package com.bytedance.android.livesdk.chatroom.backtrack;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.backtrack.LiveAnchorBacktrackPreviewView;
import com.bytedance.android.livesdk.chatroom.widget.LiveCircleProgressView;
import com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LiveAnchorBacktrackPreviewDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class h extends com.bytedance.android.livesdk.widget.CommonBottomDialog implements Observer<com.bytedance.ies.sdk.widgets.d> {
    private int a;
    private com.bytedance.ies.sdk.widgets.a b;
    private IAnchorBacktrackService c;
    private View d;
    private View e;
    private View f;
    private TextView g;
    private LiveAnchorBacktrackPreviewView h;
    private View i;
    private LiveCircleProgressView j;
    private TextView k;

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public h(Context context, com.bytedance.ies.sdk.widgets.a aVar) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        this.b = aVar;
        IAnchorBacktrackService iAnchorBacktrackService = (IAnchorBacktrackService) ZeusTransformUtils.preCheckCast(aVar.b("data_backtrack_service", (Object) null), IAnchorBacktrackService.class, "com.byted.broadcast.lite");
        this.c = iAnchorBacktrackService;
        IAnchorBacktrackService.State state = iAnchorBacktrackService.getState();
        if (state == IAnchorBacktrackService.State.DOWNLOAD) {
            this.a = 2;
        } else if (state == IAnchorBacktrackService.State.SAVE_DRAFT) {
            this.a = 3;
        } else {
            this.a = 1;
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_live_anchor_backtrack_preview, "layout", "ttlive_dialog_live_anchor_backtrack_preview");
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.d = findViewById(ZeusTransformUtils.mapRes(R.id.save_local, "id", "save_local"));
        this.e = findViewById(ZeusTransformUtils.mapRes(R.id.save_draft, "id", "save_draft"));
        this.f = findViewById(ZeusTransformUtils.mapRes(R.id.cancel, "id", "cancel"));
        this.g = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", IHostAction.BUNDLE_TITLE)), TextView.class, "com.byted.broadcast.lite");
        this.i = findViewById(ZeusTransformUtils.mapRes(R.id.loading, "id", "loading"));
        this.j = (LiveCircleProgressView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.progress, "id", "progress")), LiveCircleProgressView.class, "com.byted.broadcast.lite");
        this.k = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.download_percent, "id", "download_percent")), TextView.class, "com.byted.broadcast.lite");
        this.h = (LiveAnchorBacktrackPreviewView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.preview_view, "id", "preview_view")), LiveAnchorBacktrackPreviewView.class, "com.byted.broadcast.lite");
        this.j.setProgressColor(-419430401);
        this.j.setCircleWidth(an.a(3.0f));
        this.j.setBgCircleWidth(an.a(3.0f));
        this.j.setBgCircleColor(436207615);
        this.j.setMaxProgress(100);
        this.h.setOrientation(this.b.b("data_live_mode", LiveMode.VIDEO) == LiveMode.THIRD_PARTY);
        this.h.setDataSource(new LiveAnchorBacktrackPreviewView.a(1, this.c.getM3u8Url()));
        int i = this.a;
        if (i == 2) {
            b();
        } else if (i == 3) {
            c();
        } else {
            a();
        }
    }

    private void a() {
        this.f.setEnabled(true);
        this.d.setEnabled(true);
        this.e.setEnabled(true);
        this.f.setAlpha(1.0f);
        this.d.setAlpha(1.0f);
        this.e.setAlpha(1.0f);
        this.g.setText(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_backtrack_preview_title_done, "string", "ttlive_anchor_backtrack_preview_title_done"));
        this.h.a();
        this.i.setVisibility(8);
        this.f.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.backtrack.-$$Lambda$h$SS8c_eVZzMnaTm-725E0Bx3TdGo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h.this.c(view);
            }
        });
        this.d.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.backtrack.-$$Lambda$h$TFeoy4hSbS6UIi8jfB4PSv0E3-Y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h.this.b(view);
            }
        });
        this.e.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.backtrack.-$$Lambda$h$kWHA-Gi1F5An6wei7MKmT0SGLE0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h.this.a(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(View view) {
        this.c.discardBacktrack();
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        a(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.backtrack.-$$Lambda$h$mJSlWSHN4Ntv3kaV7hfUI4xaSNM
            @Override // java.lang.Runnable
            public final void run() {
                h.this.e();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        if (isShowing()) {
            this.c.startDownload(b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "douyin_" + System.currentTimeMillis() + ".mp4"));
            dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        a(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.backtrack.-$$Lambda$h$H38e07jezy601rD6aTikXVoZW7s
            @Override // java.lang.Runnable
            public final void run() {
                h.this.d();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        if (isShowing()) {
            this.c.startSaveDraft((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            dismiss();
        }
    }

    private void b() {
        this.f.setEnabled(false);
        this.d.setEnabled(false);
        this.e.setEnabled(false);
        this.f.setAlpha(0.5f);
        this.d.setAlpha(0.5f);
        this.e.setAlpha(0.5f);
        this.g.setText(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_backtrack_preview_title_download, "string", "ttlive_anchor_backtrack_preview_title_download"));
        this.i.setVisibility(0);
        this.h.b();
        a(this.c.getOperationProgress());
    }

    private void c() {
        this.f.setEnabled(false);
        this.d.setEnabled(false);
        this.e.setEnabled(false);
        this.f.setAlpha(0.5f);
        this.d.setAlpha(0.5f);
        this.e.setAlpha(0.5f);
        this.g.setText(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_backtrack_preview_title_save_draft, "string", "ttlive_anchor_backtrack_preview_title_save_draft"));
        this.i.setVisibility(0);
        this.h.b();
        a(this.c.getOperationProgress());
    }

    private void a(int i) {
        if (this.i.getVisibility() == 0) {
            this.k.setText(i + "%");
            this.j.setProgress(i);
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.b("data_backtrack_state_changed", this);
        this.b.b("data_backtrack_progress_changed", this);
        this.b.b("data_backtrack_operation_progress_changed", this);
    }

    public void onDetachedFromWindow() {
        this.b.a(this);
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void show() {
        super.show();
        com.bytedance.android.livesdk.c_.a().a("ANCHOR_BACKTRACK", this);
    }

    public void dismiss() {
        super.dismiss();
        com.bytedance.android.livesdk.c_.a().a("ANCHOR_BACKTRACK");
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        d dVar2;
        if (dVar == null) {
            return;
        }
        if ("data_backtrack_state_changed".equals(dVar.a())) {
            f fVar = (f) ZeusTransformUtils.preCheckCast(dVar.b(), glide.class, "com.byted.broadcast.lite");
            if (fVar == null) {
                return;
            }
            IAnchorBacktrackService.State a = fVar.a();
            IAnchorBacktrackService.State b = fVar.b();
            if ((a == IAnchorBacktrackService.State.DOWNLOAD && b == IAnchorBacktrackService.State.DONE) || (a == IAnchorBacktrackService.State.SAVE_DRAFT && b == IAnchorBacktrackService.State.DONE)) {
                dismiss();
                return;
            }
            if ((a == IAnchorBacktrackService.State.DOWNLOAD && b == IAnchorBacktrackService.State.BACKTRACK_DONE) || (a == IAnchorBacktrackService.State.SAVE_DRAFT && b == IAnchorBacktrackService.State.BACKTRACK_DONE)) {
                this.a = 1;
                a();
                return;
            }
            return;
        }
        if (!"data_backtrack_operation_progress_changed".equals(dVar.a()) || (dVar2 = (d) ZeusTransformUtils.preCheckCast(dVar.b(), d.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        a(dVar2.a());
    }

    private void a(Runnable runnable) {
        com.bytedance.android.livesdk.ad.f.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")).a(new com.bytedance.android.livesdk.ad.b_.f(this, (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite")) { // from class: com.bytedance.android.livesdk.chatroom.backtrack.h.1
            final /* synthetic */ Runnable a;
            final /* synthetic */ h b;

            @Override // com.bytedance.android.livesdk.ad.b_.f
            public void b(String... strArr) {
            }

            {
                Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(r4, Runnable.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = runnable2;
            }

            @Override // com.bytedance.android.livesdk.ad.b_.f
            public void a(String... strArr) {
                if (((float) ((Environment.getDataDirectory().getFreeSpace() * 1.0d) / 1048576.0d)) < 20.0f) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_in_progress_failed, "string", "ttlive_live_record_in_progress_failed"));
                } else {
                    this.a.run();
                }
            }
        }, "android.permission.WRITE_EXTERNAL_STORAGE");
    }
}
