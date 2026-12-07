package com.yunke.whats4b.util;
 class MediaPlayerUtils$3 implements android.media.MediaPlayer$OnErrorListener {
    final synthetic com.yunke.whats4b.util.MediaPlayerUtils this$0;

    MediaPlayerUtils$3(com.yunke.whats4b.util.MediaPlayerUtils p1)
    {
        this.this$0 = p1;
        return;
    }

    public boolean onError(android.media.MediaPlayer p1, int p2, int p3)
    {
        com.yunke.util.YunkeLog.d("MediaPlayerUtils", "录音文件出错");
        this.this$0.stopMediaPlayer();
        return 0;
    }
}
