package com.bytedance.sdk.open.aweme.base;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.base.openentity.CustomSticker;
import com.bytedance.sdk.open.aweme.base.openentity.HashtagSticker;
import com.bytedance.sdk.open.aweme.base.openentity.MentionSticker;
import com.bytedance.sdk.open.aweme.base.openentity.PoiSticker;
import com.bytedance.sdk.open.aweme.base.openentity.QuickFlashSticker;
import com.bytedance.sdk.open.aweme.base.openentity.Sticker;
import com.bytedance.sdk.open.aweme.f.d_;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class StickersObject {
    private static final String TAG = "StickersObject";
    private ArrayList<CustomSticker> customStickers;
    private ArrayList<HashtagSticker> hashtagStickers;
    private ArrayList<MentionSticker> mentionStickers;
    private PoiSticker poiSticker;
    private QuickFlashSticker quickFlashSticker;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    class a extends TypeToken<List<MentionSticker>> {
        a() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    class b extends TypeToken<List<HashtagSticker>> {
        b() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    class c extends TypeToken<List<CustomSticker>> {
        c() {
        }
    }

    public static StickersObject unSerialize(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        StickersObject stickersObject = new StickersObject();
        Gson gson = new Gson();
        String string = bundle.getString("_aweme_open_sdk_params_share_sticker_mention_list");
        if (!TextUtils.isEmpty(string)) {
            try {
                stickersObject.mentionStickers = (ArrayList) ZeusTransformUtils.preCheckCast(gson.fromJson(string, new a().getType()), ArrayList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (JsonSyntaxException e) {
                d.c(TAG, e.getMessage());
            }
        }
        String string2 = bundle.getString("_aweme_open_sdk_params_share_sticker_hashtag_list");
        if (!TextUtils.isEmpty(string2)) {
            try {
                stickersObject.hashtagStickers = (ArrayList) ZeusTransformUtils.preCheckCast(gson.fromJson(string2, new b().getType()), ArrayList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (JsonSyntaxException e2) {
                d.c(TAG, e2.getMessage());
            }
        }
        String string3 = bundle.getString("_aweme_open_sdk_params_share_sticker_custom_list");
        if (!TextUtils.isEmpty(string3)) {
            try {
                stickersObject.customStickers = (ArrayList) ZeusTransformUtils.preCheckCast(gson.fromJson(string3, new c().getType()), ArrayList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (JsonSyntaxException e3) {
                d.c(TAG, e3.getMessage());
            }
        }
        String string4 = bundle.getString("_aweme_open_sdk_params_share_sticker_poi");
        if (!TextUtils.isEmpty(string4)) {
            try {
                stickersObject.poiSticker = (PoiSticker) ZeusTransformUtils.preCheckCast(gson.fromJson(string4, PoiSticker.class), PoiSticker.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (Exception unused) {
            }
        }
        String string5 = bundle.getString("_aweme_open_sdk_params_share_sticker_quick_flash");
        if (!TextUtils.isEmpty(string5)) {
            try {
                stickersObject.quickFlashSticker = (QuickFlashSticker) ZeusTransformUtils.preCheckCast(gson.fromJson(string5, QuickFlashSticker.class), QuickFlashSticker.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (Exception unused2) {
            }
        }
        return stickersObject;
    }

    public boolean addSticker(Sticker sticker) {
        ArrayList arrayList;
        Sticker sticker2;
        if (sticker == null || !sticker.checkArg()) {
            return false;
        }
        if (ZeusTransformUtils.instanceOf(sticker, HashtagSticker.class)) {
            if (this.hashtagStickers == null) {
                this.hashtagStickers = new ArrayList<>();
            }
            arrayList = this.hashtagStickers;
            sticker2 = (HashtagSticker) ZeusTransformUtils.preCheckCast(sticker, HashtagSticker.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } else if (ZeusTransformUtils.instanceOf(sticker, MentionSticker.class)) {
            if (this.mentionStickers == null) {
                this.mentionStickers = new ArrayList<>();
            }
            arrayList = this.mentionStickers;
            sticker2 = (MentionSticker) ZeusTransformUtils.preCheckCast(sticker, MentionSticker.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } else {
            if (!ZeusTransformUtils.instanceOf(sticker, CustomSticker.class)) {
                if (ZeusTransformUtils.instanceOf(sticker, PoiSticker.class)) {
                    this.poiSticker = (PoiSticker) ZeusTransformUtils.preCheckCast(sticker, PoiSticker.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    return true;
                }
                if (!ZeusTransformUtils.instanceOf(sticker, QuickFlashSticker.class)) {
                    return false;
                }
                this.quickFlashSticker = (QuickFlashSticker) ZeusTransformUtils.preCheckCast(sticker, QuickFlashSticker.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                return true;
            }
            if (this.customStickers == null) {
                this.customStickers = new ArrayList<>();
            }
            arrayList = this.customStickers;
            sticker2 = (CustomSticker) ZeusTransformUtils.preCheckCast(sticker, CustomSticker.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return arrayList.add(sticker2);
    }

    public void serialize(Bundle bundle) {
        Gson gson = new Gson();
        ArrayList<HashtagSticker> arrayList = this.hashtagStickers;
        if (arrayList != null && !arrayList.isEmpty()) {
            bundle.putString("_aweme_open_sdk_params_share_sticker_hashtag_list", gson.toJson(this.hashtagStickers));
        }
        ArrayList<MentionSticker> arrayList2 = this.mentionStickers;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            bundle.putString("_aweme_open_sdk_params_share_sticker_mention_list", gson.toJson(this.mentionStickers));
        }
        ArrayList<CustomSticker> arrayList3 = this.customStickers;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            bundle.putString("_aweme_open_sdk_params_share_sticker_custom_list", gson.toJson(this.customStickers));
        }
        PoiSticker poiSticker = this.poiSticker;
        if (poiSticker != null) {
            bundle.putString("_aweme_open_sdk_params_share_sticker_poi", gson.toJson(poiSticker));
        }
        QuickFlashSticker quickFlashSticker = this.quickFlashSticker;
        if (quickFlashSticker != null) {
            bundle.putString("_aweme_open_sdk_params_share_sticker_quick_flash", gson.toJson(quickFlashSticker));
        }
    }
}
