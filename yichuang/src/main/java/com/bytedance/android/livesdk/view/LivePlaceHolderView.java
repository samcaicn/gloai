package com.bytedance.android.livesdk.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.core.view.LayoutInflaterCompat;
import androidx.core.view.LayoutInflaterFactory;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.c_;
import com.bytedance.android.live.m.e;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LivePlaceHolderView extends View {
    private static final String a = "com.bytedance.android.livesdk.view.LivePlaceHolderView";

    static /* synthetic */ View a(String str, Context context, AttributeSet attributeSet) {
        return b(str, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public LivePlaceHolderView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static LayoutInflater a(LayoutInflater layoutInflater) {
        if (layoutInflater == null) {
            return null;
        }
        LayoutInflater cloneInContext = layoutInflater.cloneInContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(layoutInflater.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (cloneInContext == null) {
            return layoutInflater;
        }
        LayoutInflaterCompat.setFactory(cloneInContext, new LayoutInflaterFactory() { // from class: com.bytedance.android.livesdk.view.LivePlaceHolderView.1
            public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
                return LivePlaceHolderView.a(str, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        });
        return cloneInContext;
    }

    private static View b(String str, Context context, AttributeSet attributeSet) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        AttributeSet attributeSet2 = (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        View view = null;
        if (TextUtils.equals(a, str) && context2 != null && attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet2, R.styleable.LivePlaceHolderView, 0, 0);
            String string = obtainStyledAttributes.getString(ZeusTransformUtils.mapRes(R.styleable.LivePlaceHolderView_real_view_name, "styleable", "LivePlaceHolderView_real_view_name"));
            String string2 = obtainStyledAttributes.getString(ZeusTransformUtils.mapRes(R.styleable.LivePlaceHolderView_service_name, "styleable", "LivePlaceHolderView_service_name"));
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                try {
                    IService a2 = e.a(ZeusTransformUtils.forName(string2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    if (ZeusTransformUtils.instanceOf(a2, c.class)) {
                        view = ((c) ZeusTransformUtils.preCheckCast(a2, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).createView(string, context2, attributeSet2);
                    }
                } catch (ClassNotFoundException e) {
                    e.printStackTrace();
                }
            }
            obtainStyledAttributes.recycle();
        }
        return view;
    }
}
