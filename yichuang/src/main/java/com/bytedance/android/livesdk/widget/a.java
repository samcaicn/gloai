package com.bytedance.android.livesdk.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ActionMessageView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends LinearLayout {
    private static final String a = "com.bytedance.android.livesdk.widget.a";
    private ImageView b;
    private TextView c;
    private View d;
    private boolean e;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            r2.<init>(r3)
            r0 = 0
            r2.e = r0
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.a_.<init>(android.content.Context):void");
    }

    private void a(Context context) {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), getLayoutResource(), this, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.icon, "id", "icon")), ImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.content, "id", "content")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = findViewById(ZeusTransformUtils.mapRes(R.id.notify_content, "id", "notify_content"));
    }

    private int getLayoutResource() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_room_action_message, "layout", "ttlive_room_action_message");
    }

    public void setAbsActionMessage(com.bytedance.android.livesdk.chatroom.textmessage.b<?> bVar) {
        if (ZeusTransformUtils.instanceOf(bVar, com.bytedance.android.livesdk.chatroom.l.a.class)) {
            com.bytedance.android.livesdk.chatroom.l.a aVar = (com.bytedance.android.livesdk.chatroom.l.a) ZeusTransformUtils.preCheckCast(bVar, com.bytedance.android.livesdk.chatroom.l.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (aVar.k() != null) {
                com.bytedance.android.livesdk.chatroom.utils.l.a(this.b, aVar.k(), this.b.getWidth(), this.b.getHeight());
            } else if (aVar.l() > 0) {
                this.b.setImageResource(aVar.l());
            } else {
                this.b.setBackgroundResource(aVar.q());
            }
            if (!TextUtils.isEmpty(aVar.f())) {
                this.c.setText(aVar.f());
            } else {
                this.c.setText("");
            }
            if (!TextUtils.isEmpty(aVar.m())) {
                try {
                    ((GradientDrawable) ZeusTransformUtils.preCheckCast(this.d.getBackground(), GradientDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setColor(Color.parseColor(aVar.m()));
                } catch (Exception e) {
                    Logger.e(a, e.toString());
                }
            }
            this.e = true;
        }
    }

    public boolean a() {
        return this.e;
    }
}
