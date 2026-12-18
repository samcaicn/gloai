package com.bytedance.sdk.open.aweme.base;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.base.openentity.EffectObject;
import com.bytedance.sdk.open.aweme.base.openentity.permission.DownloadType;
import com.bytedance.sdk.open.aweme.base.openentity.permission.PrivateStatus;
import com.bytedance.sdk.open.aweme.f.b_;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ShareParam {
    private static final float DAILY_SCALE_NORMAL = 0.58f;
    private static final String DOWNLOAD_TYPE_PARAM = "_aweme_open_sdk_params_share_param_download_type";
    private static final String EFFECT_OBJECT_PARAM = "_aweme_open_sdk_params_share_param_effect_object";
    private static final String PRIVATE_STATUS_PARAM = "_aweme_open_sdk_params_share_param_private_status";
    public DownloadType downloadType;
    public EffectObject effectObject;
    public MusicParamObject musicParamObject;
    public String poiId;
    public PrivateStatus privateStatus;
    public String shareDailyBGUrl;
    public String shareDailyH5Path;
    public StickersObject stickersObject;
    public TitleObject titleObject;
    public int shareDailyBGBaseColor = 0;
    public int shareDailyBGComplementaryColor = 0;
    public int shareDailyContentType = 0;
    public float dailyScale = DAILY_SCALE_NORMAL;

    public static ShareParam unserialize(Bundle bundle) {
        ShareParam shareParam = new ShareParam();
        shareParam.stickersObject = StickersObject.unSerialize(bundle);
        shareParam.titleObject = TitleObject.unSerialize(bundle);
        shareParam.musicParamObject = MusicParamObject.unSerialize(bundle);
        shareParam.shareDailyH5Path = bundle.getString("_aweme_open_sdk_params_share_daily_h5_path");
        shareParam.shareDailyBGUrl = bundle.getString("_aweme_open_sdk_params_share_dialy_bg_url");
        shareParam.shareDailyBGBaseColor = bundle.getInt("_aweme_open_sdk_params_share_dialy_bg_base_color", 0);
        shareParam.shareDailyBGComplementaryColor = bundle.getInt("_aweme_open_sdk_params_share_dialy_bg_complementary_color", 0);
        shareParam.poiId = bundle.getString("_aweme_open_sdk_params_share_poi_id");
        shareParam.dailyScale = bundle.getFloat("_aweme_open_sdk_params_daily_scale", DAILY_SCALE_NORMAL);
        shareParam.privateStatus = PrivateStatus.getPrivateStatus(bundle.getInt(PRIVATE_STATUS_PARAM, -1));
        shareParam.downloadType = DownloadType.getDownloadType(bundle.getInt(DOWNLOAD_TYPE_PARAM, -1));
        shareParam.shareDailyContentType = bundle.getInt("_aweme_open_sdk_params_share_daily_content_type");
        String string = bundle.getString(EFFECT_OBJECT_PARAM);
        if (!TextUtils.isEmpty(string)) {
            try {
                shareParam.effectObject = (EffectObject) ZeusTransformUtils.preCheckCast(b.a(string, EffectObject.class), EffectObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (Exception unused) {
            }
        }
        return shareParam;
    }

    public void serialize(Bundle bundle) {
        StickersObject stickersObject = this.stickersObject;
        if (stickersObject != null) {
            stickersObject.serialize(bundle);
        }
        TitleObject titleObject = this.titleObject;
        if (titleObject != null) {
            titleObject.serialize(bundle);
        }
        MusicParamObject musicParamObject = this.musicParamObject;
        if (musicParamObject != null) {
            musicParamObject.serialize(bundle);
        }
        String str = this.shareDailyH5Path;
        if (str != null) {
            bundle.putString("_aweme_open_sdk_params_share_daily_h5_path", str);
        }
        String str2 = this.shareDailyBGUrl;
        if (str2 != null) {
            bundle.putString("_aweme_open_sdk_params_share_dialy_bg_url", str2);
        }
        bundle.putInt("_aweme_open_sdk_params_share_dialy_bg_base_color", this.shareDailyBGBaseColor);
        bundle.putInt("_aweme_open_sdk_params_share_dialy_bg_complementary_color", this.shareDailyBGComplementaryColor);
        if (!TextUtils.isEmpty(this.poiId)) {
            bundle.putString("_aweme_open_sdk_params_share_poi_id", this.poiId);
        }
        bundle.putFloat("_aweme_open_sdk_params_daily_scale", this.dailyScale);
        PrivateStatus privateStatus = this.privateStatus;
        if (privateStatus != null) {
            bundle.putInt(PRIVATE_STATUS_PARAM, privateStatus.type);
        }
        DownloadType downloadType = this.downloadType;
        if (downloadType != null) {
            bundle.putInt(DOWNLOAD_TYPE_PARAM, downloadType.type);
        }
        bundle.putInt("_aweme_open_sdk_params_share_daily_content_type", this.shareDailyContentType);
        EffectObject effectObject = this.effectObject;
        if (effectObject != null) {
            bundle.putString(EFFECT_OBJECT_PARAM, b.a(effectObject));
        }
    }
}
