package com.lynx.tasm.behavior.ui.text;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.shadow.text.y;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UIText extends UIGroup<AndroidText> {
    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public /* synthetic */ View createView(Context context) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public UIText(j jVar) {
        super((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.mAccessibilityElementStatus = 1;
    }

    public AndroidText a(Context context) {
        return new AndroidText((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public com.lynx.tasm.behavior.a_.a hitTest(float f, float f2) {
        return this.mView == 0 ? this : b.a(this, f - this.mPaddingLeft, f2 - this.mPaddingTop, this, ((AndroidText) ZeusTransformUtils.preCheckCast(this.mView, AndroidText.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).mTextLayout, b.a((AndroidText) ZeusTransformUtils.preCheckCast(this.mView, AndroidText.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateExtraData(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, y.class)) {
            ((AndroidText) ZeusTransformUtils.preCheckCast(this.mView, AndroidText.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setTextBundle((y) ZeusTransformUtils.preCheckCast(obj, y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        int i = this.mPaddingLeft + this.mBorderLeftWidth;
        int i2 = this.mPaddingRight + this.mBorderRightWidth;
        ((AndroidText) ZeusTransformUtils.preCheckCast(this.mView, AndroidText.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setPadding(i, this.mPaddingTop + this.mBorderTopWidth, i2, this.mPaddingBottom + this.mBorderBottomWidth);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    @LynxProp(name = "accessibility-label")
    public void setAccessibilityLabel(com.lynx.react.bridge.a aVar) {
        super.setAccessibilityLabel((com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (this.mView != 0) {
            ((AndroidText) ZeusTransformUtils.preCheckCast(this.mView, AndroidText.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setFocusable(true);
            ((AndroidText) ZeusTransformUtils.preCheckCast(this.mView, AndroidText.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setContentDescription(getAccessibilityLabel());
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public CharSequence getAccessibilityLabel() {
        CharSequence accessibilityLabel = super.getAccessibilityLabel();
        return !TextUtils.isEmpty(accessibilityLabel) ? accessibilityLabel : ((AndroidText) ZeusTransformUtils.preCheckCast(this.mView, AndroidText.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getText();
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        ((AndroidText) ZeusTransformUtils.preCheckCast(this.mView, AndroidText.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).release();
    }
}
