package com.bytedance.android.live.liveinteract.utils;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.multianchor.data.CorePlayerLayoutData;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.facebook.drawee.d.q;
import com.facebook.drawee.e.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: MultiFeedUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0016\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/liveinteract/utils/MultiFeedUtils;", "", "()V", "removeBackgrounds", "", "playerView", "Lcom/bytedance/android/livesdkapi/roomplayer/AbsLivePlayerView;", "updateBackgrounds", "coreLayout", "Lcom/bytedance/android/live/liveinteract/multianchor/data/CorePlayerLayoutData;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.c.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class MultiFeedUtils {

    /* renamed from: a, reason: collision with root package name */
    public static final MultiFeedUtils f4466a = new MultiFeedUtils();

    private MultiFeedUtils() {
    }

    public final void a(AbsLivePlayerView absLivePlayerView, CorePlayerLayoutData corePlayerLayoutData) {
        l.d(absLivePlayerView, "playerView");
        l.d(corePlayerLayoutData, "coreLayout");
        int topMargin = corePlayerLayoutData.getTopMargin();
        int topMargin2 = corePlayerLayoutData.getTopMargin() + corePlayerLayoutData.getHeight();
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(absLivePlayerView.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_multi_anchor_top_bg, "id", "ttlive_multi_anchor_top_bg")), HSImageView.class, "com.byted.broadcast.lite");
        if (hSImageView == null) {
            HSImageView hSImageView2 = new HSImageView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(absLivePlayerView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            hSImageView2.setId(ZeusTransformUtils.mapRes(R.id.ttlive_multi_anchor_top_bg, "id", "ttlive_multi_anchor_top_bg"));
            a aVar = (a) ZeusTransformUtils.preCheckCast(hSImageView2.getHierarchy(), a.class, "com.byted.broadcast.lite");
            l.b(aVar, "topIv.hierarchy");
            aVar.a(q.b.a);
            absLivePlayerView.addView((View) ZeusTransformUtils.preCheckCast(hSImageView2, View.class, "com.byted.broadcast.lite"), (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(-1, topMargin), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            SettingKey settingKey = LiveSettingKeys.LIVE_PK_TOP_BG_URL;
            l.b(settingKey, "LiveSettingKeys.LIVE_PK_TOP_BG_URL");
            com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView2, (String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite"));
        } else {
            hSImageView.getLayoutParams().height = topMargin;
        }
        HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(absLivePlayerView.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_multi_anchor_bottom_bg, "id", "ttlive_multi_anchor_bottom_bg")), HSImageView.class, "com.byted.broadcast.lite");
        if (hSImageView3 == null) {
            HSImageView hSImageView4 = new HSImageView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(absLivePlayerView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            hSImageView4.setId(ZeusTransformUtils.mapRes(R.id.ttlive_multi_anchor_bottom_bg, "id", "ttlive_multi_anchor_bottom_bg"));
            a aVar2 = (a) ZeusTransformUtils.preCheckCast(hSImageView4.getHierarchy(), a.class, "com.byted.broadcast.lite");
            l.b(aVar2, "bottomIv.hierarchy");
            aVar2.a(q.b.a);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.topMargin = topMargin2;
            absLivePlayerView.addView((View) ZeusTransformUtils.preCheckCast(hSImageView4, View.class, "com.byted.broadcast.lite"), (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            SettingKey settingKey2 = LiveSettingKeys.LIVE_PK_BOTTOM_BG_URL;
            l.b(settingKey2, "LiveSettingKeys.LIVE_PK_BOTTOM_BG_URL");
            com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView4, (String) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), String.class, "com.byted.broadcast.lite"));
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = hSImageView3.getLayoutParams();
        if (layoutParams2 == null) {
            throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).topMargin = topMargin2;
    }

    public final void a(AbsLivePlayerView absLivePlayerView) {
        l.d(absLivePlayerView, "playerView");
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(absLivePlayerView.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_multi_anchor_top_bg, "id", "ttlive_multi_anchor_top_bg")), HSImageView.class, "com.byted.broadcast.lite");
        if (hSImageView != null) {
            absLivePlayerView.removeView((View) ZeusTransformUtils.preCheckCast(hSImageView, View.class, "com.byted.broadcast.lite"));
        }
        HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(absLivePlayerView.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_multi_anchor_bottom_bg, "id", "ttlive_multi_anchor_bottom_bg")), HSImageView.class, "com.byted.broadcast.lite");
        if (hSImageView2 != null) {
            absLivePlayerView.removeView((View) ZeusTransformUtils.preCheckCast(hSImageView2, View.class, "com.byted.broadcast.lite"));
        }
    }
}
