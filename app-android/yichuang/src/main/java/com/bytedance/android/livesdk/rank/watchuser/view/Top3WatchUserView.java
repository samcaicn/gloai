package com.bytedance.android.livesdk.rank.watchuser.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.rank.view.TopWatchUserView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Top3WatchUserView extends RelativeLayout {
    private TopWatchUserView a;
    private TopWatchUserView b;
    private TopWatchUserView c;
    private a d;
    private boolean e;

    private int getLayoutResource() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_top_3_watch_user, "layout", "ttlive_top_3_watch_user");
    }

    public Top3WatchUserView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Top3WatchUserView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4, r5)
            r4 = 0
            r2.e = r4
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            int r4 = r2.getLayoutResource()
            com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r3, r4, r2, r1)
            int r3 = com.byted.broadcast.lite.R.id.watch_user_top_1
            java.lang.String r4 = "id"
            java.lang.String r5 = "watch_user_top_1"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r4, r5)
            android.view.View r3 = r2.findViewById(r3)
            java.lang.Class<com.bytedance.android.livesdk.rank.view.TopWatchUserView> r5 = com.bytedance.android.livesdk.rank.view.TopWatchUserView.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r5, r1)
            com.bytedance.android.livesdk.rank.view.TopWatchUserView r3 = (com.bytedance.android.livesdk.rank.view.TopWatchUserView) r3
            r2.a = r3
            int r3 = com.byted.broadcast.lite.R.id.watch_user_top_2
            java.lang.String r5 = "watch_user_top_2"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r4, r5)
            android.view.View r3 = r2.findViewById(r3)
            java.lang.Class<com.bytedance.android.livesdk.rank.view.TopWatchUserView> r5 = com.bytedance.android.livesdk.rank.view.TopWatchUserView.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r5, r1)
            com.bytedance.android.livesdk.rank.view.TopWatchUserView r3 = (com.bytedance.android.livesdk.rank.view.TopWatchUserView) r3
            r2.b = r3
            int r3 = com.byted.broadcast.lite.R.id.watch_user_top_3
            java.lang.String r5 = "watch_user_top_3"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r4, r5)
            android.view.View r3 = r2.findViewById(r3)
            java.lang.Class<com.bytedance.android.livesdk.rank.view.TopWatchUserView> r4 = com.bytedance.android.livesdk.rank.view.TopWatchUserView.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            com.bytedance.android.livesdk.rank.view.TopWatchUserView r3 = (com.bytedance.android.livesdk.rank.view.TopWatchUserView) r3
            r2.c = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.rank.watchuser.view.Top3WatchUserView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void a(a aVar) {
        this.d = aVar;
    }

    public void a() {
        this.a.setVisibility(8);
        this.b.setVisibility(8);
        this.c.setVisibility(8);
        this.e = false;
    }
}
