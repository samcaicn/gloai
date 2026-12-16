package com.bytedance.android.livesdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.feed.LiveFeedUrlLiveMergeClickConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: LiveEntranceView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class j extends FrameLayout {
    private final View.OnClickListener a;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(View view) {
        com.bytedance.android.livesdk.chatroom.utils.q.a(new HashMap());
    }

    public j(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), null);
    }

    public j(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    public j(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), i);
        this.a = new View.OnClickListener() { // from class: com.bytedance.android.livesdk.-$$Lambda$j$PQKScmBMcQOOXPX0JoEafLaVl7Y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                j.a(view);
            }
        };
        a();
    }

    private void a() {
        inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.ttlive_live_entrance_view, "layout", "ttlive_live_entrance_view"), this);
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_icon, "id", "live_icon")), HSImageView.class, "com.byted.broadcast.lite");
        if (LiveConfigSettingKeys.LIVE_FEED_LIVE_MERGE_CLICK.getValue() != null && !TextUtils.isEmpty(((LiveFeedUrlLiveMergeClickConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_FEED_LIVE_MERGE_CLICK.getValue(), LiveFeedUrlLiveMergeClickConfig.class, "com.byted.broadcast.lite")).getIconUrl())) {
            ImageModel imageModel = new ImageModel();
            ArrayList arrayList = new ArrayList();
            arrayList.add(((LiveFeedUrlLiveMergeClickConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_FEED_LIVE_MERGE_CLICK.getValue(), LiveFeedUrlLiveMergeClickConfig.class, "com.byted.broadcast.lite")).getIconUrl());
            imageModel.setUrls(arrayList);
            com.bytedance.android.livesdk.chatroom.utils.l.a((ImageView) hSImageView, imageModel);
        }
        super.setOnClickListener(this.a);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        final View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
        super.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.-$$Lambda$j$zMh-KmPC0Z4uBL4AVYXecZnMq4U
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                j.this.a(onClickListener2, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View.OnClickListener onClickListener, View view) {
        View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
        if (onClickListener2 != null) {
            onClickListener2.onClick(view);
        }
        this.a.onClick(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.android.livesdk.chatroom.utils.q.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.android.livesdk.chatroom.utils.q.b();
    }
}
