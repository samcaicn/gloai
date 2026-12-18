package com.bytedance.android.livesdk.chatroom.recommenddialog;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.message.model.dm;
import com.bytedance.android.livesdk.message.model.r;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class RecommendDialogWidget extends LiveRecyclableWidget implements a {
    private b a;
    private Activity b;
    private LiveDialogFragment c;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ void a(Throwable th) {
        com.bytedance.android.live.core.b_.a.a(6, j_(), th.getStackTrace());
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ String j_() {
        String name;
        name = getClass().getName();
        return name;
    }

    @Override // com.bytedance.android.livesdk.chatroom.recommenddialog.a
    public void a(r rVar) {
        if (rVar == null || Lists.isEmpty(rVar.a) || rVar.a.size() <= 0 || this.b == null) {
            return;
        }
        LiveDialogFragment liveDialogFragment = this.c;
        if (liveDialogFragment == null || !liveDialogFragment.isShowing()) {
            this.c = com.bytedance.android.livesdk.official.feed.c.a(this.b.getRequestedOrientation() == 1, rVar.a, this.dataCenter);
            if (this.dataCenter != null) {
                this.dataCenter.a("cmd_official_hide", true);
            }
            this.c.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(this.b, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "recommend_live");
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.recommenddialog.a
    public void a(dm dmVar) {
        if (dmVar == null || Lists.isEmpty(dmVar.b) || dmVar.b.size() <= 0 || this.b == null) {
            return;
        }
        LiveDialogFragment liveDialogFragment = this.c;
        if (liveDialogFragment == null || !liveDialogFragment.isShowing()) {
            this.c = com.bytedance.android.livesdk.official.feed.c.a(this.b.getRequestedOrientation() == 1, dmVar, this.dataCenter);
            if (this.dataCenter != null) {
                this.dataCenter.a("cmd_official_hide", true);
            }
            this.c.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(this.b, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "recommend_live");
        }
    }

    public void a(Object[] objArr) {
        this.b = ZeusTransformUtils.wrapperContext2Activity((Activity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.a = new b();
    }

    public void b(Object[] objArr) {
        this.a.a2((a) this);
    }

    public void a_() {
        this.a.detachView();
    }
}
