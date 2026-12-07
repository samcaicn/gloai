package com.yunke.whats4b.util;
 class MediaPlayerUtils$2 implements android.media.MediaPlayer$OnCompletionListener {
    final synthetic com.yunke.whats4b.util.MediaPlayerUtils this$0;

    MediaPlayerUtils$2(com.yunke.whats4b.util.MediaPlayerUtils p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onCompletion(android.media.MediaPlayer p2)
    {
        com.yunke.util.YunkeLog.d("MediaPlayerUtils", "录音文件完成");
        this.this$0.stopMediaPlayer();
        return;
    }
}
