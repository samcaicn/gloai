package com.bytedance.sdk.open.aweme.base;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.f.b_;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TextObject implements IMediaObject {
    private static final String SHARE_CONTENT_TEXT = "_aweme_open_sdk_params_share_content_text";

    @SerializedName(FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL)
    public String text;

    @Override // com.bytedance.sdk.open.aweme.base.IMediaObject
    public boolean checkArgs() {
        return !TextUtils.isEmpty(this.text);
    }

    @Override // com.bytedance.sdk.open.aweme.base.IMediaObject
    public void serialize(Bundle bundle) {
        String json = b.a().toJson(this);
        if (bundle != null) {
            bundle.putString(SHARE_CONTENT_TEXT, json);
        }
    }

    @Override // com.bytedance.sdk.open.aweme.base.IMediaObject
    public int type() {
        return 1;
    }

    @Override // com.bytedance.sdk.open.aweme.base.IMediaObject
    public void unserialize(Bundle bundle) {
        String string;
        TextObject textObject;
        if (bundle == null || (string = bundle.getString(SHARE_CONTENT_TEXT)) == null || (textObject = (TextObject) ZeusTransformUtils.preCheckCast(b.a().fromJson(string, TextObject.class), TextObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return;
        }
        this.text = textObject.text;
    }
}
