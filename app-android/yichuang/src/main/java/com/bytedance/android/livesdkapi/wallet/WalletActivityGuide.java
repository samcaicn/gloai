package com.bytedance.android.livesdkapi.wallet;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class WalletActivityGuide {

    @SerializedName("description")
    private String desc;

    @SerializedName("icon_url")
    private ImageModel iconUrl;

    @SerializedName("id")
    private int id;

    @SerializedName("schema_url")
    private String schemaUrl;

    @SerializedName(AppConstants.BUNDLE_TITLE)
    private String title;

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getDesc() {
        return this.desc;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public String getSchemaUrl() {
        return this.schemaUrl;
    }

    public void setSchemaUrl(String str) {
        this.schemaUrl = str;
    }

    public ImageModel getIconUrl() {
        return this.iconUrl;
    }

    public void setIconUrl(ImageModel imageModel) {
        this.iconUrl = imageModel;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !ZeusTransformUtils.instanceOf(obj, WalletActivityGuide.class)) {
            return false;
        }
        WalletActivityGuide walletActivityGuide = (WalletActivityGuide) ZeusTransformUtils.preCheckCast(obj, WalletActivityGuide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (walletActivityGuide.getId() == this.id && TextUtils.equals(walletActivityGuide.getTitle(), this.title) && TextUtils.equals(walletActivityGuide.getDesc(), this.desc) && TextUtils.equals(walletActivityGuide.getSchemaUrl(), this.schemaUrl)) {
            return (this.iconUrl == null && walletActivityGuide.getIconUrl() == null) || this.iconUrl.equals(walletActivityGuide.getIconUrl());
        }
        return false;
    }
}
