package com.ss.android.ugc.aweme.live.alphaplayer;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.live.alphaplayer.c.a;
import java.util.List;

/* compiled from: IAlphaVideoView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface e {
    void a();

    void a(float f2, float f3);

    void a(List<com.ss.android.ugc.aweme.live.alphaplayer.c.b> list);

    boolean a(ViewGroup viewGroup);

    void b();

    boolean b(ViewGroup viewGroup);

    void bringToFront();

    boolean c();

    void d();

    Context getContext();

    int getMeasuredHeight();

    int getMeasuredWidth();

    Resources getResources();

    a.d getScaleType();

    View getView();

    void onPause();

    void requestRender();

    void setConfigParams(a.b bVar);

    void setLayoutParams(ViewGroup.LayoutParams layoutParams);

    void setPlayerController(com.ss.android.ugc.aweme.live.alphaplayer.controller.a aVar);

    void setVideoRenderer(com.ss.android.ugc.aweme.live.alphaplayer.e.a aVar);

    void setVisibility(int i);
}
