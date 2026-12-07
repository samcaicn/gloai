package com.yunke.helper.ui;
final class VoiceGroupActivity$setContentId$view$1$1$1$1 implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic com.yunke.helper.ui.VoiceGroupActivity a;

    VoiceGroupActivity$setContentId$view$1$1$1$1(com.yunke.helper.ui.VoiceGroupActivity p1)
    {
        this.a = p1;
        return;
    }

    public final Object a(com.yunke.helper.ui.voice.VoiceUiEvent p2, kotlin.coroutines.Continuation p3)
    {
        if (!(p2 instanceof com.yunke.helper.ui.voice.VoiceUiEvent$ShowToast)) {
            if (!(p2 instanceof com.yunke.helper.ui.voice.VoiceUiEvent$ShareToFriend)) {
                if ((p2 instanceof com.yunke.helper.ui.voice.VoiceUiEvent$ShareToGroup)) {
                    com.yunke.helper.ui.VoiceGroupActivity.L(this.a, com.yunke.helper.ui.VoiceSendGroupActivity, ((com.yunke.helper.ui.voice.VoiceUiEvent$ShareToGroup) p2).d());
                }
            } else {
                com.yunke.helper.ui.VoiceGroupActivity.L(this.a, com.yunke.helper.ui.VoiceSendFriendActivity, ((com.yunke.helper.ui.voice.VoiceUiEvent$ShareToFriend) p2).d());
            }
        } else {
            com.yunke.common.util.a.b(this.a, ((com.yunke.helper.ui.voice.VoiceUiEvent$ShowToast) p2).d());
        }
        return kotlin.Unit.INSTANCE;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.a(((com.yunke.helper.ui.voice.VoiceUiEvent) p1), p2);
    }
}
