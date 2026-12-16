package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.ao.b;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdkapi.eventbus.HorizontalPlayEvent;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ToolbarDouyinEffectBehavior.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class q implements n.b {
    private boolean a = true;
    private View b;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(a aVar) {
        n.b.CC.$default$a(this, aVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
        n.b.CC.$default$a(this, newToolbarModel);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(boolean z) {
        n.b.CC.$default$b(this, z);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z = !this.a;
        this.a = z;
        if (z) {
            this.b.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_douyin_official_effect_open, "drawable", "ttlive_douyin_official_effect_open"));
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_gift_effect_on, "string", "ttlive_gift_effect_on"));
        } else {
            this.b.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_douyin_official_effect_close, "drawable", "ttlive_douyin_official_effect_close"));
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_gift_effect_off, "string", "ttlive_gift_effect_off"));
        }
        b.dm.setValue(Boolean.valueOf(this.a));
        com.bytedance.android.livesdk.ak.a.a().a(new HorizontalPlayEvent(this.a ? 4 : 3));
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(b.dm.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.a = booleanValue;
        this.b = view;
        if (booleanValue) {
            view.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_douyin_official_effect_open, "drawable", "ttlive_douyin_official_effect_open"));
        } else {
            view.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_douyin_official_effect_close, "drawable", "ttlive_douyin_official_effect_close"));
        }
        com.bytedance.android.livesdk.ak.a.a().a(new HorizontalPlayEvent(this.a ? 4 : 3));
    }
}
