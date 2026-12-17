package com.bytedance.android.live.liveinteract.interact.audience.ui;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.multianchor.g.e;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class AudienceInteractWaitingView extends FrameLayout {
    public AudienceInteractWaitingView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        a();
    }

    private void a() {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_audience_interact_wait, "layout", "ttlive_view_audience_interact_wait"), this, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Type inference failed for: r7v35, types: [com.bytedance.android.live.core.widget.HSImageView, android.widget.ImageView] */
    public void a(List<e> list, h hVar) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        h hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList();
        ImageModel avatarThumb = hVar2.getAvatarThumb();
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                e eVar = (e) ZeusTransformUtils.preCheckCast(it.next(), e.class, "com.byted.broadcast.lite");
                if (eVar.a() != null && !TextUtils.equals(eVar.a().getId(), hVar2.getId())) {
                    arrayList.add(eVar);
                }
            }
        }
        if (Lists.isEmpty(arrayList)) {
            var r7 = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.one, "id", "one")), HSImageView.class, "com.byted.broadcast.lite");
            r7.setVisibility(0);
            l.b((ImageView) r7, avatarThumb);
        } else if (arrayList.size() == 1) {
            findViewById(ZeusTransformUtils.mapRes(R.id.two, "id", "two")).setVisibility(0);
            l.b((HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.two_my, "id", "two_my")), HSImageView.class, "com.byted.broadcast.lite"), avatarThumb);
            l.b((HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.two_other, "id", "two_other")), HSImageView.class, "com.byted.broadcast.lite"), ((e) ZeusTransformUtils.preCheckCast(arrayList.get(0), e.class, "com.byted.broadcast.lite")).a().getAvatarThumb());
        } else {
            findViewById(ZeusTransformUtils.mapRes(R.id.three, "id", "three")).setVisibility(0);
            l.b((HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.three_my, "id", "three_my")), HSImageView.class, "com.byted.broadcast.lite"), avatarThumb);
            l.b((HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.three_other, "id", "three_other")), HSImageView.class, "com.byted.broadcast.lite"), ((e) ZeusTransformUtils.preCheckCast(arrayList.get(0), e.class, "com.byted.broadcast.lite")).a().getAvatarThumb());
        }
    }
}
