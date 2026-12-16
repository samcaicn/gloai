package com.bytedance.android.live.liveinteract.videotalk.contract;

import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class VideoTalkDialogContract {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static abstract class View extends b.b<Presenter> {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static abstract class Presenter extends b.a<View> {
        public Presenter(View view) {
            super(view);
        }
    }
}
