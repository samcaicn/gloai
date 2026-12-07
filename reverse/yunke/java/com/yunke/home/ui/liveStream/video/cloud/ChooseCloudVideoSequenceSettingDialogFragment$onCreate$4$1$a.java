package com.yunke.home.ui.liveStream.video.cloud;
public final class ChooseCloudVideoSequenceSettingDialogFragment$onCreate$4$1$a implements java.util.Comparator {

    public ChooseCloudVideoSequenceSettingDialogFragment$onCreate$4$1$a()
    {
        return;
    }

    public final int compare(Object p1, Object p2)
    {
        return b4.a.a(Integer.valueOf(((com.yunke.home.model.response.VideoLibrary) p1).getOrder()), Integer.valueOf(((com.yunke.home.model.response.VideoLibrary) p2).getOrder()));
    }
}
