package com.bytedance.android.livesdkapi.depend.model.live;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.utility.StringUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveHashTagUseInfo implements Parcelable {
    public static final Parcelable.Creator<LiveHashTagUseInfo> CREATOR = new Parcelable.Creator<LiveHashTagUseInfo>() { // from class: com.bytedance.android.livesdkapi.depend.model.live.LiveHashTagUseInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LiveHashTagUseInfo createFromParcel(Parcel parcel) {
            return new LiveHashTagUseInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LiveHashTagUseInfo[] newArray(int i) {
            return new LiveHashTagUseInfo[i];
        }
    };
    public boolean isChallengeUse;
    public boolean isDbUse;
    public boolean isOperationUse;
    public boolean isRecommendUse;
    public boolean isSearchUse;
    public boolean isSelfDefinedUse;

    private String getUseFlag(boolean z) {
        return z ? "1" : Room.USER_FROM_TIMELINE;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LiveHashTagUseInfo() {
    }

    public LiveHashTagUseInfo(Parcel parcel) {
        this.isRecommendUse = parcel.readByte() != 0;
        this.isSearchUse = parcel.readByte() != 0;
        this.isOperationUse = parcel.readByte() != 0;
        this.isSelfDefinedUse = parcel.readByte() != 0;
        this.isDbUse = parcel.readByte() != 0;
        this.isChallengeUse = parcel.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.isRecommendUse ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isSearchUse ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isOperationUse ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isSelfDefinedUse ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isDbUse ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isChallengeUse ? (byte) 1 : (byte) 0);
    }

    public void useHashTagSource(String str) {
        if (StringUtils.isEmpty(str)) {
            return;
        }
        if (StringUtils.equal(str, "recommend")) {
            this.isRecommendUse = true;
            return;
        }
        if (StringUtils.equal(str, "operation")) {
            this.isOperationUse = true;
            return;
        }
        if (StringUtils.equal(str, "db")) {
            this.isDbUse = true;
            return;
        }
        if (StringUtils.equal(str, "self_defined")) {
            this.isSelfDefinedUse = true;
        } else if (StringUtils.equal(str, "search")) {
            this.isSearchUse = true;
        } else if (StringUtils.equal(str, IPerformanceManager.SCENE_CLICK_HASH_TAG)) {
            this.isChallengeUse = true;
        }
    }

    public Map<String, String> generateUseInfoLog() {
        HashMap hashMap = new HashMap();
        hashMap.put("is_recommend_use", getUseFlag(this.isRecommendUse));
        hashMap.put("is_search_use", getUseFlag(this.isSearchUse));
        hashMap.put("is_operation_use", getUseFlag(this.isOperationUse));
        hashMap.put("is_self_defined_use", getUseFlag(this.isSelfDefinedUse));
        hashMap.put("is_db_use", getUseFlag(this.isDbUse));
        hashMap.put("is_challenge_use", getUseFlag(this.isChallengeUse));
        return hashMap;
    }
}
