package com.bytedance.android.livesdk.chatroom.g_.a_;

import com.bytedance.android.livesdkapi.depend.model.live.BattleConsecutiveRecordInfo;
import com.bytedance.android.livesdkapi.depend.model.live.BattleRecord;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: BattleRecordsResponse.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class i {

    @SerializedName("consecutive_record")
    public BattleConsecutiveRecordInfo a;

    @SerializedName("records")
    public List<BattleRecord> b;

    @SerializedName("no_record_tip")
    public String c;
}
