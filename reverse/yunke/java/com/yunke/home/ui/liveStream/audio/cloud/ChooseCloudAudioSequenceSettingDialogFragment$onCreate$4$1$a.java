package com.yunke.home.ui.liveStream.audio.cloud;
public final class ChooseCloudAudioSequenceSettingDialogFragment$onCreate$4$1$a implements java.util.Comparator {

    public ChooseCloudAudioSequenceSettingDialogFragment$onCreate$4$1$a()
    {
        return;
    }

    public final int compare(Object p1, Object p2)
    {
        return b4.a.a(Integer.valueOf(((com.yunke.home.model.response.AudioLibrary) p1).getOrder()), Integer.valueOf(((com.yunke.home.model.response.AudioLibrary) p2).getOrder()));
    }
}
