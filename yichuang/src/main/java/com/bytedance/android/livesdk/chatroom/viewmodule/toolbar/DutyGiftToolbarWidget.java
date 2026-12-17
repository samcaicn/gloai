package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class DutyGiftToolbarWidget extends LiveRecyclableWidget implements View.OnClickListener, Observer<com.bytedance.ies.sdk.widgets.d> {
    private static final int a = ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_common, "layout", "ttlive_view_toolbar_common");
    private ak b;
    private ViewGroup c;
    private View d;

    public void a_() {
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        n.b c;
        if (dVar == null || dVar.a() == null || dVar.b() == null || !"tool_bar_button_load".equals(dVar.a()) || !((ToolbarButton) ZeusTransformUtils.preCheckCast(dVar.b(), ToolbarButton.class, "com.byted.broadcast.lite")).equals(ToolbarButton.GIFT) || (c = this.b.c(ToolbarButton.GIFT)) == null) {
            return;
        }
        this.d.setVisibility(0);
        this.d.setOnClickListener(c);
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_duty_gift_toolbar, "layout", "ttlive_view_duty_gift_toolbar");
    }

    public void a(Object... objArr) {
        this.c = (ViewGroup) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.action_container, "id", "action_container")), ViewGroup.class, "com.byted.broadcast.lite");
        this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.action_close, "id", "action_close")).setOnClickListener(this);
    }

    public void b(Object... objArr) {
        this.b = al.a();
        this.dataCenter.b("tool_bar_button_load", this).b("tool_bar_button_unload", this);
        a(ToolbarButton.GIFT);
    }

    private void a(ToolbarButton toolbarButton) {
        View findViewById;
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.context), toolbarButton.getLayoutId(), this.c, false, "com.byted.broadcast.lite");
        inflate.setTag(toolbarButton);
        if (toolbarButton.getLayoutId() == a && (findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.icon, "id", "icon"))) != null) {
            findViewById.setBackgroundResource(toolbarButton.getDrawableUnfolded());
        }
        inflate.setVisibility(8);
        com.bytedance.android.livesdk.log.j.b().b("ttlive_gift", "Gift icon status changed, visiable:false, reason:DutyGiftToolbarWidget#configToolbarViews");
        ViewParent parent = inflate.getParent();
        if (ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
            ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).removeView(inflate);
        }
        this.c.addView(inflate);
        this.b.a(toolbarButton, inflate);
        this.d = inflate;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.action_close, "id", "action_close")) {
            this.dataCenter.a("cmd_stop_duty_gift", true);
        }
    }
}
