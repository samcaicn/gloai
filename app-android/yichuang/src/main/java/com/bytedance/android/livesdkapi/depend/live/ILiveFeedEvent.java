package com.bytedance.android.livesdkapi.depend.live;

import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.android.livesdkapi.depend.IDependency;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILiveFeedEvent extends IDependency {
    void onLiveFeedHide(AppCompatActivity appCompatActivity);

    void onLiveFeedShow(AppCompatActivity appCompatActivity, Map<String, String> map);
}
