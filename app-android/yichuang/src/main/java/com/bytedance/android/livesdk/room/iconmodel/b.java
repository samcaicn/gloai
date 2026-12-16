package com.bytedance.android.livesdk.room.iconmodel;

import com.bytedance.android.livesdkapi.sti.framework.IIconModel;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* synthetic */ class b {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[IIconModel.EntryEvent.values().length];
        a = iArr;
        iArr[IIconModel.EntryEvent.Start.ordinal()] = 1;
        iArr[IIconModel.EntryEvent.End.ordinal()] = 2;
        iArr[IIconModel.EntryEvent.Skip.ordinal()] = 3;
    }
}
