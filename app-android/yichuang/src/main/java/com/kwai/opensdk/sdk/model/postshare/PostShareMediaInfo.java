package com.kwai.opensdk.sdk.model.postshare;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.gson.GsonBuilder;
import com.kwai.opensdk.sdk.utils.BundleUtil;
import com.kwai.opensdk.sdk.utils.UriUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class PostShareMediaInfo {
    public boolean mDisableFallback;
    public String mExtraInfo;
    public String mM2uExtraInfo;

    @Nullable
    public Map<String, Object> mMediaInfoMap;
    public ArrayList<String> mMultiMediaAssets;
    public String mTag;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class Builder {
        public static PostShareMediaInfo fromBundle(Bundle bundle) {
            PostShareMediaInfo postShareMediaInfo = new PostShareMediaInfo();
            postShareMediaInfo.mMultiMediaAssets = BundleUtil.getStringArrayListExtra(bundle, PostShareConstants.INTENT_PARAMETER_MULTIMEDIAPATH);
            postShareMediaInfo.mTag = BundleUtil.getStringExtra(bundle, PostShareConstants.INTENT_PARAMETER_TAG);
            postShareMediaInfo.mDisableFallback = BundleUtil.getBooleanExtra(bundle, PostShareConstants.INTENT_PARAMETER_FORCETARGET);
            postShareMediaInfo.mM2uExtraInfo = BundleUtil.getStringExtra(bundle, PostShareConstants.INTENT_PARAMETER_M2U_EXTRA);
            postShareMediaInfo.mExtraInfo = BundleUtil.getStringExtra(bundle, PostShareConstants.INTENT_PARAMETER_EXTRAINFO);
            try {
                String stringExtra = BundleUtil.getStringExtra(bundle, PostShareConstants.INTENT_PARAMETER_ADDITION_MEDIA_INFO);
                if (!TextUtils.isEmpty(stringExtra)) {
                    postShareMediaInfo.mMediaInfoMap = (Map) new GsonBuilder().create().fromJson(stringExtra, Map.class);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return postShareMediaInfo;
        }

        public static Bundle toBundle(PostShareMediaInfo postShareMediaInfo) {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList(PostShareConstants.INTENT_PARAMETER_MULTIMEDIAPATH, postShareMediaInfo.mMultiMediaAssets);
            bundle.putString(PostShareConstants.INTENT_PARAMETER_TAG, postShareMediaInfo.mTag);
            bundle.putBoolean(PostShareConstants.INTENT_PARAMETER_FORCETARGET, postShareMediaInfo.mDisableFallback);
            bundle.putString(PostShareConstants.INTENT_PARAMETER_M2U_EXTRA, postShareMediaInfo.mM2uExtraInfo);
            bundle.putString(PostShareConstants.INTENT_PARAMETER_EXTRAINFO, postShareMediaInfo.mExtraInfo);
            Map<String, Object> map = postShareMediaInfo.mMediaInfoMap;
            if (map != null && !map.isEmpty()) {
                try {
                    bundle.putString(PostShareConstants.INTENT_PARAMETER_ADDITION_MEDIA_INFO, new GsonBuilder().create().toJson(postShareMediaInfo.mMediaInfoMap));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return bundle;
        }
    }

    public final boolean checkArgs() {
        return true;
    }

    public final boolean isUseMediaUri() {
        ArrayList<String> arrayList = this.mMultiMediaAssets;
        if (arrayList == null || arrayList.size() == 0) {
            return false;
        }
        Iterator<String> it = this.mMultiMediaAssets.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (!UriUtil.isUriString(Uri.parse(it.next()))) {
                return false;
            }
            z = true;
        }
        return z;
    }
}
