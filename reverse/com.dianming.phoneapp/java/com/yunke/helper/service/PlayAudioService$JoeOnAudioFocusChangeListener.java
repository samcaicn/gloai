package com.yunke.helper.service;
public final class PlayAudioService$JoeOnAudioFocusChangeListener implements android.media.AudioManager$OnAudioFocusChangeListener {
    final synthetic com.yunke.helper.service.PlayAudioService a;

    public PlayAudioService$JoeOnAudioFocusChangeListener(com.yunke.helper.service.PlayAudioService p1)
    {
        this.a = p1;
        return;
    }

    public void onAudioFocusChange(int p2)
    {
        if (p2 == -3) {
            com.yunke.helper.service.PlayAudioService.b(this.a);
            return;
        } else {
            if ((p2 == -2) || ((p2 == -1) || (p2 == 1))) {
                com.yunke.helper.service.PlayAudioService.b(this.a);
                com.yunke.helper.service.PlayAudioService.c(this.a);
                return;
            } else {
                return;
            }
        }
    }
}
