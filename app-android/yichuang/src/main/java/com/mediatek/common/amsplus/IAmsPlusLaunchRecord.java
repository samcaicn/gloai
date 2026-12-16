package com.mediatek.common.amsplus;

import android.content.Intent;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
public interface IAmsPlusLaunchRecord {
    Intent getIntent();

    IAmsPlusProcessRecord getLaunchedProcess();

    ArrayList<IAmsPlusProcessRecord> getRecords();

    IAmsPlusProcessRecord getWaitProcess();

    boolean isLaunchingHomeActivity();
}
