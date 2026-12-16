package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.backtrack.c;
import com.bytedance.android.livesdk.chatroom.backtrack.e;
import com.bytedance.android.livesdk.chatroom.backtrack.h;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.chatroom.widget.LiveCircleProgressView;
import com.bytedance.android.livesdk.utils.b;
import com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.a;
import com.bytedance.ies.sdk.widgets.d;
import com.ss.android.common.util.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ToolbarAnchorBacktrackBehavior.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f implements Observer<d>, n.b {
    private a a;
    private View b;
    private LiveCircleProgressView c;
    private IAnchorBacktrackService d;
    private boolean e = false;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        n.b.CC.$default$a(this, aVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
        n.b.CC.$default$a(this, newToolbarModel);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(boolean z) {
        n.b.CC.$default$b(this, z);
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, a aVar) {
        this.b = view;
        LiveCircleProgressView liveCircleProgressView = (LiveCircleProgressView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_backtrack_little_progress, "id", "anchor_backtrack_little_progress")), LiveCircleProgressView.class, "com.byted.broadcast.lite");
        this.c = liveCircleProgressView;
        if (liveCircleProgressView != null) {
            liveCircleProgressView.setProgressColor(-1291845633);
            this.c.setCircleWidth(an.a(2.0f));
            this.c.setBgCircleWidth(an.a(2.0f));
            this.c.setBgCircleColor(432325828);
            this.c.setMaxProgress(100);
        }
        this.a = aVar;
        aVar.a("data_backtrack_state_changed", this);
        this.a.a("data_backtrack_progress_changed", this);
        this.d = (IAnchorBacktrackService) ZeusTransformUtils.preCheckCast(this.a.b("data_backtrack_service", (Object) null), IAnchorBacktrackService.class, "com.byted.broadcast.lite");
        b();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, a aVar) {
        this.a.a(this);
        this.a = null;
        this.d = null;
        this.b = null;
        this.e = false;
    }

    public void a(d dVar) {
        e eVar;
        if (dVar == null) {
            return;
        }
        if ("data_backtrack_state_changed".equals(dVar.a())) {
            b();
        } else {
            if (!"data_backtrack_progress_changed".equals(dVar.a()) || (eVar = (e) ZeusTransformUtils.preCheckCast(dVar.b(), e.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            b(true, eVar.a());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.bytedance.android.live.network.impl.utils.f.a().c()) {
            return;
        }
        c.a(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b(), String.valueOf(this.a.b("data_room_id", 0L)), (LiveMode) ZeusTransformUtils.preCheckCast(this.a.b("data_live_mode", LiveMode.VIDEO), LiveMode.class, "com.byted.broadcast.lite"));
        if (!NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_network_unavailable, "string", "ttlive_core_network_unavailable"));
            return;
        }
        if (!c()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_backtrack_toast_open, "string", "ttlive_anchor_backtrack_toast_open"));
            return;
        }
        if ((System.currentTimeMillis() / 1000) - ((Room) ZeusTransformUtils.preCheckCast(this.a.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite")).getCreateTime() < 60) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_backtrack_toast_time_too_short, "string", "ttlive_anchor_backtrack_toast_time_too_short"));
            return;
        }
        IAnchorBacktrackService.State state = this.d.getState();
        if (state == IAnchorBacktrackService.State.IDLE) {
            this.d.startBacktrack();
            this.e = true;
        } else if (state == IAnchorBacktrackService.State.BACKTRACK_DOING) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_backtrack_toast_existed, "string", "ttlive_anchor_backtrack_toast_existed"));
        } else if (state == IAnchorBacktrackService.State.BACKTRACK_DONE || state == IAnchorBacktrackService.State.DOWNLOAD || state == IAnchorBacktrackService.State.SAVE_DRAFT) {
            new h((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.a).show();
            this.e = true;
        }
    }

    public boolean a() {
        return this.e;
    }

    private void b() {
        View findViewById = this.b.findViewById(ZeusTransformUtils.mapRes(R.id.icon, "id", "icon"));
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(this.b.findViewById(ZeusTransformUtils.mapRes(R.id.name, "id", "name")), TextView.class, "com.byted.broadcast.lite");
        IAnchorBacktrackService.State state = this.d.getState();
        if (state == IAnchorBacktrackService.State.IDLE) {
            textView.setText(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_backtrack_toolbar_name, "string", "ttlive_anchor_backtrack_toolbar_name"));
            findViewById.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_anchorbacktrack_loading, "drawable", "ttlive_ic_anchorbacktrack_loading"));
            a(true, b.e());
            b(false, 0);
        } else if (state == IAnchorBacktrackService.State.BACKTRACK_DOING) {
            textView.setText(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_backtrack_toolbar_loading, "string", "ttlive_anchor_backtrack_toolbar_loading"));
            findViewById.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_anchorbacktrack_loading, "drawable", "ttlive_ic_anchorbacktrack_loading"));
            a(false, 0);
            b(true, this.d.getProgress());
        } else if (state == IAnchorBacktrackService.State.BACKTRACK_DONE) {
            textView.setText(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_backtrack_toolbar_name, "string", "ttlive_anchor_backtrack_toolbar_name"));
            findViewById.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_anchorbacktrack_done, "drawable", "ttlive_ic_anchorbacktrack_done"));
            a(false, 0);
            b(false, 0);
        } else if (state == IAnchorBacktrackService.State.DOWNLOAD || state == IAnchorBacktrackService.State.SAVE_DRAFT) {
            textView.setText(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_backtrack_toolbar_name, "string", "ttlive_anchor_backtrack_toolbar_name"));
            findViewById.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_anchorbacktrack_download, "drawable", "ttlive_ic_anchorbacktrack_download"));
            a(false, 0);
            b(false, 0);
        }
        if (c()) {
            this.b.setAlpha(1.0f);
        } else {
            this.b.setAlpha(0.5f);
        }
    }

    private void a(boolean z, int i) {
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(this.b.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_backtrack_little_icon, "id", "anchor_backtrack_little_icon")), ImageView.class, "com.byted.broadcast.lite");
        if (z) {
            imageView.setVisibility(0);
            int mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_anchorbacktrack_little_n, "drawable", "ttlive_ic_anchorbacktrack_little_n");
            switch (i) {
                case 1:
                    mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_anchorbacktrack_little_1, "drawable", "ttlive_ic_anchorbacktrack_little_1");
                    break;
                case 2:
                    mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_anchorbacktrack_little_2, "drawable", "ttlive_ic_anchorbacktrack_little_2");
                    break;
                case 3:
                    mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_anchorbacktrack_little_3, "drawable", "ttlive_ic_anchorbacktrack_little_3");
                    break;
                case 4:
                    mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_anchorbacktrack_little_4, "drawable", "ttlive_ic_anchorbacktrack_little_4");
                    break;
                case 5:
                    mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_anchorbacktrack_little_5, "drawable", "ttlive_ic_anchorbacktrack_little_5");
                    break;
                case 6:
                    mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_anchorbacktrack_little_6, "drawable", "ttlive_ic_anchorbacktrack_little_6");
                    break;
            }
            imageView.setImageResource(mapRes);
            return;
        }
        imageView.setVisibility(8);
    }

    private void b(boolean z, int i) {
        LiveCircleProgressView liveCircleProgressView = this.c;
        if (liveCircleProgressView == null) {
            return;
        }
        if (z) {
            liveCircleProgressView.setVisibility(0);
            this.c.setProgress(i);
        } else {
            liveCircleProgressView.setVisibility(8);
        }
    }

    private boolean c() {
        return b.c() || this.d.getState() != IAnchorBacktrackService.State.IDLE;
    }
}
