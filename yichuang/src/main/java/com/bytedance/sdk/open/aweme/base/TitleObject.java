package com.bytedance.sdk.open.aweme.base;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.base.openentity.HashtagTitleMarker;
import com.bytedance.sdk.open.aweme.base.openentity.MentionTitleMarker;
import com.bytedance.sdk.open.aweme.base.openentity.PublishTitleMarker;
import com.bytedance.sdk.open.aweme.f.d_;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TitleObject {
    private static final String SHORT_TITLE_PARAM = "_aweme_open_sdk_title_object_short_title";
    private static final String TAG = "TitleObject";
    private ArrayList<HashtagTitleMarker> hashtagTitleMarkers;
    private ArrayList<MentionTitleMarker> mentionTitleMarkers;
    public String shortTitle;
    public String title;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    class a extends TypeToken<List<MentionTitleMarker>> {
        a() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    class b extends TypeToken<List<HashtagTitleMarker>> {
        b() {
        }
    }

    public static TitleObject unSerialize(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        TitleObject titleObject = new TitleObject();
        titleObject.title = bundle.getString("_aweme_open_sdk_params_share_title");
        titleObject.shortTitle = bundle.getString(SHORT_TITLE_PARAM);
        Gson gson = new Gson();
        String string = bundle.getString("_aweme_open_sdk_params_share_title_mention_list");
        if (!TextUtils.isEmpty(string)) {
            try {
                titleObject.mentionTitleMarkers = (ArrayList) ZeusTransformUtils.preCheckCast(gson.fromJson(string, new a().getType()), ArrayList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (JsonSyntaxException e) {
                d.c(TAG, e.getMessage());
            }
        }
        String string2 = bundle.getString("_aweme_open_sdk_params_share_title_hashtag_list");
        if (!TextUtils.isEmpty(string2)) {
            try {
                titleObject.hashtagTitleMarkers = (ArrayList) ZeusTransformUtils.preCheckCast(gson.fromJson(string2, new b().getType()), ArrayList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (JsonSyntaxException e2) {
                d.c(TAG, e2.getMessage());
            }
        }
        return titleObject;
    }

    public boolean addMarker(PublishTitleMarker publishTitleMarker) {
        ArrayList arrayList;
        PublishTitleMarker publishTitleMarker2;
        if (publishTitleMarker == null || !publishTitleMarker.checkArgs()) {
            return false;
        }
        if (ZeusTransformUtils.instanceOf(publishTitleMarker, HashtagTitleMarker.class)) {
            if (this.hashtagTitleMarkers == null) {
                this.hashtagTitleMarkers = new ArrayList<>();
            }
            arrayList = this.hashtagTitleMarkers;
            publishTitleMarker2 = (HashtagTitleMarker) ZeusTransformUtils.preCheckCast(publishTitleMarker, HashtagTitleMarker.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } else {
            if (!ZeusTransformUtils.instanceOf(publishTitleMarker, MentionTitleMarker.class)) {
                return false;
            }
            if (this.mentionTitleMarkers == null) {
                this.mentionTitleMarkers = new ArrayList<>();
            }
            arrayList = this.mentionTitleMarkers;
            publishTitleMarker2 = (MentionTitleMarker) ZeusTransformUtils.preCheckCast(publishTitleMarker, MentionTitleMarker.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return arrayList.add(publishTitleMarker2);
    }

    public void serialize(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        bundle.putString("_aweme_open_sdk_params_share_title", this.title);
        bundle.putString(SHORT_TITLE_PARAM, this.shortTitle);
        Gson gson = new Gson();
        ArrayList<HashtagTitleMarker> arrayList = this.hashtagTitleMarkers;
        if (arrayList != null && !arrayList.isEmpty()) {
            bundle.putString("_aweme_open_sdk_params_share_title_hashtag_list", gson.toJson(this.hashtagTitleMarkers));
        }
        ArrayList<MentionTitleMarker> arrayList2 = this.mentionTitleMarkers;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            return;
        }
        bundle.putString("_aweme_open_sdk_params_share_title_mention_list", gson.toJson(this.mentionTitleMarkers));
    }
}
