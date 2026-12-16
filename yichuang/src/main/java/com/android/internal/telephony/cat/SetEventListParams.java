package com.android.internal.telephony.cat;

/* compiled from: CommandParams.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
class SetEventListParams extends CommandParams {
    int[] mEventInfo;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SetEventListParams(CommandDetails commandDetails, int[] iArr) {
        super(commandDetails);
        this.mEventInfo = iArr;
    }
}
