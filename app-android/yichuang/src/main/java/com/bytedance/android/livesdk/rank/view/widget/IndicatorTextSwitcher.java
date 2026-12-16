package com.bytedance.android.livesdk.rank.view.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.byted.broadcast.lite.R;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: IndicatorTextSwitcher.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/rank/view/widget/IndicatorTextSwitcher;", "Landroid/widget/TextSwitcher;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class IndicatorTextSwitcher extends TextSwitcher {
    public IndicatorTextSwitcher(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        setFactory((ViewSwitcher.ViewFactory) ZeusTransformUtils.preCheckCast(new ViewSwitcher.ViewFactory() { // from class: com.bytedance.android.livesdk.rank.view.widget.IndicatorTextSwitcher.1
            @Override // android.widget.ViewSwitcher.ViewFactory
            public /* synthetic */ View makeView() {
                return (View) ZeusTransformUtils.preCheckCast(a(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }

            public final TextView a() {
                TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(IndicatorTextSwitcher.this.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                textView.setSingleLine();
                textView.setTextSize(1, 10.0f);
                textView.setTextColor(ZeusTransformUtils.getResources(IndicatorTextSwitcher.this, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getColor(ZeusTransformUtils.mapRes(R.color.commonui_white, "color", "commonui_white")));
                textView.setIncludeFontPadding(false);
                return textView;
            }
        }, ViewSwitcher.ViewFactory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        setInAnimation(AnimationUtils.loadAnimation((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ZeusTransformUtils.mapRes(R.anim.anim_text_in, "anim", "anim_text_in")));
        setOutAnimation(AnimationUtils.loadAnimation((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ZeusTransformUtils.mapRes(R.anim.anim_text_out, "anim", "anim_text_out")));
    }
}
