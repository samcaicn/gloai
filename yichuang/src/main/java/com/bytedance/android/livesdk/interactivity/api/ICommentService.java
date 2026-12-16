package com.bytedance.android.livesdk.interactivity.api;

import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdk.interactivity.api.comment.ICommentWidget;
import com.bytedance.android.livesdk.interactivity.api.comment.audio.ILiveAudioCommentDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface ICommentService extends IService {
    ILiveAudioCommentDialog createAudioCommentDialog(Context context, Room room, DialogInterface.OnDismissListener onDismissListener);

    Class<? extends ICommentWidget> getCommentWidgetClass();

    Class<? extends ICommentWidget> getLandScapeCommentWidgetClass();
}
