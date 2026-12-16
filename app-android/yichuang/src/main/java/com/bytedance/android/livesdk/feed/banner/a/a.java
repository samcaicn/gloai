package com.bytedance.android.livesdk.feed.banner.a;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.feed.l;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: BannerItemViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    HSImageView a;
    TextView b;
    TextView c;
    private Context d;
    private com.bytedance.android.live.base.model.b.a e;
    private String f;
    private l g;

    public a(View view, Context context, String str, l lVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l lVar2 = (l) ZeusTransformUtils.wrapperContextForParams(lVar, l.class, "com.byted.broadcast.lite");
        this.a = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.image, "id", "image")), HSImageView.class, "com.byted.broadcast.lite");
        this.b = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.text, "id", "text")), TextView.class, "com.byted.broadcast.lite");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_label, "id", "ttlive_label")), TextView.class, "com.byted.broadcast.lite");
        this.a.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.banner.a.-$$Lambda$a$sXvQAD7twr1VdyKyGdwd-Rwev_Y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                a.this.b(view2);
            }
        });
        LiveAccessibilityHelper.a((View) this.a, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_feed_banner_desc, "string", "ttlive_feed_banner_desc")));
        this.d = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.f = str;
        this.g = lVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        a();
    }

    public void a(com.bytedance.android.live.base.model.b.a aVar) {
        this.e = aVar;
        if (aVar != null) {
            this.c.setVisibility(8);
            String f = aVar.f();
            if (aVar.a() != null && aVar.a().getUrls() != null && aVar.a().getUrls().size() > 0) {
                this.a.setImageURI((String) ZeusTransformUtils.preCheckCast(aVar.a().getUrls().get(0), String.class, "com.byted.broadcast.lite"));
            }
            if (TextUtils.isEmpty(f)) {
                this.b.setVisibility(8);
            } else {
                this.b.setVisibility(0);
                this.b.setText(f);
            }
        }
    }

    public void a() {
        if (this.e == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("show_source", this.f);
        hashMap.put("banner_id", String.valueOf(this.e.getId()));
        hashMap.put("banner_page", "more_anchor");
        com.bytedance.android.livesdk.feed.log.b.a().a("banner_click", hashMap);
        if (TextUtils.isEmpty(this.e.b())) {
            return;
        }
        l lVar = this.g;
        if (lVar == null || !lVar.a(this.d, this.e.b())) {
            if (TTLiveService.getLiveService() != null) {
                TTLiveSDK.hostService().action().handleSchema(this.d, this.e.b(), new Bundle());
            }
            a(this.b);
        }
    }

    private void a(View view) {
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.feed.drawer.b(0));
    }
}
